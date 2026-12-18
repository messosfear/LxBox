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
public final class $ApiResponseFactory implements AppFunctionSerializableFactory<ApiResponse> {
   @NotNull
   public ApiResponse fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
      Intrinsics.checkNotNullParameter(appFunctionData, "appFunctionData");
      AppFunctionData appFunctionDataWithSpec = this.getAppFunctionDataWithSpec(appFunctionData, "com.leadaxe.lxbox.appfunctions.ApiResponse");
      Integer var10000 = appFunctionDataWithSpec.getIntOrNull("status");
      if (var10000 == null) {
         String var7 = "Required value was null.";
         throw new IllegalStateException(var7.toString());
      } else {
         int status = var10000.intValue();
         String var8 = appFunctionDataWithSpec.getStringOrNull("body");
         if (var8 == null) {
            String var6 = "Required value was null.";
            throw new IllegalStateException(var6.toString());
         } else {
            String body = var8;
            return new ApiResponse(status, body);
         }
      }
   }

   @NotNull
   public AppFunctionData toAppFunctionData(@Nullable AppFunctionDataSpec spec, @NotNull ApiResponse appFunctionSerializable) {
      Intrinsics.checkNotNullParameter(appFunctionSerializable, "appFunctionSerializable");
      Builder builder = this.getAppFunctionDataBuilder(spec, "com.leadaxe.lxbox.appfunctions.ApiResponse");
      int status = appFunctionSerializable.getStatus();
      builder.setInt("status", status);
      String body = appFunctionSerializable.getBody();
      builder.setString("body", body);
      return builder.build();
   }
}
