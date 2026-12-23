package net.badlion.a;
import mc.*;

public class aPN implements Wm {
   private final avo cVV;
   private Wn cVW;
   private Wo cVX;

   public aPN(avo var1) {
      this.cVV = var1;
   }

   @Override
   public Wn aft() {
      if (this.cVW == null) {
         this.cVW = new aPO(this.cVV.d());
      }

      return this.cVW;
   }

   @Override
   public void k(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.cVV.b(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, float var6, float var7, float var8, float var9) {
      throw new UnsupportedOperationException("1.14 method");
   }

   @Override
   public int afu() {
      return this.cVV.r;
   }

   @Override
   public Wo afv() {
      if (this.cVX == null) {
         this.cVX = new aPP(this.cVV.h());
      }

      return this.cVX;
   }

   @Override
   public boolean afw() {
      return bfc.c != null && bfc.b > 0;
   }

   public avo bJu() {
      return this.cVV;
   }
}
