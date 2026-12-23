package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class JX implements Cloneable {
   private Kj anY = gH.sT;
   private Kj anZ = gH.sT;
   private Kj aoa = gH.sT;
   private Kj aob = gH.sT;

   public float Ke() {
      return this.anY != null && !(this.anY instanceof Kg) ? this.anY.Ky() : 0.0F;
   }

   public JX c(Kj var1) {
      this.anY = var1;
      return this;
   }

   public float Kf() {
      return this.aoa != null && !(this.aoa instanceof Kg) ? this.aoa.Ky() : 0.0F;
   }

   public JX d(Kj var1) {
      this.aoa = var1;
      return this;
   }

   public float Kg() {
      return this.anZ != null && !(this.anZ instanceof Kg) ? this.anZ.Ky() : 0.0F;
   }

   public JX e(Kj var1) {
      this.anZ = var1;
      return this;
   }

   public float Kh() {
      return this.aob != null && !(this.aob instanceof Kg) ? this.aob.Ky() : 0.0F;
   }

   public JX f(Kj var1) {
      this.aob = var1;
      return this;
   }

   public Kj Ki() {
      return this.anY;
   }

   public Kj Kj() {
      return this.aoa;
   }

   public Kj Kk() {
      return this.anZ;
   }

   public Kj Kl() {
      return this.aob;
   }

   public void o(zu<?> var1) {
      Kj var2 = null;
      Kj var3 = null;
      if (var1 != null) {
         var2 = var1.nk();
         var3 = var1.nl();
      }

      if (!this.anY.isInitialized()) {
         this.anY.a(var1, var3, var1, Kj.a.HEIGHT);
      }

      if (!this.anZ.isInitialized()) {
         this.anZ.a(var1, var2, var1, Kj.a.WIDTH);
      }

      if (!this.aoa.isInitialized()) {
         this.aoa.a(var1, var3, var1, Kj.a.HEIGHT);
      }

      if (!this.aob.isInitialized()) {
         this.aob.a(var1, var2, var1, Kj.a.WIDTH);
      }
   }

   public void invalidateSizes() {
      if (this.anY != null) {
         this.anY.invalidate();
      }

      if (this.anZ != null) {
         this.anZ.invalidate();
      }

      if (this.aoa != null) {
         this.aoa.invalidate();
      }

      if (this.aob != null) {
         this.aob.invalidate();
      }
   }

   public void c(JX var1) {
      if (this.anY != null && !gH.sT.equals(this.anY)) {
         var1.anY = this.anY;
      }

      if (this.anZ != null && !gH.sT.equals(this.anZ)) {
         var1.anZ = this.anZ;
      }

      if (this.aoa != null && !gH.sT.equals(this.aoa)) {
         var1.aoa = this.aoa;
      }

      if (this.aob != null && !gH.sT.equals(this.aob)) {
         var1.aob = this.aob;
      }
   }

   public List<String> oG() {
      return this.cF("");
   }

   public List<String> cF(String var1) {
      ArrayList var2 = new ArrayList();
      if (this.anY instanceof Kg) {
         var2.add(var1 + "Margin Top: Auto");
      } else if (this.Ke() != 0.0F) {
         var2.add(var1 + "Margin Top: " + this.Ke());
      }

      if (this.anZ instanceof Kg) {
         var2.add(var1 + "Margin Right: Auto");
      } else if (this.Kg() != 0.0F) {
         var2.add(var1 + "Margin Right: " + this.Kg());
      }

      if (this.aoa instanceof Kg) {
         var2.add(var1 + "Margin Bottom: Auto");
      } else if (this.Kf() != 0.0F) {
         var2.add(var1 + "Margin Bottom: " + this.Kf());
      }

      if (this.aob instanceof Kg) {
         var2.add(var1 + "Margin Left: Auto");
      } else if (this.Kh() != 0.0F) {
         var2.add(var1 + "Margin Left: " + this.Kh());
      }

      return var2;
   }

   public JX Km() {
      JX var1 = new JX();
      if (this.anY != null) {
         var1.anY = this.anY.KC();
      }

      if (this.anZ != null) {
         var1.anZ = this.anZ.KC();
      }

      if (this.aoa != null) {
         var1.aoa = this.aoa.KC();
      }

      if (this.aob != null) {
         var1.aob = this.aob.KC();
      }

      return var1;
   }
}
