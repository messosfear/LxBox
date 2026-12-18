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
public final class $AppMatchFactory implements AppFunctionSerializableFactory<AppMatch> {
   @NotNull
   public AppMatch fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
      Intrinsics.checkNotNullParameter(appFunctionData, "appFunctionData");
      AppFunctionData appFunctionDataWithSpec = this.getAppFunctionDataWithSpec(appFunctionData, "com.leadaxe.lxbox.appfunctions.AppMatch");
      String var10000 = appFunctionDataWithSpec.getStringOrNull("packageName");
      if (var10000 == null) {
         String var7 = "Required value was null.";
         throw new IllegalStateException(var7.toString());
      } else {
         String packageName = var10000;
         var10000 = appFunctionDataWithSpec.getStringOrNull("label");
         if (var10000 == null) {
            String var6 = "Required value was null.";
            throw new IllegalStateException(var6.toString());
         } else {
            String label = var10000;
            return new AppMatch(packageName, label);
         }
      }
   }

   @NotNull
   public AppFunctionData toAppFunctionData(@Nullable AppFunctionDataSpec spec, @NotNull AppMatch appFunctionSerializable) {
      Intrinsics.checkNotNullParameter(appFunctionSerializable, "appFunctionSerializable");
      Builder builder = this.getAppFunctionDataBuilder(spec, "com.leadaxe.lxbox.appfunctions.AppMatch");
      String packageName = appFunctionSerializable.getPackageName();
      builder.setString("packageName", packageName);
      String label = appFunctionSerializable.getLabel();
      builder.setString("label", label);
      return builder.build();
   }
}
