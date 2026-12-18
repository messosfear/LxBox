package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.VpnService;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.RequiresApi;
import com.leadaxe.lxbox.MainActivity;
import com.leadaxe.lxbox.R.drawable;
import com.leadaxe.lxbox.R.string;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LxBoxTileService extends TileService {
   @NotNull
   public static final LxBoxTileService.Companion Companion = new LxBoxTileService.Companion(null);
   @NotNull
   private static final String TAG = "LxBoxTileService";
   @Nullable
   private static volatile WeakReference<LxBoxTileService> instanceRef;
   @NotNull
   private static final Handler mainHandler = new Handler(Looper.getMainLooper());

   public void onCreate() {
      super.onCreate();
      BgLifecycle.INSTANCE.hold();
   }

   public void onDestroy() {
      BgLifecycle var10000 = BgLifecycle.INSTANCE;
      Context var10001 = this.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
      var10000.release(var10001);
      super.onDestroy();
   }

   public void onStartListening() {
      super.onStartListening();
      instanceRef = new WeakReference<>(this);
      renderTile$default(this, null, 1, null);
   }

   public void onStopListening() {
      super.onStopListening();
      if ((instanceRef != null ? instanceRef.get() : null) == this) {
         instanceRef = null;
      }
   }

   public void onClick() {
      super.onClick();
      VpnStatus cur = TunnelState.INSTANCE.getStatus();
      Log.d("LxBoxTileService", "onClick — currentStatus=" + cur.name());
      switch (cur) {
         case Stopped:
            this.renderTile(VpnStatus.Started);
            this.connectOrPromptConsent();
            break;
         case Started:
            this.renderTile(VpnStatus.Stopped);
            BoxVpnService.Companion var10000 = BoxVpnService.Companion;
            Context var10001 = this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
            var10000.stop(var10001);
            break;
         default:
            Log.d("LxBoxTileService", "onClick ignored in transient state " + cur.name());
            renderTile$default(this, null, 1, null);
      }
   }

   private final void connectOrPromptConsent() {
      BootReceiver.Companion var10000 = BootReceiver.Companion;
      Context var10001 = this.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
      boolean needConsent = var10000.hasTun(var10001) && VpnService.prepare(this.getApplicationContext()) != null;
      if (!needConsent) {
         BoxVpnService.Companion var7 = BoxVpnService.Companion;
         var10001 = this.getApplicationContext();
         Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
         var7.start(var10001);
      } else {
         mainHandler.post(() -> LxBoxTileService.connectOrPromptConsent$lambda$0(this));
         Intent pi = new Intent(this.getApplicationContext(), MainActivity.class);
         int $i$a$_apply_LxBoxTileService$connectOrPromptConsent$intent$1_1_129_0 = 0;
         pi.putExtra("action", "connect");
         pi.addFlags(872415232);
         if (VERSION.SDK_INT >= 34) {
            PendingIntent pix = PendingIntent.getActivity(this.getApplicationContext(), 0, pi, 201326592);
            this.startActivityAndCollapse(pix);
         } else {
            this.startActivityAndCollapse(pi);
         }
      }
   }

   private final void renderTile(VpnStatus override) {
      Tile var10000 = this.getQsTile();
      if (var10000 != null) {
         Tile tile = var10000;
         VpnStatus var9 = override;
         if (override == null) {
            var9 = TunnelState.INSTANCE.getStatus();
         }

         VpnStatus effective = var9;

         Pair var4 = switch (effective) {
            case Stopped -> TuplesKt.to(1, L10n.INSTANCE.str((Context)this, string.tile_status_disconnected));
            case Started -> TuplesKt.to(2, L10n.INSTANCE.str((Context)this, string.status_connected));
            case Starting -> TuplesKt.to(2, L10n.INSTANCE.str((Context)this, string.tile_status_connecting));
            case Stopping -> TuplesKt.to(1, L10n.INSTANCE.str((Context)this, string.tile_status_stopping));
            default -> throw new NoWhenBranchMatchedException();
         };
         int state = ((Number)var4.component1()).intValue();
         String subtitle = (String)var4.component2();
         tile.setState(state);
         tile.setLabel(L10n.INSTANCE.str((Context)this, string.app_name));
         if (VERSION.SDK_INT >= 29) {
            this.applySubtitle(tile, subtitle);
         }

         try {
            tile.setIcon(Icon.createWithResource((Context)this, drawable.ic_lxbox_tile));
         } catch (Exception var8) {
         }

         tile.updateTile();
      }
   }

   // $VF: synthetic method
   static void renderTile$default(LxBoxTileService var0, VpnStatus var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.renderTile(var1);
   }

   @RequiresApi(29)
   private final void applySubtitle(Tile tile, String text) {
      tile.setSubtitle(text);
   }

   private static final void connectOrPromptConsent$lambda$0(LxBoxTileService this$0) {
      Context var10000 = this$0.getApplicationContext();
      L10n var10001 = L10n.INSTANCE;
      Context var10002 = this$0.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10002, "getApplicationContext(...)");
      Toast.makeText(var10000, var10001.str(var10002, string.qc_first_open), 0).show();
   }

      @SourceDebugExtension({"SMAP\nLxBoxTileService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LxBoxTileService.kt\ncom/leadaxe/lxbox/vpn/LxBoxTileService$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1#2:198\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      public final void refreshTile(@NotNull Context ctx) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         if (VERSION.SDK_INT >= 30) {
            try {
               WeakReference var10000 = LxBoxTileService.instanceRef;
               if (var10000 != null) {
                  LxBoxTileService var6 = (LxBoxTileService)var10000.get();
                  if (var6 != null) {
                     LxBoxTileService svc_1 = var6;
                     int $i$a$_let_LxBoxTileService$Companion$refreshTile$1_1_42_0 = 0;
                     LxBoxTileService.mainHandler.post(() -> LxBoxTileService.Companion.refreshTile$lambda$0$0($svc));
                  }
               }

               TileService.requestListeningState(ctx, new ComponentName(ctx, LxBoxTileService.class));
            } catch (Throwable var5) {
               Log.w("LxBoxTileService", "refreshTile failed: " + var5.getMessage());
            }
         }
      }

      private static final void refreshTile$lambda$0$0(LxBoxTileService $svc) {
         LxBoxTileService.Companion var1 = LxBoxTileService.Companion;

         try {
            int $i$a$_runCatching_LxBoxTileService$Companion$refreshTile$1$1$1_1_43_0 = 0;
            LxBoxTileService.renderTile$default($svc, null, 1, null);
            Object var5 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }

   // $VF: synthetic class
      public static final class WhenMappings {
      // $VF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[VpnStatus.values().length];

         try {
            var0[VpnStatus.Stopped.ordinal()] = 1;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[VpnStatus.Started.ordinal()] = 2;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[VpnStatus.Starting.ordinal()] = 3;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[VpnStatus.Stopping.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
