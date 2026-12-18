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
public final class $UrlCheckReportFactory implements AppFunctionSerializableFactory<UrlCheckReport> {
   @NotNull
   public UrlCheckReport fromAppFunctionData(@NotNull AppFunctionData appFunctionData) {
      Intrinsics.checkNotNullParameter(appFunctionData, "appFunctionData");
      AppFunctionData appFunctionDataWithSpec = this.getAppFunctionDataWithSpec(appFunctionData, "com.leadaxe.lxbox.appfunctions.UrlCheckReport");
      $RouteInfoFactory routeInfoFactory = new $RouteInfoFactory();
      String var10000 = appFunctionDataWithSpec.getStringOrNull("outcome");
      if (var10000 == null) {
         String var15 = "Required value was null.";
         throw new IllegalStateException(var15.toString());
      } else {
         String outcome = var10000;
         var10000 = appFunctionDataWithSpec.getStringOrNull("failedStage");
         if (var10000 == null) {
            String var16 = "Required value was null.";
            throw new IllegalStateException(var16.toString());
         } else {
            String failedStage = var10000;
            var10000 = appFunctionDataWithSpec.getStringOrNull("error");
            if (var10000 == null) {
               String var17 = "Required value was null.";
               throw new IllegalStateException(var17.toString());
            } else {
               String error = var10000;
               Integer var24 = appFunctionDataWithSpec.getIntOrNull("httpStatus");
               if (var24 == null) {
                  String var18 = "Required value was null.";
                  throw new IllegalStateException(var18.toString());
               } else {
                  int httpStatus = var24.intValue();
                  Integer var25 = appFunctionDataWithSpec.getIntOrNull("elapsedMs");
                  if (var25 == null) {
                     String var19 = "Required value was null.";
                     throw new IllegalStateException(var19.toString());
                  } else {
                     int elapsedMs = var25.intValue();
                     AppFunctionData var26 = appFunctionDataWithSpec.getAppFunctionData("route");
                     if (var26 == null) {
                        String var20 = "Required value was null.";
                        throw new IllegalStateException(var20.toString());
                     } else {
                        AppFunctionData routeData = var26;
                        RouteInfo route = routeInfoFactory.fromAppFunctionData(routeData);
                        List var27 = appFunctionDataWithSpec.getStringList("findings");
                        if (var27 == null) {
                           String var21 = "Required value was null.";
                           throw new IllegalStateException(var21.toString());
                        } else {
                           List findings = var27;
                           var10000 = appFunctionDataWithSpec.getStringOrNull("advice");
                           if (var10000 == null) {
                              String var14 = "Required value was null.";
                              throw new IllegalStateException(var14.toString());
                           } else {
                              String advice = var10000;
                              return new UrlCheckReport(outcome, failedStage, error, httpStatus, elapsedMs, route, findings, advice);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @NotNull
   public AppFunctionData toAppFunctionData(@Nullable AppFunctionDataSpec spec, @NotNull UrlCheckReport appFunctionSerializable) {
      Intrinsics.checkNotNullParameter(appFunctionSerializable, "appFunctionSerializable");
      $RouteInfoFactory routeInfoFactory = new $RouteInfoFactory();
      Builder builder = this.getAppFunctionDataBuilder(spec, "com.leadaxe.lxbox.appfunctions.UrlCheckReport");
      String outcome = appFunctionSerializable.getOutcome();
      builder.setString("outcome", outcome);
      String failedStage = appFunctionSerializable.getFailedStage();
      builder.setString("failedStage", failedStage);
      String error = appFunctionSerializable.getError();
      builder.setString("error", error);
      int httpStatus = appFunctionSerializable.getHttpStatus();
      builder.setInt("httpStatus", httpStatus);
      int elapsedMs = appFunctionSerializable.getElapsedMs();
      builder.setInt("elapsedMs", elapsedMs);
      RouteInfo route = appFunctionSerializable.getRoute();
      AppFunctionDataSpec var10003;
      if (spec != null) {
         String var10005 = route.getClass().getCanonicalName();
         if (var10005 == null) {
            String advice = "Required value was null.";
            throw new IllegalStateException(advice.toString());
         }

         var10003 = spec.getPropertyObjectSpec("route", var10005);
      } else {
         var10003 = null;
      }

      builder.setAppFunctionData("route", routeInfoFactory.toAppFunctionData(var10003, route));
      List findings = appFunctionSerializable.getFindings();
      builder.setStringList("findings", findings);
      String advice = appFunctionSerializable.getAdvice();
      builder.setString("advice", advice);
      return builder.build();
   }
}
