package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.provider.MediaStore.Downloads;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.app.NotificationCompat.BigTextStyle;
import androidx.core.app.NotificationCompat.Builder;
import androidx.core.app.NotificationCompat.Style;
import com.leadaxe.lxbox.R.plurals;
import com.leadaxe.lxbox.R.string;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.TaildropDownloadHandler;
import io.nekohasekai.libbox.TaildropDownloadSession;
import io.nekohasekai.libbox.TaildropSendHandler;
import io.nekohasekai.libbox.TaildropSendOptions;
import io.nekohasekai.libbox.TaildropSendSession;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nTaildrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Taildrop.kt\ncom/leadaxe/lxbox/vpn/Taildrop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1143:1\n1#2:1144\n1#2:1161\n1786#3,3:1145\n296#3,2:1148\n1642#3,10:1150\n1915#3:1160\n1916#3:1162\n1652#3:1163\n1915#3,2:1164\n777#3:1166\n873#3,2:1167\n1068#3:1172\n3938#4:1169\n4474#4,2:1170\n14048#4,2:1173\n*S KotlinDebug\n*F\n+ 1 Taildrop.kt\ncom/leadaxe/lxbox/vpn/Taildrop\n*L\n909#1:1161\n199#1:1145,3\n627#1:1148,2\n909#1:1150,10\n909#1:1160\n909#1:1162\n909#1:1163\n914#1:1164,2\n921#1:1166\n921#1:1167,2\n982#1:1172\n977#1:1169\n977#1:1170,2\n1059#1:1173,2\n*E\n"})
public final class Taildrop {
   @NotNull
   public static final Taildrop INSTANCE = new Taildrop();
   @NotNull
   private static final String TAG = "Taildrop";
   @NotNull
   public static final String CHANNEL_ID = "lxbox-taildrop";
   @NotNull
   public static final String EXTRA_TAG = "taildrop_tag";
   @NotNull
   public static final String ACTION_CANCEL_SEND = "com.leadaxe.lxbox.taildrop.CANCEL_SEND";
   @NotNull
   public static final String EXTRA_SEND_ID = "send_id";
   @NotNull
   private static final String LEGACY_DIR = "Taildrop";
   @NotNull
   private static final String PARTIAL_SUFFIX = ".partial";
   @NotNull
   private static final String DELETED_SUFFIX = ".deleted";
   private static final int SEND_ID_BASE = 3000;
   private static final long PROGRESS_MIN_INTERVAL_MS = 500L;
   @NotNull
   private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(
      SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getIO())
   );
   @NotNull
   private static final AtomicInteger nextId = new AtomicInteger(0);
   @NotNull
   private static final ConcurrentHashMap<Integer, Taildrop.SendJob> sends = new ConcurrentHashMap<>();
   @NotNull
   public static final String ACTION_CANCEL_RECEIVING = "com.leadaxe.lxbox.taildrop.CANCEL_RECEIVING";
   @NotNull
   public static final String ACTION_SAVE = "com.leadaxe.lxbox.taildrop.SAVE";
   @NotNull
   public static final String ACTION_DELETE = "com.leadaxe.lxbox.taildrop.DELETE";
   @NotNull
   public static final String EXTRA_NOTE_ID = "note_id";
   @NotNull
   public static final String EXTRA_NOTE_TAG = "note_tag";
   @NotNull
   public static final String EXTRA_NOTE_NAME = "note_name";
   @NotNull
   public static final String EXTRA_NOTE_SENDER = "note_sender";
   @NotNull
   public static final String EXTRA_NOTE_TITLE = "note_title";
   @NotNull
   public static final String EXTRA_NOTE_BODY = "note_body";
   @NotNull
   public static final String EXTRA_NOTE_SUBTITLE = "note_subtitle";
   private static final int SWEEP_NOTE_ID = 4999;
   @NotNull
   private static final Set<String> inFlight;
   @NotNull
   private static final Object sweepLock = new Object();
   @NotNull
   private static final AtomicBoolean sweepQueued = new AtomicBoolean(false);

   private Taildrop() {
   }

   @NotNull
   public final String noteName(@NotNull Date now) {
      Intrinsics.checkNotNullParameter(now, "now");
      return "note-" + new SimpleDateFormat("yyyy-MM-dd-HHmm", Locale.US).format(now) + ".txt";
   }

   // $VF: synthetic method
   public static String noteName$default(Taildrop var0, Date var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = new Date();
      }

      return var0.noteName(var1);
   }

   @NotNull
   public final Taildrop.Item noteItem(@NotNull String text, @NotNull Date now) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(now, "now");
      byte[] var10000 = text.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10000, "getBytes(...)");
      byte[] bytes = var10000;
      return new Taildrop.Item(this.noteName(now), bytes.length, new ByteArrayInputStream(bytes));
   }

   // $VF: synthetic method
   public static Taildrop.Item noteItem$default(Taildrop var0, String var1, Date var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = new Date();
      }

      return var0.noteItem(var1, var2);
   }

   @NotNull
   public final List<Taildrop.Item> openUris(@NotNull Context ctx, @NotNull List<? extends Uri> uris) {
      Object stream_1 = null;
      Object var38 = null;
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(uris, "uris");
      ArrayList out = new ArrayList();

      for (Uri uri : uris) {
         Taildrop var6 = this;

         Object $this$openUris_u24lambda_u240_1;
         try {
            $this$openUris_u24lambda_u240_1 = var6;
            int $i$a$_runCatching_Taildrop$openUris$1_1_103_0 = 0;
            Object name_1 = null;
            long size_1 = 0L;
            size_1 = -1L;
            ContentResolver var10000 = ctx.getContentResolver();
            String[] var10 = new String[]{"_display_name", "_size"};
            Cursor var11 = var10000.query(uri, var10, null, null, null);
            if (var11 != null) {
               var var30 = (Closeable & Cursor)var11;
               Throwable var12 = null;

               try {
                  Cursor c_2 = (Cursor)var30;
                  int $i$a$_use_Taildrop$openUris$1$1_2_109_1 = 0;
                  if (c_2.moveToFirst()) {
                     int ni_2 = c_2.getColumnIndex("_display_name");
                     int si_2 = c_2.getColumnIndex("_size");
                     if (ni_2 >= 0 && !c_2.isNull(ni_2)) {
                        name_1 = c_2.getString(ni_2);
                     }

                     if (si_2 >= 0 && !c_2.isNull(si_2)) {
                        size_1 = c_2.getLong(si_2);
                     }
                  }

                  Unit var34 = Unit.INSTANCE;
               } catch (Throwable var24) {
                  var12 = var24;
                  throw var24;
               } finally {
                  CloseableKt.closeFinally(var30, var12);
               }
            }

            InputStream var36 = ctx.getContentResolver().openInputStream(uri);
            if (var36 == null) {
               throw new IOException("no stream");
            }

            label154: {
               stream_1 = var36;
               String var37 = uri.getLastPathSegment();
               String fallback_1 = var37 != null ? StringsKt.substringAfterLast(var37, '/', null) : null;
               if (name_1 != null) {
                  int $i$a$_takeIf_Taildrop$openUris$1$finalName$1_3_120_1 = 0;
                  var38 = !StringsKt.isBlank((CharSequence)name_1) ? name_1 : null;
                  if (var38 != null) {
                     break label154;
                  }
               }

               if (fallback_1 != null) {
                  int $i$a$_takeIf_Taildrop$openUris$1$finalName$2_4_121_1 = 0;
                  var38 = !StringsKt.isBlank(fallback_1) ? fallback_1 : null;
               } else {
                  var38 = null;
               }

               if (var38 == null) {
                  var38 = "file";
               }
            }

            String finalName_1 = (String)var38;
            $this$openUris_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(out.add(new Taildrop.Item(finalName_1, size_1, stream_1)));
         } catch (Throwable var26) {
            $this$openUris_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var26));
         }

         Throwable var39 = KotlinResult.exceptionOrNull($this$openUris_u24lambda_u240_1);
         if (var39 != null) {
            $this$openUris_u24lambda_u240_1 = var39;
            int $i$a$_onFailure_Taildrop$openUris$2_6_123_0 = 0;
            Log.w("Taildrop", "open shared item failed: " + $this$openUris_u24lambda_u240_1.getClass().getSimpleName());
         }
      }

      return out;
   }

   public final boolean send(
      @NotNull Context ctx,
      @NotNull final String tag,
      @NotNull final String peerId,
      @NotNull final String peerName,
      @NotNull final List<Taildrop.Item> items,
      final boolean quiet,
      @Nullable final Taildrop.SendDone onDone
   ) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      Intrinsics.checkNotNullParameter(peerName, "peerName");
      Intrinsics.checkNotNullParameter(items, "items");
      final ServiceCommandClient cc = CoreSession.INSTANCE.getClient();
      if (cc != null && !items.isEmpty()) {
         final Context app = ctx.getApplicationContext();
         final int id = 3000 + (nextId.getAndIncrement() & 4095);
         final Taildrop.SendJob job = new Taildrop.SendJob();
         sends.put(id, job);
         BuildersKt.launch(scope, null, null, (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Taildrop var10000 = Taildrop.INSTANCE;
                     Context var2 = app;
                     Intrinsics.checkNotNull(var2);
                     var10000.runSend(var2, cc, id, job, tag, peerId, peerName, items, quiet, onDone);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation<Unit>)(Continuation<?>)this;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return this.invokeSuspend(Unit.INSTANCE);
            }
         }));
         return true;
      } else {
         this.closeAll(items);
         return false;
      }
   }

   // $VF: synthetic method
   public static boolean send$default(
      Taildrop var0, Context var1, String var2, String var3, String var4, List var5, boolean var6, Taildrop.SendDone var7, int var8, Object var9
   ) {
      if ((var8 & 32) != 0) {
         var6 = false;
      }

      if ((var8 & 64) != 0) {
         var7 = null;
      }

      return var0.send(var1, var2, var3, var4, var5, var6, var7);
   }

   public final void runInBackground(@NotNull final Function0<Unit> block) {
      Intrinsics.checkNotNullParameter(block, "block");
      BuildersKt.launch(scope, null, null, (Function2)(new LxSuspendLambda2(null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Function0 var2 = block;

                  Object var3;
                  try {
                     var3 = KotlinResult.ok(var2.invoke());
                  } catch (Throwable var6) {
                     var3 = KotlinResult.ok(ResultKt.createFailure(var6));
                  }

                  Throwable var10000 = KotlinResult.exceptionOrNull(var3);
                  if (var10000 != null) {
                     var3 = var10000;
                     int $i$a$_onFailure_Taildrop$runInBackground$1$1_2_165_0 = 0;
                     Log.w("Taildrop", "taildrop notification action failed: " + var3.getClass().getSimpleName());
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation<Unit>)(Continuation<?>)this;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return this.invokeSuspend(Unit.INSTANCE);
         }
      }));
   }

   public final void dismissReceived(@NotNull Context ctx, @NotNull String tag, @NotNull String name) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(name, "name");
      Taildrop var4 = this;

      try {
         Taildrop $this$dismissReceived_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_Taildrop$dismissReceived$1_1_174_0 = 0;
         $this$dismissReceived_u24lambda_u240_1.notificationManager(ctx)
            .cancel($this$dismissReceived_u24lambda_u240_1.coreNotificationId("taildrop/" + tag + "/" + name));
         $this$dismissReceived_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var7) {
         Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
      }
   }

   public final void cancelSend(@NotNull Context ctx, int id) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Taildrop.SendJob var10000 = sends.get(id);
      if (var10000 == null) {
         Taildrop $this$cancelSend_u24lambda_u240_1 = this;
         int $i$a$_run_Taildrop$cancelSend$job$1_1_179_0 = 0;
         $this$cancelSend_u24lambda_u240_1.notificationManager(ctx).cancel(id);
      } else {
         final Taildrop.SendJob job = var10000;
         job.setCancelled(true);
         BuildersKt.launch(scope, null, null, (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     TaildropSendSession var10000x = job.getSession();
                     if (var10000x != null) {
                        TaildropSendSession var2 = var10000x;

                        Object var3;
                        try {
                           int $i$a$_runCatching_Taildrop$cancelSend$1$1_1_181_0 = 0;
                           var2.close();
                           var3 = KotlinResult.ok(Unit.INSTANCE);
                        } catch (Throwable var5) {
                           var3 = KotlinResult.ok(ResultKt.createFailure(var5));
                        }

                        KotlinResult.box(var3);
                     }

                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation<Unit>)(Continuation<?>)this;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return this.invokeSuspend(Unit.INSTANCE);
            }
         }));
      }
   }

   private final void runSend(
      Context ctx,
      ServiceCommandClient cc,
      int id,
      Taildrop.SendJob job,
      String tag,
      String peerId,
      String peerName,
      List<Taildrop.Item> items,
      boolean quiet,
      Taildrop.SendDone onDone
   ) {
      var $this$all_1 = items;
      int $i$f$all_1_199 = 0;
      boolean var10000;
      if ($this$all_1 instanceof Collection && ((Collection)$this$all_1).isEmpty()) {
         var10000 = true;
      } else {
         label329: {
            for (Object element_1 : $this$all_1) {
               Taildrop.Item it_2 = (Taildrop.Item)element_1;
               int $i$a$_all_Taildrop$runSend$total$1_2_1146_0 = 0;
               if (it_2.getSize() < 0L) {
                  var10000 = false;
                  break label329;
               }
            }

            var10000 = true;
         }
      }

      long var80;
      if (var10000) {
         $this$all_1 = items;
         long var52 = 0L;

         for (Object var58 : $this$all_1) {
            Taildrop.Item var60 = (Taildrop.Item)var58;
            int $i$a$_sumOfLong_Taildrop$runSend$total$2_3_199_0 = 0;
            long var30 = var60.getSize();
            var52 += var30;
         }

         var80 = var52;
      } else {
         var80 = -1L;
      }

      long total = var80;
      final Taildrop.SendNotifier notifier = new Taildrop.SendNotifier(ctx, id, peerName, items.size(), total, quiet);
      notifier.progress(0, 0L, true);
      CommandClient client = cc.newCallClient();
      if (client == null) {
         String reason = L10n.INSTANCE.str(ctx, string.taildrop_reason_vpn_off);
         notifier.failed(reason);
         this.closeAll(items);
         sends.remove(id);
         runSend$done(onDone, "error", reason);
      } else {
         final CountDownLatch finished = new CountDownLatch(1);
         final AtomicReference finishError = new AtomicReference<>("");
         final AtomicLongArray sent = new AtomicLongArray(items.size());
         var handler = new TaildropSendHandler() {
            public void onProgress(int fileIndex, long sentBytes) {
               var var4 = this;
               AtomicLongArray var5 = sent;
               Taildrop.SendNotifier var6 = notifier;

               try {
                  Taildrop $this$onProgress_u24lambda_u240_1 = (Taildrop)var4;
                  int $i$a$_runCatching_Taildrop$runSend$handler$1$onProgress$1_1_217_0 = 0;
                  if (0 <= fileIndex ? fileIndex < var5.length() : false) {
                     var5.set(fileIndex, sentBytes);
                  }

                  Taildrop.SendNotifier.progress(var6, fileIndex, Taildrop.INSTANCE.sum(var5), false);
                  $this$onProgress_u24lambda_u240_1 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var9) {
                  Object var7 = KotlinResult.ok(ResultKt.createFailure(var9));
               }
            }

            public void onFileCompleted(int fileIndex, long sentBytes) {
               var var4 = this;
               AtomicLongArray var5 = sent;
               Taildrop.SendNotifier var6 = notifier;

               try {
                  Taildrop $this$onFileCompleted_u24lambda_u241_1 = (Taildrop)var4;
                  int $i$a$_runCatching_Taildrop$runSend$handler$1$onFileCompleted$1_1_224_0 = 0;
                  if (0 <= fileIndex ? fileIndex < var5.length() : false) {
                     var5.set(fileIndex, sentBytes);
                  }

                  Taildrop.SendNotifier.progress(var6, fileIndex + 1, Taildrop.INSTANCE.sum(var5), false);
                  $this$onFileCompleted_u24lambda_u241_1 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var9) {
                  Object var7 = KotlinResult.ok(ResultKt.createFailure(var9));
               }
            }

            public void onFinish(String errorMessage) {
               var var2 = this;
               AtomicReference var3 = finishError;
               CountDownLatch var4 = finished;

               try {
                  Taildrop $this$onFinish_u24lambda_u242_1 = (Taildrop)var2;
                  int $i$a$_runCatching_Taildrop$runSend$handler$1$onFinish$1_1_231_0 = 0;
                  String var10001 = errorMessage;
                  if (errorMessage == null) {
                     var10001 = "";
                  }

                  var3.set(var10001);
                  var4.countDown();
                  $this$onFinish_u24lambda_u242_1 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var7) {
                  Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
               }
            }
         };
         String readError = null;

         try {
            TaildropSendOptions e = Libbox.newTaildropSendOptions();
            int $i$a$_apply_Taildrop$runSend$opts$1_4_239_0 = 0;
            e.setEndpointTag(tag);
            e.setPeerStableID(peerId);
            TaildropSendOptions opts = e;

            for (Taildrop.Item item : items) {
               opts.addFile(item.getName(), item.getSize());
            }

            TaildropSendSession session = client.sendTaildropFiles(opts, handler);
            job.setSession(session);
            if (job.getCancelled()) {
               TaildropSendSession var68 = session;

               try {
                  int $i$a$_runCatching_Taildrop$runSend$1_5_246_0 = 0;
                  var68.close();
                  Object var73 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var44) {
                  Object var72 = KotlinResult.ok(ResultKt.createFailure(var44));
               }
            }

            byte[] buf = new byte[RangesKt.coerceAtLeast(16320, 16384)];

            label278:
            for (Taildrop.Item item : items) {
               while (!job.getCancelled()) {
                  int var26;
                  try {
                     var26 = item.getStream().read(buf);
                  } catch (IOException var46) {
                     readError = L10n.INSTANCE.str(ctx, string.taildrop_reason_cant_read);
                     break label278;
                  }

                  int n = var26;
                  if (var26 < 0) {
                     try {
                        session.finishFile();
                        break;
                     } catch (Exception var47) {
                        break label278;
                     }
                  }

                  if (var26 != 0) {
                     try {
                        byte[] var83;
                        if (n == buf.length) {
                           var83 = buf;
                        } else {
                           var83 = Arrays.copyOf(buf, n);
                           Intrinsics.checkNotNullExpressionValue(var83, "copyOf(...)");
                        }

                        session.writeChunk(var83);
                     } catch (Exception var45) {
                        break label278;
                     }
                  }
               }
               break;
            }

            if (readError == null && !job.getCancelled()) {
               while (!finished.await(500L, TimeUnit.MILLISECONDS) && !job.getCancelled()) {
               }
            } else {
               TaildropSendSession var75 = session;

               Object var78;
               try {
                  int $i$a$_runCatching_Taildrop$runSend$4_6_273_0 = 0;
                  var75.close();
                  var78 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var43) {
                  var78 = KotlinResult.ok(ResultKt.createFailure(var43));
               }

               KotlinResult.box(var78);
            }
         } catch (Exception var48) {
            Object var81 = finishError.get();
            Intrinsics.checkNotNullExpressionValue(var81, "get(...)");
            if (((CharSequence)var81).length() == 0) {
               String var10001 = var48.getMessage();
               if (var10001 == null) {
                  var10001 = "failed";
               }

               finishError.set(var10001);
            }

            finished.countDown();
         } finally {
            this.closeAll(items);
            CommandClient var22 = client;

            try {
               int $i$a$_runCatching_Taildrop$runSend$5_9_287_0 = 0;
               var22.disconnect();
               Object var70 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var42) {
               Object var23 = KotlinResult.ok(ResultKt.createFailure(var42));
            }

            sends.remove(id);
         }

         if (job.getCancelled()) {
            notifier.cancel();
            runSend$done(onDone, "cancelled", null);
         } else if (readError != null) {
            notifier.failed(readError);
            runSend$done(onDone, "error", readError);
         } else if (finished.getCount() > 0L) {
            String reason = L10n.INSTANCE.str(ctx, string.taildrop_reason_interrupted);
            notifier.failed(reason);
            runSend$done(onDone, "error", reason);
         } else {
            Object var82 = finishError.get();
            Intrinsics.checkNotNullExpressionValue(var82, "get(...)");
            if (((CharSequence)var82).length() > 0) {
               Log.w("Taildrop", "taildrop send failed");
               Object var84 = finishError.get();
               Intrinsics.checkNotNullExpressionValue(var84, "get(...)");
               String reason = this.failureText$app_debug((String)var84);
               notifier.failed(reason);
               runSend$done(onDone, "error", reason);
            } else {
               notifier.sent();
               runSend$done(onDone, "sent", null);
            }
         }
      }
   }

   private final long sum(AtomicLongArray a) {
      long s = 0L;
      int i = 0;

      for (int var5 = a.length(); i < var5; i++) {
         s += a.get(i);
      }

      return s;
   }

   private final void closeAll(List<Taildrop.Item> items) {
      for (Taildrop.Item i : items) {
         Taildrop var4 = this;

         try {
            Taildrop $this$closeAll_u24lambda_u240_1 = var4;
            int $i$a$_runCatching_Taildrop$closeAll$1_1_324_0 = 0;
            i.getStream().close();
            $this$closeAll_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var7) {
            Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
         }
      }
   }

   private final NotificationManager notificationManager(Context ctx) {
      Object var10000 = ctx.getSystemService("notification");
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
      return (NotificationManager)var10000;
   }

   public final void ensureChannel(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (VERSION.SDK_INT >= 26) {
         Taildrop var2 = this;

         try {
            Taildrop $this$ensureChannel_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_Taildrop$ensureChannel$1_1_334_0 = 0;
            NotificationChannel channel_1 = new NotificationChannel("lxbox-taildrop", L10n.INSTANCE.str(ctx, string.taildrop_channel_name), 3);
            $this$ensureChannel_u24lambda_u240_1.notificationManager(ctx).createNotificationChannel(channel_1);
            $this$ensureChannel_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }
   }

   @Nullable
   public final PendingIntent openNodeIntent(@NotNull Context ctx, @NotNull String tag, int requestCode) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intent var5 = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
      if (var5 != null) {
         int $i$a$_apply_Taildrop$openNodeIntent$intent$1_1_347_0 = 0;
         var5.putExtra("taildrop_tag", tag);
         var5.addFlags(536870912);
         return PendingIntent.getActivity(ctx, requestCode, var5, 201326592);
      } else {
         return null;
      }
   }

   public final boolean isCoreNotification(@Nullable String identifier) {
      return identifier != null ? StringsKt.startsWith(identifier, "taildrop/", false) : false;
   }

   @NotNull
   public final String failureText$app_debug(@NotNull String raw) {
      Intrinsics.checkNotNullParameter(raw, "raw");
      CharSequence var2 = StringsKt.trim(
            StringsKt.substringAfterLast(StringsKt.substringAfterLast$default(raw, "desc = ", null, 2, null), ": ", null)
         )
         .toString();
      Object var10000;
      if (var2.length() == 0) {
         int $i$a$_ifEmpty_Taildrop$failureText$1_1_451_0 = 0;
         var10000 = raw;
      } else {
         var10000 = var2;
      }

      return (String)var10000;
   }

   public final int coreNotificationId(@NotNull String identifier) {
      Intrinsics.checkNotNullParameter(identifier, "identifier");
      return 5000 + (identifier.hashCode() & 16383);
   }

   @Nullable
   public final String tagFromOpenUrl(@Nullable String url) {
      if (url != null && StringsKt.startsWith(url, "sing-box:taildrop", false)) {
         String q = StringsKt.substringAfter(url, '?', "");
         CharSequence var10000 = q;
         char[] part = new char[]{'&'};

         for (String partx : StringsKt.split(var10000, part, false, 0)) {
            if (StringsKt.startsWith(partx, "endpoint=", false)) {
               String var5 = Uri.decode(StringsKt.removePrefix(partx, "endpoint="));
               int $i$a$_takeIf_Taildrop$tagFromOpenUrl$1_1_463_0 = 0;
               Intrinsics.checkNotNull(var5);
               return var5.length() > 0 ? var5 : null;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @Nullable
   public final Taildrop.CoreNote parseCoreNotification(@Nullable String identifier, @Nullable String openUrl) {
      String var10000 = this.tagFromOpenUrl(openUrl);
      if (var10000 == null) {
         return null;
      } else {
         String tag = var10000;
         String prefix = "taildrop/" + tag + "/";
         if (identifier != null && StringsKt.startsWith(identifier, prefix, false)) {
            var10000 = identifier.substring(prefix.length());
            Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
            String rest = var10000;
            if (StringsKt.startsWith(rest, "receiving/", false)) {
               var10000 = rest.substring(10);
               Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
               String r = var10000;
               int slash = StringsKt.indexOf(r, '/', 0, false);
               if (slash > 0 && slash != r.length() - 1) {
                  var10000 = r.substring(slash + 1);
                  Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
                  String name = var10000;
                  if (StringsKt.contains(name, '/', false)) {
                     return null;
                  } else {
                     String var10003 = r.substring(0, slash);
                     Intrinsics.checkNotNullExpressionValue(var10003, "substring(...)");
                     return new Taildrop.CoreNote.Receiving(tag, var10003, name);
                  }
               } else {
                  return null;
               }
            } else {
               return rest.length() != 0 && !StringsKt.contains(rest, '/', false) ? new Taildrop.CoreNote.Received(tag, rest) : null;
            }
         } else {
            return null;
         }
      }
   }

   public final boolean autoSaveSupported() {
      return VERSION.SDK_INT >= 29;
   }

   public final boolean isAutoSave(@NotNull Context ctx, @NotNull String tag) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      return this.autoSaveSupported() && !BootReceiver.Companion.taildropAutosaveOffTags(ctx).contains(tag);
   }

   public final void showCoreNotification(
      @NotNull Context ctx,
      int id,
      @Nullable Taildrop.CoreNote note,
      @NotNull Taildrop.NoteText text,
      @Nullable String openTag,
      @Nullable String reason,
      boolean withActions
   ) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(text, "text");
      this.ensureChannel(ctx);
      CharSequence b = reason;
      String body = b == null || b.length() == 0 ? text.getBody() : text.getBody() + "\n" + reason;
      Builder var10 = new Builder(ctx, "lxbox-taildrop")
         .setSmallIcon(note instanceof Taildrop.CoreNote.Receiving ? 17301633 : 17301634)
         .setContentTitle(text.getTitle())
         .setContentText(body)
         .setStyle((Style)new BigTextStyle().bigText(body))
         .setAutoCancel(true);
      Intrinsics.checkNotNullExpressionValue(var10, "setAutoCancel(...)");
      Builder bx = var10;
      if (!StringsKt.isBlank(text.getSubtitle())) {
         var10.setSubText(text.getSubtitle());
      }

      String var10000;
      label72: {
         if (note != null) {
            var10000 = note.getTag();
            if (var10000 != null) {
               break label72;
            }
         }

         var10000 = openTag;
      }

      if (var10000 != null) {
         String tag_1 = var10000;
         int $i$a$_let_Taildrop$showCoreNotification$1_1_555_0 = 0;
         PendingIntent var25 = INSTANCE.openNodeIntent(ctx, tag_1, id);
         if (var25 != null) {
            PendingIntent it_2 = var25;
            int $i$a$_let_Taildrop$showCoreNotification$1$1_2_556_1 = 0;
            var10.setContentIntent(it_2);
         }
      }

      if (withActions) {
         if (note instanceof Taildrop.CoreNote.Receiving) {
            Builder var11 = var10.addAction(
               0, L10n.INSTANCE.str(ctx, string.taildrop_cancel), this.noteAction(ctx, "com.leadaxe.lxbox.taildrop.CANCEL_RECEIVING", id, 0, note, text)
            );
            Intrinsics.checkNotNullExpressionValue(var11, "addAction(...)");
         } else if (note instanceof Taildrop.CoreNote.Received) {
            if (this.autoSaveSupported()) {
               var10.addAction(0, L10n.INSTANCE.str(ctx, string.taildrop_save), this.noteAction(ctx, "com.leadaxe.lxbox.taildrop.SAVE", id, 1, note, text));
            }

            Builder var19 = var10.addAction(
               0, L10n.INSTANCE.str(ctx, string.taildrop_delete), this.noteAction(ctx, "com.leadaxe.lxbox.taildrop.DELETE", id, 2, note, text)
            );
            Intrinsics.checkNotNull(var19);
         } else if (note != null) {
            throw new NoWhenBranchMatchedException();
         }
      }

      Taildrop var18 = this;

      Object $this$showCoreNotification_u24lambda_u241_3;
      try {
         $this$showCoreNotification_u24lambda_u241_3 = var18;
         int $i$a$_runCatching_Taildrop$showCoreNotification$2_3_573_0 = 0;
         $this$showCoreNotification_u24lambda_u241_3.notificationManager(ctx).notify(id, bx.build());
         $this$showCoreNotification_u24lambda_u241_3 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var16) {
         $this$showCoreNotification_u24lambda_u241_3 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var16));
      }

      Throwable var26 = KotlinResult.exceptionOrNull($this$showCoreNotification_u24lambda_u241_3);
      if (var26 != null) {
         $this$showCoreNotification_u24lambda_u241_3 = var26;
         int $i$a$_onFailure_Taildrop$showCoreNotification$3_5_574_0 = 0;
         Log.w("Taildrop", "taildrop notify failed: " + $this$showCoreNotification_u24lambda_u241_3.getClass().getSimpleName());
      }
   }

   // $VF: synthetic method
   public static void showCoreNotification$default(
      Taildrop var0, Context var1, int var2, Taildrop.CoreNote var3, Taildrop.NoteText var4, String var5, String var6, boolean var7, int var8, Object var9
   ) {
      if ((var8 & 32) != 0) {
         var6 = null;
      }

      if ((var8 & 64) != 0) {
         var7 = true;
      }

      var0.showCoreNotification(var1, var2, var3, var4, var5, var6, var7);
   }

   private final PendingIntent noteAction(Context ctx, String action, int id, int slot, Taildrop.CoreNote note, Taildrop.NoteText text) {
      Intent var10000 = new Intent(ctx, TaildropNoteReceiver.class)
         .setAction(action)
         .putExtra("note_id", id)
         .putExtra("note_tag", note.getTag())
         .putExtra("note_title", text.getTitle())
         .putExtra("note_body", text.getBody())
         .putExtra("note_subtitle", text.getSubtitle());
      Intrinsics.checkNotNullExpressionValue(var10000, "putExtra(...)");
      Intent i = var10000;
      if (note instanceof Taildrop.CoreNote.Receiving) {
         i.putExtra("note_name", ((Taildrop.CoreNote.Receiving)note).getName()).putExtra("note_sender", ((Taildrop.CoreNote.Receiving)note).getSenderId());
      } else {
         if (!(note instanceof Taildrop.CoreNote.Received)) {
            throw new NoWhenBranchMatchedException();
         }

         i.putExtra("note_name", ((Taildrop.CoreNote.Received)note).getName());
      }

      PendingIntent var9 = PendingIntent.getBroadcast(ctx, id * 4 + slot, i, 201326592);
      Intrinsics.checkNotNullExpressionValue(var9, "getBroadcast(...)");
      return var9;
   }

   public final void onCoreNotification(@NotNull Context ctx, @NotNull String identifier, @Nullable String openUrl, @NotNull Taildrop.NoteText text) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(identifier, "identifier");
      Intrinsics.checkNotNullParameter(text, "text");
      Context app = ctx.getApplicationContext();
      int id = this.coreNotificationId(identifier);
      Taildrop.CoreNote note = this.parseCoreNotification(identifier, openUrl);
      String openTag = this.tagFromOpenUrl(openUrl);
      TaildropServiceFiles var10000 = TaildropServiceFiles.INSTANCE;
      Intrinsics.checkNotNull(app);
      TaildropServiceFiles.Spec spec = var10000.spec(app);
      if (note instanceof Taildrop.CoreNote.Received
         && spec != null
         && TaildropServiceFiles.INSTANCE.isCandidate(spec, ((Taildrop.CoreNote.Received)note).getName())) {
         this.runInBackground(() -> Taildrop.onCoreNotification$lambda$0($app, $note, $id, $text, $openTag));
      } else {
         this.deliverReceived(app, id, note, text, openTag);
      }
   }

   private final boolean processServiceCandidate(Context ctx, String tag, String name) {
      Object var14 = null;
      Iterable $this$firstOrNull_1 = this.taildropDirectories$app_debug(ConfigManager.INSTANCE.load());
      int $i$f$firstOrNull_1_627 = 0;
      Iterator var8 = $this$firstOrNull_1.iterator();

      Object var10000;
      while (true) {
         if (var8.hasNext()) {
            Object element_1 = var8.next();
            Pair it_2 = (Pair)element_1;
            int $i$a$_firstOrNull_Taildrop$processServiceCandidate$dir$1_2_1148_0 = 0;
            if (!Intrinsics.areEqual(it_2.getFirst(), tag)) {
               continue;
            }

            var10000 = (Pair)element_1;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if (var10000 != null) {
         String var16 = (String)var10000.getSecond();
         if (var16 != null) {
            String dir = var16;
            String key = this.inFlightKey(tag, name);
            if (!inFlight.add(key)) {
               return true;
            }

            try {
               var14 = TaildropServiceFiles.INSTANCE
                  .process(ctx, tag, CollectionsKt.listOf(new TaildropServiceFiles.Incoming(name, new File(dir, name))), CoreSession.INSTANCE.isUp())
                  .contains(name);
            } finally {
               inFlight.remove(key);
            }

            return (Boolean)var14;
         }
      }

      return false;
   }

   private final void deliverReceived(Context app, int id, Taildrop.CoreNote note, Taildrop.NoteText text, String openTag) {
      if (note instanceof Taildrop.CoreNote.Received && this.isAutoSave(app, ((Taildrop.CoreNote.Received)note).getTag())) {
         showCoreNotification$default(this, app, id, note, text, openTag, null, false, 32, null);
         this.runInBackground(() -> Taildrop.deliverReceived$lambda$0($app, $id, $note, $text));
      } else {
         showCoreNotification$default(this, app, id, note, text, openTag, null, false, 96, null);
      }
   }

   public final void saveFromNotification$app_debug(@NotNull Context ctx, int id, @NotNull Taildrop.CoreNote.Received note, @NotNull Taildrop.NoteText text) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(note, "note");
      Intrinsics.checkNotNullParameter(text, "text");
      if (!CoreSession.INSTANCE.isUp()) {
         Taildrop var17 = this;

         try {
            Taildrop $this$saveFromNotification_u24lambda_u240_1 = var17;
            int $i$a$_runCatching_Taildrop$saveFromNotification$1_1_655_0 = 0;
            $this$saveFromNotification_u24lambda_u240_1.notificationManager(ctx).cancel(id);
            $this$saveFromNotification_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var14) {
            Object var18 = KotlinResult.ok(ResultKt.createFailure(var14));
         }
      } else {
         String key = this.inFlightKey(note.getTag(), note.getName());
         if (inFlight.add(key)) {
            AtomicReference saved = new AtomicReference(null);

            String var22;
            try {
               Taildrop uri = this;

               Object $this$saveFromNotification_u24lambda_u241_2;
               try {
                  $this$saveFromNotification_u24lambda_u241_2 = uri;
                  int $i$a$_runCatching_Taildrop$saveFromNotification$err$1_2_663_0 = 0;
                  $this$saveFromNotification_u24lambda_u241_2 = (Taildrop)KotlinResult.ok(
                     $this$saveFromNotification_u24lambda_u241_2.saveInternal(ctx, note.getTag(), note.getName(), null, saved)
                  );
               } catch (Throwable var15) {
                  $this$saveFromNotification_u24lambda_u241_2 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var15));
               }

               Throwable var10000 = KotlinResult.exceptionOrNull($this$saveFromNotification_u24lambda_u241_2);
               if (var10000 == null) {
                  var10000 = (Throwable)$this$saveFromNotification_u24lambda_u241_2;
               } else {
                  $this$saveFromNotification_u24lambda_u241_2 = var10000;
                  int $i$a$_getOrElse_Taildrop$saveFromNotification$err$2_3_664_0 = 0;
                  var10000 = ((Throwable)$this$saveFromNotification_u24lambda_u241_2).getMessage();
                  if (var10000 == null) {
                     var10000 = L10n.INSTANCE.str(ctx, string.taildrop_reason_cant_write);
                  }
               }

               var22 = (String)var10000;
            } finally {
               inFlight.remove(key);
            }

            Uri var23 = (Uri)saved.get();
            if (var22 == null && var23 != null) {
               String var29 = note.getTag();
               String var30 = this.displayName(ctx, var23);
               if (var30 == null) {
                  var30 = note.getName();
               }

               this.showSaved(ctx, id, var29, var23, var30);
            } else {
               Taildrop.CoreNote var10003 = note;
               String var10005 = note.getTag();
               L10n var10006 = L10n.INSTANCE;
               int var10008 = string.taildrop_save_failed;
               Object[] var26 = new Object[1];
               String var10011 = var22;
               if (var22 == null) {
                  var10011 = "";
               }

               var26[0] = var10011;
               showCoreNotification$default(this, ctx, id, var10003, text, var10005, var10006.str(ctx, var10008, var26), false, 64, null);
            }
         }
      }
   }

   public final void deleteFromNotification$app_debug(@NotNull Context ctx, int id, @NotNull Taildrop.CoreNote.Received note, @NotNull Taildrop.NoteText text) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(note, "note");
      Intrinsics.checkNotNullParameter(text, "text");
      ServiceCommandClient cc = CoreSession.INSTANCE.getClient();
      String err = cc != null ? cc.taildropDelete(note.getTag(), note.getName()) : null;
      if (cc != null && err != null) {
         Taildrop.CoreNote var10003 = note;
         String var10005 = note.getTag();
         L10n var10006 = L10n.INSTANCE;
         int var10008 = string.taildrop_delete_failed;
         Object[] var11 = new Object[]{err};
         showCoreNotification$default(this, ctx, id, var10003, text, var10005, var10006.str(ctx, var10008, var11), false, 64, null);
      } else {
         Taildrop var7 = this;

         try {
            Taildrop $this$deleteFromNotification_u24lambda_u240_1 = var7;
            int $i$a$_runCatching_Taildrop$deleteFromNotification$1_1_683_0 = 0;
            $this$deleteFromNotification_u24lambda_u240_1.notificationManager(ctx).cancel(id);
            $this$deleteFromNotification_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var10) {
            Object var8 = KotlinResult.ok(ResultKt.createFailure(var10));
         }
      }
   }

   public final void cancelReceivingFromNotification$app_debug(@NotNull Context ctx, int id, @NotNull Taildrop.CoreNote.Receiving note) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(note, "note");
      ServiceCommandClient var10000 = CoreSession.INSTANCE.getClient();
      if (var10000 != null) {
         var10000.taildropCancelReceiving(note.getTag(), note.getSenderId(), note.getName());
      }

      Taildrop var4 = this;

      try {
         Taildrop $this$cancelReceivingFromNotification_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_Taildrop$cancelReceivingFromNotification$1_1_694_0 = 0;
         $this$cancelReceivingFromNotification_u24lambda_u240_1.notificationManager(ctx).cancel(id);
         $this$cancelReceivingFromNotification_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var7) {
         Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
      }
   }

   private final void showSaved(Context ctx, int id, String tag, Uri uri, String name) {
      L10n var10003 = L10n.INSTANCE;
      int var10005 = string.taildrop_saved_title;
      Object[] var6 = new Object[]{name};
      String var7 = var10003.str(ctx, var10005, var6);
      PendingIntent var8 = this.viewFileIntent(ctx, id, uri, name);
      if (var8 == null) {
         var8 = this.openNodeIntent(ctx, tag, id);
      }

      this.showDone(ctx, id, var7, null, var8);
   }

   private final void showDone(Context ctx, int id, String title, String text, PendingIntent content) {
      this.ensureChannel(ctx);
      Builder var10000 = new Builder(ctx, "lxbox-taildrop").setSmallIcon(17301634).setContentTitle(title).setAutoCancel(true);
      Intrinsics.checkNotNullExpressionValue(var10000, "setAutoCancel(...)");
      Builder b = var10000;
      CharSequence var7 = text;
      if (var7 != null && var7.length() != 0) {
         b.setContentText(text);
      }

      if (content != null) {
         int $i$a$_let_Taildrop$showDone$1_1_712_0 = 0;
         b.setContentIntent(content);
      }

      Taildrop var12 = this;

      Object $this$showDone_u24lambda_u241_2;
      try {
         $this$showDone_u24lambda_u241_2 = var12;
         int $i$a$_runCatching_Taildrop$showDone$2_2_713_0 = 0;
         $this$showDone_u24lambda_u241_2.notificationManager(ctx).notify(id, b.build());
         $this$showDone_u24lambda_u241_2 = (Taildrop)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var11) {
         $this$showDone_u24lambda_u241_2 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var11));
      }

      Throwable var16 = KotlinResult.exceptionOrNull($this$showDone_u24lambda_u241_2);
      if (var16 != null) {
         $this$showDone_u24lambda_u241_2 = var16;
         int $i$a$_onFailure_Taildrop$showDone$3_4_714_0 = 0;
         Log.w("Taildrop", "taildrop notify failed: " + $this$showDone_u24lambda_u241_2.getClass().getSimpleName());
      }
   }

   private final PendingIntent viewFileIntent(Context ctx, int id, Uri uri, String name) {
      Intent var10000 = new Intent("android.intent.action.VIEW").setDataAndType(uri, this.mimeOf(name)).addFlags(268435457);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      Intent view = var10000;
      return view.resolveActivity(ctx.getPackageManager()) == null ? null : PendingIntent.getActivity(ctx, id, view, 201326592);
   }

   private final PendingIntent viewDownloadsIntent(Context ctx, int id) {
      Intent var10000 = new Intent("android.intent.action.VIEW_DOWNLOADS").addFlags(268435456);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      Intent view = var10000;
      return view.resolveActivity(ctx.getPackageManager()) == null ? null : PendingIntent.getActivity(ctx, id, view, 201326592);
   }

   private final String displayName(Context ctx, Uri uri) {
      Taildrop var4 = this;

      Object $this$displayName_u24lambda_u240_1;
      try {
         $this$displayName_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_Taildrop$displayName$1_1_740_0 = 0;
         ContentResolver var10000 = ctx.getContentResolver();
         String[] var7 = new String[]{"_display_name"};
         Cursor var8 = var10000.query(uri, var7, null, null, null);
         String var22;
         if (var8 != null) {
            var var20 = (Closeable & Cursor)var8;
            Throwable var9 = null;

            String var21;
            try {
               Cursor c_2 = (Cursor)var20;
               int $i$a$_use_Taildrop$displayName$1$1_2_742_1 = 0;
               var21 = c_2.moveToFirst() && !c_2.isNull(0) ? c_2.getString(0) : null;
            } catch (Throwable var15) {
               var9 = var15;
               throw var15;
            } finally {
               CloseableKt.closeFinally(var20, var9);
            }

            var22 = var21;
         } else {
            var22 = null;
         }

         $this$displayName_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(var22);
      } catch (Throwable var17) {
         $this$displayName_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var17));
      }

      String var3 = (String)(KotlinResult.isFailure($this$displayName_u24lambda_u240_1) ? null : $this$displayName_u24lambda_u240_1);
      String var23;
      if (var3 != null) {
         int $i$a$_takeIf_Taildrop$displayName$2_3_745_0 = 0;
         var23 = !StringsKt.isBlank(var3) ? var3 : null;
      } else {
         var23 = null;
      }

      return var23;
   }

   @NotNull
   public final String mimeOf(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      String var3 = StringsKt.substringAfterLast(name, '.', "");
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var4 = var3.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var4, "toLowerCase(...)");
      String ext = var4;
      String var5 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
      if (var5 == null) {
         var5 = "application/octet-stream";
      }

      return var5;
   }

   @Nullable
   public final String save(@NotNull Context ctx, @NotNull String tag, @NotNull String name, @Nullable Uri target) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(name, "name");
      return this.saveInternal(ctx, tag, name, target, null);
   }

   @NotNull
   public final Pair<String, String> saveToDownloads(@NotNull Context ctx, @NotNull String tag, @NotNull String name) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(name, "name");
      AtomicReference uri = new AtomicReference(null);
      String err = this.saveInternal(ctx, tag, name, null, uri);
      Uri saved = (Uri)uri.get();
      String var10000 = err;
      String var10001;
      if (saved != null) {
         int $i$a$_let_Taildrop$saveToDownloads$1_1_770_0 = 0;
         var10000 = INSTANCE.displayName(ctx, saved);
         if (var10000 == null) {
            var10000 = name;
         }

         var10001 = var10000;
         var10000 = err;
      } else {
         var10001 = null;
      }

      return TuplesKt.to(var10000, var10001);
   }

   private final String saveInternal(Context ctx, String tag, String name, Uri target, AtomicReference<Uri> saved) {
      ServiceCommandClient var10000 = CoreSession.INSTANCE.getClient();
      if (var10000 == null) {
         return L10n.INSTANCE.str(ctx, string.taildrop_reason_vpn_off);
      } else {
         ServiceCommandClient cc = var10000;
         CommandClient var80 = cc.newCallClient();
         if (var80 == null) {
            return L10n.INSTANCE.str(ctx, string.taildrop_reason_vpn_off);
         } else {
            CommandClient client = var80;
            File tmp = new File(ctx.getCacheDir(), "taildrop-save");
            int $i$a$_apply_Taildrop$saveInternal$dir$1_1_783_0 = 0;
            tmp.mkdirs();
            tmp = new File(tmp, UUID.randomUUID().toString());

            try {
               final CountDownLatch done = new CountDownLatch(1);
               final AtomicReference error = new AtomicReference<>("");
               TaildropDownloadSession session = client.downloadTaildropFile(tag, name, tmp.getPath(), new TaildropDownloadHandler() {
                  public void onProgress(long downloaded, long total) {
                  }

                  public void onFinish(String errorMessage) {
                     var var2 = this;
                     AtomicReference var3 = error;
                     CountDownLatch var4 = done;

                     try {
                        Taildrop $this$onFinish_u24lambda_u240_1 = (Taildrop)var2;
                        int $i$a$_runCatching_Taildrop$saveInternal$session$1$onFinish$1_1_793_0 = 0;
                        String var10001 = errorMessage;
                        if (errorMessage == null) {
                           var10001 = "";
                        }

                        var3.set(var10001);
                        var4.countDown();
                        $this$onFinish_u24lambda_u240_1 = KotlinResult.ok(Unit.INSTANCE);
                     } catch (Throwable var7) {
                        Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
                     }
                  }
               });
               if (!done.await(30L, TimeUnit.MINUTES)) {
                  TaildropDownloadSession var70 = session;

                  try {
                     int $i$a$_runCatching_Taildrop$saveInternal$1_2_800_0 = 0;
                     var70.close();
                     Object var74 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var54) {
                     Object var73 = KotlinResult.ok(ResultKt.createFailure(var54));
                  }

                  return L10n.INSTANCE.str(ctx, string.taildrop_reason_interrupted);
               } else {
                  var10000 = (ServiceCommandClient)error.get();
                  Intrinsics.checkNotNullExpressionValue(var10000, "get(...)");
                  if (((CharSequence)var10000).length() > 0) {
                     Log.w("Taildrop", "taildrop download failed");
                     return (String)error.get();
                  } else {
                     if (target != null) {
                        OutputStream var83 = ctx.getContentResolver().openOutputStream(target);
                        if (var83 == null) {
                           return L10n.INSTANCE.str(ctx, string.taildrop_reason_cant_write);
                        }

                        OutputStream out = var83;
                        var var72 = out;
                        Throwable var15 = null;

                        try {
                           OutputStream o_6 = var72;
                           int $i$a$_use_Taildrop$saveInternal$2_6_810_0 = 0;
                           var var18 = new FileInputStream(tmp);
                           Throwable var19 = null;

                           long var79;
                           try {
                              FileInputStream it_7 = var18;
                              int $i$a$_use_Taildrop$saveInternal$2$1_7_810_6 = 0;
                              var79 = ByteStreamsKt.copyTo(it_7, o_6, 0);
                           } catch (Throwable var55) {
                              var19 = var55;
                              throw var55;
                           } finally {
                              CloseableKt.closeFinally(var18, var19);
                           }

                           Long var78 = var79;
                        } catch (Throwable var57) {
                           var15 = var57;
                           throw var57;
                        } finally {
                           CloseableKt.closeFinally(var72, var15);
                        }
                     } else {
                        Uri var84 = this.writeToDownloads(ctx, name, tmp);
                        if (var84 == null) {
                           return L10n.INSTANCE.str(ctx, string.taildrop_reason_cant_write);
                        }

                        Uri uri = var84;
                        if (saved != null) {
                           saved.set(uri);
                        }
                     }

                     cc.taildropDelete(tag, name);
                     return null;
                  }
               }
            } catch (Exception var59) {
               Log.w("Taildrop", "taildrop save failed: " + var59.getClass().getSimpleName());
               String var81 = var59.getMessage();
               if (var81 == null) {
                  var81 = L10n.INSTANCE.str(ctx, string.taildrop_reason_cant_write);
               }

               return var81;
            } finally {
               tmp.delete();
               CommandClient session = client;

               try {
                  int $i$a$_runCatching_Taildrop$saveInternal$3_13_823_0 = 0;
                  session.disconnect();
                  Object var65 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var53) {
                  Object var13 = KotlinResult.ok(ResultKt.createFailure(var53));
               }
            }
         }
      }
   }

   private final Uri writeToDownloads(Context ctx, String name, File src) {
      if (VERSION.SDK_INT < 29) {
         return null;
      } else {
         ContentResolver resolver = ctx.getContentResolver();
         ContentValues uri = new ContentValues();
         int $i$a$_apply_Taildrop$writeToDownloads$values$1_1_831_0 = 0;
         uri.put("_display_name", name);
         uri.put("mime_type", INSTANCE.mimeOf(name));
         uri.put("is_pending", 1);
         Uri var10000 = resolver.insert(Downloads.EXTERNAL_CONTENT_URI, uri);
         if (var10000 == null) {
            return null;
         } else {
            Uri urix = var10000;

            Uri out;
            try {
               OutputStream var48 = resolver.openOutputStream(urix);
               if (var48 == null) {
                  throw new IOException("no output stream");
               }

               OutputStream outx = var48;
               var var41 = outx;
               Throwable var9 = null;

               try {
                  OutputStream o_2 = var41;
                  int $i$a$_use_Taildrop$writeToDownloads$1_2_840_0 = 0;
                  var var13 = new FileInputStream(src);
                  Throwable var14 = null;

                  try {
                     FileInputStream it_3 = var13;
                     int $i$a$_use_Taildrop$writeToDownloads$1$1_3_840_2 = 0;
                     long var47 = ByteStreamsKt.copyTo(it_3, o_2, 0);
                  } catch (Throwable var34) {
                     var14 = var34;
                     throw var34;
                  } finally {
                     CloseableKt.closeFinally(var13, var14);
                  }
               } catch (Throwable var36) {
                  var9 = var36;
                  throw var36;
               } finally {
                  CloseableKt.closeFinally(var41, var9);
               }

               ContentValues var42 = new ContentValues();
               boolean var45 = false;
               var42.put("is_pending", 0);
               Unit var20 = Unit.INSTANCE;
               resolver.update(urix, var42, null, null);
               out = urix;
            } catch (Exception var38) {
               try {
                  int $i$a$_runCatching_Taildrop$writeToDownloads$3_5_846_0 = 0;
                  Object var43 = KotlinResult.ok(resolver.delete(urix, null, null));
               } catch (Throwable var33) {
                  Object var10 = KotlinResult.ok(ResultKt.createFailure(var33));
               }

               out = null;
            }

            return out;
         }
      }
   }

   public final boolean isBusy() {
      return !sends.isEmpty() || !inFlight.isEmpty();
   }

   private final String inFlightKey(String tag, String name) {
      return tag + "/" + name;
   }

   public final void sweepInboxesAsync(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (sweepQueued.compareAndSet(false, true)) {
         final Context app = ctx.getApplicationContext();
         BuildersKt.launch(scope, null, null, (Function2)(new LxSuspendLambda2(null) {
            int label;
            // $VF: synthetic field
            private Object L$0;

            // $VF: Extended synchronized range to monitorexit
            public final Object invokeSuspend(Object $result) {
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Context var4 = app;

                     Object var5;
                     try {
                        int $i$a$_runCatching_Taildrop$sweepInboxesAsync$1$1_1_876_0 = 0;
                        Object var7 = Taildrop.sweepLock;
                        synchronized (var7) {
                           int $i$a$_synchronized_Taildrop$sweepInboxesAsync$1$1$1_2_877_1 = 0;
                           Taildrop.sweepQueued.set(false);
                           Taildrop var10000 = Taildrop.INSTANCE;
                           Intrinsics.checkNotNull(var4);
                           var10000.sweepLocked(var4, false);
                           Unit var14 = Unit.INSTANCE;
                        }

                        var5 = KotlinResult.ok(Unit.INSTANCE);
                     } catch (Throwable var11) {
                        var5 = KotlinResult.ok(ResultKt.createFailure(var11));
                     }

                     Throwable var15 = KotlinResult.exceptionOrNull(var5);
                     if (var15 != null) {
                        Throwable var12 = var15;
                        int $i$a$_onFailure_Taildrop$sweepInboxesAsync$1$2_4_881_0 = 0;
                        Taildrop.sweepQueued.set(false);
                        Log.w("Taildrop", "taildrop inbox sweep failed: " + var12.getClass().getSimpleName());
                     }

                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
            }
         }));
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void sweepInboxesBeforeCoreStart(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Object var2 = sweepLock;
      synchronized (var2) {
         int $i$a$_synchronized_Taildrop$sweepInboxesBeforeCoreStart$1_1_891_0 = 0;
         Taildrop var10000 = INSTANCE;
         Context var10001 = ctx.getApplicationContext();
         Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
         var10000.sweepLocked(var10001, true);
         Unit var6 = Unit.INSTANCE;
      }
   }

   private final void sweepLocked(Context ctx, boolean beforeCoreStart) {
      Object var50 = null;
      List all = this.taildropDirectories$app_debug(ConfigManager.INSTANCE.load());
      if (!all.isEmpty()) {
         boolean viaCore = CoreSession.INSTANCE.isUp();
         if (viaCore || beforeCoreStart || TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
            HashSet service = new HashSet();

            for (Pair saved : (Pair)all) {
               String tag = (String)saved.component1();
               String dir = (String)saved.component2();
               Iterable $this$mapNotNull_1 = this.readyFiles(new File(dir));
               int $i$f$mapNotNull_1_909 = 0;
               var destination_2 = new ArrayList();
               int $i$f$mapNotNullTo_2_1150 = 0;
               int $i$f$forEach_3_1159 = 0;

               for (Object element_3 : $this$mapNotNull_1) {
                  int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_1160_2 = 0;
                  File f_6 = (File)element_3;
                  int $i$a$_mapNotNull_Taildrop$sweepLocked$items$1_6_1159_0 = 0;
                  Set var10000 = inFlight;
                  Taildrop var10001 = INSTANCE;
                  String var10003 = f_6.getName();
                  Intrinsics.checkNotNullExpressionValue(var10003, "getName(...)");
                  TaildropServiceFiles.Incoming var81;
                  if (var10000.add(var10001.inFlightKey(tag, var10003))) {
                     String var10002 = f_6.getName();
                     Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
                     var81 = new TaildropServiceFiles.Incoming(var10002, f_6);
                  } else {
                     var81 = null;
                  }

                  if (var81 != null) {
                     Object it_4 = var81;
                     int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_1161_4 = 0;
                     destination_2.add(it_4);
                  }
               }

               List items = (List)destination_2;

               try {
                  Taildrop var46 = this;

                  try {
                     Taildrop $this$sweepLocked_u24lambda_u241_7 = var46;
                     int $i$a$_runCatching_Taildrop$sweepLocked$1_7_913_0 = 0;
                     var50 = KotlinResult.ok(TaildropServiceFiles.INSTANCE.process(ctx, tag, items, viaCore));
                  } catch (Throwable var35) {
                     var50 = KotlinResult.ok(ResultKt.createFailure(var35));
                  }

                  if (KotlinResult.isSuccess(var50)) {
                     Set names_8 = (Set)var50;
                     int $i$a$_onSuccess_Taildrop$sweepLocked$2_8_914_0 = 0;
                     Iterable $this$forEach_9 = names_8;
                     $i$f$mapNotNullTo_2_1150 = 0;

                     for (Object element_9 : $this$forEach_9) {
                        String it_10 = (String)element_9;
                        int $i$a$_forEach_Taildrop$sweepLocked$2$1_10_1164_8 = 0;
                        service.add(INSTANCE.inFlightKey(tag, it_10));
                     }
                  }

                  Throwable var82 = KotlinResult.exceptionOrNull(var50);
                  if (var82 != null) {
                     Throwable var53 = var82;
                     int $i$a$_onFailure_Taildrop$sweepLocked$3_12_915_0 = 0;
                     Log.w("Taildrop", "taildrop service files failed: " + var53.getClass().getSimpleName());
                  }
               } finally {
                  for (TaildropServiceFiles.Incoming i : (Incoming)items) {
                     inFlight.remove(this.inFlightKey(tag, i.getName()));
                  }
               }
            }

            if (this.autoSaveSupported()) {
               Iterable $this$filter_13 = all;
               int $i$f$filter_13_921 = 0;
               var destination_14 = new ArrayList();
               int $i$f$filterTo_14_1166 = 0;

               for (Object element_14 : $this$filter_13) {
                  Pair it_15 = (Pair)element_14;
                  int $i$a$_filter_Taildrop$sweepLocked$inboxes$1_15_1167_0 = 0;
                  if (INSTANCE.isAutoSave(ctx, (String)it_15.getFirst())) {
                     destination_14.add(element_14);
                  }
               }

               List inboxes = (List)destination_14;
               if (!inboxes.isEmpty()) {
                  int saved = 0;
                  $i$f$filter_13_921 = 0;
                  Triple lastSaved = null;
                  String failedTag = null;

                  for (Pair var55 : (Pair)inboxes) {
                     String tag = (String)var55.component1();
                     String dir = (String)var55.component2();

                     for (File f : this.readyFiles(new File(dir))) {
                        String var87 = f.getName();
                        Intrinsics.checkNotNullExpressionValue(var87, "getName(...)");
                        String key = this.inFlightKey(tag, var87);
                        if (!service.contains(key) && inFlight.add(key)) {
                           try {
                              if (f.isFile()) {
                                 AtomicReference uri = new AtomicReference(null);
                                 Taildrop u = this;

                                 Object $this$sweepLocked_u24lambda_u245_16;
                                 try {
                                    $this$sweepLocked_u24lambda_u245_16 = u;
                                    int $i$a$_runCatching_Taildrop$sweepLocked$err$1_16_936_0 = 0;
                                    String var83;
                                    if (viaCore) {
                                       String var88 = f.getName();
                                       Intrinsics.checkNotNullExpressionValue(var88, "getName(...)");
                                       var83 = $this$sweepLocked_u24lambda_u245_16.saveInternal(ctx, tag, var88, null, uri);
                                    } else {
                                       var83 = $this$sweepLocked_u24lambda_u245_16.saveFromDisk(ctx, f, uri);
                                    }

                                    $this$sweepLocked_u24lambda_u245_16 = (Taildrop)KotlinResult.ok(var83);
                                 } catch (Throwable var34) {
                                    $this$sweepLocked_u24lambda_u245_16 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var34));
                                 }

                                 Throwable var84 = KotlinResult.exceptionOrNull($this$sweepLocked_u24lambda_u245_16);
                                 if (var84 == null) {
                                    var84 = (Throwable)$this$sweepLocked_u24lambda_u245_16;
                                 } else {
                                    Throwable it_17 = var84;
                                    int $i$a$_getOrElse_Taildrop$sweepLocked$err$2_17_939_0 = 0;
                                    var84 = it_17.getMessage();
                                    if (var84 == null) {
                                       var84 = "failed";
                                    }
                                 }

                                 String err = (String)var84;
                                 Uri ux = (Uri)uri.get();
                                 if (err == null && ux != null) {
                                    saved++;
                                    Triple var86;
                                    String var10004 = this.displayName(ctx, ux);
                                    if (var10004 == null) {
                                       var10004 = f.getName();
                                    }

                                    var86 = new Triple(tag, ux, var10004);
                                    lastSaved = var86;
                                    String var89 = f.getName();
                                    Intrinsics.checkNotNullExpressionValue(var89, "getName(...)");
                                    this.dismissReceived(ctx, tag, var89);
                                 } else {
                                    $i$f$filter_13_921++;
                                    if (failedTag == null) {
                                       failedTag = tag;
                                    }
                                 }
                              }
                           } finally {
                              inFlight.remove(key);
                           }
                        }
                     }
                  }

                  if (saved > 0 || $i$f$filter_13_921 > 0) {
                     Log.i("Taildrop", "taildrop inbox sweep: saved=" + saved + " failed=" + $i$f$filter_13_921 + " core=" + viaCore);
                  }

                  this.showSweepResult(ctx, saved, $i$f$filter_13_921, lastSaved, failedTag);
               }
            }
         }
      }
   }

   private final String saveFromDisk(Context ctx, File f, AtomicReference<Uri> saved) {
      String var10002 = f.getName();
      Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
      Uri var10000 = this.writeToDownloads(ctx, var10002, f);
      if (var10000 == null) {
         return L10n.INSTANCE.str(ctx, string.taildrop_reason_cant_write);
      } else {
         Uri uri = var10000;
         if (!f.delete()) {
            Taildrop var5 = this;

            try {
               Taildrop $this$saveFromDisk_u24lambda_u240_1 = var5;
               int $i$a$_runCatching_Taildrop$saveFromDisk$1_1_966_0 = 0;
               $this$saveFromDisk_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(ctx.getContentResolver().delete(uri, null, null));
            } catch (Throwable var8) {
               Object var6 = KotlinResult.ok(ResultKt.createFailure(var8));
            }

            return L10n.INSTANCE.str(ctx, string.taildrop_reason_cant_write);
         } else {
            saved.set(uri);
            return null;
         }
      }
   }

   private final List<File> readyFiles(File dir) {
      Object var16 = null;
      File[] var10000 = dir.listFiles();
      if (var10000 == null) {
         return CollectionsKt.emptyList();
      } else {
         File[] all = var10000;
         int $i$f$filter_1_977 = 0;
         File[] var5 = all;
         var destination_2 = new ArrayList();
         int $i$f$filterTo_2_1169 = 0;
         int var8 = 0;

         for (int var9 = all.length; var8 < var9; var8++) {
            Object element_2;
            label29: {
               element_2 = var5[var8];
               int $i$a$_filter_Taildrop$readyFiles$1_3_1170_0 = 0;
               if (element_2.isFile()) {
                  String var14 = element_2.getName();
                  Intrinsics.checkNotNullExpressionValue(var14, "getName(...)");
                  if (!StringsKt.endsWith(var14, ".partial", false)) {
                     String var15 = element_2.getName();
                     Intrinsics.checkNotNullExpressionValue(var15, "getName(...)");
                     if (!StringsKt.endsWith(var15, ".deleted", false) && !new File(dir, element_2.getName() + ".deleted").exists()) {
                        var16 = true;
                        break label29;
                     }
                  }
               }

               var16 = false;
            }

            if ((Boolean)var16) {
               destination_2.add(element_2);
            }
         }

         var var3 = (Iterable & List)destination_2;
         $i$f$filter_1_977 = 0;
         return CollectionsKt.sortedWith(var3, new Taildrop$readyFiles$$inlined$sortedBy$1());
      }
   }

   private final void showSweepResult(Context ctx, int saved, int failed, Triple<String, ? extends Uri, String> last, String failedTag) {
      String var10;
      if (failed > 0) {
         L10n var10000 = L10n.INSTANCE;
         int var10002 = plurals.taildrop_couldnt_save_files;
         Object[] var7 = new Object[]{failed};
         var10 = var10000.plural(ctx, var10002, failed, var7);
      } else {
         var10 = null;
      }

      String failText = var10;
      if (saved == 1 && last != null) {
         L10n var12 = L10n.INSTANCE;
         int var15 = string.taildrop_saved_title;
         Object[] var9 = new Object[]{last.getThird()};
         String var13 = var12.str(ctx, var15, var9);
         PendingIntent var16 = this.viewFileIntent(ctx, 4999, (Uri)last.getSecond(), (String)last.getThird());
         if (var16 == null) {
            var16 = this.openNodeIntent(ctx, (String)last.getFirst(), 4999);
         }

         this.showDone(ctx, 4999, var13, failText, var16);
      } else if (saved > 1 && last != null) {
         L10n var10003 = L10n.INSTANCE;
         int var10005 = plurals.taildrop_saved_files;
         Object[] var8 = new Object[]{saved};
         String var11 = var10003.plural(ctx, var10005, saved, var8);
         PendingIntent var14 = this.viewDownloadsIntent(ctx, 4999);
         if (var14 == null) {
            var14 = this.openNodeIntent(ctx, (String)last.getFirst(), 4999);
         }

         this.showDone(ctx, 4999, var11, failText, var14);
      } else if (failText != null && failedTag != null) {
         this.showDone(ctx, 4999, failText, null, this.openNodeIntent(ctx, failedTag, 4999));
      }
   }

   @NotNull
   public final Set<String> taildropOffTags$app_debug(@NotNull String configJson) {
      Intrinsics.checkNotNullParameter(configJson, "configJson");
      Taildrop var2 = this;

      Object $this$taildropOffTags_u24lambda_u240_1;
      try {
         $this$taildropOffTags_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_Taildrop$taildropOffTags$1_1_1016_0 = 0;
         JSONArray var10000 = new JSONObject(configJson).optJSONArray("endpoints");
         if (var10000 == null) {
            return SetsKt.emptySet();
         }

         JSONArray eps_1 = var10000;
         HashSet out_1 = new HashSet();
         int i_1 = 0;

         for (int var8 = eps_1.length(); i_1 < var8; i_1++) {
            JSONObject var14 = eps_1.optJSONObject(i_1);
            if (var14 != null) {
               JSONObject ep_1 = var14;
               if (Intrinsics.areEqual(ep_1.optString("type"), "tailscale") && ep_1.optBoolean("disable_taildrop", false)) {
                  out_1.add(ep_1.optString("tag"));
               }
            }
         }

         $this$taildropOffTags_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(out_1);
      } catch (Throwable var10) {
         $this$taildropOffTags_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var10));
      }

      Set var13 = SetsKt.emptySet();
      return (Set<String>)(KotlinResult.isFailure($this$taildropOffTags_u24lambda_u240_1) ? var13 : $this$taildropOffTags_u24lambda_u240_1);
   }

   @NotNull
   public final List<Pair<String, String>> taildropDirectories$app_debug(@NotNull String configJson) {
      Intrinsics.checkNotNullParameter(configJson, "configJson");
      Taildrop var2 = this;

      Object $this$taildropDirectories_u24lambda_u240_1;
      try {
         $this$taildropDirectories_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_Taildrop$taildropDirectories$1_1_1030_0 = 0;
         JSONArray var10000 = new JSONObject(configJson).optJSONArray("endpoints");
         if (var10000 == null) {
            return CollectionsKt.emptyList();
         }

         JSONArray eps_1 = var10000;
         ArrayList out_1 = new ArrayList();
         int i_1 = 0;

         for (int var8 = eps_1.length(); i_1 < var8; i_1++) {
            JSONObject var16 = eps_1.optJSONObject(i_1);
            if (var16 != null) {
               JSONObject ep_1 = var16;
               if (Intrinsics.areEqual(ep_1.optString("type"), "tailscale") && !ep_1.optBoolean("disable_taildrop", false)) {
                  String tag_1 = ep_1.optString("tag");
                  String dir_1 = ep_1.optString("taildrop_directory");
                  Intrinsics.checkNotNull(tag_1);
                  if (tag_1.length() > 0) {
                     Intrinsics.checkNotNull(dir_1);
                     if (dir_1.length() > 0) {
                        out_1.add(TuplesKt.to(tag_1, dir_1));
                     }
                  }
               }
            }
         }

         $this$taildropDirectories_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(out_1);
      } catch (Throwable var12) {
         $this$taildropDirectories_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var12));
      }

      List var15 = CollectionsKt.emptyList();
      return (List<Pair<String, String>>)(
         KotlinResult.isFailure($this$taildropDirectories_u24lambda_u240_1) ? var15 : $this$taildropDirectories_u24lambda_u240_1
      );
   }

   public final void migrateLegacyInbox(@NotNull File workingDir, @NotNull String configJson) {
      Object var26 = null;
      Intrinsics.checkNotNullParameter(workingDir, "workingDir");
      Intrinsics.checkNotNullParameter(configJson, "configJson");
      File legacy = new File(workingDir, "Taildrop");
      if (legacy.isDirectory()) {
         String var10000 = this.firstTaildropDirectory$app_debug(configJson);
         if (var10000 != null) {
            String target = var10000;
            File dest = new File(target);
            if (!Intrinsics.areEqual(dest.getCanonicalPath(), legacy.getCanonicalPath())) {
               dest.mkdirs();
               int moved = 0;
               File[] var22 = legacy.listFiles();
               if (var22 != null) {
                  Object[] $this$forEach_1 = var22;
                  int $i$f$forEach_1_1059 = 0;
                  int var9 = 0;

                  for (int var10 = $this$forEach_1.length; var9 < var10; var9++) {
                     Object element_1 = $this$forEach_1[var9];
                     File f_2 = (File)element_1;
                     int $i$a$_forEach_Taildrop$migrateLegacyInbox$1_2_1173_0 = 0;
                     if (element_1.isFile()) {
                        var10000 = element_1.getName();
                        Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
                        if (!StringsKt.endsWith(var10000, ".partial", false)) {
                           var10000 = element_1.getName();
                           Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
                           if (!StringsKt.endsWith(var10000, ".deleted", false)) {
                              label50: {
                                 Taildrop var25 = INSTANCE;
                                 String var10002 = element_1.getName();
                                 Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
                                 File to_2 = var25.freeName(dest, var10002);
                                 if (!element_1.renameTo(to_2)) {
                                    Taildrop var15 = INSTANCE;

                                    Object var16;
                                    try {
                                       int $i$a$_runCatching_Taildrop$migrateLegacyInbox$1$ok$1_3_1063_2 = 0;
                                       Intrinsics.checkNotNull(f_2);
                                       FilesKt.copyTo(f_2, to_2, false, 0);
                                       f_2.delete();
                                       var16 = KotlinResult.ok(true);
                                    } catch (Throwable var19) {
                                       var16 = KotlinResult.ok(ResultKt.createFailure(var19));
                                    }

                                    var16 = false;
                                    if (!(Boolean)(KotlinResult.isFailure(var16) ? var16 : var16)) {
                                       var26 = false;
                                       break label50;
                                    }
                                 }

                                 var26 = true;
                              }

                              boolean ok_2 = (Boolean)var26;
                              if (ok_2) {
                                 moved++;
                              }
                           }
                        }
                     }
                  }
               }

               FilesKt.deleteRecursively(legacy);
               Log.i("Taildrop", "legacy taildrop folder migrated: " + moved + " file(s)");
            }
         }
      }
   }

   @Nullable
   public final String firstTaildropDirectory$app_debug(@NotNull String configJson) {
      Intrinsics.checkNotNullParameter(configJson, "configJson");
      Taildrop var2 = this;

      Object $this$firstTaildropDirectory_u24lambda_u240_1;
      try {
         $this$firstTaildropDirectory_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_Taildrop$firstTaildropDirectory$1_1_1075_0 = 0;
         JSONArray var10000 = new JSONObject(configJson).optJSONArray("endpoints");
         if (var10000 == null) {
            return null;
         }

         JSONArray eps_1 = var10000;
         int i_1 = 0;

         for (int var7 = eps_1.length(); i_1 < var7; i_1++) {
            JSONObject var14 = eps_1.optJSONObject(i_1);
            if (var14 != null) {
               JSONObject ep_1 = var14;
               if (Intrinsics.areEqual(ep_1.optString("type"), "tailscale")) {
                  String var9 = ep_1.optString("taildrop_directory");
                  int $i$a$_takeIf_Taildrop$firstTaildropDirectory$1$1_2_1080_1 = 0;
                  Intrinsics.checkNotNull(var9);
                  return var9.length() > 0 ? var9 : null;
               }
            }
         }

         $this$firstTaildropDirectory_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(null);
      } catch (Throwable var12) {
         $this$firstTaildropDirectory_u24lambda_u240_1 = (Taildrop)KotlinResult.ok(ResultKt.createFailure(var12));
      }

      return (String)(KotlinResult.isFailure($this$firstTaildropDirectory_u24lambda_u240_1) ? null : $this$firstTaildropDirectory_u24lambda_u240_1);
   }

   private final File freeName(File dir, String name) {
      File f = new File(dir, name);
      if (!f.exists()) {
         return f;
      } else {
         int dot = StringsKt.lastIndexOf(name, '.', 0, false);
         String var10000;
         if (dot > 0) {
            var10000 = name.substring(0, dot);
            Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
         } else {
            var10000 = name;
         }

         String base = var10000;
         if (dot > 0) {
            var10000 = name.substring(dot);
            Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
         } else {
            var10000 = "";
         }

         String ext = var10000;

         for (int n = 1; f.exists(); n++) {
            f = new File(dir, base + " (" + n + ")" + ext);
         }

         return f;
      }
   }

   private static final void runSend$done(Taildrop.SendDone $onDone, String status, String error) {
      Taildrop var3 = INSTANCE;

      try {
         int $i$a$_runCatching_Taildrop$runSend$done$1_1_197_0 = 0;
         Unit var10000;
         if ($onDone != null) {
            $onDone.onDone(status, error);
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         Object var7 = KotlinResult.ok(var10000);
      } catch (Throwable var6) {
         Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
      }
   }

   private static final Unit onCoreNotification$lambda$0(Context $app, Taildrop.CoreNote $note, int $id, Taildrop.NoteText $text, String $openTag) {
      Taildrop var10000 = INSTANCE;
      Intrinsics.checkNotNull($app);
      if (!var10000.processServiceCandidate($app, ((Taildrop.CoreNote.Received)$note).getTag(), ((Taildrop.CoreNote.Received)$note).getName())) {
         INSTANCE.deliverReceived($app, $id, $note, $text, $openTag);
      }

      return Unit.INSTANCE;
   }

   private static final Unit deliverReceived$lambda$0(Context $app, int $id, Taildrop.CoreNote $note, Taildrop.NoteText $text) {
      INSTANCE.saveFromNotification$app_debug($app, $id, (Taildrop.CoreNote.Received)$note, $text);
      return Unit.INSTANCE;
   }

   static {
      KeySetView var10000 = ConcurrentHashMap.newKeySet();
      Intrinsics.checkNotNullExpressionValue(var10000, "newKeySet(...)");
      inFlight = var10000;
   }

      public abstract static sealed class CoreNote permits Taildrop.CoreNote.Received, Taildrop.CoreNote.Receiving {
      private CoreNote() {
      }

      @NotNull
      public abstract String getTag();

      // $VF: synthetic method
      public CoreNote(DefaultConstructorMarker $constructor_marker) {

this();

      }

            public static final class Received extends Taildrop.CoreNote {
         @NotNull
         private final String tag;
         @NotNull
         private final String name;

         public Received(@NotNull String tag, @NotNull String name) {

super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");

            this.tag = tag;
            this.name = name;
         }

         @NotNull
         @Override
         public String getTag() {
            return this.tag;
         }

         @NotNull
         public final String getName() {
            return this.name;
         }

         @NotNull
         public final String component1() {
            return this.tag;
         }

         @NotNull
         public final String component2() {
            return this.name;
         }

         @NotNull
         public final Taildrop.CoreNote.Received copy(@NotNull String tag, @NotNull String name) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Taildrop.CoreNote.Received(tag, name);
         }

         // $VF: synthetic method
         public static Taildrop.CoreNote.Received copy$default(Taildrop.CoreNote.Received var0, String var1, String var2, int var3, Object var4) {
            if ((var3 & 1) != 0) {
               var1 = var0.tag;
            }

            if ((var3 & 2) != 0) {
               var2 = var0.name;
            }

            return var0.copy(var1, var2);
         }

         @NotNull
         @Override
         public String toString() {
            return "Received(tag=" + this.tag + ", name=" + this.name + ")";
         }

         @Override
         public int hashCode() {
            int result = this.tag.hashCode();
            return result * 31 + this.name.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof Taildrop.CoreNote.Received var2)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.tag, var2.tag) ? false : Intrinsics.areEqual(this.name, var2.name);
            }
         }
      }

            public static final class Receiving extends Taildrop.CoreNote {
         @NotNull
         private final String tag;
         @NotNull
         private final String senderId;
         @NotNull
         private final String name;

         public Receiving(@NotNull String tag, @NotNull String senderId, @NotNull String name) {

super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(name, "name");

            this.tag = tag;
            this.senderId = senderId;
            this.name = name;
         }

         @NotNull
         @Override
         public String getTag() {
            return this.tag;
         }

         @NotNull
         public final String getSenderId() {
            return this.senderId;
         }

         @NotNull
         public final String getName() {
            return this.name;
         }

         @NotNull
         public final String component1() {
            return this.tag;
         }

         @NotNull
         public final String component2() {
            return this.senderId;
         }

         @NotNull
         public final String component3() {
            return this.name;
         }

         @NotNull
         public final Taildrop.CoreNote.Receiving copy(@NotNull String tag, @NotNull String senderId, @NotNull String name) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Taildrop.CoreNote.Receiving(tag, senderId, name);
         }

         // $VF: synthetic method
         public static Taildrop.CoreNote.Receiving copy$default(Taildrop.CoreNote.Receiving var0, String var1, String var2, String var3, int var4, Object var5) {
            if ((var4 & 1) != 0) {
               var1 = var0.tag;
            }

            if ((var4 & 2) != 0) {
               var2 = var0.senderId;
            }

            if ((var4 & 4) != 0) {
               var3 = var0.name;
            }

            return var0.copy(var1, var2, var3);
         }

         @NotNull
         @Override
         public String toString() {
            return "Receiving(tag=" + this.tag + ", senderId=" + this.senderId + ", name=" + this.name + ")";
         }

         @Override
         public int hashCode() {
            int result = this.tag.hashCode();
            result = result * 31 + this.senderId.hashCode();
            return result * 31 + this.name.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof Taildrop.CoreNote.Receiving var2)) {
               return false;
            } else if (!Intrinsics.areEqual(this.tag, var2.tag)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.senderId, var2.senderId) ? false : Intrinsics.areEqual(this.name, var2.name);
            }
         }
      }
   }

      public static final class Item {
      @NotNull
      private final String name;
      private final long size;
      @NotNull
      private final InputStream stream;

      public Item(@NotNull String name, long size, @NotNull InputStream stream) {

super();
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(stream, "stream");

         this.name = name;
         this.size = size;
         this.stream = stream;
      }

      @NotNull
      public final String getName() {
         return this.name;
      }

      public final long getSize() {
         return this.size;
      }

      @NotNull
      public final InputStream getStream() {
         return this.stream;
      }
   }

      public static final class NoteText {
      @NotNull
      private final String title;
      @NotNull
      private final String body;
      @NotNull
      private final String subtitle;

      public NoteText(@NotNull String title, @NotNull String body, @NotNull String subtitle) {

super();
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(body, "body");
         Intrinsics.checkNotNullParameter(subtitle, "subtitle");

         this.title = title;
         this.body = body;
         this.subtitle = subtitle;
      }

      @NotNull
      public final String getTitle() {
         return this.title;
      }

      @NotNull
      public final String getBody() {
         return this.body;
      }

      @NotNull
      public final String getSubtitle() {
         return this.subtitle;
      }
   }

      public interface SendDone {
      void onDone(@NotNull String var1, @Nullable String var2);
   }

      private static final class SendJob {
      @Nullable
      private volatile TaildropSendSession session;
      private volatile boolean cancelled;

      public SendJob() {
      }

      @Nullable
      public final TaildropSendSession getSession() {
         return this.session;
      }

      public final void setSession(@Nullable TaildropSendSession var1) {
         this.session = var1;
      }

      public final boolean getCancelled() {
         return this.cancelled;
      }

      public final void setCancelled(boolean var1) {
         this.cancelled = var1;
      }
   }

      @SourceDebugExtension({"SMAP\nTaildrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Taildrop.kt\ncom/leadaxe/lxbox/vpn/Taildrop$SendNotifier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1143:1\n1#2:1144\n*E\n"})
   private static final class SendNotifier {
      @NotNull
      private final Context ctx;
      private final int id;
      @NotNull
      private final String peerName;
      private final int count;
      private final long total;
      private final boolean quiet;
      private long lastAt;

      public SendNotifier(@NotNull Context ctx, int id, @NotNull String peerName, int count, long total, boolean quiet) {

super();
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intrinsics.checkNotNullParameter(peerName, "peerName");

         this.ctx = ctx;
         this.id = id;
         this.peerName = peerName;
         this.count = count;
         this.total = total;
         this.quiet = quiet;
      }

      public final synchronized void progress(int filesDone, long sentBytes, boolean force) {
         long now = SystemClock.elapsedRealtime();
         if (force || now - this.lastAt >= 500L) {
            this.lastAt = now;
            Taildrop.INSTANCE.ensureChannel(this.ctx);
            PendingIntent cancel = PendingIntent.getBroadcast(
               this.ctx,
               this.id,
               new Intent(this.ctx, TaildropCancelReceiver.class).setAction("com.leadaxe.lxbox.taildrop.CANCEL_SEND").putExtra("send_id", this.id),
               201326592
            );
            Builder var10000 = new Builder(this.ctx, "lxbox-taildrop").setSmallIcon(17301640);
            L10n var10001 = L10n.INSTANCE;
            Context var10002 = this.ctx;
            int var10003 = string.taildrop_sending_title;
            Object[] var10 = new Object[]{this.peerName};
            var10000 = var10000.setContentTitle(var10001.str(var10002, var10003, var10))
               .setOngoing(true)
               .setOnlyAlertOnce(true)
               .setCategory("progress")
               .addAction(0, L10n.INSTANCE.str(this.ctx, string.taildrop_cancel), cancel);
            Intrinsics.checkNotNullExpressionValue(var10000, "addAction(...)");
            Builder b = var10000;
            if (this.count > 1) {
               var10001 = L10n.INSTANCE;
               var10002 = this.ctx;
               var10003 = string.taildrop_files_progress;
               Object[] pct = new Object[]{RangesKt.coerceAtMost(filesDone, this.count - 1) + 1, this.count};
               b.setContentText(var10001.str(var10002, var10003, pct));
            }

            if (this.total > 0L) {
               int pct = (int)(RangesKt.coerceAtMost(sentBytes, this.total) * 100 / this.total);
               b.setProgress(100, pct, false);
               b.setSubText(pct + "%");
            } else {
               b.setProgress(0, 0, true);
            }

            this.notify(b);
         }
      }

      // $VF: synthetic method
      public static void progress$default(Taildrop.SendNotifier var0, int var1, long var2, boolean var4, int var5, Object var6) {
         if ((var5 & 4) != 0) {
            var4 = false;
         }

         var0.progress(var1, var2, var4);
      }

      public final synchronized void sent() {
         this.lastAt = Long.MAX_VALUE;
         Taildrop.INSTANCE.ensureChannel(this.ctx);
         Builder var10001 = new Builder(this.ctx, "lxbox-taildrop").setSmallIcon(17301641);
         L10n var10002 = L10n.INSTANCE;
         Context var10003 = this.ctx;
         int var10004 = string.taildrop_sent_title;
         Object[] var1 = new Object[]{this.peerName};
         var10001 = var10001.setContentTitle(var10002.str(var10003, var10004, var1)).setAutoCancel(true);
         Intrinsics.checkNotNullExpressionValue(var10001, "setAutoCancel(...)");
         this.notify(var10001);
      }

      public final synchronized void failed(@NotNull String reason) {
         Intrinsics.checkNotNullParameter(reason, "reason");
         this.lastAt = Long.MAX_VALUE;
         Taildrop.INSTANCE.ensureChannel(this.ctx);
         Builder var10001 = new Builder(this.ctx, "lxbox-taildrop").setSmallIcon(17301624);
         L10n var10002 = L10n.INSTANCE;
         Context var10003 = this.ctx;
         int var10004 = string.taildrop_failed_title;
         Object[] var2 = new Object[]{this.peerName};
         var10001 = var10001.setContentTitle(var10002.str(var10003, var10004, var2))
            .setContentText(reason)
            .setStyle((Style)new BigTextStyle().bigText(reason))
            .setAutoCancel(true);
         Intrinsics.checkNotNullExpressionValue(var10001, "setAutoCancel(...)");
         this.notify(var10001);
      }

      public final synchronized void cancel() {
         this.lastAt = Long.MAX_VALUE;
         Taildrop.SendNotifier var1 = this;

         try {
            SendNotifier $this$cancel_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_Taildrop$SendNotifier$cancel$1_1_428_0 = 0;
            Taildrop.INSTANCE.notificationManager($this$cancel_u24lambda_u240_1.ctx).cancel($this$cancel_u24lambda_u240_1.id);
            $this$cancel_u24lambda_u240_1 = (Taildrop.SendNotifier)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }
      }

      private final void notify(Builder b) {
         if (!this.quiet) {
            Taildrop.SendNotifier var2 = this;

            Object $this$notify_u24lambda_u240_1;
            try {
               $this$notify_u24lambda_u240_1 = var2;
               int $i$a$_runCatching_Taildrop$SendNotifier$notify$1_1_433_0 = 0;
               Taildrop.INSTANCE.notificationManager($this$notify_u24lambda_u240_1.ctx).notify($this$notify_u24lambda_u240_1.id, b.build());
               $this$notify_u24lambda_u240_1 = (Taildrop.SendNotifier)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var6) {
               $this$notify_u24lambda_u240_1 = (Taildrop.SendNotifier)KotlinResult.ok(ResultKt.createFailure(var6));
            }

            Throwable var10000 = KotlinResult.exceptionOrNull($this$notify_u24lambda_u240_1);
            if (var10000 != null) {
               $this$notify_u24lambda_u240_1 = var10000;
               int $i$a$_onFailure_Taildrop$SendNotifier$notify$2_3_434_0 = 0;
               Log.w("Taildrop", "notify failed: " + $this$notify_u24lambda_u240_1.getClass().getSimpleName());
            }
         }
      }
   }
}
