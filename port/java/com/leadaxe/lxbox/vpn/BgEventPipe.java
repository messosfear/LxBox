package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.os.ParcelFileDescriptor;
import android.os.ParcelFileDescriptor.AutoCloseOutputStream;
import android.util.Log;
import io.flutter.plugin.common.EventChannel.EventSink;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgEventPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgEventPipe.kt\ncom/leadaxe/lxbox/vpn/BgEventPipe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n245#1,13:346\n245#1,13:359\n245#1,13:372\n245#1,13:385\n245#1,13:398\n245#1,13:411\n1#2:345\n*S KotlinDebug\n*F\n+ 1 BgEventPipe.kt\ncom/leadaxe/lxbox/vpn/BgEventPipe\n*L\n186#1:346,13\n225#1:359,13\n229#1:372,13\n232#1:385,13\n237#1:398,13\n241#1:411,13\n*E\n"})
public final class BgEventPipe {
   @NotNull
   public static final BgEventPipe INSTANCE = new BgEventPipe();
   @NotNull
   private static final String TAG = "BgEventPipe";
   @NotNull
   public static final String STREAM_LOG = "lxbox/coreLog";
   @Nullable
   private static volatile BgEventPipe.Session session;
   private static volatile boolean logListening;
   @NotNull
   private static final AtomicLong drops = new AtomicLong(0L);

   private BgEventPipe() {
   }

   public final boolean getConnected() {
      return session != null;
   }

   public final boolean getHasPendingReplies() {
      if (session == null) {
         return false;
      } else {
         BgEventPipe.Session s = session;
         s.getLock().lock();

         boolean var2;
         try {
            var2 = !s.getClosed() && (s.getQueues().getHasReliable() || s.getWritingKept());
         } finally {
            s.getLock().unlock();
         }

         return var2;
      }
   }

   public final void drain(long maxMs) {
      long deadline = System.nanoTime() + maxMs * 1000000L;

      while (System.nanoTime() < deadline) {
         if (session == null) {
            return;
         }

         BgEventPipe.Session s = session;
         s.getLock().lock();

         boolean var7;
         try {
            var7 = s.getClosed() || s.getQueues().isEmpty() && !s.getWriting();
         } finally {
            s.getLock().unlock();
         }

         if (var7) {
            return;
         }

         BgEventPipe var14 = this;

         try {
            BgEventPipe $this$drain_u24lambda_u240_1 = var14;
            int $i$a$_runCatching_BgEventPipe$drain$1_1_176_0 = 0;
            Thread.sleep(10L);
            $this$drain_u24lambda_u240_1 = (BgEventPipe)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var12) {
            Object var8 = KotlinResult.ok(ResultKt.createFailure(var12));
         }
      }
   }

   public final boolean getLogActive() {
      return logListening && session != null;
   }

   public final void setLogListening(boolean on) {
      logListening = on;
      if (!on) {
         String what_1 = "forget log";
         int $i$f$put_1_186 = 0;
         if (session != null) {
            BgEventPipe.Session s_1 = session;
            s_1.getLock().lock();

            try {
               if (s_1.getClosed()) {
                  boolean var6 = false;
               } else {
                  int $i$a$_put_BgEventPipe$setLogListening$1_2_350_0 = 0;
                  s_1.getQueues().forget("lxbox/coreLog");
                  s_1.getReady().signal();
               }
            } catch (Throwable var11) {
               Log.w("BgEventPipe", "offer(" + what_1 + ") failed: " + var11.getClass().getSimpleName());
               boolean var7 = false;
            } finally {
               s_1.getLock().unlock();
            }
         }
      }
   }

   public final synchronized void attach(@Nullable ParcelFileDescriptor writeEnd) {
      this.close();
      if (writeEnd != null) {
         ParcelFileDescriptor pfd = writeEnd;
         BgEventPipe s = this;

         Object $this$attach_u24lambda_u240_1;
         try {
            $this$attach_u24lambda_u240_1 = s;
            int $i$a$_runCatching_BgEventPipe$attach$own$1_1_195_0 = 0;
            $this$attach_u24lambda_u240_1 = (BgEventPipe)KotlinResult.ok(pfd.dup());
         } catch (Throwable var9) {
            $this$attach_u24lambda_u240_1 = (BgEventPipe)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         ParcelFileDescriptor own = (ParcelFileDescriptor)(KotlinResult.isFailure($this$attach_u24lambda_u240_1) ? null : $this$attach_u24lambda_u240_1);
         s = this;

         try {
            $this$attach_u24lambda_u240_1 = s;
            int $i$a$_runCatching_BgEventPipe$attach$1_2_196_0 = 0;
            pfd.close();
            $this$attach_u24lambda_u240_1 = (BgEventPipe)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            $this$attach_u24lambda_u240_1 = (BgEventPipe)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         if (own != null) {
            $this$attach_u24lambda_u240_1 = (OutputStream)(new AutoCloseOutputStream(own));
            int var19 = 65536;
            BgEventPipe.Session sx = new BgEventPipe.Session(
               new DataOutputStream(
                  $this$attach_u24lambda_u240_1 instanceof BufferedOutputStream
                     ? (BufferedOutputStream)$this$attach_u24lambda_u240_1
                     : new BufferedOutputStream((OutputStream)$this$attach_u24lambda_u240_1, var19)
               )
            );
            session = sx;
            $this$attach_u24lambda_u240_1 = new Thread((p0) -> BgEventPipe.attach$lambda$2(p0), "lxbox-event-pipe");
            int $i$a$_apply_BgEventPipe$attach$3_3_202_0 = 0;
            $this$attach_u24lambda_u240_1.setDaemon(true);
            $this$attach_u24lambda_u240_1.start();
         }
      }
   }

   public final synchronized void close() {
      if (session != null) {
         BgEventPipe.Session s = session;
         session = null;
         logListening = false;
         s.getLock().lock();

         try {
            s.setClosed(true);
            s.getReady().signalAll();
         } finally {
            s.getLock().unlock();
         }
      }
   }

   public final void logLine(@NotNull String line) {
      Intrinsics.checkNotNullParameter(line, "line");
      if (logListening) {
         String what_1 = "log";
         int $i$f$put_1_225 = 0;
         if (session != null) {
            BgEventPipe.Session s_1 = session;
            s_1.getLock().lock();

            try {
               if (s_1.getClosed()) {
                  boolean var6 = false;
               } else {
                  int $i$a$_put_BgEventPipe$logLine$1_2_363_0 = 0;
                  s_1.getQueues().log(line);
                  s_1.getReady().signal();
               }
            } catch (Throwable var11) {
               Log.w("BgEventPipe", "offer(" + what_1 + ") failed: " + var11.getClass().getSimpleName());
               boolean var7 = false;
            } finally {
               s_1.getLock().unlock();
            }
         }
      }
   }

   public final boolean latest(@NotNull String stream, @Nullable Object value) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      String what_1 = stream;
      int $i$f$put_1_229 = 0;
      boolean var10000;
      if (session == null) {
         var10000 = false;
      } else {
         BgEventPipe.Session s_1 = session;
         s_1.getLock().lock();

         boolean var8;
         label66: {
            boolean var7;
            try {
               if (!s_1.getClosed()) {
                  int $i$a$_put_BgEventPipe$latest$1_2_376_0 = 0;
                  s_1.getQueues().latest(stream, value);
                  s_1.getReady().signal();
                  return true;
               }

               var7 = false;
            } catch (Throwable var12) {
               Log.w("BgEventPipe", "offer(" + what_1 + ") failed: " + var12.getClass().getSimpleName());
               var8 = false;
               break label66;
            } finally {
               s_1.getLock().unlock();
            }

            return var7;
         }

         var10000 = var8;
      }

      return var10000;
   }

   public final boolean event(@NotNull String stream, @Nullable Object value) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      String what_1 = stream;
      int $i$f$put_1_232 = 0;
      boolean var10000;
      if (session == null) {
         var10000 = false;
      } else {
         BgEventPipe.Session s_1 = session;
         s_1.getLock().lock();

         boolean var8;
         label66: {
            boolean var7;
            try {
               if (!s_1.getClosed()) {
                  int $i$a$_put_BgEventPipe$event$1_2_389_0 = 0;
                  s_1.getQueues().event(stream, value);
                  s_1.getReady().signal();
                  return true;
               }

               var7 = false;
            } catch (Throwable var12) {
               Log.w("BgEventPipe", "offer(" + what_1 + ") failed: " + var12.getClass().getSimpleName());
               var8 = false;
               break label66;
            } finally {
               s_1.getLock().unlock();
            }

            return var7;
         }

         var10000 = var8;
      }

      return var10000;
   }

   public final boolean reliable(@NotNull String stream, @Nullable Object value) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      String what_1 = stream;
      int $i$f$put_1_237 = 0;
      boolean var10000;
      if (session == null) {
         var10000 = false;
      } else {
         BgEventPipe.Session s_1 = session;
         s_1.getLock().lock();

         boolean var8;
         label66: {
            boolean var7;
            try {
               if (!s_1.getClosed()) {
                  int $i$a$_put_BgEventPipe$reliable$1_2_402_0 = 0;
                  s_1.getQueues().reliable(stream, value);
                  s_1.getReady().signal();
                  return true;
               }

               var7 = false;
            } catch (Throwable var12) {
               Log.w("BgEventPipe", "offer(" + what_1 + ") failed: " + var12.getClass().getSimpleName());
               var8 = false;
               break label66;
            } finally {
               s_1.getLock().unlock();
            }

            return var7;
         }

         var10000 = var8;
      }

      return var10000;
   }

   public final void forget(@NotNull String stream) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      String what_1 = stream;
      int $i$f$put_1_241 = 0;
      if (session != null) {
         BgEventPipe.Session s_1 = session;
         s_1.getLock().lock();

         try {
            if (s_1.getClosed()) {
               boolean var6 = false;
            } else {
               int $i$a$_put_BgEventPipe$forget$1_2_415_0 = 0;
               s_1.getQueues().forget(stream);
               s_1.getReady().signal();
            }
         } catch (Throwable var11) {
            Log.w("BgEventPipe", "offer(" + what_1 + ") failed: " + var11.getClass().getSimpleName());
            boolean var7 = false;
         } finally {
            s_1.getLock().unlock();
         }
      }
   }

   private final boolean put(String what, Function1<? super BgEventPipe.Session, Unit> block) {
      int $i$f$put = 0;
      if (session == null) {
         return false;
      } else {
         BgEventPipe.Session s = session;
         s.getLock().lock();

         boolean t;
         try {
            if (!s.getClosed()) {
               block.invoke(s);
               s.getReady().signal();
               return true;
            }

            t = false;
         } catch (Throwable var9) {
            Log.w("BgEventPipe", "offer(" + what + ") failed: " + var9.getClass().getSimpleName());
            return false;
         } finally {
            InlineMarker.finallyStart(1);
            s.getLock().unlock();
            InlineMarker.finallyEnd(1);
         }

         return t;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void pump(BgEventPipe.Session s) {
      boolean var18 = false /* VF: Semaphore variable */;

      label314: {
         try {
            var18 = true;

            while (true) {
               Pair frame = null;
               s.getLock().lock();

               try {
                  Pair next;
                  for (next = s.getQueues().next(); next == null && !s.getClosed(); next = s.getQueues().next()) {
                     s.getReady().await();
                  }

                  if (s.getClosed()) {
                     break;
                  }

                  Intrinsics.checkNotNull(next);
                  frame = next;
                  s.setWriting(true);
                  s.setWritingKept(StringsKt.startsWith((String)next.getFirst(), "!", false));
               } finally {
                  s.getLock().unlock();
               }

               String var40 = (String)frame.component1();
               Object var45 = frame.component2();

               byte[] var56;
               try {
                  var56 = StringsKt.startsWith(var40, "!", false)
                     ? BgCodec.INSTANCE.encode(var45)
                     : BgCodec.INSTANCE.encodeEventEnvelope(var45);
               } catch (Throwable var32) {
                  Log.w("BgEventPipe", "frame(" + var40 + ") cannot be encoded: " + var32.getMessage());
                  var56 = this.unencodable$app_debug(var40, var45, var32);
               }

               if (var56 != null) {
                  EventFrames.INSTANCE.write(s.getOut(), var40, var56);
                  s.getOut().flush();
               }

               s.getLock().lock();
               s.setWriting(false);
               s.setWritingKept(false);
               s.getLock().unlock();
            }

            var18 = false;
            break label314;
         } catch (Throwable var37) {
            Log.d("BgEventPipe", "event pipe closed: " + var37.getClass().getSimpleName());
            var18 = false;
         } finally {
            if (var18) {
               try {
                  int $i$a$_runCatching_BgEventPipe$pump$1_5_304_0 = 0;
                  s.getOut().close();
                  Object var51 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var29) {
                  Object var5 = KotlinResult.ok(ResultKt.createFailure(var29));
               }

               synchronized (this) {
                  int $i$a$_synchronized_BgEventPipe$pump$2_6_305_0 = 0;
                  if (session == s) {
                     session = null;
                     logListening = false;
                  }

                  Unit var53 = Unit.INSTANCE;
               }

               drops.addAndGet(s.getQueues().getDropped());
            }
         }

         try {
            int $i$a$_runCatching_BgEventPipe$pump$1_3_304_0 = 0;
            s.getOut().close();
            Object var42 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var30) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var30));
         }

         synchronized (this) {
            int $i$a$_synchronized_BgEventPipe$pump$2_4_305_0 = 0;
            if (session == s) {
               session = null;
               logListening = false;
            }

            Unit var44 = Unit.INSTANCE;
         }

         drops.addAndGet(s.getQueues().getDropped());
         return;
      }

      BgEventPipe var41 = this;

      try {
         Object $this$pump_u24lambda_u240_1 = var41;
         int $i$a$_runCatching_BgEventPipe$pump$1_1_304_0 = 0;
         s.getOut().close();
         $this$pump_u24lambda_u240_1 = (BgEventPipe)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var31) {
         Object var46 = KotlinResult.ok(ResultKt.createFailure(var31));
      }

      synchronized (this) {
         int $i$a$_synchronized_BgEventPipe$pump$2_2_305_0 = 0;
         if (session == s) {
            session = null;
            logListening = false;
         }

         Unit var50 = Unit.INSTANCE;
      }

      drops.addAndGet(s.getQueues().getDropped());
   }

   @Nullable
   public final byte[] unencodable$app_debug(@NotNull String stream, @Nullable Object value, @NotNull Throwable cause) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      Intrinsics.checkNotNullParameter(cause, "cause");
      if (!Intrinsics.areEqual(stream, "!reply")) {
         return null;
      } else {
         Object var6 = (value instanceof Map ? (Map)value : null) != null ? (value instanceof Map ? (Map)value : null).get("id") : null;
         Number var10000 = var6 instanceof Number ? (Number)var6 : null;
         if ((var6 instanceof Number ? (Number)var6 : null) == null) {
            return null;
         } else {
            Number id = var10000;
            BgCodec var7 = BgCodec.INSTANCE;
            Pair[] var5 = new Pair[]{
               TuplesKt.to("id", id.longValue()), TuplesKt.to("ec", "BG_CALL_FAILED"), TuplesKt.to("em", "reply cannot be encoded: " + cause.getMessage())
            };
            return var7.encode(MapsKt.mapOf(var5));
         }
      }
   }

   private static final void attach$lambda$2(BgEventPipe.Session $s) {
      INSTANCE.pump($s);
   }

      private static final class Session {
      @NotNull
      private final DataOutputStream out;
      @NotNull
      private final ReentrantLock lock;
      private final Condition ready;
      @NotNull
      private final PipeQueues queues;
      private boolean closed;
      private boolean writing;
      private boolean writingKept;

      public Session(@NotNull DataOutputStream out) {

super();
         Intrinsics.checkNotNullParameter(out, "out");

         this.out = out;
         this.lock = new ReentrantLock();
         this.ready = this.lock.newCondition();
         this.queues = new PipeQueues(0, 0, 0, 7, null);
      }

      @NotNull
      public final DataOutputStream getOut() {
         return this.out;
      }

      @NotNull
      public final ReentrantLock getLock() {
         return this.lock;
      }

      public final Condition getReady() {
         return this.ready;
      }

      @NotNull
      public final PipeQueues getQueues() {
         return this.queues;
      }

      public final boolean getClosed() {
         return this.closed;
      }

      public final void setClosed(boolean var1) {
         this.closed = var1;
      }

      public final boolean getWriting() {
         return this.writing;
      }

      public final void setWriting(boolean var1) {
         this.writing = var1;
      }

      public final boolean getWritingKept() {
         return this.writingKept;
      }

      public final void setWritingKept(boolean var1) {
         this.writingKept = var1;
      }
   }

      public static final class Sink implements EventSink {
      @NotNull
      private final String stream;
      private final boolean coalesce;

      public Sink(@NotNull String stream, boolean coalesce) {

super();
         Intrinsics.checkNotNullParameter(stream, "stream");

         this.stream = stream;
         this.coalesce = coalesce;
      }

      public void success(@Nullable Object event) {
         if (this.coalesce) {
            BgEventPipe.INSTANCE.latest(this.stream, event);
         } else {
            BgEventPipe.INSTANCE.event(this.stream, event);
         }
      }

      public void error(@Nullable String errorCode, @Nullable String errorMessage, @Nullable Object errorDetails) {
      }

      public void endOfStream() {
      }
   }
}
