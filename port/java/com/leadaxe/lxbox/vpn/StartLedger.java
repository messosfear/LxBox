package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class StartLedger {
   @NotNull
   public static final StartLedger.Companion Companion = new StartLedger.Companion(null);
   private volatile int lastDelivered;
   private volatile int generation;

   public final int getGeneration() {
      return this.generation;
   }

   public final void delivered(int startId) {
      if (startId > this.lastDelivered) {
         this.lastDelivered = startId;
      }
   }

   public final int begin() {
      this.generation++;
      return this.generation;
   }

   public final int stopToken() {
      return this.lastDelivered;
   }

   public final boolean owns(int gen) {
      return gen == this.generation;
   }

      public static final class Companion {
      private Companion() {
      }

      public final boolean systemStops(int token, int lastRequested) {
         return token == lastRequested;
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
