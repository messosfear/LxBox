package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgControlProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgControlProvider.kt\ncom/leadaxe/lxbox/vpn/BgControlProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public final class BgControlProvider extends ContentProvider {
   @NotNull
   public static final BgControlProvider.Companion Companion = new BgControlProvider.Companion(null);
   @NotNull
   private static final String TAG = "BgControl";
   @NotNull
   public static final String KEY_ARGS = "a";
   @NotNull
   public static final String KEY_ARGS_FILE = "af";
   @NotNull
   public static final String KEY_RESULT = "r";
   @NotNull
   public static final String KEY_RESULT_FILE = "rf";
   @NotNull
   public static final String KEY_ERROR_CODE = "ec";
   @NotNull
   public static final String KEY_ERROR_MESSAGE = "em";
   @NotNull
   public static final String KEY_ID = "id";
   @NotNull
   public static final String KEY_PFD = "pfd";
   @NotNull
   public static final String KEY_TOKEN = "token";
   @NotNull
   public static final String METHOD_UI_ATTACHED = "uiAttached";
   @NotNull
   public static final String METHOD_INVOKE_ASYNC = "invokeAsync";
   @NotNull
   public static final String ERROR_CALL_FAILED = "BG_CALL_FAILED";
   @NotNull
   public static final String ERROR_EXITING = "BG_EXITING";
   @NotNull
   public static final String ERROR_NO_PIPE = "BG_NO_PIPE";
   @NotNull
   private static final AtomicInteger asyncSeq = new AtomicInteger(0);
   private static final ExecutorService asyncPool = Executors.newCachedThreadPool((p0) -> BgControlProvider.asyncPool$lambda$0(p0));
   public static final long XFER_ORPHAN_MS = 600000L;

   public boolean onCreate() {
      return true;
   }

   @NotNull
   public Bundle call(@NotNull String method, @Nullable String arg, @Nullable Bundle extras) {
      Intrinsics.checkNotNullParameter(method, "method");
      Context var10000 = this.getContext();
      if (var10000 != null) {
         var10000 = var10000.getApplicationContext();
         if (var10000 != null) {
            Context ctx = var10000;
            Bundle out = new Bundle();
            if (!BgLifecycle.INSTANCE.enter()) {
               Log.w("BgControl", "call(" + method + ") not executed in pid " + Process.myPid() + ": the process is exiting");
               return this.error("BG_EXITING", "service process is exiting");
            }

            Bundle result;
            try {
               if (Intrinsics.areEqual(method, "uiAttached")) {
                  BgEventPipe.INSTANCE.attach(extras != null ? (ParcelFileDescriptor)extras.getParcelable("pfd") : null);
                  UiPresence.INSTANCE.attached(ctx, extras != null ? extras.getBinder("token") : null);
                  return out;
               } else {
                  if (Intrinsics.areEqual(method, "invokeAsync")) {
                     String var17 = arg;
                     if (arg == null) {
                        var17 = "";
                     }

                     this.invokeAsync(ctx, var17, extras);
                  } else {
                     Object resultx = BgMethods.INSTANCE.handle(ctx, method, this.args(ctx, extras));
                     Companion.putBytes(ctx, out, "r", "rf", BgCodec.INSTANCE.encode(resultx));
                  }

                  return out;
               }
            } catch (BgError var11) {
               return this.error(var11.getCode(), var11.getMessage());
            } catch (Throwable var12) {
               Log.e("BgControl", "call(" + method + ") failed", var12);
               String var10002 = var12.getMessage();
               if (var10002 == null) {
                  var10002 = var12.getClass().getSimpleName();
               }

               result = this.error("BG_CALL_FAILED", var10002);
            } finally {
               BgLifecycle.INSTANCE.callFinished(ctx);
            }

            return result;
         }
      }

      return this.error("BG_CALL_FAILED", "no context");
   }

   private final Map<?, ?> args(Context ctx, Bundle extras) {
      Object var3 = BgCodec.INSTANCE.decode(Companion.takeBytes(ctx, extras, "a", "af", false));
      return var3 instanceof Map ? (Map)var3 : null;
   }

   private final void invokeAsync(Context ctx, String method, Bundle extras) {
      if (!BgEventPipe.INSTANCE.getConnected()) {
         throw new BgError("BG_NO_PIPE", "no event pipe");
      } else {
         long id = extras != null ? extras.getLong("id") : 0L;
         Map args = this.args(ctx, extras);
         BgLifecycle.INSTANCE.callStarted();
         asyncPool.execute(() -> BgControlProvider.invokeAsync$lambda$0($id, $ctx, $method, $args));
      }
   }

   private final Bundle error(String code, String message) {
      Bundle var3 = new Bundle();
      int $i$a$_apply_BgControlProvider$error$1_1_194_0 = 0;
      var3.putString("ec", code);
      var3.putString("em", message);
      return var3;
   }

   @Nullable
   public Cursor query(
      @NotNull Uri uri, @Nullable String[] projection, @Nullable String selection, @Nullable String[] selectionArgs, @Nullable String sortOrder
   ) {
      Intrinsics.checkNotNullParameter(uri, "uri");
      return null;
   }

   @Nullable
   public String getType(@NotNull Uri uri) {
      Intrinsics.checkNotNullParameter(uri, "uri");
      return null;
   }

   @Nullable
   public Uri insert(@NotNull Uri uri, @Nullable ContentValues values) {
      Intrinsics.checkNotNullParameter(uri, "uri");
      return null;
   }

   public int delete(@NotNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
      Intrinsics.checkNotNullParameter(uri, "uri");
      return 0;
   }

   public int update(@NotNull Uri uri, @Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs) {
      Intrinsics.checkNotNullParameter(uri, "uri");
      return 0;
   }

   private static final void invokeAsync$lambda$0(long $id, Context $ctx, String $method, Map $args) {
      HashMap reply = new HashMap();
      reply.put("id", $id);

      try {
         reply.put("r", BgMethods.INSTANCE.handle($ctx, $method, $args));
      } catch (BgError var13) {
         reply.put("ec", var13.getCode());
         reply.put("em", var13.getMessage());
      } catch (Throwable var14) {
         Log.e("BgControl", "async " + $method + " failed", var14);
         reply.put("ec", "BG_CALL_FAILED");
         Map var7 = reply;
         String var8 = "em";
         String var10000 = var14.getMessage();
         if (var10000 == null) {
            var10000 = var14.getClass().getSimpleName();
         }

         String var9 = var10000;
         var7.put(var8, var9);
      } finally {
         BgLifecycle.INSTANCE.callFinished($ctx);
      }

      BgEventPipe.INSTANCE.reliable("!reply", reply);
   }

   private static final Thread asyncPool$lambda$0(Runnable r) {
      Thread var1 = new Thread(r, "lxbox-bg-async-" + asyncSeq.incrementAndGet());
      int $i$a$_apply_BgControlProvider$Companion$asyncPool$1$1_1_68_0 = 0;
      var1.setDaemon(true);
      return var1;
   }

      @SourceDebugExtension({"SMAP\nBgControlProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgControlProvider.kt\ncom/leadaxe/lxbox/vpn/BgControlProvider$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Uri uri(@NotNull Context ctx) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Uri var10000 = Uri.parse("content://" + ctx.getPackageName() + ".bgcontrol");
         Intrinsics.checkNotNullExpressionValue(var10000, "parse(...)");
         return var10000;
      }

      private final File xferDir(Context ctx) {
         return new File(ctx.getCacheDir(), "bg-xfer");
      }

      public final void putBytes(@NotNull Context ctx, @NotNull Bundle out, @NotNull String key, @NotNull String fileKey, @NotNull byte[] bytes) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intrinsics.checkNotNullParameter(out, "out");
         Intrinsics.checkNotNullParameter(key, "key");
         Intrinsics.checkNotNullParameter(fileKey, "fileKey");
         Intrinsics.checkNotNullParameter(bytes, "bytes");
         if (bytes.length <= 262144) {
            out.putByteArray(key, bytes);
         } else {
            File f = this.xferDir(ctx);
            int $i$a$_also_BgControlProvider$Companion$putBytes$dir$1_1_79_0 = 0;
            f.mkdirs();
            f = BgCodec.INSTANCE.newXferFile(f);
            FilesKt.writeBytes(f, bytes);
            out.putString(fileKey, f.getPath());
         }
      }

      @Nullable
      public final byte[] takeBytes(@NotNull Context ctx, @Nullable Bundle from, @NotNull String key, @NotNull String fileKey, boolean delete) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intrinsics.checkNotNullParameter(key, "key");
         Intrinsics.checkNotNullParameter(fileKey, "fileKey");
         if (from == null) {
            return null;
         } else {
            byte[] path = from.getByteArray(key);
            if (path != null) {
               int $i$a$_let_BgControlProvider$Companion$takeBytes$1_1_94_0 = 0;
               return path;
            } else {
               String var10000 = from.getString(fileKey);
               if (var10000 == null) {
                  return null;
               } else {
                  String pathx = var10000;
                  File f = new File(pathx);
                  if (!Intrinsics.areEqual(f.getCanonicalFile().getParentFile(), this.xferDir(ctx).getCanonicalFile())) {
                     return null;
                  } else {
                     byte[] var8;
                     try {
                        var8 = FilesKt.readBytes(f);
                     } finally {
                        if (delete) {
                           f.delete();
                        }
                     }

                     return var8;
                  }
               }
            }
         }
      }

      public final void dropFile(@NotNull Context ctx, @Nullable Bundle bundle, @NotNull String fileKey) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intrinsics.checkNotNullParameter(fileKey, "fileKey");
         if (bundle != null) {
            String var10000 = bundle.getString(fileKey);
            if (var10000 != null) {
               String path = var10000;
               File f = new File(path);
               if (Intrinsics.areEqual(f.getCanonicalFile().getParentFile(), this.xferDir(ctx).getCanonicalFile())) {
                  f.delete();
               }

               return;
            }
         }
      }

      public final void sweepXfer(@NotNull Context ctx, long olderThanMs) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         long now = System.currentTimeMillis();
         File[] var10000 = this.xferDir(ctx).listFiles();
         if (var10000 != null) {
            File[] var6 = var10000;
            int var7 = 0;

            for (int var8 = var6.length; var7 < var8; var7++) {
               File f = var6[var7];
               if (this.xferOrphan(f.lastModified(), now, olderThanMs)) {
                  BgControlProvider.Companion var10 = this;

                  try {
                     Companion $this$sweepXfer_u24lambda_u240_1 = var10;
                     int $i$a$_runCatching_BgControlProvider$Companion$sweepXfer$1_1_118_0 = 0;
                     $this$sweepXfer_u24lambda_u240_1 = (BgControlProvider.Companion)KotlinResult.ok(f.delete());
                  } catch (Throwable var13) {
                     Object var11 = KotlinResult.ok(ResultKt.createFailure(var13));
                  }
               }
            }
         }
      }

      // $VF: synthetic method
      public static void sweepXfer$default(BgControlProvider.Companion var0, Context var1, long var2, int var4, Object var5) {
         if ((var4 & 2) != 0) {
            var2 = 600000L;
         }

         var0.sweepXfer(var1, var2);
      }

      public final boolean xferOrphan(long modifiedAt, long now, long olderThanMs) {
         return now - modifiedAt >= olderThanMs || modifiedAt > now + olderThanMs;
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
