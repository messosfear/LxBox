package com.leadaxe.lxbox;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.UiModeManager;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.net.VpnService;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.provider.MediaStore.Downloads;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.widget.Toast;
import com.leadaxe.lxbox.R.string;
import com.leadaxe.lxbox.editor.SoraEditorFactory;
import com.leadaxe.lxbox.vpn.BgClient;
import com.leadaxe.lxbox.vpn.BoxApplication;
import com.leadaxe.lxbox.vpn.ExitMarks;
import com.leadaxe.lxbox.vpn.PathMtuProbe;
import com.leadaxe.lxbox.vpn.PermissionUtils;
import com.leadaxe.lxbox.vpn.UiLaunchRequests;
import com.leadaxe.lxbox.vpn.VpnPlugin;
import com.leadaxe.lxbox.vpn.WifiHistoryBridge;
import com.leadaxe.lxbox.vpn.WifiInfoReader;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.MethodChannel.Result;
import io.flutter.plugin.platform.PlatformViewRegistry;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/leadaxe/lxbox/MainActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,843:1\n1807#2,3:844\n1642#2,10:848\n1915#2:858\n1916#2:860\n1652#2:861\n1#3:847\n1#3:859\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/leadaxe/lxbox/MainActivity\n*L\n538#1:844,3\n827#1:848,10\n827#1:858\n827#1:860\n827#1:861\n827#1:859\n*E\n"})
public final class MainActivity extends FlutterActivity {
   @NotNull
   public static final MainActivity.Companion Companion = new MainActivity.Companion(null);
   private boolean finishAfterConsent;
   @Nullable
   private Result pendingPickResult;
   @NotNull
   private final Lazy isTelevision$delegate = LazyKt.lazy(() -> MainActivity.isTelevision_delegate$lambda$0(this));
   @NotNull
   private static final String TAG = "MainActivity";
   private static final int VPN_REQUEST_CODE_QUICK = 7032;
   private static final int NOTIFICATION_PERMISSION_REQUEST = 7033;
   private static final int NEARBY_WIFI_PERMISSION_REQUEST = 7034;
   private static final int GET_CONTENT_REQUEST_CODE = 7035;
   @NotNull
   public static final String EXTRA_ACTION = "action";
   @NotNull
   public static final String ACTION_CONNECT = "connect";
   @NotNull
   public static final String ACTION_DISCONNECT = "disconnect";
   @NotNull
   public static final String ACTION_TOGGLE = "toggle";
   private static final long UI_EXIT_DELAY_MS = 300L;
   private static int liveWindows;
   @NotNull
   private static final Handler exitHandler = new Handler(Looper.getMainLooper());
   private static boolean hadWindow;
   @NotNull
   private static final Runnable exitProcess = MainActivity::exitProcess$lambda$0;

   @NotNull
   public FlutterShellArgs getFlutterShellArgs() {
      FlutterShellArgs var10000 = super.getFlutterShellArgs();
      Intrinsics.checkNotNullExpressionValue(var10000, "getFlutterShellArgs(...)");
      FlutterShellArgs args = var10000;
      if (VERSION.SDK_INT < 31) {
         Log.d("MainActivity", "API " + VERSION.SDK_INT + " < 31 — disabling Impeller (Skia renderer)");
         args.add("--enable-impeller=false");
      }

      return args;
   }

   public void configureFlutterEngine(@NotNull FlutterEngine flutterEngine) {
      Intrinsics.checkNotNullParameter(flutterEngine, "flutterEngine");
      Log.d("MainActivity", "configureFlutterEngine — registering VpnPlugin");
      super.configureFlutterEngine(flutterEngine);
      flutterEngine.getPlugins().add(new VpnPlugin());
      MethodChannel wifiHistoryChannel = new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "com.leadaxe.lxbox/wifi_history");
      WifiHistoryBridge.INSTANCE.attach(wifiHistoryChannel);
      PathMtuProbe var10000 = PathMtuProbe.INSTANCE;
      Context var10001 = this.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
      var10000.attach(var10001, new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "com.leadaxe.lxbox/path_mtu"));
      PlatformViewRegistry var3 = flutterEngine.getPlatformViewsController().getRegistry();
      BinaryMessenger var10004 = flutterEngine.getDartExecutor().getBinaryMessenger();
      Intrinsics.checkNotNullExpressionValue(var10004, "getBinaryMessenger(...)");
      var3.registerViewFactory("lxbox/sora_editor", new SoraEditorFactory(var10004));
      new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "com.leadaxe.lxbox/utils")
         .setMethodCallHandler((p0, p1) -> MainActivity.configureFlutterEngine$lambda$0(this, p0, p1));
   }

   protected void onCreate(@Nullable Bundle savedInstanceState) {
      int var2 = liveWindows++;
      hadWindow = true;
      exitHandler.removeCallbacks(exitProcess);
      super.onCreate(savedInstanceState);
      bg$default(this, "clearStaleNotification", null, null, 6, null);
      this.handleQuickAction(this.getIntent());
   }

   protected void onDestroy() {
      boolean finishing = this.isFinishing();
      super.onDestroy();
      int var2 = liveWindows;
      liveWindows = var2 + -1;
      if (finishing) {
         BgClient.INSTANCE.onLane(MainActivity::onDestroy$lambda$0);
      }
   }

   protected void onNewIntent(@NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(intent, "intent");
      super.onNewIntent(intent);
      this.setIntent(intent);
      this.handleQuickAction(intent);
   }

   protected void onResume() {
      super.onResume();
      bg$default(this, "retryShortcutRelabel", null, null, 6, null);
   }

   private final void handleQuickAction(Intent intent) {
      if (intent != null) {
         String var10000 = intent.getStringExtra("openconnect_tag");
         if (var10000 != null) {
            String tag_1 = var10000;
            int $i$a$_let_MainActivity$handleQuickAction$1_1_404_0 = 0;
            UiLaunchRequests.INSTANCE.setOpenConnectOpenRequest(tag_1);
            intent.removeExtra("openconnect_tag");
         }
      }

      if (intent != null) {
         String var8 = intent.getStringExtra("taildrop_tag");
         if (var8 != null) {
            String tag_2 = var8;
            int $i$a$_let_MainActivity$handleQuickAction$2_2_410_0 = 0;
            UiLaunchRequests.INSTANCE.setTaildropOpenRequest(tag_2);
            intent.removeExtra("taildrop_tag");
         }
      }

      if (intent != null) {
         String var9 = intent.getStringExtra("action");
         if (var9 != null) {
            String action = var9;
            Log.d("MainActivity", "handleQuickAction action=" + action);
            this.finishAfterConsent = true;
            intent.removeExtra("action");
            switch (action.hashCode()) {
               case -868304044:
                  if (action.equals("toggle")) {
                     bg$default(this, "tunnelSnapshot", null, (p0) -> MainActivity.handleQuickAction$lambda$3(this, p0), 2, null);
                     return;
                  }
                  break;
               case 530405532:
                  if (action.equals("disconnect")) {
                     bg$default(this, "stopVpnNative", null, (p0) -> MainActivity.handleQuickAction$lambda$2(this, p0), 2, null);
                     return;
                  }
                  break;
               case 951351530:
                  if (action.equals("connect")) {
                     this.startVpnWithConsent();
                     return;
                  }
            }

            Log.w("MainActivity", "Unknown quick action: " + action);
            return;
         }
      }
   }

   private final void bg(String method, Map<String, ? extends Object> args, Function1<Object, Unit> then) {
      Context ctx = this.getApplicationContext();
      BgClient.INSTANCE.onLane(() -> MainActivity.bg$lambda$1(this, $ctx, $method, $args, $then));
   }

   // $VF: synthetic method
   static void bg$default(MainActivity var0, String var1, Map var2, Function1 var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = (p0) -> MainActivity.bg$lambda$0(p0);
      }

      var0.bg(var1, var2, var3);
   }

   private final void finishIfQuick() {
      if (this.finishAfterConsent) {
         this.finish();
      }
   }

   private final void toastL10n(int id, Function0<Unit> then) {
      this.bg("l10nString", MapsKt.mapOf(TuplesKt.to("id", id)), (p0) -> MainActivity.toastL10n$lambda$1(this, $id, $then, p0));
   }

   // $VF: synthetic method
   static void toastL10n$default(MainActivity var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = MainActivity::toastL10n$lambda$0;
      }

      var0.toastL10n(var1, var2);
   }

   private final void startVpnWithConsent() {
      bg$default(this, "getHasTun", null, (p0) -> MainActivity.startVpnWithConsent$lambda$0(this, p0), 2, null);
   }

   private final boolean hasRealFilePicker() {
      return this.filePickerAction() != null;
   }

   private final String filePickerAction() {
      String[] action = new String[]{"android.intent.action.OPEN_DOCUMENT", "android.intent.action.GET_CONTENT"};

      for (String actionx : CollectionsKt.listOf(action)) {
         Intent var10000 = new Intent(actionx).addCategory("android.intent.category.OPENABLE").setType("*/*");
         Intrinsics.checkNotNullExpressionValue(var10000, "setType(...)");
         Intent intent = var10000;
         List var12 = this.getPackageManager().queryIntentActivities(intent, 0);
         Intrinsics.checkNotNullExpressionValue(var12, "queryIntentActivities(...)");
         List candidates = var12;
         var $this$any_1 = candidates;
         int $i$f$any_1_538 = 0;
         boolean var13;
         if ($this$any_1 instanceof Collection && ((Collection)$this$any_1).isEmpty()) {
            var13 = false;
         } else {
            label48: {
               for (Object element_1 : $this$any_1) {
                  ResolveInfo it_2 = (ResolveInfo)element_1;
                  int $i$a$_any_MainActivity$filePickerAction$1_2_845_0 = 0;
                  if (!this.isStubHandler(it_2.activityInfo != null ? it_2.activityInfo.packageName : null)) {
                     var13 = true;
                     break label48;
                  }
               }

               var13 = false;
            }
         }

         if (var13) {
            return actionx;
         }
      }

      return null;
   }

   private final void startGetContentPick(boolean allowMultiple, Result result) {
      if (this.pendingPickResult != null) {
         result.error("PICK_IN_PROGRESS", "Another pick is already running", null);
      } else {
         Intent var10000 = new Intent("android.intent.action.GET_CONTENT")
            .addCategory("android.intent.category.OPENABLE")
            .setType("*/*")
            .putExtra("android.intent.extra.ALLOW_MULTIPLE", allowMultiple);
         Intrinsics.checkNotNullExpressionValue(var10000, "putExtra(...)");
         Intent intent = var10000;

         try {
            this.pendingPickResult = result;
            this.startActivityForResult(intent, 7035);
         } catch (Exception var5) {
            this.pendingPickResult = null;
            Log.e("MainActivity", "startGetContentPick failed", var5);
            result.error("PICK_FAILED", var5.getMessage(), null);
         }
      }
   }

   private final Map<String, Object> readPickedUri(Uri uri) {
      try {
         InputStream var10000 = this.getContentResolver().openInputStream(uri);
         if (var10000 != null) {
            var var5 = var10000;
            Throwable var6 = null;

            byte[] var36;
            try {
               InputStream it_1 = var5;
               int $i$a$_use_MainActivity$readPickedUri$bytes$1_1_578_0 = 0;
               var36 = ByteStreamsKt.readBytes(it_1);
            } catch (Throwable var24) {
               var6 = var24;
               throw var24;
            } finally {
               CloseableKt.closeFinally(var5, var6);
            }

            if (var36 != null) {
               Object name = null;
               MainActivity var4 = this;

               try {
                  MainActivity $this$readPickedUri_u24lambda_u241_2 = var4;
                  int $i$a$_runCatching_MainActivity$readPickedUri$1_2_581_0 = 0;
                  Cursor var40 = $this$readPickedUri_u24lambda_u241_2.getContentResolver().query(uri, null, null, null, null);
                  Unit var41;
                  if (var40 != null) {
                     var var37 = (Closeable & Cursor)var40;
                     Throwable var38 = null;

                     try {
                        Cursor c_3 = (Cursor)var37;
                        int $i$a$_use_MainActivity$readPickedUri$1$1_3_582_2 = 0;
                        int idx_3 = c_3.getColumnIndex("_display_name");
                        if (idx_3 >= 0 && c_3.moveToFirst()) {
                           name = c_3.getString(idx_3);
                        }

                        Unit var39 = Unit.INSTANCE;
                     } catch (Throwable var26) {
                        var38 = var26;
                        throw var26;
                     } finally {
                        CloseableKt.closeFinally(var37, var38);
                     }

                     var41 = Unit.INSTANCE;
                  } else {
                     var41 = null;
                  }

                  var5 = (InputStream)KotlinResult.ok(var41);
               } catch (Throwable var28) {
                  var5 = (InputStream)KotlinResult.ok(ResultKt.createFailure(var28));
               }

               Pair[] var31 = new Pair[2];
               Object var10003 = name;
               if (name == null) {
                  var10003 = uri.getLastPathSegment();
                  if (var10003 == null) {
                     var10003 = "config";
                  }
               }

               var31[0] = TuplesKt.to("name", var10003);
               var31[1] = TuplesKt.to("bytes", var36);
               return MapsKt.mapOf(var31);
            }
         }

         return null;
      } catch (Exception var29) {
         Log.e("MainActivity", "readPickedUri failed", var29);
         return null;
      }
   }

   private final boolean hasCamera() {
      return this.getPackageManager().hasSystemFeature("android.hardware.camera.any");
   }

   private final boolean isTelevision() {
      Lazy var1 = this.isTelevision$delegate;
      return (Boolean)var1.getValue();
   }

   private final Integer systemAccentColor() {
      return VERSION.SDK_INT >= 31 && !this.isTelevision() ? this.getColor(17170494) : null;
   }

   private final boolean isStubHandler(String pkg) {
      return pkg != null && StringsKt.contains(pkg, "frameworkpackagestubs", false);
   }

   private final String networkCountryIso() {
      String tm;
      try {
         String var11;
         label55: {
            Object e = this.getSystemService("phone");
            tm = e instanceof TelephonyManager ? (TelephonyManager)e : null;
            if (tm != null) {
               var11 = tm.getNetworkCountryIso();
               if (var11 != null) {
                  String var4 = var11;
                  int $i$a$_takeIf_MainActivity$networkCountryIso$net$1_1_645_0 = 0;
                  var11 = var4.length() == 2 ? var4 : null;
                  break label55;
               }
            }

            var11 = null;
         }

         String net;
         label50: {
            net = var11;
            if (tm != null) {
               var11 = tm.getSimCountryIso();
               if (var11 != null) {
                  String var5 = var11;
                  int $i$a$_takeIf_MainActivity$networkCountryIso$sim$1_2_646_0 = 0;
                  var11 = var5.length() == 2 ? var5 : null;
                  break label50;
               }
            }

            var11 = null;
         }

         String sim = var11;
         var11 = net;
         if (net == null) {
            var11 = sim;
         }

         if (var11 != null) {
            var11 = var11.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var11, "toLowerCase(...)");
         } else {
            var11 = null;
         }

         tm = var11;
      } catch (Throwable var8) {
         Log.w("MainActivity", "networkCountryIso failed", var8);
         tm = null;
      }

      return tm;
   }

   private final String installerPackageName() {
      String var1;
      try {
         var1 = VERSION.SDK_INT >= 30
            ? this.getPackageManager().getInstallSourceInfo(this.getPackageName()).getInstallingPackageName()
            : this.getPackageManager().getInstallerPackageName(this.getPackageName());
      } catch (Throwable var3) {
         Log.w("MainActivity", "installerPackageName failed", var3);
         var1 = null;
      }

      return var1;
   }

   private final boolean openUrlOrFallback(String url, String fallbackUrl) {
      return this.tryOpenUrl(url) ? true : fallbackUrl != null && this.tryOpenUrl(fallbackUrl);
   }

   private final boolean tryOpenUrl(String url) {
      boolean var2;
      try {
         this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
         var2 = true;
      } catch (Throwable var4) {
         Log.w("MainActivity", "openUrl failed for " + url, var4);
         var2 = false;
      }

      return var2;
   }

   private final String saveToDownloads(String fileName, String content) {
      Object var44 = null;
      if (VERSION.SDK_INT < 29) {
         return null;
      } else {
         String values;
         try {
            ContentValues t = new ContentValues();
            int $i$a$_apply_MainActivity$saveToDownloads$values$1_1_703_0 = 0;
            t.put("_display_name", fileName);
            t.put("mime_type", "application/json");
            t.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
            t.put("is_pending", 1);
            ContentResolver resolver = this.getContentResolver();
            Uri var10000 = resolver.insert(Downloads.EXTERNAL_CONTENT_URI, t);
            if (var10000 == null) {
               return null;
            }

            Uri uri = var10000;
            OutputStream var43 = resolver.openOutputStream(uri);
            if (var43 == null) {
               MainActivity $this$saveToDownloads_u24lambda_u242_3 = this;
               int $i$a$_run_MainActivity$saveToDownloads$2_3_714_0 = 0;
               resolver.delete(uri, null, null);
               return null;
            }

            var var8 = var43;
            Throwable var9 = null;

            try {
               OutputStream it_2 = var8;
               int $i$a$_use_MainActivity$saveToDownloads$1_2_713_0 = 0;
               byte[] var10001 = content.getBytes(Charsets.UTF_8);
               Intrinsics.checkNotNullExpressionValue(var10001, "getBytes(...)");
               it_2.write(var10001);
               Unit var38 = Unit.INSTANCE;
            } catch (Throwable var27) {
               var9 = var27;
               throw var27;
            } finally {
               CloseableKt.closeFinally(var8, var9);
            }

            label113: {
               ContentValues var32 = new ContentValues();
               boolean var34 = false;
               var32.put("is_pending", 0);
               Unit var14 = Unit.INSTANCE;
               resolver.update(uri, var32, null, null);
               String[] var7 = new String[]{"_display_name"};
               Cursor var33 = resolver.query(uri, var7, null, null, null);
               if (var33 != null) {
                  var var35 = (Closeable & Cursor)var33;
                  var9 = null;

                  String var40;
                  try {
                     Cursor c_5 = (Cursor)var35;
                     int $i$a$_use_MainActivity$saveToDownloads$4_5_726_0 = 0;
                     var40 = c_5.moveToFirst() ? c_5.getString(0) : fileName;
                  } catch (Throwable var25) {
                     var9 = var25;
                     throw var25;
                  } finally {
                     CloseableKt.closeFinally(var35, var9);
                  }

                  if (var40 != null) {
                     var44 = var40;
                     break label113;
                  }
               }

               var44 = fileName;
            }

            values = (String)var44;
         } catch (Throwable var29) {
            Log.w("MainActivity", "saveToDownloads failed: " + var29.getMessage());
            values = null;
         }

         return values;
      }
   }

   private final boolean openAppPermissions() {
      Intent var10000 = new Intent("android.intent.action.MANAGE_APP_PERMISSIONS")
         .putExtra("android.intent.extra.PACKAGE_NAME", this.getPackageName())
         .addFlags(268435456);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      Intent direct = var10000;
      if (direct.resolveActivity(this.getPackageManager()) != null) {
         MainActivity singular = this;

         try {
            MainActivity $this$openAppPermissions_u24lambda_u240_1 = singular;
            int $i$a$_runCatching_MainActivity$openAppPermissions$1_1_741_0 = 0;
            $this$openAppPermissions_u24lambda_u240_1.startActivity(direct);
            return true;
         } catch (Throwable var10) {
            Object fallback = KotlinResult.ok(ResultKt.createFailure(var10));
            Throwable var25 = KotlinResult.exceptionOrNull(fallback);
            if (var25 != null) {
               fallback = var25;
               int $i$a$_onFailure_MainActivity$openAppPermissions$2_3_742_0 = 0;
               Log.w("MainActivity", "MANAGE_APP_PERMISSIONS failed: " + ((Throwable)fallback).getMessage());
            }
         }
      }

      var10000 = new Intent("android.intent.action.MANAGE_PERMISSION_APPS")
         .putExtra("android.intent.extra.PACKAGE_NAME", this.getPackageName())
         .addFlags(268435456);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      Intent singular = var10000;
      if (singular.resolveActivity(this.getPackageManager()) != null) {
         MainActivity var13 = this;

         try {
            MainActivity $this$openAppPermissions_u24lambda_u242_4 = var13;
            int $i$a$_runCatching_MainActivity$openAppPermissions$3_4_749_0 = 0;
            $this$openAppPermissions_u24lambda_u242_4.startActivity(singular);
            return true;
         } catch (Throwable var9) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var9));
            Throwable var27 = KotlinResult.exceptionOrNull(var4);
            if (var27 != null) {
               var4 = var27;
               int $i$a$_onFailure_MainActivity$openAppPermissions$4_6_750_0 = 0;
               Log.w("MainActivity", "MANAGE_PERMISSION_APPS failed: " + ((Throwable)var4).getMessage());
            }
         }
      }

      var10000 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", this.getPackageName(), null)).addFlags(268435456);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      Intent fallback = var10000;
      MainActivity var17 = this;

      try {
         MainActivity $this$openAppPermissions_u24lambda_u244_7 = var17;
         int $i$a$_runCatching_MainActivity$openAppPermissions$5_7_756_0 = 0;
         $this$openAppPermissions_u24lambda_u244_7.startActivity(fallback);
         return true;
      } catch (Throwable var8) {
         Object var20 = KotlinResult.ok(ResultKt.createFailure(var8));
         Throwable var29 = KotlinResult.exceptionOrNull(var20);
         if (var29 != null) {
            var20 = var29;
            int $i$a$_onFailure_MainActivity$openAppPermissions$6_9_757_0 = 0;
            Log.e("MainActivity", "openAppSettings (all strategies) failed: " + ((Throwable)var20).getMessage());
         }

         return false;
      }
   }

   private final boolean openLocationSettings() {
      Intent var10000 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS").addFlags(268435456);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      Intent intent = var10000;
      MainActivity var2 = this;

      Object $this$openLocationSettings_u24lambda_u240_1;
      try {
         $this$openLocationSettings_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_MainActivity$openLocationSettings$1_1_765_0 = 0;
         $this$openLocationSettings_u24lambda_u240_1.startActivity(intent);
         $this$openLocationSettings_u24lambda_u240_1 = (MainActivity)KotlinResult.ok(true);
      } catch (Throwable var6) {
         $this$openLocationSettings_u24lambda_u240_1 = (MainActivity)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Throwable var11 = KotlinResult.exceptionOrNull($this$openLocationSettings_u24lambda_u240_1);
      if (var11 != null) {
         Throwable var9 = var11;
         int $i$a$_onFailure_MainActivity$openLocationSettings$2_3_766_0 = 0;
         Log.w("MainActivity", "openLocationSettings failed: " + var9.getMessage());
      }

      Boolean var10 = false;
      return (Boolean)(KotlinResult.isFailure($this$openLocationSettings_u24lambda_u240_1) ? var10 : $this$openLocationSettings_u24lambda_u240_1);
   }

   private final Map<String, String> getCurrentWifiInfoMap() {
      WifiInfoReader.Result r = WifiInfoReader.INSTANCE.read((Context)this);
      Map var10000;
      if (r instanceof WifiInfoReader.Result.Success) {
         Pair[] code = new Pair[]{
            TuplesKt.to("ssid", ((WifiInfoReader.Result.Success)r).getSsid()), TuplesKt.to("bssid", ((WifiInfoReader.Result.Success)r).getBssid())
         };
         var10000 = MapsKt.mapOf(code);
      } else if (r instanceof WifiInfoReader.Result.PermissionMissing) {
         String code = Intrinsics.areEqual(
               CollectionsKt.firstOrNull(((WifiInfoReader.Result.PermissionMissing)r).getMissing()), "android.permission.ACCESS_FINE_LOCATION"
            )
            ? "fine_location_missing"
            : "permission_missing";
         Pair[] var3 = new Pair[]{
            TuplesKt.to("error", code),
            TuplesKt.to(
               "missing",
               CollectionsKt.joinToString(((WifiInfoReader.Result.PermissionMissing)r).getMissing(), ",", null, null, 0, null, null)
            )
         };
         var10000 = MapsKt.mapOf(var3);
      } else if (r instanceof WifiInfoReader.Result.LocationDisabled) {
         var10000 = MapsKt.mapOf(TuplesKt.to("error", "location_disabled"));
      } else if (r instanceof WifiInfoReader.Result.NoWifi) {
         var10000 = MapsKt.mapOf(TuplesKt.to("error", "no_wifi"));
      } else if (r instanceof WifiInfoReader.Result.UnknownSsid) {
         var10000 = MapsKt.mapOf(TuplesKt.to("error", "unknown_ssid"));
      } else {
         if (!(r instanceof WifiInfoReader.Result.RuntimeError)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = MapsKt.mapOf(TuplesKt.to("error", "runtime_error"));
      }

      return var10000;
   }

   protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
      super.onActivityResult(requestCode, resultCode, data);
      if (requestCode == 7035) {
         if (this.pendingPickResult != null) {
            Result pending = this.pendingPickResult;
            this.pendingPickResult = null;
            if (resultCode == -1 && data != null) {
               List uris = new ArrayList();
               ClipData clip = data.getClipData();
               if (clip != null) {
                  int i = 0;

                  for (int var8 = clip.getItemCount(); i < var8; i++) {
                     Uri var10000 = clip.getItemAt(i).getUri();
                     if (var10000 != null) {
                        Uri it_1 = var10000;
                        int $i$a$_let_MainActivity$onActivityResult$1_1_818_0 = 0;
                        uris.add(it_1);
                     }
                  }
               } else {
                  Uri var28 = data.getData();
                  if (var28 != null) {
                     Uri it_2 = var28;
                     int $i$a$_let_MainActivity$onActivityResult$2_2_821_0 = 0;
                     uris.add(it_2);
                  }
               }

               if (uris.isEmpty()) {
                  pending.success(null);
               } else {
                  Iterable $this$mapNotNull_3 = uris;
                  int $i$f$mapNotNull_3_827 = 0;
                  var destination_4 = new ArrayList();
                  int $i$f$mapNotNullTo_4_848 = 0;
                  int $i$f$forEach_5_857 = 0;

                  for (Object element_5 : $this$mapNotNull_3) {
                     int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_6_858_4 = 0;
                     Uri it_8 = (Uri)element_5;
                     int $i$a$_mapNotNull_MainActivity$onActivityResult$picked$1_8_857_0 = 0;
                     Map var29 = this.readPickedUri(it_8);
                     if (var29 != null) {
                        Object it_6 = var29;
                        int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_7_859_6 = 0;
                        destination_4.add(it_6);
                     }
                  }

                  List picked = (List)destination_4;
                  if (picked.isEmpty()) {
                     pending.error("PICK_READ_FAILED", "Cannot read the selected file", null);
                  } else {
                     pending.success(picked);
                  }
               }
            } else {
               pending.success(null);
            }
         }
      } else if (requestCode == 7032) {
         if (resultCode == -1) {
            bg$default(this, "startVpnService", null, (p0) -> MainActivity.onActivityResult$lambda$3(this, p0), 2, null);
         } else {
            this.toastL10n(string.qc_consent_denied, () -> MainActivity.onActivityResult$lambda$4(this));
         }
      }
   }

   private static final void configureFlutterEngine$lambda$0$0(boolean $on, MainActivity this$0) {
      if ($on) {
         this$0.getWindow().addFlags(128);
      } else {
         this$0.getWindow().clearFlags(128);
      }
   }

   private static final void configureFlutterEngine$lambda$0(MainActivity this$0, MethodCall call, Result result) {
      Intrinsics.checkNotNullParameter(call, "call");
      Intrinsics.checkNotNullParameter(result, "result");
      String var3 = call.method;
      if (var3 != null) {
         switch (var3.hashCode()) {
            case -1676043882:
               if (var3.equals("installSource")) {
                  result.success(this$0.installerPackageName());
                  return;
               }
               break;
            case -1529614686:
               if (var3.equals("hasRealFilePicker")) {
                  result.success(this$0.hasRealFilePicker());
                  return;
               }
               break;
            case -1263203643:
               if (var3.equals("openUrl")) {
                  String url = (String)call.argument("url");
                  if (url != null) {
                     String fallback = (String)call.argument("fallbackUrl");
                     if (this$0.openUrlOrFallback(url, fallback)) {
                        result.success(null);
                     } else {
                        result.error("NO_ACTIVITY", "No handler for " + url, null);
                     }

                     return;
                  } else {
                     result.error("INVALID_URL", "URL is null", null);
                     return;
                  }
               }
               break;
            case -1225644142:
               if (var3.equals("setKeepScreenOn")) {
                  Boolean var20 = (Boolean)call.argument("on");
                  boolean on = var20 != null ? var20 : false;
                  this$0.runOnUiThread(() -> MainActivity.configureFlutterEngine$lambda$0$0($on, this$0));
                  result.success(null);
                  return;
               }
               break;
            case -1095755517:
               if (var3.equals("canSaveToDownloads")) {
                  result.success(VERSION.SDK_INT >= 29);
                  return;
               }
               break;
            case -830276983:
               if (var3.equals("requestNotificationPermission")) {
                  if (VERSION.SDK_INT >= 33) {
                     String[] var13 = new String[]{"android.permission.POST_NOTIFICATIONS"};
                     this$0.requestPermissions(var13, 7033);
                  }

                  result.success(null);
                  return;
               }
               break;
            case -821636766:
               if (var3.equals("openLocationSettings")) {
                  result.success(this$0.openLocationSettings());
                  return;
               }
               break;
            case -802694078:
               if (var3.equals("checkNotificationPermission")) {
                  result.success(PermissionUtils.INSTANCE.has((Context)this$0, "android.permission.POST_NOTIFICATIONS", 33));
                  return;
               }
               break;
            case -748001697:
               if (var3.equals("hasCamera")) {
                  result.success(this$0.hasCamera());
                  return;
               }
               break;
            case -745839224:
               if (var3.equals("networkCountry")) {
                  result.success(this$0.networkCountryIso());
                  return;
               }
               break;
            case -71114985:
               if (var3.equals("setAutoRecordWifi")) {
                  Boolean var19 = (Boolean)call.argument("enable");
                  boolean enable = var19 != null ? var19 : false;
                  if (enable) {
                     BoxApplication.Companion.getWifiObserver$app_debug().start();
                  } else {
                     BoxApplication.Companion.getWifiObserver$app_debug().stop();
                  }

                  result.success(null);
                  return;
               }
               break;
            case -52741671:
               if (var3.equals("lanPost")) {
                  String host = (String)call.argument("host");
                  Integer port = (Integer)call.argument("port");
                  String path = (String)call.argument("path");
                  byte[] body = (byte[])call.argument("body");
                  if (host != null && port != null && path != null && body != null) {
                     LanTransferSender var10000 = LanTransferSender.INSTANCE;
                     int var10002 = port;
                     Integer var10005 = (Integer)call.argument("connectTimeoutMs");
                     int var21 = var10005 != null ? var10005 : 5000;
                     Integer var10006 = (Integer)call.argument("readTimeoutMs");
                     int var22 = var10006 != null ? var10006 : '\uea60';
                     String var10007 = (String)call.argument("userAgent");
                     if (var10007 == null) {
                        var10007 = "";
                     }

                     var10000.post(host, var10002, path, body, var21, var22, var10007, result);
                  } else {
                     result.error("INVALID_ARGS", "host/port/path/body is null", null);
                  }

                  return;
               }
               break;
            case 128139264:
               if (var3.equals("filePickerAction")) {
                  result.success(this$0.filePickerAction());
                  return;
               }
               break;
            case 237980426:
               if (var3.equals("systemAccentColor")) {
                  result.success(this$0.systemAccentColor());
                  return;
               }
               break;
            case 271625291:
               if (var3.equals("checkNearbyWifiPermission")) {
                  result.success(PermissionUtils.INSTANCE.has((Context)this$0, "android.permission.NEARBY_WIFI_DEVICES", 33));
                  return;
               }
               break;
            case 347240634:
               if (var3.equals("openAppSettings")) {
                  boolean opened = this$0.openAppPermissions();
                  result.success(opened);
                  return;
               }
               break;
            case 449208262:
               if (var3.equals("getCurrentWifiInfo")) {
                  result.success(this$0.getCurrentWifiInfoMap());
                  return;
               }
               break;
            case 830255186:
               if (var3.equals("requestNearbyWifiPermission")) {
                  if (VERSION.SDK_INT >= 33) {
                     String[] var9 = new String[]{"android.permission.NEARBY_WIFI_DEVICES"};
                     this$0.requestPermissions(var9, 7034);
                  }

                  result.success(null);
                  return;
               }
               break;
            case 853521628:
               if (var3.equals("isTelevision")) {
                  result.success(this$0.isTelevision());
                  return;
               }
               break;
            case 1570103898:
               if (var3.equals("checkBackgroundLocationPermission")) {
                  String name = VERSION.SDK_INT >= 29 ? "android.permission.ACCESS_BACKGROUND_LOCATION" : "android.permission.ACCESS_FINE_LOCATION";
                  result.success(PermissionUtils.has$default(PermissionUtils.INSTANCE, (Context)this$0, name, 0, 4, null));
                  return;
               }
               break;
            case 1851835572:
               if (var3.equals("pickFileViaGetContent")) {
                  Boolean var10001 = (Boolean)call.argument("allowMultiple");
                  this$0.startGetContentPick(var10001 != null ? var10001 : false, result);
                  return;
               }
               break;
            case 1965284822:
               if (var3.equals("processAgeMs")) {
                  result.success(SystemClock.uptimeMillis() - Process.getStartUptimeMillis());
                  return;
               }
               break;
            case 2024307443:
               if (var3.equals("saveToDownloads")) {
                  String name = (String)call.argument("fileName");
                  String content = (String)call.argument("content");
                  CharSequence path = name;
                  if (path != null && path.length() != 0 && content != null) {
                     result.success(this$0.saveToDownloads(name, content));
                  } else {
                     result.error("INVALID_ARGS", "fileName/content is null", null);
                  }

                  return;
               }
         }
      }

      result.notImplemented();
   }

   private static final Unit onDestroy$lambda$0$0() {
      exitHandler.postDelayed(exitProcess, 300L);
      return Unit.INSTANCE;
   }

   private static final Unit onDestroy$lambda$0() {
      BgClient.INSTANCE.onMain(MainActivity::onDestroy$lambda$0$0);
      return Unit.INSTANCE;
   }

   private static final Unit handleQuickAction$lambda$3$0(MainActivity this$0, Object it) {
      this$0.finishIfQuick();
      return Unit.INSTANCE;
   }

   private static final Unit handleQuickAction$lambda$2(MainActivity this$0, Object it) {
      this$0.finishIfQuick();
      return Unit.INSTANCE;
   }

   private static final Unit handleQuickAction$lambda$3(MainActivity this$0, Object reply) {
      Object var3 = (reply instanceof Map ? (Map)reply : null) != null ? (reply instanceof Map ? (Map)reply : null).get("status") : null;
      String s = var3 instanceof String ? (String)var3 : null;
      if (Intrinsics.areEqual(s, "Started")) {
         bg$default(this$0, "stopVpnNative", null, (p0) -> MainActivity.handleQuickAction$lambda$3$0(this$0, p0), 2, null);
      } else if (Intrinsics.areEqual(s, "Stopped")) {
         this$0.startVpnWithConsent();
      } else {
         Log.d("MainActivity", "toggle ignored in transient state " + s);
         this$0.finishIfQuick();
      }

      return Unit.INSTANCE;
   }

   private static final Unit bg$lambda$0(Object it) {
      return Unit.INSTANCE;
   }

   private static final Unit bg$lambda$1$2(MainActivity this$0, Function1 $then, Object $reply) {
      if (!this$0.isDestroyed()) {
         $then.invoke($reply);
      }

      return Unit.INSTANCE;
   }

   private static final Unit bg$lambda$1(MainActivity this$0, Context $ctx, String $method, Map $args, Function1 $then) {
      Object var7;
      try {
         int $i$a$_runCatching_MainActivity$bg$2$reply$1_1_450_0 = 0;
         BgClient var10000 = BgClient.INSTANCE;
         Intrinsics.checkNotNull($ctx);
         var7 = KotlinResult.ok(var10000.call($ctx, $method, $args));
      } catch (Throwable var10) {
         var7 = KotlinResult.ok(ResultKt.createFailure(var10));
      }

      Throwable var12 = KotlinResult.exceptionOrNull(var7);
      if (var12 != null) {
         var7 = var12;
         int $i$a$_onFailure_MainActivity$bg$2$reply$2_3_451_0 = 0;
         Log.w("MainActivity", "bg call " + $method + " failed: " + ((Throwable)var7).getMessage());
      }

      Object reply = KotlinResult.isFailure(var7) ? null : var7;
      BgClient.INSTANCE.onMain(() -> MainActivity.bg$lambda$1$2(this, $then, $reply));
      return Unit.INSTANCE;
   }

   private static final Unit toastL10n$lambda$0() {
      return Unit.INSTANCE;
   }

   private static final Unit toastL10n$lambda$1(MainActivity this$0, int $id, Function0 $then, Object text) {
      Context var10000 = this$0.getApplicationContext();
      String var10001 = text instanceof String ? (String)text : null;
      if ((text instanceof String ? (String)text : null) == null) {
         var10001 = this$0.getString($id);
         Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
      }

      Toast.makeText(var10000, var10001, 0).show();
      $then.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit startVpnWithConsent$lambda$0$0(MainActivity this$0, Object it) {
      this$0.finishIfQuick();
      return Unit.INSTANCE;
   }

   private static final Unit startVpnWithConsent$lambda$0(MainActivity this$0, Object reply) {
      boolean hasTun = (reply instanceof Boolean ? (Boolean)reply : null) != null ? reply instanceof Boolean ? (Boolean)reply : null : true;
      Intent prep = hasTun ? VpnService.prepare(this$0.getApplicationContext()) : null;
      if (prep == null) {
         bg$default(this$0, "startVpnService", null, (p0) -> MainActivity.startVpnWithConsent$lambda$0$0(this$0, p0), 2, null);
         return Unit.INSTANCE;
      } else {
         if (this$0.finishAfterConsent) {
            toastL10n$default(this$0, string.qc_first_open, null, 2, null);
         }

         try {
            this$0.startActivityForResult(prep, 7032);
         } catch (Exception var5) {
            Log.e("MainActivity", "VPN consent prepare failed: " + var5.getMessage(), var5);
            this$0.finishIfQuick();
         }

         return Unit.INSTANCE;
      }
   }

   private static final boolean isTelevision_delegate$lambda$0(MainActivity this$0) {
      Object var2 = this$0.getSystemService("uimode");
      UiModeManager ui = var2 instanceof UiModeManager ? (UiModeManager)var2 : null;
      return (ui != null ? ui.getCurrentModeType() == 4 : false) || this$0.getPackageManager().hasSystemFeature("android.software.leanback");
   }

   private static final Unit onActivityResult$lambda$3(MainActivity this$0, Object it) {
      this$0.finishIfQuick();
      return Unit.INSTANCE;
   }

   private static final Unit onActivityResult$lambda$4(MainActivity this$0) {
      this$0.finishIfQuick();
      return Unit.INSTANCE;
   }

   private static final void exitProcess$lambda$0() {
      if (liveWindows <= 0) {
         Log.i("MainActivity", "window closed — ui process exits");
         ExitMarks.INSTANCE.mark(BoxApplication.Companion.getApplication(), "self:ui-window-closed");
         Process.killProcess(Process.myPid());
      }
   }

      public static final class Companion {
      private Companion() {
      }

      public final void exitIfWindowless() {
         MainActivity.exitHandler.post(MainActivity.Companion::exitIfWindowless$lambda$0);
      }

      private static final void exitIfWindowless$lambda$0() {
         if (!MainActivity.hadWindow && MainActivity.liveWindows == 0) {
            MainActivity.exitHandler.postDelayed(MainActivity.exitProcess, 300L);
         }
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
