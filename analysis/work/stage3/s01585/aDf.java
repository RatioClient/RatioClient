package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public final class aDf {
   private final aDL.c cuz;
   private final List<aHs<aHp>> cuA;
   public int cuB;
   private aCP cuC;
   private aCR cuD;
   private aCQ cuE;
   private aCS cuF;

   public aDf(aDL.c var1) {
      this.cuz = var1;
      this.cuA = new ArrayList<>(var1.bvd().size());

      for (int var2 = 0; var2 < var1.bvd().size(); var2++) {
         this.cuA.add(null);
      }
   }

   public void hS(int var1) {
      this.cuB = XG.O(var1, 0, this.cuz.bvd().size() - 1);
   }

   public void free() {
      int var1 = 0;

      for (int var2 = this.cuA.size(); var1 < var2; var1++) {
         aHs var3 = this.cuA.get(var1);
         if (var3 != null) {
            this.cuA.set(var1, null);
            var3.free();
         }
      }
   }

   public aHs<aHp> btU() {
      int var1 = this.cuB;
      aHs var2 = this.cuA.get(var1);
      if (var2 == null) {
         var2 = new aHs(this.cuz.hV(var1));
         this.cuA.set(var1, var2);
         var2.init(0);
      }

      return var2;
   }

   public aHs<aHp> btV() {
      return this.cuA.get(this.cuB);
   }

   public aCP btW() {
      aCP var1 = this.cuC;
      return var1 == null ? (this.cuC = new aCP()) : var1;
   }

   public aCR btX() {
      aCR var1 = this.cuD;
      return var1 == null ? (this.cuD = new aCR()) : var1;
   }

   public aCQ btY() {
      aCQ var1 = this.cuE;
      return var1 == null ? (this.cuE = new aCQ()) : var1;
   }

   public aCS btZ() {
      aCS var1 = this.cuF;
      return var1 == null ? (this.cuF = new aCS()) : var1;
   }
}
