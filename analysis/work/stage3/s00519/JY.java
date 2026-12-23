package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class JY implements Cloneable {
   private Kj aoc = gH.sT;
   private Kj aod = gH.sT;
   private Kj aoe = gH.sT;
   private Kj aof = gH.sT;

   public float Kn() {
      return this.aoc.Ky();
   }

   public JY g(Kj var1) {
      if (var1 instanceof Kg) {
         throw new RuntimeException("If you need auto padding use auto margin on the child!");
      } else {
         this.aoc = var1;
         return this;
      }
   }

   public float Ko() {
      return this.aoe.Ky();
   }

   public JY h(Kj var1) {
      if (var1 instanceof Kg) {
         throw new RuntimeException("If you need auto padding use auto margin on the child!");
      } else {
         this.aoe = var1;
         return this;
      }
   }

   public float Kp() {
      return this.aod.Ky();
   }

   public JY i(Kj var1) {
      if (var1 instanceof Kg) {
         throw new RuntimeException("If you need auto padding use auto margin on the child!");
      } else {
         this.aod = var1;
         return this;
      }
   }

   public float Kq() {
      return this.aof.Ky();
   }

   public JY j(Kj var1) {
      if (var1 instanceof Kg) {
         throw new RuntimeException("If you need auto padding use auto margin on the child!");
      } else {
         this.aof = var1;
         return this;
      }
   }

   public void b(Kj var1, Kj var2) {
      if (!this.aoc.isInitialized()) {
         this.aoc.a(null, var2, null, Kj.a.HEIGHT);
      }

      if (!this.aod.isInitialized()) {
         this.aod.a(null, var1, null, Kj.a.WIDTH);
      }

      if (!this.aoe.isInitialized()) {
         this.aoe.a(null, var2, null, Kj.a.HEIGHT);
      }

      if (!this.aof.isInitialized()) {
         this.aof.a(null, var1, null, Kj.a.WIDTH);
      }
   }

   public void invalidateSizes() {
      if (this.aoc != null) {
         this.aoc.invalidate();
      }

      if (this.aod != null) {
         this.aod.invalidate();
      }

      if (this.aoe != null) {
         this.aoe.invalidate();
      }

      if (this.aof != null) {
         this.aof.invalidate();
      }
   }

   public void b(JY var1) {
      if (this.aoc != null && !gH.sT.equals(this.aoc)) {
         var1.aoc = this.aoc;
      }

      if (this.aod != null && !gH.sT.equals(this.aod)) {
         var1.aod = this.aod;
      }

      if (this.aoe != null && !gH.sT.equals(this.aoe)) {
         var1.aoe = this.aoe;
      }

      if (this.aof != null && !gH.sT.equals(this.aof)) {
         var1.aof = this.aof;
      }
   }

   public List<String> oG() {
      ArrayList var1 = new ArrayList();
      if (this.Kn() != 0.0F) {
         var1.add("Padding Top: " + this.Kn());
      }

      if (this.Kp() != 0.0F) {
         var1.add("Padding Right: " + this.Kp());
      }

      if (this.Ko() != 0.0F) {
         var1.add("Padding Bottom: " + this.Ko());
      }

      if (this.Kq() != 0.0F) {
         var1.add("Padding Left: " + this.Kq());
      }

      return var1;
   }

   public JY Kr() {
      JY var1 = new JY();
      if (this.aoc != null) {
         var1.aoc = this.aoc.KC();
      }

      if (this.aod != null) {
         var1.aod = this.aod.KC();
      }

      if (this.aoe != null) {
         var1.aoe = this.aoe.KC();
      }

      if (this.aof != null) {
         var1.aof = this.aof.KC();
      }

      return var1;
   }
}
