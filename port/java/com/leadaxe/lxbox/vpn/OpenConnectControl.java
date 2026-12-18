package com.leadaxe.lxbox.vpn;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface OpenConnectControl {
   @NotNull
   Map<String, Object> openConnectSnapshot();

   @Nullable
   String submitOpenConnectForm(@NotNull String var1, @NotNull String var2, @NotNull List<Pair<String, String>> var3);

   @Nullable
   String cancelOpenConnectChallenge(@NotNull String var1, @NotNull String var2);

   @Nullable
   String startOpenConnectCallback(@NotNull String var1, @NotNull String var2, int var3, @NotNull List<String> var4);

   void stopOpenConnectCallback(boolean var1);

   // $VF: synthetic method
   static void stopOpenConnectCallback$default(OpenConnectControl var0, boolean var1, int var2, Object var3) {
      if (var3 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopOpenConnectCallback");
      } else {
         if ((var2 & 1) != 0) {
            var1 = false;
         }

         var0.stopOpenConnectCallback(var1);
      }
   }

      public static final class DefaultImpls {
      // $VF: synthetic method
      public static void stopOpenConnectCallback$default(OpenConnectControl var0, boolean var1, int var2, Object var3) {
         OpenConnectControl.stopOpenConnectCallback$default(var0, var1, var2, var3);
      }
   }
}
