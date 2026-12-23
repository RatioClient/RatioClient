package net.badlion.a;
import mc.*;

public class ama {
   private final net.badlion.clientcommon.util.p bwH;
   private final net.badlion.clientcommon.util.p bwI;
   private final alw bwJ;

   public ama(double var1, double var3, alw var5) {
      this.bwH = new net.badlion.clientcommon.util.p(var1, net.badlion.clientcommon.util.p.a.LINEAR);
      this.bwI = new net.badlion.clientcommon.util.p(var3, net.badlion.clientcommon.util.p.a.LINEAR);
      this.bwJ = var5;
   }

   public static net.badlion.a.ama a(int var0, int var1, alw var2) {
      return new net.badlion.a.ama(var0 * 32 + var2.bvj.x(), var1 * 32 + var2.bvj.y(), var2);
   }

   public double aMa() {
      return this.bwH.getValue();
   }

   public double aMb() {
      return this.bwI.getValue();
   }

   public void J(double var1) {
      this.bwH.d(var1, 0L);
   }

   public void K(double var1) {
      this.bwI.d(var1, 0L);
   }

   public void b(double var1, long var3) {
      this.bwH.d(var1, var3);
   }

   public void c(double var1, long var3) {
      this.bwI.d(var1, var3);
   }

   public int aMc() {
      return (int)((this.bwH.getValue() - this.bwJ.bvj.x()) / 32.0);
   }

   public int aMd() {
      return (int)((this.bwI.getValue() - this.bwJ.bvj.y()) / 32.0);
   }

   public double b(alj var1) {
      int var2 = this.bwJ.aKT();
      int var3 = this.bwJ.aKU();
      double var4 = 0.0;
      if (var3 > var2) {
         var4 += 0.5 / var2;
      }

      double var6 = (this.bwH.getValue() - this.bwJ.bvj.x()) / 32.0;
      return (var4 + var6 / Math.max(var2, var3)) * (100.0 - var1.aKz() * 2.0);
   }

   public double c(alj var1) {
      int var2 = this.bwJ.aKT();
      int var3 = this.bwJ.aKU();
      double var4 = 0.0;
      if (var2 > var3) {
         var4 += 0.5 / var3;
      }

      double var6 = (this.bwI.getValue() - this.bwJ.bvj.y()) / 32.0;
      return (var4 + var6 / Math.max(var2, var3)) * (100.0 - var1.aKz() * 2.0);
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof net.badlion.a.ama && ((net.badlion.a.ama)var1).aMc() == this.aMc() && ((net.badlion.a.ama)var1).aMd() == this.aMd();
   }
}
