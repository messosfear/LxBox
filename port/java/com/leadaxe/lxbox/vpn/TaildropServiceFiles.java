package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat.BigTextStyle;
import androidx.core.app.NotificationCompat.Builder;
import androidx.core.app.NotificationCompat.Style;
import com.leadaxe.lxbox.R.string;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nTaildropServiceFiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaildropServiceFiles.kt\ncom/leadaxe/lxbox/vpn/TaildropServiceFiles\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,409:1\n1#2:410\n1#2:439\n1586#3:411\n1661#3,3:412\n296#3,2:417\n1391#3:419\n1480#3,5:420\n777#3:425\n873#3,2:426\n1642#3,10:428\n1915#3:438\n1916#3:440\n1652#3:441\n777#3:442\n873#3,2:443\n1107#4,2:415\n173#5,3:445\n*S KotlinDebug\n*F\n+ 1 TaildropServiceFiles.kt\ncom/leadaxe/lxbox/vpn/TaildropServiceFiles\n*L\n205#1:439\n81#1:411\n81#1:412,3\n201#1:417,2\n203#1:419\n203#1:420,5\n204#1:425\n204#1:426,2\n205#1:428,10\n205#1:438\n205#1:440\n205#1:441\n265#1:442\n265#1:443,2\n149#1:415,2\n362#1:445,3\n*E\n"})
public final class TaildropServiceFiles {
   @NotNull
   public static final TaildropServiceFiles INSTANCE = new TaildropServiceFiles();
   @NotNull
   private static final String TAG = "TaildropService";
   @NotNull
   private static final String ASSET = "flutter_assets/assets/contract/registry/service_files.json";
   private static final long SNAPSHOT_TIMEOUT_MS = 3000L;
   @Nullable
   private static volatile TaildropServiceFiles.Spec cached;
   private static volatile boolean loadFailed;
   @NotNull
   private static final String TIME_FORMAT = "YYYYMMDDTHHMMSSZ";
   @NotNull
   private static final String LABEL_ALPHABET = "abcdefghijklmnopqrstuvwxyz0123456789";

   private TaildropServiceFiles() {
   }

   @Nullable
   public final TaildropServiceFiles.Spec spec(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      TaildropServiceFiles.Spec s = cached;
      if (s != null) {
         int $i$a$_let_TaildropServiceFiles$spec$1_1_54_0 = 0;
         return s;
      } else if (loadFailed) {
         return null;
      } else {
         TaildropServiceFiles var3 = this;

         Object $this$spec_u24lambda_u241_2;
         try {
            $this$spec_u24lambda_u241_2 = var3;
            int $i$a$_runCatching_TaildropServiceFiles$spec$s$1_2_56_0 = 0;
            var var6 = ctx.getApplicationContext().getAssets().open("flutter_assets/assets/contract/registry/service_files.json");
            Throwable var7 = null;

            TaildropServiceFiles.Spec var21;
            try {
               InputStream it_3 = var6;
               int $i$a$_use_TaildropServiceFiles$spec$s$1$1_3_57_2 = 0;
               Intrinsics.checkNotNull(it_3);
               byte[] var10 = ByteStreamsKt.readBytes(it_3);
               Charset var10001 = StandardCharsets.UTF_8;
               Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
               Charset var11 = var10001;
               var21 = $this$spec_u24lambda_u241_2.parseSpec$app_debug(new String(var10, var11));
            } catch (Throwable var15) {
               var7 = var15;
               throw var15;
            } finally {
               CloseableKt.closeFinally(var6, var7);
            }

            $this$spec_u24lambda_u241_2 = (TaildropServiceFiles)KotlinResult.ok(var21);
         } catch (Throwable var17) {
            $this$spec_u24lambda_u241_2 = (TaildropServiceFiles)KotlinResult.ok(ResultKt.createFailure(var17));
         }

         s = (TaildropServiceFiles.Spec)(KotlinResult.isFailure($this$spec_u24lambda_u241_2) ? null : $this$spec_u24lambda_u241_2);
         if (s == null) {
            loadFailed = true;
            Log.w("TaildropService", "service_files registry not available");
         }

         cached = s;
         return s;
      }
   }

   @Nullable
   public final TaildropServiceFiles.Spec parseSpec$app_debug(@NotNull String json) {
      Intrinsics.checkNotNullParameter(json, "json");
      TaildropServiceFiles var2 = this;

      Object $this$parseSpec_u24lambda_u240_1;
      try {
         $this$parseSpec_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_TaildropServiceFiles$parseSpec$1_1_68_0 = 0;
         JSONObject sf_1 = new JSONObject(json).getJSONObject("service_files");
         HashSet versions_1 = new HashSet();
         String var10000 = (String)parseSpec$lambda$0$value(sf_1, "versions");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.json.JSONArray");
         JSONArray va_1 = (JSONArray)var10000;
         int i_1 = 0;

         for (int var9 = va_1.length(); i_1 < var9; i_1++) {
            versions_1.add(va_1.getLong(i_1));
         }

         LinkedHashMap kinds_1 = new LinkedHashMap();
         JSONObject ko_1 = sf_1.getJSONObject("kinds");
         var10000 = ko_1.keys();
         Intrinsics.checkNotNullExpressionValue(var10000, "keys(...)");
         Iterator var10 = (Iterator)var10000;

         while (var10.hasNext()) {
            String name_1 = (String)var10.next();
            var10000 = ko_1.optJSONObject(name_1);
            if (var10000 != null) {
               JSONObject k_1 = (JSONObject)var10000;
               LinkedHashMap fields_1 = new LinkedHashMap();
               var10000 = k_1.optJSONObject("fields");
               if (var10000 != null) {
                  JSONObject f_2 = (JSONObject)var10000;
                  int $i$a$_let_TaildropServiceFiles$parseSpec$1$1_2_79_1 = 0;
                  var10000 = f_2.keys();
                  Intrinsics.checkNotNullExpressionValue(var10000, "keys(...)");
                  Iterator var16 = (Iterator)var10000;

                  while (var16.hasNext()) {
                     String fk_2 = (String)var16.next();
                     fields_1.put(fk_2, f_2.optString(fk_2));
                  }
               }

               var10000 = k_1.optJSONArray("schemes");
               if (var10000 != null) {
                  JSONArray a_3 = (JSONArray)var10000;
                  int $i$a$_let_TaildropServiceFiles$parseSpec$1$schemes$1_3_80_1 = 0;
                  Iterable $this$map_4 = (Iterable)RangesKt.until(0, a_3.length());
                  int $i$f$map_4_81 = 0;
                  var destination_5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_4, 10));
                  int $i$f$mapTo_5_411 = 0;
                  Iterator var22 = $this$map_4.iterator();

                  while (var22.hasNext()) {
                     int item_5 = ((IntIterator)var22).nextInt();
                     int $i$a$_map_TaildropServiceFiles$parseSpec$1$schemes$1$1_6_413_3 = 0;
                     var10000 = a_3.getString(item_5);
                     Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
                     var10000 = var10000.toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
                     destination_5.add(var10000);
                  }

                  var10000 = CollectionsKt.toSet((Iterable & List)destination_5);
               } else {
                  var10000 = null;
               }

               Set schemes_1 = (Set)var10000;
               kinds_1.put(name_1, new TaildropServiceFiles.Kind(fields_1, schemes_1));
            }
         }

         Object var10002 = parseSpec$lambda$0$value(sf_1, "name_prefix");
         Intrinsics.checkNotNull(var10002, "null cannot be cast to non-null type kotlin.String");
         var10002 = (String)var10002;
         Object var10003 = parseSpec$lambda$0$value(sf_1, "name_suffix");
         Intrinsics.checkNotNull(var10003, "null cannot be cast to non-null type kotlin.String");
         var10003 = (String)var10003;
         Object var10004 = parseSpec$lambda$0$value(sf_1, "name_time_format");
         Intrinsics.checkNotNull(var10004, "null cannot be cast to non-null type kotlin.String");
         var10004 = (String)var10004;
         Object var10005 = parseSpec$lambda$0$value(sf_1, "name_label_length");
         Intrinsics.checkNotNull(var10005, "null cannot be cast to non-null type kotlin.Number");
         int var46 = ((Number)var10005).intValue();
         Object var10006 = parseSpec$lambda$0$value(sf_1, "max_bytes");
         Intrinsics.checkNotNull(var10006, "null cannot be cast to non-null type kotlin.Number");
         long var47 = ((Number)var10006).longValue();
         Set var10007 = versions_1;
         Object var10008 = parseSpec$lambda$0$value(sf_1, "ttl_seconds");
         Intrinsics.checkNotNull(var10008, "null cannot be cast to non-null type kotlin.Number");
         $this$parseSpec_u24lambda_u240_1 = (TaildropServiceFiles)KotlinResult.ok(
            new TaildropServiceFiles.Spec((String)var10002, (String)var10003, (String)var10004, var46, var47, var10007, ((Number)var10008).longValue(), kinds_1)
         );
      } catch (Throwable var28) {
         $this$parseSpec_u24lambda_u240_1 = (TaildropServiceFiles)KotlinResult.ok(ResultKt.createFailure(var28));
      }

      return (TaildropServiceFiles.Spec)(KotlinResult.isFailure($this$parseSpec_u24lambda_u240_1) ? null : $this$parseSpec_u24lambda_u240_1);
   }

   @NotNull
   public final byte[] body$app_debug(@NotNull TaildropServiceFiles.Spec spec, @NotNull JSONArray commands) {
      Intrinsics.checkNotNullParameter(spec, "spec");
      Intrinsics.checkNotNullParameter(commands, "commands");
      JSONObject var10000 = new JSONObject();
      Long var10002 = (Long)CollectionsKt.maxOrNull(spec.getVersions());
      String var4 = var10000.put("lx", var10002 != null ? var10002 : 1L).put("commands", commands).toString();
      Intrinsics.checkNotNullExpressionValue(var4, "toString(...)");
      String var3 = var4;
      Charset var5 = StandardCharsets.UTF_8;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
      byte[] var6 = var3.getBytes(var5);
      Intrinsics.checkNotNullExpressionValue(var6, "getBytes(...)");
      return var6;
   }

   @NotNull
   public final TaildropServiceFiles.Built build$app_debug(
      @NotNull TaildropServiceFiles.Spec spec, @NotNull JSONArray commands, long nowMs, @NotNull Random random
   ) {
      Intrinsics.checkNotNullParameter(spec, "spec");
      Intrinsics.checkNotNullParameter(commands, "commands");
      Intrinsics.checkNotNullParameter(random, "random");
      if (!Intrinsics.areEqual(spec.getTimeFormat(), "YYYYMMDDTHHMMSSZ")) {
         return TaildropServiceFiles.Built.Unsupported.INSTANCE;
      } else {
         byte[] bytes = this.body$app_debug(spec, commands);
         if (bytes.length > spec.getMaxBytes()) {
            return new TaildropServiceFiles.Built.TooLarge(bytes.length, spec.getMaxBytes());
         } else {
            SimpleDateFormat label = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US);
            int $i$a$_apply_TaildropServiceFiles$build$stamp$1_1_131_0 = 0;
            label.setTimeZone(TimeZone.getTimeZone("UTC"));
            String stamp = label.format(new Date(nowMs));
            StringBuilder var9 = new StringBuilder();
            TaildropServiceFiles $this$build_u24lambda_u241_2 = (TaildropServiceFiles)var9;
            int $i$a$_buildString_TaildropServiceFiles$build$label$1_2_133_0 = 0;
            int var12 = spec.getLabelLength();

            for (int var13 = 0; var13 < var12; var13++) {
               int $i$a$_repeat_TaildropServiceFiles$build$label$1$1_3_134_2 = 0;
               $this$build_u24lambda_u241_2.append("abcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(36)));
            }

            String labelx = var9.toString();
            return new TaildropServiceFiles.Built.Ok(spec.getPrefix() + stamp + "-" + labelx + spec.getSuffix(), bytes);
         }
      }
   }

   @NotNull
   public final JSONObject command$app_debug(@NotNull String kind, @NotNull String value) {
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(value, "value");
      JSONObject var10000 = new JSONObject().put("kind", kind).put(Intrinsics.areEqual(kind, "open_url") ? "url" : "text", value);
      Intrinsics.checkNotNullExpressionValue(var10000, "put(...)");
      return var10000;
   }

   @Nullable
   public final String singleUrl$app_debug(@NotNull String text, @Nullable Set<String> schemes) {
      Intrinsics.checkNotNullParameter(text, "text");
      String t = StringsKt.trim(text).toString();
      if (t.length() != 0) {
         Collection i = schemes;
         if (i != null && !i.isEmpty()) {
            CharSequence $this$any_1 = t;
            int $i$f$any_1_149 = 0;
            int var6 = 0;

            boolean var10000;
            while (true) {
               if (var6 >= $this$any_1.length()) {
                  var10000 = false;
                  break;
               }

               char element_1 = $this$any_1.charAt(var6);
               int $i$a$_any_TaildropServiceFiles$singleUrl$1_2_415_0 = 0;
               if (CharsKt.isWhitespace(element_1)) {
                  var10000 = true;
                  break;
               }

               var6++;
            }

            if (!var10000) {
               int ix = StringsKt.indexOf(t, "://", 0, false);
               if (ix > 0 && ix + 3 < t.length() && t.charAt(ix + 3) != '/') {
                  String var10001 = t.substring(0, ix);
                  Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
                  var10001 = var10001.toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
                  if (!schemes.contains(var10001)) {
                     return null;
                  }

                  return t;
               }

               return null;
            }
         }
      }

      return null;
   }

   public final boolean isCandidate(@NotNull TaildropServiceFiles.Spec spec, @NotNull String name) {
      Intrinsics.checkNotNullParameter(spec, "spec");
      Intrinsics.checkNotNullParameter(name, "name");
      return name.length() > spec.getPrefix().length() + spec.getSuffix().length()
         && StringsKt.startsWith(name, spec.getPrefix(), false)
         && StringsKt.endsWith(name, spec.getSuffix(), false);
   }

   @Nullable
   public final List<JSONObject> parseBody$app_debug(@NotNull TaildropServiceFiles.Spec spec, @NotNull byte[] bytes) {
      Intrinsics.checkNotNullParameter(spec, "spec");
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      if (bytes.length > spec.getMaxBytes()) {
         return null;
      } else {
         TaildropServiceFiles lx = this;

         Object $this$parseBody_u24lambda_u240_1;
         try {
            $this$parseBody_u24lambda_u240_1 = lx;
            int $i$a$_runCatching_TaildropServiceFiles$parseBody$text$1_1_167_0 = 0;
            $this$parseBody_u24lambda_u240_1 = (TaildropServiceFiles)KotlinResult.ok(
               StandardCharsets.UTF_8
                  .newDecoder()
                  .onMalformedInput(CodingErrorAction.REPORT)
                  .onUnmappableCharacter(CodingErrorAction.REPORT)
                  .decode(ByteBuffer.wrap(bytes))
                  .toString()
            );
         } catch (Throwable var15) {
            $this$parseBody_u24lambda_u240_1 = (TaildropServiceFiles)KotlinResult.ok(ResultKt.createFailure(var15));
         }

         String var10000 = (String)(KotlinResult.isFailure($this$parseBody_u24lambda_u240_1) ? null : $this$parseBody_u24lambda_u240_1);
         if (var10000 == null) {
            return null;
         } else {
            String text = var10000;
            if (StringsKt.startsWith(text, '\ufeff', false)) {
               return null;
            } else {
               $this$parseBody_u24lambda_u240_1 = this;

               Object $this$parseBody_u24lambda_u241_2;
               try {
                  $this$parseBody_u24lambda_u241_2 = $this$parseBody_u24lambda_u240_1;
                  int $i$a$_runCatching_TaildropServiceFiles$parseBody$root$1_2_175_0 = 0;
                  $this$parseBody_u24lambda_u241_2 = (TaildropServiceFiles)KotlinResult.ok(new JSONObject(text));
               } catch (Throwable var14) {
                  $this$parseBody_u24lambda_u241_2 = (TaildropServiceFiles)KotlinResult.ok(ResultKt.createFailure(var14));
               }

               JSONObject var25 = (JSONObject)(KotlinResult.isFailure($this$parseBody_u24lambda_u241_2) ? null : $this$parseBody_u24lambda_u241_2);
               if (var25 == null) {
                  return null;
               } else {
                  JSONObject root = var25;
                  $this$parseBody_u24lambda_u241_2 = (TaildropServiceFiles)root.opt("lx");
                  Number var26 = $this$parseBody_u24lambda_u241_2 instanceof Number ? (Number)$this$parseBody_u24lambda_u241_2 : null;
                  if (($this$parseBody_u24lambda_u241_2 instanceof Number ? (Number)$this$parseBody_u24lambda_u241_2 : null) == null) {
                     return null;
                  } else {
                     Number lxx = var26;
                     long lxLong = lxx.longValue();
                     if (lxx.doubleValue() == lxLong && spec.getVersions().contains(lxLong)) {
                        Object i = root.opt("commands");
                        JSONArray var27 = i instanceof JSONArray ? (JSONArray)i : null;
                        if ((i instanceof JSONArray ? (JSONArray)i : null) == null) {
                           return null;
                        } else {
                           JSONArray arr = var27;
                           ArrayList out = new ArrayList();
                           int ix = 0;

                           for (int var11 = arr.length(); ix < var11; ix++) {
                              JSONObject var28 = arr.optJSONObject(ix);
                              if (var28 != null) {
                                 JSONObject it_3 = var28;
                                 int $i$a$_let_TaildropServiceFiles$parseBody$1_3_181_0 = 0;
                                 out.add(it_3);
                              }
                           }

                           return out;
                        }
                     } else {
                        return null;
                     }
                  }
               }
            }
         }
      }
   }

   public final boolean allowed$app_debug(@NotNull Context ctx, @NotNull String tag, @NotNull String senderId, @NotNull Set<String> ownPeers) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(senderId, "senderId");
      Intrinsics.checkNotNullParameter(ownPeers, "ownPeers");
      return senderId.length() > 0 && ownPeers.contains(senderId) && !BootReceiver.Companion.taildropCommandsOffTags(ctx).contains(tag);
   }

   private final Set<String> ownPeers(List<? extends Map<String, ? extends Object>> snapshot, String tag) {
      List var10000 = snapshot;
      if (snapshot == null) {
         var10000 = CollectionsKt.emptyList();
      }

      Iterable $this$firstOrNull_1 = var10000;
      int $i$f$firstOrNull_1_201 = 0;
      Iterator var7 = $this$firstOrNull_1.iterator();

      while (true) {
         if (var7.hasNext()) {
            Object element_1 = var7.next();
            Map it_2 = (Map)element_1;
            int $i$a$_firstOrNull_TaildropServiceFiles$ownPeers$node$1_2_417_0 = 0;
            var10000 = (List)it_2.get("tag");
            if (var10000 == null) {
               var10000 = "";
            }

            if (!Intrinsics.areEqual(String.valueOf(var10000), tag)) {
               continue;
            }

            var10000 = (List)element_1;
            break;
         }

         var10000 = null;
         break;
      }

      Map var47 = (Map)var10000;
      if ((Map)var10000 == null) {
         return SetsKt.emptySet();
      } else {
         Map node = var47;
         Object var26 = node.get("user_groups");
         var10000 = var26 instanceof List ? (List)var26 : null;
         if ((var26 instanceof List ? (List)var26 : null) == null) {
            return SetsKt.emptySet();
         } else {
            List groups = var10000;
            $this$firstOrNull_1 = groups;
            $i$f$firstOrNull_1_201 = 0;
            var destination_4 = new ArrayList();
            int $i$f$flatMapTo_4_419 = 0;

            for (Object element_4 : $this$firstOrNull_1) {
               Map it_5 = (Map)element_4;
               int $i$a$_flatMap_TaildropServiceFiles$ownPeers$1_5_421_0 = 0;
               Object var14 = it_5.get("peers");
               var10000 = var14 instanceof List ? (List)var14 : null;
               if ((var14 instanceof List ? (List)var14 : null) == null) {
                  var10000 = CollectionsKt.emptyList();
               }

               Iterable list_4 = var10000;
               CollectionsKt.addAll(destination_4, list_4);
            }

            $this$firstOrNull_1 = (Iterable & List)destination_4;
            $i$f$firstOrNull_1_201 = 0;
            destination_4 = new ArrayList();
            $i$f$flatMapTo_4_419 = 0;

            for (Object element_7 : $this$firstOrNull_1) {
               Map it_8 = (Map)element_7;
               int $i$a$_filter_TaildropServiceFiles$ownPeers$2_8_426_0 = 0;
               if (!Intrinsics.areEqual(it_8.get("sharee_node"), true)) {
                  destination_4.add(element_7);
               }
            }

            $this$firstOrNull_1 = (Iterable & List)destination_4;
            $i$f$firstOrNull_1_201 = 0;
            destination_4 = new ArrayList();
            $i$f$flatMapTo_4_419 = 0;
            int $i$f$forEach_11_437 = 0;

            for (Object element_11 : $this$firstOrNull_1) {
               int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_12_438_10 = 0;
               Map p_14 = (Map)element_11;
               int $i$a$_mapNotNull_TaildropServiceFiles$ownPeers$3_14_437_0 = 0;
               var10000 = (List)p_14.get("stable_id");
               if (var10000 == null) {
                  var10000 = "";
               }

               String var18 = String.valueOf(var10000);
               int $i$a$_takeIf_TaildropServiceFiles$ownPeers$3$1_15_205_14 = 0;
               String var51 = var18.length() > 0 ? var18 : null;
               if (var51 != null) {
                  Object it_12 = var51;
                  int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_13_439_12 = 0;
                  destination_4.add(it_12);
               }
            }

            return CollectionsKt.toSet((Iterable & List)destination_4);
         }
      }
   }

   private final void executed(String kind, String value) {
      TaildropServiceFiles.Stats.INSTANCE.setLast(new Triple(kind, System.currentTimeMillis(), value));
   }

   @NotNull
   public final Map<String, Object> stats() {
      Triple last = TaildropServiceFiles.Stats.INSTANCE.getLast();
      Pair[] var2 = new Pair[9];
      var2[0] = TuplesKt.to("received", TaildropServiceFiles.Stats.INSTANCE.getReceived().get());
      Pair[] var3 = new Pair[]{
         TuplesKt.to("clipboard", TaildropServiceFiles.Stats.INSTANCE.getClipboard().get()),
         TuplesKt.to("open_url", TaildropServiceFiles.Stats.INSTANCE.getOpenUrl().get())
      };
      var2[1] = TuplesKt.to("executed", MapsKt.mapOf(var3));
      var2[2] = TuplesKt.to("skipped_no_permission", TaildropServiceFiles.Stats.INSTANCE.getNoPermission().get());
      var2[3] = TuplesKt.to("expired", TaildropServiceFiles.Stats.INSTANCE.getExpired().get());
      var2[4] = TuplesKt.to("invalid", TaildropServiceFiles.Stats.INSTANCE.getInvalid().get());
      var2[5] = TuplesKt.to("unknown_kind", TaildropServiceFiles.Stats.INSTANCE.getUnknownKind().get());
      var2[6] = TuplesKt.to("skipped_scheme", TaildropServiceFiles.Stats.INSTANCE.getBadScheme().get());
      var2[7] = TuplesKt.to("no_handler", TaildropServiceFiles.Stats.INSTANCE.getNoHandler().get());
      Pair[] var10000 = var2;
      byte var10001 = 8;
      String var10002 = "last";
      Map var10003;
      if (last != null) {
         String var9 = "last";
         byte var8 = 8;
         int $i$a$_let_TaildropServiceFiles$stats$1_1_247_0 = 0;
         Pair[] var6 = new Pair[]{TuplesKt.to("kind", last.getFirst()), TuplesKt.to("at_ms", last.getSecond()), TuplesKt.to("value", last.getThird())};
         Map var10 = MapsKt.mapOf(var6);
         var10000 = var2;
         var10001 = var8;
         var10002 = var9;
         var10003 = var10;
      } else {
         var10003 = null;
      }

      var10000[var10001] = TuplesKt.to(var10002, var10003);
      return MapsKt.mapOf(var2);
   }

   @NotNull
   public final Set<String> process(@NotNull Context ctx, @NotNull String tag, @NotNull List<TaildropServiceFiles.Incoming> items, boolean viaCore) {
      Object var67 = null;
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(items, "items");
      TaildropServiceFiles.Spec var10000 = this.spec(ctx);
      if (var10000 == null) {
         return SetsKt.emptySet();
      } else {
         TaildropServiceFiles.Spec spec = var10000;
         Iterable $this$filter_1 = items;
         int $i$f$filter_1_265 = 0;
         var destination_2 = new ArrayList();
         int $i$f$filterTo_2_442 = 0;

         for (Object element_2 : $this$filter_1) {
            TaildropServiceFiles.Incoming it_3 = (TaildropServiceFiles.Incoming)element_2;
            int $i$a$_filter_TaildropServiceFiles$process$candidates$1_3_443_0 = 0;
            if (INSTANCE.isCandidate(spec, it_3.getName())) {
               destination_2.add(element_2);
            }
         }

         List candidates = (List)destination_2;
         if (candidates.isEmpty()) {
            return SetsKt.emptySet();
         } else {
            Context app = ctx.getApplicationContext();
            ServiceCommandClient cc = viaCore ? CoreSession.INSTANCE.getClient() : null;
            Map senders = null;
            destination_2 = null;
            LinkedHashSet handled = new LinkedHashSet();
            TaildropServiceFiles.Clip lastClip = null;
            int bad = 0;
            long nowSec = System.currentTimeMillis() / 1000;

            for (TaildropServiceFiles.Incoming item : (Incoming)candidates) {
               File f = item.getFile();
               if (f.isFile() && f.length() <= spec.getMaxBytes()) {
                  TaildropServiceFiles modifiedAt = this;

                  Object $this$process_u24lambda_u241_4;
                  try {
                     $this$process_u24lambda_u241_4 = modifiedAt;
                     int $i$a$_runCatching_TaildropServiceFiles$process$bytes$1_4_278_0 = 0;
                     $this$process_u24lambda_u241_4 = (TaildropServiceFiles)KotlinResult.ok(FilesKt.readBytes(f));
                  } catch (Throwable var36) {
                     $this$process_u24lambda_u241_4 = (TaildropServiceFiles)KotlinResult.ok(ResultKt.createFailure(var36));
                  }

                  byte[] var65 = (byte[])(KotlinResult.isFailure($this$process_u24lambda_u241_4) ? null : $this$process_u24lambda_u241_4);
                  if (var65 != null) {
                     byte[] bytes = var65;
                     List var66 = this.parseBody$app_debug(spec, bytes);
                     if (var66 != null) {
                        List commands = var66;
                        handled.add(item.getName());
                        TaildropServiceFiles.Stats.INSTANCE.getReceived().incrementAndGet();
                        long modifiedAtx = f.lastModified() / 1000;
                        boolean fresh = nowSec - modifiedAtx <= spec.getTtlSeconds();
                        if (!fresh) {
                           TaildropServiceFiles.Stats.INSTANCE.getExpired().incrementAndGet();
                        }

                        if (fresh && !commands.isEmpty()) {
                           if (senders == null) {
                              label211: {
                                 if (cc != null) {
                                    var67 = cc.taildropInboxSnapshot(tag, 3000L);
                                    if (var67 != null) {
                                       break label211;
                                    }
                                 }

                                 var67 = MapsKt.emptyMap();
                              }

                              senders = (Map)var67;
                           }

                           if (destination_2 == null) {
                              BootReceiver.Companion var68 = BootReceiver.Companion;
                              Intrinsics.checkNotNull(app);
                              Set var69;
                              if (var68.taildropCommandsOffTags(app).contains(tag)) {
                                 var69 = SetsKt.emptySet();
                              } else {
                                 TaildropServiceFiles err = this;

                                 Object $this$process_u24lambda_u242_5;
                                 try {
                                    $this$process_u24lambda_u242_5 = err;
                                    int $i$a$_runCatching_TaildropServiceFiles$process$1_5_290_0 = 0;
                                    $this$process_u24lambda_u242_5 = (TaildropServiceFiles)KotlinResult.ok(
                                       cc != null ? cc.tailscaleSnapshot(3000L) : null
                                    );
                                 } catch (Throwable var38) {
                                    $this$process_u24lambda_u242_5 = (TaildropServiceFiles)KotlinResult.ok(ResultKt.createFailure(var38));
                                 }

                                 var69 = this.ownPeers(
                                    (List<? extends Map<String, ? extends Object>>)(
                                       KotlinResult.isFailure($this$process_u24lambda_u242_5) ? null : $this$process_u24lambda_u242_5
                                    ),
                                    tag
                                 );
                              }

                              destination_2 = (ArrayList)var69;
                           }

                           Pair var70 = (Pair)senders.get(item.getName());
                           if (var70 == null) {
                              var70 = TuplesKt.to("", "");
                           }

                           Pair var51 = var70;
                           String senderId = (String)var51.component1();
                           String senderName = (String)var51.component2();

                           for (JSONObject cmd : (JSONObject)commands) {
                              TaildropServiceFiles.Kind kind = (TaildropServiceFiles.Kind)cmd.opt("kind");
                              String kindName = (String)kind instanceof String ? (String)kind : null;
                              TaildropServiceFiles.Kind var71;
                              if (kindName != null) {
                                 int $i$a$_let_TaildropServiceFiles$process$kind$1_6_295_0 = 0;
                                 var71 = spec.getKinds().get(kindName);
                              } else {
                                 var71 = null;
                              }

                              kind = var71;
                              if (kind == null) {
                                 TaildropServiceFiles.Stats.INSTANCE.getUnknownKind().incrementAndGet();
                              } else if (!this.fieldsOk(cmd, kind)) {
                                 bad++;
                              } else {
                                 Intrinsics.checkNotNull(app);
                                 Set var10004 = (Set)destination_2;
                                 if (destination_2 == null) {
                                    var10004 = SetsKt.emptySet();
                                 }

                                 if (!this.allowed$app_debug(app, tag, senderId, var10004)) {
                                    TaildropServiceFiles.Stats.INSTANCE.getNoPermission().incrementAndGet();
                                 } else if (Intrinsics.areEqual(kindName, "clipboard")) {
                                    String var74 = cmd.getString("text");
                                    Intrinsics.checkNotNullExpressionValue(var74, "getString(...)");
                                    String text = StringsKt.removePrefix(var74, "\ufeff");
                                    if (text.length() == 0) {
                                       bad++;
                                    } else {
                                       TaildropServiceFiles.Clip c = new TaildropServiceFiles.Clip(text, modifiedAtx, item.getName(), senderId);
                                       if (lastClip == null || this.later(spec, c, lastClip)) {
                                          lastClip = c;
                                       }
                                    }
                                 } else if (Intrinsics.areEqual(kindName, "open_url")) {
                                    String url = cmd.getString("url");
                                    String var72 = Uri.parse(url).getScheme();
                                    String var73;
                                    if (var72 != null) {
                                       var73 = var72.toLowerCase(Locale.ROOT);
                                       Intrinsics.checkNotNullExpressionValue(var73, "toLowerCase(...)");
                                    } else {
                                       var73 = null;
                                    }

                                    String scheme = var73;
                                    Set schemes = kind.getSchemes();
                                    if (scheme != null && schemes != null && schemes.contains(scheme)) {
                                       String var10003 = item.getName();
                                       Intrinsics.checkNotNull(url);
                                       if (this.showLink(app, tag, var10003, senderName, url)) {
                                          TaildropServiceFiles.Stats.INSTANCE.getOpenUrl().incrementAndGet();
                                          this.executed(kindName, url);
                                          TaildropClip.INSTANCE.addIncoming(tag, senderId, kindName, url);
                                       } else {
                                          TaildropServiceFiles.Stats.INSTANCE.getNoHandler().incrementAndGet();
                                       }
                                    } else {
                                       TaildropServiceFiles.Stats.INSTANCE.getBadScheme().incrementAndGet();
                                    }
                                 }
                              }
                           }
                        }

                        String err = cc != null ? cc.taildropDelete(tag, item.getName()) : null;
                        if (cc == null || err != null) {
                           TaildropServiceFiles var55 = this;

                           try {
                              TaildropServiceFiles $this$process_u24lambda_u244_7 = var55;
                              int $i$a$_runCatching_TaildropServiceFiles$process$2_7_343_0 = 0;
                              $this$process_u24lambda_u244_7 = (TaildropServiceFiles)KotlinResult.ok(f.delete());
                           } catch (Throwable var37) {
                              Object var57 = KotlinResult.ok(ResultKt.createFailure(var37));
                           }
                        }
                     }
                  }
               }
            }

            if (lastClip != null) {
               int $i$a$_let_TaildropServiceFiles$process$3_8_345_0 = 0;
               TaildropServiceFiles var75 = INSTANCE;
               Intrinsics.checkNotNull(app);
               var75.setClipboard(app, lastClip.getText());
               TaildropServiceFiles.Stats.INSTANCE.getClipboard().incrementAndGet();
               INSTANCE.executed("clipboard", lastClip.getText());
               TaildropClip.INSTANCE.addIncoming(tag, lastClip.getPeerId(), "clipboard", lastClip.getText());
            }

            if (bad > 0) {
               TaildropServiceFiles.Stats.INSTANCE.getInvalid().addAndGet(bad);
               String line = "taildrop service file: " + bad + " malformed command(s) skipped";
               Log.w("TaildropService", line);
               BoxService.Companion.appLogWarning(line);
            }

            return handled;
         }
      }
   }

   private final boolean fieldsOk(JSONObject cmd, TaildropServiceFiles.Kind kind) {
      Map $this$all_1 = kind.getFields();
      int $i$f$all_1_362 = 0;
      boolean var10000;
      if ($this$all_1.isEmpty()) {
         var10000 = true;
      } else {
         for (Entry element_1 : $this$all_1.entrySet()) {
            int $i$a$_all_TaildropServiceFiles$fieldsOk$1_2_446_0 = 0;
            String name_2 = (String)element_1.getKey();
            String type_2 = (String)element_1.getValue();
            if (Intrinsics.areEqual(type_2, "string") ? !(cmd.opt(name_2) instanceof String) : !cmd.has(name_2)) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private final boolean later(TaildropServiceFiles.Spec spec, TaildropServiceFiles.Clip a, TaildropServiceFiles.Clip b) {
      return a.getModifiedAt() != b.getModifiedAt()
         ? a.getModifiedAt() > b.getModifiedAt()
         : StringsKt.removePrefix(a.getName(), spec.getPrefix()).compareTo(StringsKt.removePrefix(b.getName(), spec.getPrefix())) >= 0;
   }

   private final void setClipboard(Context ctx, String text) {
      new Handler(Looper.getMainLooper()).post(() -> TaildropServiceFiles.setClipboard$lambda$0($ctx, $text));
   }

   private final boolean showLink(Context ctx, String tag, String name, String sender, String url) {
      Intent var10000 = new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      Intent view = var10000;
      if (view.resolveActivity(ctx.getPackageManager()) == null) {
         return false;
      } else {
         int id = 6000 + ((tag + "/" + name + "/" + url).hashCode() & 16383);
         PendingIntent pi = PendingIntent.getActivity(ctx, id, view, 201326592);
         Taildrop.INSTANCE.ensureChannel(ctx);
         Builder var27 = new Builder(ctx, "lxbox-taildrop").setSmallIcon(17301591);
         L10n var10001 = L10n.INSTANCE;
         Context var10002 = ctx;
         int var10003 = string.taildrop_link_from;
         Object[] var11 = new Object[1];
         Object[] var10004 = var11;
         byte var10005 = 0;
         CharSequence var12 = sender;
         Object var10006;
         if (var12.length() == 0) {
            byte var19 = 0;
            int var17 = var10003;
            L10n var15 = var10001;
            Builder var14 = var27;
            int $i$a$_ifEmpty_TaildropServiceFiles$showLink$b$1_1_398_0 = 0;
            var27 = var14;
            var10001 = var15;
            var10002 = ctx;
            var10003 = var17;
            var10004 = var11;
            var10005 = var19;
            var10006 = tag;
         } else {
            var10006 = var12;
         }

         var10004[var10005] = var10006;
         Builder var28 = var27.setContentTitle(var10001.str(var10002, var10003, var11))
            .setContentText(url)
            .setStyle((Style)new BigTextStyle().bigText(url))
            .setContentIntent(pi)
            .setAutoCancel(true);
         Intrinsics.checkNotNullExpressionValue(var28, "setAutoCancel(...)");
         Builder b = var28;
         TaildropServiceFiles var10 = this;

         try {
            TaildropServiceFiles $this$showLink_u24lambda_u241_2 = var10;
            int $i$a$_runCatching_TaildropServiceFiles$showLink$1_2_403_0 = 0;
            var10000 = (Intent)ctx.getSystemService("notification");
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager)var10000).notify(id, b.build());
            var11 = (Object[])KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var21) {
            var11 = (Object[])KotlinResult.ok(ResultKt.createFailure(var21));
         }

         Throwable var30 = KotlinResult.exceptionOrNull(var11);
         if (var30 != null) {
            Throwable var24 = var30;
            int $i$a$_onFailure_TaildropServiceFiles$showLink$2_4_405_0 = 0;
            Log.w("TaildropService", "link notify failed: " + var24.getClass().getSimpleName());
         }

         return true;
      }
   }

   private static final Object parseSpec$lambda$0$value(JSONObject sf, String key) {
      return sf.getJSONObject(key).get("value");
   }

   private static final void setClipboard$lambda$0(Context $ctx, String $text) {
      TaildropServiceFiles var2 = INSTANCE;

      Object var3;
      try {
         int $i$a$_runCatching_TaildropServiceFiles$setClipboard$1$1_1_378_0 = 0;
         Object var10000 = $ctx.getSystemService("clipboard");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.content.ClipboardManager");
         ClipboardManager cm_1 = (ClipboardManager)var10000;
         cm_1.setPrimaryClip(ClipData.newPlainText("Taildrop", $text));
         var3 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         var3 = KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Throwable var9 = KotlinResult.exceptionOrNull(var3);
      if (var9 != null) {
         var3 = var9;
         int $i$a$_onFailure_TaildropServiceFiles$setClipboard$1$2_3_381_0 = 0;
         Log.w("TaildropService", "clipboard write failed: " + var3.getClass().getSimpleName());
      }
   }

      public abstract static sealed class Built permits TaildropServiceFiles.Built.Ok, TaildropServiceFiles.Built.TooLarge, TaildropServiceFiles.Built.Unsupported {
      private Built() {
      }

      // $VF: synthetic method
      public Built(DefaultConstructorMarker $constructor_marker) {

this();

      }

            public static final class Ok extends TaildropServiceFiles.Built {
         @NotNull
         private final String name;
         @NotNull
         private final byte[] bytes;

         public Ok(@NotNull String name, @NotNull byte[] bytes) {

super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(bytes, "bytes");

            this.name = name;
            this.bytes = bytes;
         }

         @NotNull
         public final String getName() {
            return this.name;
         }

         @NotNull
         public final byte[] getBytes() {
            return this.bytes;
         }
      }

            public static final class TooLarge extends TaildropServiceFiles.Built {
         private final int size;
         private final long maxBytes;

         public TooLarge(int size, long maxBytes) {

super(null);

            this.size = size;
            this.maxBytes = maxBytes;
         }

         public final int getSize() {
            return this.size;
         }

         public final long getMaxBytes() {
            return this.maxBytes;
         }
      }

            public static final class Unsupported extends TaildropServiceFiles.Built {
         @NotNull
         public static final TaildropServiceFiles.Built.Unsupported INSTANCE = new TaildropServiceFiles.Built.Unsupported();

         private Unsupported() {

super(null);

         }
      }
   }

      private static final class Clip {
      @NotNull
      private final String text;
      private final long modifiedAt;
      @NotNull
      private final String name;
      @NotNull
      private final String peerId;

      public Clip(@NotNull String text, long modifiedAt, @NotNull String name, @NotNull String peerId) {

super();
         Intrinsics.checkNotNullParameter(text, "text");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(peerId, "peerId");

         this.text = text;
         this.modifiedAt = modifiedAt;
         this.name = name;
         this.peerId = peerId;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final long getModifiedAt() {
         return this.modifiedAt;
      }

      @NotNull
      public final String getName() {
         return this.name;
      }

      @NotNull
      public final String getPeerId() {
         return this.peerId;
      }
   }

      public static final class Incoming {
      @NotNull
      private final String name;
      @NotNull
      private final File file;

      public Incoming(@NotNull String name, @NotNull File file) {

super();
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(file, "file");

         this.name = name;
         this.file = file;
      }

      @NotNull
      public final String getName() {
         return this.name;
      }

      @NotNull
      public final File getFile() {
         return this.file;
      }
   }

      public static final class Kind {
      @NotNull
      private final Map<String, String> fields;
      @Nullable
      private final Set<String> schemes;

      public Kind(@NotNull Map<String, String> fields, @Nullable Set<String> schemes) {

super();
         Intrinsics.checkNotNullParameter(fields, "fields");

         this.fields = fields;
         this.schemes = schemes;
      }

      @NotNull
      public final Map<String, String> getFields() {
         return this.fields;
      }

      @Nullable
      public final Set<String> getSchemes() {
         return this.schemes;
      }
   }

      public static final class Spec {
      @NotNull
      private final String prefix;
      @NotNull
      private final String suffix;
      @NotNull
      private final String timeFormat;
      private final int labelLength;
      private final long maxBytes;
      @NotNull
      private final Set<Long> versions;
      private final long ttlSeconds;
      @NotNull
      private final Map<String, TaildropServiceFiles.Kind> kinds;

      public Spec(
         @NotNull String prefix,
         @NotNull String suffix,
         @NotNull String timeFormat,
         int labelLength,
         long maxBytes,
         @NotNull Set<Long> versions,
         long ttlSeconds,
         @NotNull Map<String, TaildropServiceFiles.Kind> kinds
      ) {
         Intrinsics.checkNotNullParameter(prefix, "prefix");
         Intrinsics.checkNotNullParameter(suffix, "suffix");
         Intrinsics.checkNotNullParameter(timeFormat, "timeFormat");
         Intrinsics.checkNotNullParameter(versions, "versions");
         Intrinsics.checkNotNullParameter(kinds, "kinds");
         super();
         this.prefix = prefix;
         this.suffix = suffix;
         this.timeFormat = timeFormat;
         this.labelLength = labelLength;
         this.maxBytes = maxBytes;
         this.versions = versions;
         this.ttlSeconds = ttlSeconds;
         this.kinds = kinds;
      }

      @NotNull
      public final String getPrefix() {
         return this.prefix;
      }

      @NotNull
      public final String getSuffix() {
         return this.suffix;
      }

      @NotNull
      public final String getTimeFormat() {
         return this.timeFormat;
      }

      public final int getLabelLength() {
         return this.labelLength;
      }

      public final long getMaxBytes() {
         return this.maxBytes;
      }

      @NotNull
      public final Set<Long> getVersions() {
         return this.versions;
      }

      public final long getTtlSeconds() {
         return this.ttlSeconds;
      }

      @NotNull
      public final Map<String, TaildropServiceFiles.Kind> getKinds() {
         return this.kinds;
      }
   }

      private static final class Stats {
      @NotNull
      public static final TaildropServiceFiles.Stats INSTANCE = new TaildropServiceFiles.Stats();
      @NotNull
      private static final AtomicInteger received = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger clipboard = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger openUrl = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger noPermission = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger expired = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger invalid = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger unknownKind = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger badScheme = new AtomicInteger(0);
      @NotNull
      private static final AtomicInteger noHandler = new AtomicInteger(0);
      @Nullable
      private static volatile Triple<String, Long, String> last;

      @NotNull
      public final AtomicInteger getReceived() {
         return received;
      }

      @NotNull
      public final AtomicInteger getClipboard() {
         return clipboard;
      }

      @NotNull
      public final AtomicInteger getOpenUrl() {
         return openUrl;
      }

      @NotNull
      public final AtomicInteger getNoPermission() {
         return noPermission;
      }

      @NotNull
      public final AtomicInteger getExpired() {
         return expired;
      }

      @NotNull
      public final AtomicInteger getInvalid() {
         return invalid;
      }

      @NotNull
      public final AtomicInteger getUnknownKind() {
         return unknownKind;
      }

      @NotNull
      public final AtomicInteger getBadScheme() {
         return badScheme;
      }

      @NotNull
      public final AtomicInteger getNoHandler() {
         return noHandler;
      }

      @Nullable
      public final Triple<String, Long, String> getLast() {
         return last;
      }

      public final void setLast(@Nullable Triple<String, Long, String> var1) {
         last = var1;
      }
   }
}
