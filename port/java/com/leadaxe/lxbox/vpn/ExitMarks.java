package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nExitMarks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExitMarks.kt\ncom/leadaxe/lxbox/vpn/ExitMarks\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,179:1\n1#2:180\n1586#3:181\n1661#3,3:182\n777#3:185\n873#3,2:186\n777#3:188\n873#3,2:189\n1586#3:191\n1661#3,3:192\n1586#3:195\n1661#3,3:196\n777#3:199\n873#3,2:200\n1068#3:202\n1586#3:203\n1661#3,2:204\n1663#3:212\n776#4,2:206\n793#4,4:208\n*S KotlinDebug\n*F\n+ 1 ExitMarks.kt\ncom/leadaxe/lxbox/vpn/ExitMarks\n*L\n77#1:181\n77#1:182,3\n107#1:185\n107#1:186,2\n108#1:188\n108#1:189,2\n109#1:191\n109#1:192,3\n124#1:195\n124#1:196,3\n132#1:199\n132#1:200,2\n133#1:202\n154#1:203\n154#1:204,2\n154#1:212\n155#1:206,2\n155#1:208,4\n*E\n"})
public final class ExitMarks {
   @NotNull
   public static final ExitMarks INSTANCE = new ExitMarks();
   @NotNull
   private static final String TAG = "ExitMarks";
   @NotNull
   public static final String SELF_PREFIX = "self:";
   @NotNull
   private static final String JOURNAL_FILE = "bg_exit_journal.json";
   public static final int JOURNAL_SIZE = 20;
   public static final int SYSTEM_MAX = 16;
   @NotNull
   public static final String UI_WINDOW_CLOSED = "self:ui-window-closed";
   @NotNull
   public static final String UI_QUIT = "self:ui-quit";

   private ExitMarks() {
   }

   @NotNull
   public final String bg(@NotNull String reason) {
      Intrinsics.checkNotNullParameter(reason, "reason");
      String var10000;
      if (Intrinsics.areEqual(reason, "idle")) {
         var10000 = "idle";
      } else if (Intrinsics.areEqual(reason, "quitApp")) {
         var10000 = "quit";
      } else if (StringsKt.startsWith(reason, "drop the core", false)) {
         var10000 = "recycle-core";
      } else {
         var10000 = reason.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
         CharSequence var3 = var10000;
         Regex var4 = new Regex("[^a-z0-9]+");
         String var5 = "-";
         var10000 = var4.replace(var3, var5);
         char[] var6 = new char[]{'-'};
         var10000 = StringsKt.take(StringsKt.trim(var10000, var6), 40);
      }

      String label = var10000;
      return "self:bg-" + label;
   }

   public final void mark(@NotNull Context ctx, @NotNull String label) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(label, "label");
      if (VERSION.SDK_INT >= 30) {
         ExitMarks var3 = this;

         Object $this$mark_u24lambda_u240_1;
         try {
            $this$mark_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_ExitMarks$mark$1_1_49_0 = 0;
            Object var10000 = ctx.getSystemService("activity");
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager am_1 = (ActivityManager)var10000;
            byte[] var10001 = label.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(var10001, "getBytes(...)");
            var10001 = Arrays.copyOf(var10001, Math.min(label.length(), 128));
            Intrinsics.checkNotNullExpressionValue(var10001, "copyOf(...)");
            am_1.setProcessStateSummary(var10001);
            $this$mark_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var7) {
            $this$mark_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(ResultKt.createFailure(var7));
         }

         Throwable var11 = KotlinResult.exceptionOrNull($this$mark_u24lambda_u240_1);
         if (var11 != null) {
            $this$mark_u24lambda_u240_1 = var11;
            int $i$a$_onFailure_ExitMarks$mark$2_3_52_0 = 0;
            Log.w("ExitMarks", "setProcessStateSummary failed: " + ((Throwable)$this$mark_u24lambda_u240_1).getMessage());
         }
      }
   }

   @RequiresApi(30)
   private final List<ApplicationExitInfo> readSystem(Context ctx) {
      if (VERSION.SDK_INT < 30) {
         return CollectionsKt.emptyList();
      } else {
         Object $this$readSystem_u24lambda_u240_1 = (ExitMarks)ctx.getSystemService("activity");
         ActivityManager var10000 = $this$readSystem_u24lambda_u240_1 instanceof ActivityManager ? (ActivityManager)$this$readSystem_u24lambda_u240_1 : null;
         if (($this$readSystem_u24lambda_u240_1 instanceof ActivityManager ? (ActivityManager)$this$readSystem_u24lambda_u240_1 : null) == null) {
            return CollectionsKt.emptyList();
         } else {
            ActivityManager am = var10000;
            ExitMarks var3 = this;

            try {
               $this$readSystem_u24lambda_u240_1 = var3;
               int $i$a$_runCatching_ExitMarks$readSystem$1_1_60_0 = 0;
               $this$readSystem_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(am.getHistoricalProcessExitReasons(ctx.getPackageName(), 0, 16));
            } catch (Throwable var6) {
               $this$readSystem_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(ResultKt.createFailure(var6));
            }

            Throwable var11 = KotlinResult.exceptionOrNull($this$readSystem_u24lambda_u240_1);
            if (var11 == null) {
               var10000 = (ActivityManager)$this$readSystem_u24lambda_u240_1;
            } else {
               $this$readSystem_u24lambda_u240_1 = var11;
               int $i$a$_getOrElse_ExitMarks$readSystem$2_2_62_0 = 0;
               Log.w("ExitMarks", "getHistoricalProcessExitReasons failed: " + ((Throwable)$this$readSystem_u24lambda_u240_1).getMessage());
               var10000 = CollectionsKt.emptyList();
            }

            return (List<ApplicationExitInfo>)var10000;
         }
      }
   }

   @RequiresApi(30)
   private final String summaryOf(ApplicationExitInfo info) {
      byte[] var2 = info.getProcessStateSummary();
      if (var2 != null) {
         int $i$a$_takeIf_ExitMarks$summaryOf$1_1_70_0 = 0;
         byte[] var3 = var2.length != 0 ? var2 : null;
         if (var3 != null) {
            return new String(var3, Charsets.US_ASCII);
         }
      }

      return null;
   }

   @NotNull
   public final List<Map<String, Object>> readExitInfo(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (VERSION.SDK_INT < 30) {
         return CollectionsKt.emptyList();
      } else {
         Iterable $this$map_1 = this.readSystem(ctx);
         int $i$f$map_1_77 = 0;
         var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_1, 10));
         int $i$f$mapTo_2_181 = 0;

         for (Object item_2 : $this$map_1) {
            ApplicationExitInfo var9 = (ApplicationExitInfo)item_2;
            int $i$a$_map_ExitMarks$readExitInfo$1_3_183_0 = 0;
            boolean withTrace_3 = var9.getReason() == 4 || var9.getReason() == 5 || var9.getReason() == 6;
            Pair[] var12 = new Pair[]{
               TuplesKt.to("timestamp", var9.getTimestamp()),
               TuplesKt.to("process", var9.getProcessName()),
               TuplesKt.to("pid", var9.getPid()),
               TuplesKt.to("reason", INSTANCE.reasonName(var9.getReason())),
               TuplesKt.to("status", var9.getStatus()),
               TuplesKt.to("summary", INSTANCE.summaryOf(var9)),
               TuplesKt.to("description", var9.getDescription()),
               TuplesKt.to("importance", var9.getImportance()),
               TuplesKt.to("pss", var9.getPss()),
               TuplesKt.to("rss", var9.getRss()),
               null
            };
            Pair[] var10000 = var12;
            byte var10001 = 10;
            String var10002 = "trace";
            String var10003;
            if (withTrace_3) {
               ExitMarks var13 = INSTANCE;
               String var14 = "trace";
               byte var15 = 10;

               Object var17;
               try {
                  int $i$a$_runCatching_ExitMarks$readExitInfo$1$1_4_92_3 = 0;
                  InputStream var36 = var9.getTraceInputStream();
                  String var37;
                  if (var36 != null) {
                     var var19 = var36;
                     Throwable var20 = null;

                     String var35;
                     try {
                        InputStream it_5 = var19;
                        int $i$a$_use_ExitMarks$readExitInfo$1$1$1_5_93_4 = 0;
                        Charset var24 = Charsets.UTF_8;
                        Reader var25 = new InputStreamReader(it_5, var24);
                        short var26 = 8192;
                        var35 = TextStreamsKt.readText(var25 instanceof BufferedReader ? (BufferedReader)var25 : new BufferedReader(var25, var26));
                     } catch (Throwable var32) {
                        var20 = var32;
                        throw var32;
                     } finally {
                        CloseableKt.closeFinally(var19, var20);
                     }

                     var37 = var35;
                  } else {
                     var37 = null;
                  }

                  var17 = KotlinResult.ok(var37);
               } catch (Throwable var34) {
                  var17 = KotlinResult.ok(ResultKt.createFailure(var34));
               }

               var10000 = var12;
               var10001 = var15;
               var10002 = var14;
               var10003 = (String)(KotlinResult.isFailure(var17) ? null : var17);
            } else {
               var10003 = null;
            }

            var10000[var10001] = TuplesKt.to(var10002, var10003);
            destination_2.add(MapsKt.mapOf(var12));
         }

         return (List<Map<String, Object>>)destination_2;
      }
   }

   private final File journalFile(Context ctx) {
      return new File(ctx.getFilesDir(), "bg_exit_journal.json");
   }

   private final List<JSONObject> bgDeaths(Context ctx) {
      if (VERSION.SDK_INT < 30) {
         return CollectionsKt.emptyList();
      } else {
         Iterable var2 = this.readSystem(ctx);
         int $i$f$filter_1_107 = 0;
         var destination_2 = new ArrayList();
         int $i$f$filterTo_2_185 = 0;

         for (Object element_2 : var2) {
            ApplicationExitInfo it_3 = (ApplicationExitInfo)element_2;
            int $i$a$_filter_ExitMarks$bgDeaths$1_3_186_0 = 0;
            String var10000 = it_3.getProcessName();
            if (var10000 != null ? StringsKt.endsWith(var10000, ":bg", false) : false) {
               destination_2.add(element_2);
            }
         }

         var2 = (Iterable & List)destination_2;
         $i$f$filter_1_107 = 0;
         destination_2 = new ArrayList();
         $i$f$filterTo_2_185 = 0;

         for (Object element_5 : var2) {
            ApplicationExitInfo it_6 = (ApplicationExitInfo)element_5;
            int $i$a$_filter_ExitMarks$bgDeaths$2_6_189_0 = 0;
            String var28 = INSTANCE.summaryOf(it_6);
            if (var28 != null ? !StringsKt.startsWith(var28, "self:", false) : true) {
               destination_2.add(element_5);
            }
         }

         var2 = (Iterable & List)destination_2;
         $i$f$filter_1_107 = 0;
         destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
         $i$f$filterTo_2_185 = 0;

         for (Object item_8 : var2) {
            ApplicationExitInfo var25 = (ApplicationExitInfo)item_8;
            int $i$a$_map_ExitMarks$bgDeaths$3_9_193_0 = 0;
            JSONObject var29 = new JSONObject()
               .put("timestamp", var25.getTimestamp())
               .put("process", var25.getProcessName())
               .put("pid", var25.getPid())
               .put("reason", INSTANCE.reasonName(var25.getReason()))
               .put("status", var25.getStatus());
            Object var10002 = INSTANCE.summaryOf(var25);
            if (var10002 == null) {
               var10002 = JSONObject.NULL;
            }

            var29 = var29.put("summary", var10002);
            var10002 = var25.getDescription();
            if (var10002 == null) {
               var10002 = JSONObject.NULL;
            }

            destination_2.add(var29.put("description", var10002).put("importance", var25.getImportance()));
         }

         return (List<JSONObject>)destination_2;
      }
   }

   private final List<JSONObject> readJournal(Context ctx) {
      ExitMarks var2 = this;

      Object $this$readJournal_u24lambda_u240_1;
      try {
         $this$readJournal_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ExitMarks$readJournal$1_1_122_0 = 0;
         JSONArray arr_1 = new JSONArray(FilesKt.readText($this$readJournal_u24lambda_u240_1.journalFile(ctx), null));
         Iterable $this$map_2 = (Iterable)RangesKt.until(0, arr_1.length());
         int $i$f$map_2_124 = 0;
         var destination_3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_2, 10));
         int $i$f$mapTo_3_195 = 0;
         Iterator var11 = $this$map_2.iterator();

         while (var11.hasNext()) {
            int item_3 = ((IntIterator)var11).nextInt();
            int $i$a$_map_ExitMarks$readJournal$1$1_4_197_1 = 0;
            destination_3.add(arr_1.getJSONObject(item_3));
         }

         $this$readJournal_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok((List)destination_3);
      } catch (Throwable var16) {
         $this$readJournal_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(ResultKt.createFailure(var16));
      }

      List var19 = CollectionsKt.emptyList();
      return (List<JSONObject>)(KotlinResult.isFailure($this$readJournal_u24lambda_u240_1) ? var19 : $this$readJournal_u24lambda_u240_1);
   }

   @NotNull
   public final List<JSONObject> merge$app_debug(@NotNull List<? extends JSONObject> old, @NotNull List<? extends JSONObject> fresh) {
      Intrinsics.checkNotNullParameter(old, "old");
      Intrinsics.checkNotNullParameter(fresh, "fresh");
      HashSet seen = new HashSet();
      Iterable var4 = CollectionsKt.plus(old, fresh);
      int $i$f$filter_1_132 = 0;
      var destination_2 = new ArrayList();
      int $i$f$filterTo_2_199 = 0;

      for (Object element_2 : var4) {
         JSONObject it_3 = (JSONObject)element_2;
         int $i$a$_filter_ExitMarks$merge$1_3_200_0 = 0;
         if (seen.add(it_3.optLong("timestamp") + ":" + it_3.optInt("pid"))) {
            destination_2.add(element_2);
         }
      }

      var4 = (Iterable & List)destination_2;
      $i$f$filter_1_132 = 0;
      return CollectionsKt.takeLast(CollectionsKt.sortedWith(var4, new ExitMarks$merge$$inlined$sortedBy$1()), 20);
   }

   public final synchronized void collectBgDeaths(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      ExitMarks var2 = this;

      Object $this$collectBgDeaths_u24lambda_u240_1;
      try {
         $this$collectBgDeaths_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ExitMarks$collectBgDeaths$1_1_140_0 = 0;
         List old_1 = $this$collectBgDeaths_u24lambda_u240_1.readJournal(ctx);
         List merged_1 = $this$collectBgDeaths_u24lambda_u240_1.merge$app_debug(old_1, $this$collectBgDeaths_u24lambda_u240_1.bgDeaths(ctx));
         if (merged_1.size() == old_1.size() && Intrinsics.areEqual(merged_1, old_1)) {
            return;
         }

         File f_1 = $this$collectBgDeaths_u24lambda_u240_1.journalFile(ctx);
         File tmp_1 = new File(f_1.getParentFile(), "bg_exit_journal.json.tmp");
         String var10001 = new JSONArray(merged_1).toString();
         Intrinsics.checkNotNullExpressionValue(var10001, "toString(...)");
         FilesKt.writeText(tmp_1, var10001, null);
         if (!tmp_1.renameTo(f_1)) {
            var10001 = new JSONArray(merged_1).toString();
            Intrinsics.checkNotNullExpressionValue(var10001, "toString(...)");
            FilesKt.writeText(f_1, var10001, null);
         }

         $this$collectBgDeaths_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var9) {
         $this$collectBgDeaths_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(ResultKt.createFailure(var9));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$collectBgDeaths_u24lambda_u240_1);
      if (var10000 != null) {
         Throwable var11 = var10000;
         int $i$a$_onFailure_ExitMarks$collectBgDeaths$2_3_148_0 = 0;
         Log.w("ExitMarks", "collectBgDeaths failed: " + var11.getMessage());
      }
   }

   @NotNull
   public final List<Map<String, Object>> readBgJournal(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      ExitMarks var2 = this;

      Object $this$readBgJournal_u24lambda_u240_1;
      try {
         $this$readBgJournal_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ExitMarks$readBgJournal$1_1_153_0 = 0;
         Iterable $this$map_2 = $this$readBgJournal_u24lambda_u240_1.merge$app_debug(
            $this$readBgJournal_u24lambda_u240_1.readJournal(ctx), $this$readBgJournal_u24lambda_u240_1.bgDeaths(ctx)
         );
         int $i$f$map_2_154 = 0;
         var destination_3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_2, 10));
         int $i$f$mapTo_3_203 = 0;

         for (Object item_3 : $this$map_2) {
            JSONObject var12 = (JSONObject)item_3;
            int $i$a$_map_ExitMarks$readBgJournal$1$1_4_205_1 = 0;
            Iterator var10000 = var12.keys();
            Intrinsics.checkNotNullExpressionValue(var10000, "keys(...)");
            Sequence $this$associateWith_5 = SequencesKt.asSequence(var10000);
            int $i$f$associateWith_5_155 = 0;
            LinkedHashMap result_5 = new LinkedHashMap();
            Map destination_6 = result_5;
            int $i$f$associateWithTo_6_207 = 0;

            for (Object element_6 : $this$associateWith_5) {
               String var23 = (String)element_6;
               int $i$a$_associateWith_ExitMarks$readBgJournal$1$1$1_7_209_4 = 0;
               Object var27 = var12.get(var23);
               int $i$a$_takeIf_ExitMarks$readBgJournal$1$1$1$1_8_155_7 = 0;
               Object var30 = !Intrinsics.areEqual(var27, JSONObject.NULL) ? var27 : null;
               destination_6.put(element_6, var30);
            }

            destination_3.add(destination_6);
         }

         $this$readBgJournal_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok((List)destination_3);
      } catch (Throwable var31) {
         $this$readBgJournal_u24lambda_u240_1 = (ExitMarks)KotlinResult.ok(ResultKt.createFailure(var31));
      }

      List var34 = CollectionsKt.emptyList();
      return (List<Map<String, Object>>)(KotlinResult.isFailure($this$readBgJournal_u24lambda_u240_1) ? var34 : $this$readBgJournal_u24lambda_u240_1);
   }

   @RequiresApi(30)
   @NotNull
   public final String reasonName(int code) {
      return switch (code) {
         case 0 -> "UNKNOWN";
         case 1 -> "EXIT_SELF";
         case 2 -> "SIGNALED";
         case 3 -> "LOW_MEMORY";
         case 4 -> "CRASH";
         case 5 -> "CRASH_NATIVE";
         case 6 -> "ANR";
         case 7 -> "INITIALIZATION_FAILURE";
         case 8 -> "PERMISSION_CHANGE";
         case 9 -> "EXCESSIVE_RESOURCE_USAGE";
         case 10 -> "USER_REQUESTED";
         case 11 -> "USER_STOPPED";
         case 12 -> "DEPENDENCY_DIED";
         case 13 -> "OTHER";
         default -> "CODE_" + code;
         case 16 -> "PACKAGE_UPDATED";
      };
   }
}
