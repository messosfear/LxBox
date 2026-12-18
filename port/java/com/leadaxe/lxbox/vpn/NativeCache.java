package com.leadaxe.lxbox.vpn;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNativeCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeCache.kt\ncom/leadaxe/lxbox/vpn/NativeCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1807#2,3:160\n1#3:163\n*S KotlinDebug\n*F\n+ 1 NativeCache.kt\ncom/leadaxe/lxbox/vpn/NativeCache\n*L\n46#1:160,3\n*E\n"})
public final class NativeCache {
   @NotNull
   public static final NativeCache INSTANCE = new NativeCache();
   @NotNull
   private static final String PREF_NAME = "lxbox_native_cache";
   @NotNull
   private static final String KEY_CLIP_TAG = "clip_tag";
   @NotNull
   private static final String KEY_CLIP_PEER = "clip_peer";
   @NotNull
   private static final String KEY_CLIP_NAME = "clip_name";
   @NotNull
   private static final String KEY_VPN_DESIRED = "vpn_desired";
   @NotNull
   private static final String KEY_STICKY_RESTART_COUNT = "sticky_restart_count";
   @NotNull
   private static final String KEY_STICKY_RESTART_WINDOW_START = "sticky_restart_window_start";
   @NotNull
   private static final String KEY_LAST_PUSHED_LOCALE = "last_pushed_locale";
   @NotNull
   private static final String KEY_SHORTCUT_RELABEL_PENDING = "shortcut_relabel_pending";
   @NotNull
   private static final List<String> LEGACY_BOOT_KEYS;
   private static volatile boolean legacyDropped;

   private NativeCache() {
   }

   private final SharedPreferences prefs(Context ctx) {
      Context var10000 = ctx.getApplicationContext();
      if (var10000 == null) {
         var10000 = ctx;
      }

      Context app = var10000;
      if (!legacyDropped) {
         this.dropLegacyBootKeys(app);
      }

      SharedPreferences var3 = app.getSharedPreferences("lxbox_native_cache", 0);
      Intrinsics.checkNotNullExpressionValue(var3, "getSharedPreferences(...)");
      return var3;
   }

   private final synchronized void dropLegacyBootKeys(Context app) {
      if (!legacyDropped) {
         SharedPreferences boot = BootReceiver.Companion.prefs$app_debug(app);
         var $this$any_1 = LEGACY_BOOT_KEYS;
         int $i$f$any_1_46 = 0;
         boolean var10000;
         if ($this$any_1 instanceof Collection && ((Collection)$this$any_1).isEmpty()) {
            var10000 = false;
         } else {
            Iterator k = $this$any_1.iterator();

            while (true) {
               if (!k.hasNext()) {
                  var10000 = false;
                  break;
               }

               Object element_1 = k.next();
               String it_2 = (String)element_1;
               int $i$a$_any_NativeCache$dropLegacyBootKeys$1_2_161_0 = 0;
               if (boot.contains(it_2)) {
                  var10000 = true;
                  break;
               }
            }
         }

         if (var10000) {
            Editor e = boot.edit();

            for (String k : LEGACY_BOOT_KEYS) {
               e.remove(k);
            }

            e.apply();
         }

         legacyDropped = true;
      }
   }

   @Nullable
   public final Triple<String, String, String> clipTarget(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      SharedPreferences p = this.prefs(ctx);
      String var10000 = p.getString("clip_tag", null);
      if (var10000 == null) {
         return null;
      } else {
         String tag = var10000;
         var10000 = p.getString("clip_peer", null);
         if (var10000 == null) {
            return null;
         } else {
            String peer = var10000;
            Triple var6;
            String var10004 = p.getString("clip_name", "");
            if (var10004 == null) {
               var10004 = "";
            }

            var6 = new Triple(tag, peer, var10004);
            return var6;
         }
      }
   }

   public final void setClipTarget(@NotNull Context ctx, @NotNull String tag, @NotNull String peerId, @NotNull String name) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      Intrinsics.checkNotNullParameter(name, "name");
      this.prefs(ctx).edit().putString("clip_tag", tag).putString("clip_peer", peerId).putString("clip_name", name).apply();
   }

   @Nullable
   public final String coreVersion(@NotNull Context ctx, long stamp) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      SharedPreferences p = this.prefs(ctx);
      if (p.getLong("core_version_stamp", -1L) != stamp) {
         return null;
      } else {
         String var10000 = p.getString("core_version", null);
         if (var10000 != null) {
            String var5 = var10000;
            int $i$a$_takeIf_NativeCache$coreVersion$1_1_80_0 = 0;
            var10000 = var5.length() > 0 ? var5 : null;
         } else {
            var10000 = null;
         }

         return var10000;
      }
   }

   public final void setCoreVersion(@NotNull Context ctx, long stamp, @NotNull String version) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(version, "version");
      this.prefs(ctx).edit().putLong("core_version_stamp", stamp).putString("core_version", version).apply();
   }

   public final boolean isTunnelRevoked(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.prefs(ctx).getBoolean("tunnel_revoked", false);
   }

   public final void setTunnelRevoked(@NotNull Context ctx, boolean revoked) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      SharedPreferences p = this.prefs(ctx);
      if (p.getBoolean("tunnel_revoked", false) != revoked) {
         p.edit().putBoolean("tunnel_revoked", revoked).apply();
      }
   }

   public final void flush(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.prefs(ctx).edit().commit();
   }

   public final boolean quicKnobDisabled(@NotNull Context ctx, @NotNull String knob) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(knob, "knob");
      return this.prefs(ctx).getBoolean("quic_" + knob + "_disabled", false);
   }

   public final void setQuicKnobDisabled(@NotNull Context ctx, @NotNull String knob, boolean disabled) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(knob, "knob");
      this.prefs(ctx).edit().putBoolean("quic_" + knob + "_disabled", disabled).apply();
   }

   public final boolean isVpnDesired(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.prefs(ctx).getBoolean("vpn_desired", false);
   }

   public final void setVpnDesired(@NotNull Context ctx, boolean desired) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.prefs(ctx).edit().putBoolean("vpn_desired", desired).apply();
   }

   public final int stickyRestartCount(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.prefs(ctx).getInt("sticky_restart_count", 0);
   }

   public final long stickyRestartWindowStart(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.prefs(ctx).getLong("sticky_restart_window_start", 0L);
   }

   public final void setStickyRestarts(@NotNull Context ctx, int count, long windowStart) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.prefs(ctx).edit().putInt("sticky_restart_count", count).putLong("sticky_restart_window_start", windowStart).apply();
   }

   public final void resetStickyRestarts(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.prefs(ctx).edit().remove("sticky_restart_count").remove("sticky_restart_window_start").apply();
   }

   @Nullable
   public final String lastPushedLocale(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.prefs(ctx).getString("last_pushed_locale", null);
   }

   public final void setLastPushedLocale(@NotNull Context ctx, @NotNull String value) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(value, "value");
      this.prefs(ctx).edit().putString("last_pushed_locale", value).apply();
   }

   public final boolean isShortcutRelabelPending(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.prefs(ctx).getBoolean("shortcut_relabel_pending", false);
   }

   public final void setShortcutRelabelPending(@NotNull Context ctx, boolean pending) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.prefs(ctx).edit().putBoolean("shortcut_relabel_pending", pending).apply();
   }

   static {
      String[] var0 = new String[]{"vpn_desired", "sticky_restart_count", "sticky_restart_window_start", "last_pushed_locale", "shortcut_relabel_pending"};
      LEGACY_BOOT_KEYS = CollectionsKt.listOf(var0);
   }
}
