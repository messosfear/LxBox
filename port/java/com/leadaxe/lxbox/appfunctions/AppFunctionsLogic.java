package com.leadaxe.lxbox.appfunctions;

import com.leadaxe.lxbox.vpn.VpnStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nAppFunctionsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppFunctionsLogic.kt\ncom/leadaxe/lxbox/appfunctions/AppFunctionsLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1586#2:75\n1661#2,3:76\n*S KotlinDebug\n*F\n+ 1 AppFunctionsLogic.kt\ncom/leadaxe/lxbox/appfunctions/AppFunctionsLogic\n*L\n28#1:75\n28#1:76,3\n*E\n"})
public final class AppFunctionsLogic {
   @NotNull
   public static final AppFunctionsLogic INSTANCE = new AppFunctionsLogic();
   public static final long SETTLE_TIMEOUT_MS = 15000L;
   public static final long POLL_INTERVAL_MS = 200L;
   @NotNull
   public static final String MSG_DISABLED = "AI assistant control is turned off in L×Box settings.";
   @NotNull
   public static final String MSG_NO_PERMISSION = "VPN permission is not granted. Open L×Box and connect once.";
   @NotNull
   public static final String MSG_NO_CONFIG = "No configuration. Open L×Box and add a server.";
   @NotNull
   private static final String DECLARING_CLASS = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions";
   @NotNull
   private static final List<String> FUNCTION_IDS;

   private AppFunctionsLogic() {
   }

   @NotNull
   public final List<String> getFUNCTION_IDS() {
      return FUNCTION_IDS;
   }

   @NotNull
   public final String statusValue(@NotNull VpnStatus s) {
      Intrinsics.checkNotNullParameter(s, "s");

      return switch (s) {
         case Stopped -> "stopped";
         case Starting -> "starting";
         case Started -> "started";
         case Stopping -> "stopping";
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public final boolean isTransient(@NotNull VpnStatus s) {
      Intrinsics.checkNotNullParameter(s, "s");
      return s == VpnStatus.Starting || s == VpnStatus.Stopping;
   }

   @NotNull
   public final AppFunctionsLogic.StartDecision decideStart(@NotNull VpnStatus status, boolean needsConsent, boolean hasConfig) {
      Intrinsics.checkNotNullParameter(status, "status");
      return status != VpnStatus.Started && status != VpnStatus.Starting
         ? (
            needsConsent
               ? AppFunctionsLogic.StartDecision.NoPermission.INSTANCE
               : (!hasConfig ? AppFunctionsLogic.StartDecision.NoConfig.INSTANCE : AppFunctionsLogic.StartDecision.Start.INSTANCE)
         )
         : AppFunctionsLogic.StartDecision.AlreadyRunning.INSTANCE;
   }

   public final boolean hasConfig(@NotNull String raw) {
      Intrinsics.checkNotNullParameter(raw, "raw");
      String t = StringsKt.trim(raw).toString();
      return t.length() > 0 && !Intrinsics.areEqual(t, "{}");
   }

   public final boolean isSettled(@NotNull VpnStatus current, @NotNull VpnStatus target, boolean seenTransient) {
      Intrinsics.checkNotNullParameter(current, "current");
      Intrinsics.checkNotNullParameter(target, "target");
      return current == target || seenTransient && !this.isTransient(current);
   }

   static {
      String[] var0 = new String[]{
         "startVpn", "stopVpn", "getVpnStatus", "listExits", "checkUrl", "checkExit", "findApps", "selectExit", "getApiHelp", "callApi"
      };
      Iterable var10 = CollectionsKt.listOf(var0);
      int $i$f$map_1_28 = 0;
      var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10));
      int $i$f$mapTo_2_75 = 0;

      for (Object item_2 : var10) {
         String var7 = (String)item_2;
         int $i$a$_map_AppFunctionsLogic$FUNCTION_IDS$1_3_77_0 = 0;
         destination_2.add("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#" + var7);
      }

      FUNCTION_IDS = (List<String>)destination_2;
   }

      public abstract static sealed class StartDecision
      permits AppFunctionsLogic.StartDecision.AlreadyRunning,
      AppFunctionsLogic.StartDecision.NoConfig,
      AppFunctionsLogic.StartDecision.NoPermission,
      AppFunctionsLogic.StartDecision.Start {
      private StartDecision() {
      }

      // $VF: synthetic method
      public StartDecision(DefaultConstructorMarker $constructor_marker) {

this();

      }

            public static final class AlreadyRunning extends AppFunctionsLogic.StartDecision {
         @NotNull
         public static final AppFunctionsLogic.StartDecision.AlreadyRunning INSTANCE = new AppFunctionsLogic.StartDecision.AlreadyRunning();

         private AlreadyRunning() {

super(null);

         }
      }

            public static final class NoConfig extends AppFunctionsLogic.StartDecision {
         @NotNull
         public static final AppFunctionsLogic.StartDecision.NoConfig INSTANCE = new AppFunctionsLogic.StartDecision.NoConfig();

         private NoConfig() {

super(null);

         }
      }

            public static final class NoPermission extends AppFunctionsLogic.StartDecision {
         @NotNull
         public static final AppFunctionsLogic.StartDecision.NoPermission INSTANCE = new AppFunctionsLogic.StartDecision.NoPermission();

         private NoPermission() {

super(null);

         }
      }

            public static final class Start extends AppFunctionsLogic.StartDecision {
         @NotNull
         public static final AppFunctionsLogic.StartDecision.Start INSTANCE = new AppFunctionsLogic.StartDecision.Start();

         private Start() {

super(null);

         }
      }
   }

   // $VF: synthetic class
      public static final class WhenMappings {
      // $VF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[VpnStatus.values().length];

         try {
            var0[VpnStatus.Stopped.ordinal()] = 1;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[VpnStatus.Starting.ordinal()] = 2;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[VpnStatus.Started.ordinal()] = 3;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[VpnStatus.Stopping.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
