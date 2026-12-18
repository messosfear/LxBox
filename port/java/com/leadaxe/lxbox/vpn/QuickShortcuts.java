package com.leadaxe.lxbox.vpn;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.pm.ShortcutInfo.Builder;
import android.graphics.drawable.Icon;
import android.os.Build.VERSION;
import android.util.Log;
import com.leadaxe.lxbox.MainActivity;
import com.leadaxe.lxbox.R.drawable;
import com.leadaxe.lxbox.R.mipmap;
import com.leadaxe.lxbox.R.string;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class QuickShortcuts {
   @NotNull
   public static final QuickShortcuts INSTANCE = new QuickShortcuts();
   @NotNull
   private static final String TAG = "QuickShortcuts";
   @NotNull
   private static final String ID_CONNECT = "qc_connect";
   @NotNull
   private static final String ID_DISCONNECT = "qc_disconnect";

   private QuickShortcuts() {
   }

   public final void refresh(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (VERSION.SDK_INT >= 30) {
         try {
            this.doRefresh(ctx);
         } catch (Throwable var3) {
            Log.w("QuickShortcuts", "refresh failed: " + var3.getMessage());
         }
      }
   }

   private final void doRefresh(Context ctx) {
      ShortcutManager var10000 = (ShortcutManager)ctx.getSystemService(ShortcutManager.class);
      if (var10000 != null) {
         ShortcutManager sm = var10000;
         List list = new ArrayList();
         switch (TunnelState.INSTANCE.getStatus()) {
            case Stopped:
               list.add(this.buildConnect(ctx));
               break;
            case Started:
               list.add(this.buildDisconnect(ctx));
               break;
            case Starting:
            case Stopping:
               list.add(this.buildConnect(ctx));
               list.add(this.buildDisconnect(ctx));
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }

         try {
            sm.setDynamicShortcuts(list);
         } catch (IllegalStateException var5) {
            Log.w("QuickShortcuts", "dynamicShortcuts rate-limited: " + var5.getMessage());
         }
      }
   }

   private final ShortcutInfo buildConnect(Context ctx) {
      return this.build(ctx, "qc_connect", L10n.INSTANCE.str(ctx, string.qc_connect_label), "connect");
   }

   private final ShortcutInfo buildDisconnect(Context ctx) {
      return this.build(ctx, "qc_disconnect", L10n.INSTANCE.str(ctx, string.qc_disconnect_label), "disconnect");
   }

   public final void relabel(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (VERSION.SDK_INT >= 30) {
         try {
            ShortcutManager var10000 = (ShortcutManager)ctx.getSystemService(ShortcutManager.class);
            if (var10000 == null) {
               return;
            }

            ShortcutManager sm = var10000;
            ShortcutInfo[] ok = new ShortcutInfo[]{this.buildConnect(ctx), this.buildDisconnect(ctx)};
            List both = CollectionsKt.listOf(ok);

            boolean var5;
            try {
               var5 = sm.updateShortcuts(both);
            } catch (IllegalStateException var7) {
               Log.w("QuickShortcuts", "updateShortcuts rate-limited: " + var7.getMessage());
               var5 = false;
            }

            BootReceiver.Companion.setShortcutRelabelPending(ctx, !var5);
         } catch (Throwable var8) {
            Log.w("QuickShortcuts", "relabel failed: " + var8.getMessage());
            BootReceiver.Companion.setShortcutRelabelPending(ctx, true);
         }
      }
   }

   public final void retryPendingRelabel(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (VERSION.SDK_INT >= 30) {
         try {
            if (!BootReceiver.Companion.isShortcutRelabelPending(ctx)) {
               return;
            }

            this.relabel(ctx);
         } catch (Throwable var3) {
            Log.w("QuickShortcuts", "retryPendingRelabel failed: " + var3.getMessage());
         }
      }
   }

   private final ShortcutInfo build(Context ctx, String id, String label, String action) {
      int iconRes = Intrinsics.areEqual(action, "connect")
         ? mipmap.ic_qc_connect
         : (Intrinsics.areEqual(action, "disconnect") ? mipmap.ic_qc_disconnect : drawable.ic_lxbox_tile);
      Intent var7 = new Intent(ctx, MainActivity.class);
      int $i$a$_apply_QuickShortcuts$build$intent$1_1_124_0 = 0;
      var7.setAction("android.intent.action.MAIN");
      var7.putExtra("action", action);
      var7.addFlags(335544320);
      ShortcutInfo var10000 = new Builder(ctx, id)
         .setShortLabel(label)
         .setLongLabel(label)
         .setIcon(Icon.createWithResource(ctx, iconRes))
         .setIntent(var7)
         .build();
      Intrinsics.checkNotNullExpressionValue(var10000, "build(...)");
      return var10000;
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
