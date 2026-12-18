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
public final class $RouteInfoFactory implements AppFunctionSerializableFactory<RouteInfo> {
   @NotNull
   public RouteInfo fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
      Intrinsics.checkNotNullParameter(appFunctionData, "appFunctionData");
      AppFunctionData appFunctionDataWithSpec = this.getAppFunctionDataWithSpec(appFunctionData, "com.leadaxe.lxbox.appfunctions.RouteInfo");
      String var10000 = appFunctionDataWithSpec.getStringOrNull("direction");
      if (var10000 == null) {
         String var9 = "Required value was null.";
         throw new IllegalStateException(var9.toString());
      } else {
         String direction = var10000;
         var10000 = appFunctionDataWithSpec.getStringOrNull("exit");
         if (var10000 == null) {
            String var10 = "Required value was null.";
            throw new IllegalStateException(var10.toString());
         } else {
            String exit = var10000;
            Boolean var13 = appFunctionDataWithSpec.getBooleanOrNull("direct");
            if (var13 == null) {
               String var11 = "Required value was null.";
               throw new IllegalStateException(var11.toString());
            } else {
               boolean direct = var13;
               Boolean var14 = appFunctionDataWithSpec.getBooleanOrNull("blocked");
               if (var14 == null) {
                  String var8 = "Required value was null.";
                  throw new IllegalStateException(var8.toString());
               } else {
                  boolean blocked = var14;
                  return new RouteInfo(direction, exit, direct, blocked);
               }
            }
         }
      }
   }

   @NotNull
   public AppFunctionData toAppFunctionData(@Nullable AppFunctionDataSpec spec, @NotNull RouteInfo appFunctionSerializable) {
      Intrinsics.checkNotNullParameter(appFunctionSerializable, "appFunctionSerializable");
      Builder builder = this.getAppFunctionDataBuilder(spec, "com.leadaxe.lxbox.appfunctions.RouteInfo");
      String direction = appFunctionSerializable.getDirection();
      builder.setString("direction", direction);
      String exit = appFunctionSerializable.getExit();
      builder.setString("exit", exit);
      boolean direct = appFunctionSerializable.getDirect();
      builder.setBoolean("direct", direct);
      boolean blocked = appFunctionSerializable.getBlocked();
      builder.setBoolean("blocked", blocked);
      return builder.build();
   }
}
