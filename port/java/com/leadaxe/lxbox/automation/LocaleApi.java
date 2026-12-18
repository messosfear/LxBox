package com.leadaxe.lxbox.automation;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.os.Bundle;
import com.leadaxe.lxbox.vpn.AutomationCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nLocaleApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleApi.kt\ncom/leadaxe/lxbox/automation/LocaleApi\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n534#2,7:112\n1#3:119\n1586#4:120\n1661#4,3:121\n*S KotlinDebug\n*F\n+ 1 LocaleApi.kt\ncom/leadaxe/lxbox/automation/LocaleApi\n*L\n50#1:112,7\n96#1:120\n96#1:121,3\n*E\n"})
public final class LocaleApi {
   @NotNull
   public static final LocaleApi INSTANCE = new LocaleApi();
   @NotNull
   public static final String ACTION_EDIT_SETTING = "com.twofortyfouram.locale.intent.action.EDIT_SETTING";
   @NotNull
   public static final String ACTION_FIRE_SETTING = "com.twofortyfouram.locale.intent.action.FIRE_SETTING";
   @NotNull
   public static final String ACTION_EDIT_CONDITION = "com.twofortyfouram.locale.intent.action.EDIT_CONDITION";
   @NotNull
   public static final String ACTION_QUERY_CONDITION = "com.twofortyfouram.locale.intent.action.QUERY_CONDITION";
   @NotNull
   public static final String EXTRA_BUNDLE = "com.twofortyfouram.locale.intent.extra.BUNDLE";
   @NotNull
   public static final String EXTRA_STRING_BLURB = "com.twofortyfouram.locale.intent.extra.BLURB";
   public static final int RESULT_CONDITION_SATISFIED = 16;
   public static final int RESULT_CONDITION_UNSATISFIED = 17;
   public static final int RESULT_CONDITION_UNKNOWN = 18;
   public static final int BUNDLE_MAX_BYTES = 25000;
   @NotNull
   public static final String KEY_CONFIG = "com.leadaxe.lxbox.plugin.CONFIG";
   public static final int BUNDLE_VERSION = 1;

   private LocaleApi() {
   }

   @NotNull
   public final Bundle buildSettingBundle(@NotNull String cmd, @NotNull Map<String, ? extends Object> args) {
      Intrinsics.checkNotNullParameter(cmd, "cmd");
      Intrinsics.checkNotNullParameter(args, "args");
      JSONObject var10000 = new JSONObject().put("v", 1).put("cmd", cmd);
      String var12 = "args";
      JSONObject var11 = var10000;
      int $i$f$filterValues_1_50 = 0;
      LinkedHashMap result_1 = new LinkedHashMap();

      for (Entry entry_1 : args.entrySet()) {
         Object it_2 = entry_1.getValue();
         int $i$a$_filterValues_LocaleApi$buildSettingBundle$json$1_2_114_0 = 0;
         if (it_2 != null) {
            result_1.put(entry_1.getKey(), entry_1.getValue());
         }
      }

      Map var13 = result_1;
      JSONObject json = var11.put(var12, new JSONObject(var13));
      Bundle var4 = new Bundle();
      int $i$a$_apply_LocaleApi$buildSettingBundle$1_3_51_0 = 0;
      var4.putString("com.leadaxe.lxbox.plugin.CONFIG", json.toString());
      return var4;
   }

   @Nullable
   public final Pair<String, Map<String, Object>> parseSetting(@Nullable Bundle bundle) {
      if (bundle != null) {
         String var10000 = bundle.getString("com.leadaxe.lxbox.plugin.CONFIG");
         if (var10000 != null) {
            String raw = var10000;
            LocaleApi var3 = this;

            Object $this$parseSetting_u24lambda_u240_1;
            try {
               $this$parseSetting_u24lambda_u240_1 = var3;
               int $i$a$_runCatching_LocaleApi$parseSetting$1_1_57_0 = 0;
               JSONObject obj_1 = new JSONObject(raw);
               var var7 = obj_1.optString("cmd");
               Pair var18;
               if (var7.length() == 0) {
                  int $i$a$_ifEmpty_LocaleApi$parseSetting$1$cmd$1_2_59_1 = 0;
                  var18 = null;
               } else {
                  String cmd_1 = var7;
                  JSONObject var16 = obj_1.optJSONObject("args");
                  if (var16 == null) {
                     var16 = new JSONObject();
                  }

                  JSONObject argsObj_1 = var16;
                  Map args_1 = new LinkedHashMap();
                  Iterator var17 = argsObj_1.keys();
                  Intrinsics.checkNotNullExpressionValue(var17, "keys(...)");
                  Iterator var10 = var17;

                  while (var10.hasNext()) {
                     String key_1 = (String)var10.next();
                     args_1.put(key_1, argsObj_1.get(key_1));
                  }

                  var18 = TuplesKt.to(cmd_1, args_1);
               }

               $this$parseSetting_u24lambda_u240_1 = (LocaleApi)KotlinResult.ok(var18);
            } catch (Throwable var12) {
               $this$parseSetting_u24lambda_u240_1 = (LocaleApi)KotlinResult.ok(ResultKt.createFailure(var12));
            }

            return (Pair<String, Map<String, Object>>)(KotlinResult.isFailure($this$parseSetting_u24lambda_u240_1) ? null : $this$parseSetting_u24lambda_u240_1);
         }
      }

      return null;
   }

   @NotNull
   public final Bundle buildConditionBundle(@NotNull String check, @Nullable String equals) {
      Intrinsics.checkNotNullParameter(check, "check");
      JSONObject json = new JSONObject().put("v", 1).put("check", check);
      if (equals != null) {
         json.put("equals", equals);
      }

      Bundle var4 = new Bundle();
      int $i$a$_apply_LocaleApi$buildConditionBundle$1_1_76_0 = 0;
      var4.putString("com.leadaxe.lxbox.plugin.CONFIG", json.toString());
      return var4;
   }

   @NotNull
   public final List<String> cachedNodes(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.readStringArray(ctx, "all_nodes");
   }

   @NotNull
   public final List<String> cachedGroups(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return this.readStringArray(ctx, "all_groups");
   }

   private final List<String> readStringArray(Context ctx, String key) {
      String var10000 = AutomationCache.INSTANCE.prefs(ctx).getString(key, null);
      if (var10000 == null) {
         return CollectionsKt.emptyList();
      } else {
         String raw = var10000;
         LocaleApi var4 = this;

         Object $this$readStringArray_u24lambda_u240_1;
         try {
            $this$readStringArray_u24lambda_u240_1 = var4;
            int $i$a$_runCatching_LocaleApi$readStringArray$1_1_94_0 = 0;
            JSONArray arr_1 = new JSONArray(raw);
            Iterable $this$map_2 = (Iterable)RangesKt.until(0, arr_1.length());
            int $i$f$map_2_96 = 0;
            var destination_3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_2, 10));
            int $i$f$mapTo_3_120 = 0;
            Iterator var13 = $this$map_2.iterator();

            while (var13.hasNext()) {
               int item_3 = ((IntIterator)var13).nextInt();
               int $i$a$_map_LocaleApi$readStringArray$1$1_4_122_1 = 0;
               destination_3.add(arr_1.getString(item_3));
            }

            $this$readStringArray_u24lambda_u240_1 = (LocaleApi)KotlinResult.ok((List)destination_3);
         } catch (Throwable var18) {
            $this$readStringArray_u24lambda_u240_1 = (LocaleApi)KotlinResult.ok(ResultKt.createFailure(var18));
         }

         List var21 = CollectionsKt.emptyList();
         return (List<String>)(KotlinResult.isFailure($this$readStringArray_u24lambda_u240_1) ? var21 : $this$readStringArray_u24lambda_u240_1);
      }
   }

   @Nullable
   public final Pair<String, String> parseCondition(@Nullable Bundle bundle) {
      if (bundle != null) {
         String var10000 = bundle.getString("com.leadaxe.lxbox.plugin.CONFIG");
         if (var10000 != null) {
            String raw = var10000;
            LocaleApi var3 = this;

            Object $this$parseCondition_u24lambda_u240_1;
            try {
               $this$parseCondition_u24lambda_u240_1 = var3;
               int $i$a$_runCatching_LocaleApi$parseCondition$1_1_103_0 = 0;
               JSONObject obj_1 = new JSONObject(raw);
               var equals_1 = obj_1.optString("check");
               Pair var13;
               if (equals_1.length() == 0) {
                  int $i$a$_ifEmpty_LocaleApi$parseCondition$1$check$1_2_105_1 = 0;
                  var13 = null;
               } else {
                  String check_1 = equals_1;
                  equals_1 = obj_1.has("equals") ? obj_1.optString("equals") : null;
                  var13 = TuplesKt.to(check_1, equals_1);
               }

               $this$parseCondition_u24lambda_u240_1 = (LocaleApi)KotlinResult.ok(var13);
            } catch (Throwable var10) {
               $this$parseCondition_u24lambda_u240_1 = (LocaleApi)KotlinResult.ok(ResultKt.createFailure(var10));
            }

            return (Pair<String, String>)(KotlinResult.isFailure($this$parseCondition_u24lambda_u240_1) ? null : $this$parseCondition_u24lambda_u240_1);
         }
      }

      return null;
   }
}
