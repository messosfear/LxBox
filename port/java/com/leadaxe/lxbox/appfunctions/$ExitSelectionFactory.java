package com.leadaxe.lxbox.appfunctions;

import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.AppFunctionDataSpec;
import androidx.appfunctions.AppFunctionData.Builder;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(33)
public final class $ExitSelectionFactory implements AppFunctionSerializableFactory<ExitSelection> {
   @NotNull
   public ExitSelection fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
      Intrinsics.checkNotNullParameter(appFunctionData, "appFunctionData");
      AppFunctionData appFunctionDataWithSpec = this.getAppFunctionDataWithSpec(appFunctionData, "com.leadaxe.lxbox.appfunctions.ExitSelection");
      String var10000 = appFunctionDataWithSpec.getStringOrNull("direction");
      if (var10000 == null) {
         String var8 = "Required value was null.";
         throw new IllegalStateException(var8.toString());
      } else {
         String direction = var10000;
         var10000 = appFunctionDataWithSpec.getStringOrNull("exit");
         if (var10000 == null) {
            String var9 = "Required value was null.";
            throw new IllegalStateException(var9.toString());
         } else {
            String exit = var10000;
            Boolean var11 = appFunctionDataWithSpec.getBooleanOrNull("changed");
            if (var11 == null) {
               String var7 = "Required value was null.";
               throw new IllegalStateException(var7.toString());
            } else {
               boolean changed = var11;
               return new ExitSelection(direction, exit, changed);
            }
         }
      }
   }

   @NotNull
   public AppFunctionData toAppFunctionData(@Nullable AppFunctionDataSpec spec, @NotNull ExitSelection appFunctionSerializable) {
      Intrinsics.checkNotNullParameter(appFunctionSerializable, "appFunctionSerializable");
      Builder builder = this.getAppFunctionDataBuilder(spec, "com.leadaxe.lxbox.appfunctions.ExitSelection");
      String direction = appFunctionSerializable.getDirection();
      builder.setString("direction", direction);
      String exit = appFunctionSerializable.getExit();
      builder.setString("exit", exit);
      boolean changed = appFunctionSerializable.getChanged();
      builder.setBoolean("changed", changed);
      return builder.build();
   }
}
