package com.leadaxe.lxbox.appfunctions;

import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.AppFunctionDataSpec;
import androidx.appfunctions.AppFunctionData.Builder;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(33)
public final class $ExitListFactory implements AppFunctionSerializableFactory<ExitList> {
   @NotNull
   public ExitList fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
      Intrinsics.checkNotNullParameter(appFunctionData, "appFunctionData");
      AppFunctionData appFunctionDataWithSpec = this.getAppFunctionDataWithSpec(appFunctionData, "com.leadaxe.lxbox.appfunctions.ExitList");
      String var10000 = appFunctionDataWithSpec.getStringOrNull("direction");
      if (var10000 == null) {
         String var9 = "Required value was null.";
         throw new IllegalStateException(var9.toString());
      } else {
         String direction = var10000;
         List var12 = appFunctionDataWithSpec.getStringList("exits");
         if (var12 == null) {
            String var10 = "Required value was null.";
            throw new IllegalStateException(var10.toString());
         } else {
            List exits = var12;
            Integer var13 = appFunctionDataWithSpec.getIntOrNull("total");
            if (var13 == null) {
               String var11 = "Required value was null.";
               throw new IllegalStateException(var11.toString());
            } else {
               int total = var13.intValue();
               Boolean var14 = appFunctionDataWithSpec.getBooleanOrNull("truncated");
               if (var14 == null) {
                  String var8 = "Required value was null.";
                  throw new IllegalStateException(var8.toString());
               } else {
                  boolean truncated = var14;
                  return new ExitList(direction, exits, total, truncated);
               }
            }
         }
      }
   }

   @NotNull
   public AppFunctionData toAppFunctionData(@Nullable AppFunctionDataSpec spec, @NotNull ExitList appFunctionSerializable) {
      Intrinsics.checkNotNullParameter(appFunctionSerializable, "appFunctionSerializable");
      Builder builder = this.getAppFunctionDataBuilder(spec, "com.leadaxe.lxbox.appfunctions.ExitList");
      String direction = appFunctionSerializable.getDirection();
      builder.setString("direction", direction);
      List exits = appFunctionSerializable.getExits();
      builder.setStringList("exits", exits);
      int total = appFunctionSerializable.getTotal();
      builder.setInt("total", total);
      boolean truncated = appFunctionSerializable.getTruncated();
      builder.setBoolean("truncated", truncated);
      return builder.build();
   }
}
