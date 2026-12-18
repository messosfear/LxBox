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
public final class $ExitCheckFactory implements AppFunctionSerializableFactory<ExitCheck> {
   @NotNull
   public ExitCheck fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
      Intrinsics.checkNotNullParameter(appFunctionData, "appFunctionData");
      AppFunctionData appFunctionDataWithSpec = this.getAppFunctionDataWithSpec(appFunctionData, "com.leadaxe.lxbox.appfunctions.ExitCheck");
      String var10000 = appFunctionDataWithSpec.getStringOrNull("outcome");
      if (var10000 == null) {
         String var10 = "Required value was null.";
         throw new IllegalStateException(var10.toString());
      } else {
         String outcome = var10000;
         var10000 = appFunctionDataWithSpec.getStringOrNull("country");
         if (var10000 == null) {
            String var11 = "Required value was null.";
            throw new IllegalStateException(var11.toString());
         } else {
            String country = var10000;
            var10000 = appFunctionDataWithSpec.getStringOrNull("ip");
            if (var10000 == null) {
               String var12 = "Required value was null.";
               throw new IllegalStateException(var12.toString());
            } else {
               String ip = var10000;
               var10000 = appFunctionDataWithSpec.getStringOrNull("exit");
               if (var10000 == null) {
                  String var13 = "Required value was null.";
                  throw new IllegalStateException(var13.toString());
               } else {
                  String exit = var10000;
                  var10000 = appFunctionDataWithSpec.getStringOrNull("error");
                  if (var10000 == null) {
                     String var9 = "Required value was null.";
                     throw new IllegalStateException(var9.toString());
                  } else {
                     String error = var10000;
                     return new ExitCheck(outcome, country, ip, exit, error);
                  }
               }
            }
         }
      }
   }

   @NotNull
   public AppFunctionData toAppFunctionData(@Nullable AppFunctionDataSpec spec, @NotNull ExitCheck appFunctionSerializable) {
      Intrinsics.checkNotNullParameter(appFunctionSerializable, "appFunctionSerializable");
      Builder builder = this.getAppFunctionDataBuilder(spec, "com.leadaxe.lxbox.appfunctions.ExitCheck");
      String outcome = appFunctionSerializable.getOutcome();
      builder.setString("outcome", outcome);
      String country = appFunctionSerializable.getCountry();
      builder.setString("country", country);
      String ip = appFunctionSerializable.getIp();
      builder.setString("ip", ip);
      String exit = appFunctionSerializable.getExit();
      builder.setString("exit", exit);
      String error = appFunctionSerializable.getError();
      builder.setString("error", error);
      return builder.build();
   }
}
