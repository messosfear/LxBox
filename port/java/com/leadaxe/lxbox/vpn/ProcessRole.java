package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Application;
import android.os.Build.VERSION;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nProcessRole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessRole.kt\ncom/leadaxe/lxbox/vpn/ProcessRole\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,49:1\n5439#2,7:50\n*S KotlinDebug\n*F\n+ 1 ProcessRole.kt\ncom/leadaxe/lxbox/vpn/ProcessRole\n*L\n45#1:50,7\n*E\n"})
public final class ProcessRole {
   @NotNull
   public static final ProcessRole INSTANCE = new ProcessRole();
   @NotNull
   public static final String UI_SUFFIX = ":ui";
   @NotNull
   public static final String BG_SUFFIX = ":bg";
   @NotNull
   private static final Lazy name$delegate = LazyKt.lazy(ProcessRole::name_delegate$lambda$0);
   @NotNull
   private static final Lazy role$delegate = LazyKt.lazy(ProcessRole::role_delegate$lambda$0);

   private ProcessRole() {
   }

   @NotNull
   public final ProcessRole.Role roleOf(@Nullable String processName) {
      return processName == null
         ? ProcessRole.Role.Unnamed
         : (
            StringsKt.endsWith(processName, ":ui", false)
               ? ProcessRole.Role.Ui
               : (StringsKt.endsWith(processName, ":bg", false) ? ProcessRole.Role.Bg : ProcessRole.Role.Unnamed)
         );
   }

   @NotNull
   public final String getName() {
      Lazy var1 = name$delegate;
      return (String)var1.getValue();
   }

   @NotNull
   public final ProcessRole.Role getRole() {
      Lazy var1 = role$delegate;
      return (ProcessRole.Role)var1.getValue();
   }

   public final boolean isUi() {
      return this.getRole() == ProcessRole.Role.Ui;
   }

   public final boolean isBg() {
      return this.getRole() == ProcessRole.Role.Bg;
   }

   private final String readName() {
      ProcessRole var1 = this;

      try {
         ProcessRole $this$readName_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_ProcessRole$readName$1_1_37_0 = 0;
         if (VERSION.SDK_INT >= 28) {
            String var10000 = Application.getProcessName();
            if (var10000 == null) {
               var10000 = "";
            }

            return var10000;
         }

         $this$readName_u24lambda_u240_1 = (ProcessRole)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var12) {
         Object var2 = KotlinResult.ok(ResultKt.createFailure(var12));
      }

      var1 = this;

      Object $this$readName_u24lambda_u241_2;
      try {
         $this$readName_u24lambda_u241_2 = var1;
         int $i$a$_runCatching_ProcessRole$readName$2_2_43_0 = 0;
         byte[] var4 = FilesKt.readBytes(new File("/proc/self/cmdline"));
         int $i$f$takeWhile_3_45 = 0;
         ArrayList list_3 = new ArrayList();
         int var7 = 0;

         for (int var8 = var4.length; var7 < var8; var7++) {
            byte item_3 = var4[var7];
            int $i$a$_takeWhile_ProcessRole$readName$2$1_4_52_2 = 0;
            if (item_3 == 0) {
               break;
            }

            list_3.add(item_3);
         }

         var4 = CollectionsKt.toByteArray(list_3);
         Charset var23 = Charsets.UTF_8;
         $this$readName_u24lambda_u241_2 = (ProcessRole)KotlinResult.ok(StringsKt.trim(new String(var4, var23)).toString());
      } catch (Throwable var13) {
         $this$readName_u24lambda_u241_2 = (ProcessRole)KotlinResult.ok(ResultKt.createFailure(var13));
      }

      String var20 = "";
      return (String)(KotlinResult.isFailure($this$readName_u24lambda_u241_2) ? var20 : $this$readName_u24lambda_u241_2);
   }

   private static final String name_delegate$lambda$0() {
      return INSTANCE.readName();
   }

   private static final ProcessRole.Role role_delegate$lambda$0() {
      Object $VALUES = null;
      return INSTANCE.roleOf(INSTANCE.getName());
   }

      public static enum Role {
      Ui,
      Bg,
      Unnamed;

      // $VF: synthetic field
      private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($values());

      @NotNull
      public static EnumEntries<ProcessRole.Role> getEntries() {
         return $ENTRIES;
      }

      // $VF: synthetic method
      private static final ProcessRole.Role[] $values() {
         return new ProcessRole.Role[]{Ui, Bg, Unnamed};
      }
   }
}
