package net.badlion.a;
import mc.*;

public class Wi implements VZ {
   private boolean aLI;
   private boolean lighting;
   private final Wf ja;

   public Wi(Wf var1) {
      this.ja = var1;
   }

   @Override
   public void m(int var1, boolean var2) {
      this.aLI = var2;
      if (var2) {
         db.iW.dM(true);
         db.iW.aej();
         db.iW.aen();
         db.iW.aea();
         if (this.lighting = db.iW.adU()) {
            db.iW.adW();
         }
      }

      this.ja.a(var1, Wf.a.POSITION_COLOR);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var7, var8, var9, var10);
   }

   @Override
   public void a(
      float var1, float var2, float var3, float var4, float var5, float var6, net.badlion.clientcommon.util.U var7, net.badlion.clientcommon.util.U var8
   ) {
      float[] var9 = var7.bAT();
      float[] var10 = var8.bAT();
      this.a(var1, var2, var3, var4, var5, var6, var9[0], var9[1], var9[2], var9[3], var10[0], var10[1], var10[2], var10[3]);
   }

   @Override
   public void RH() {
      this.ja.RH();
      if (this.aLI) {
         db.iW.adZ();
         db.iW.aem();
         db.iW.aei();
         db.iW.dM(false);
         if (this.lighting) {
            db.iW.adV();
         }
      }
   }

   private void a(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      this.ja.A(var1, var2, var3).B(var7, var8, var9, var10).endVertex();
      this.ja.A(var4, var5, var6).B(var11, var12, var13, var14).endVertex();
   }

   @Override
   public void p(double var1) {
      db.iW.ci((float)var1);
   }
}
