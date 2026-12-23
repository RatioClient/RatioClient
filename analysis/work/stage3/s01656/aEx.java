package net.badlion.a;
import mc.*;

import org.joml.Vector2i;
import org.joml.Vector4f;

public class aEx extends aEz {
   private static final Vector4f[] cxM = new Vector4f[]{
      new Vector4f(1.0F, 0.6F, 0.3F, 1.0F),
      new Vector4f(0.8F, 0.8F, 0.8F, 1.0F),
      new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
      new Vector4f(1.0F, 1.0F, 0.5F, 1.0F),
      new Vector4f(0.0F, 1.0F, 1.0F, 1.0F),
      new Vector4f(0.7F, 0.2F, 1.0F, 1.0F)
   };
   private boolean cxN = false;

   public aEx(aNM var1, aDl var2) {
      super(var1, var2);
   }

   @Override
   protected void c(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      super.c(var1, var2, var3, var4);
      this.a(var1, var2, var3);
   }

   private void a(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3) {
      this.cxN = true;
      this.ar(var2);
      dF var4 = db.getInstance().getActiveModProfile().getBetterframesConfig();
      Lk var5 = var3.isFirstPerson() ? db.jv : db.getInstance().eY().bsh();
      boolean var6 = var5.isSupported() && var4.getShowCosmeticEffects().booleanValue();
      if (var6) {
         var5.LK();
         var5.LL();
      }

      aNL var7 = this.bvE().bHA().bHZ();
      Vector4f var8 = this.a(var2, var7);
      db.iW.color(var8.x, var8.y, var8.z, var8.w);
      aDC.cvz = var8;
      Vector2i var9 = net.badlion.clientcommon.util.aF.cGd;
      net.badlion.clientcommon.util.aF.cGd = new Vector2i(240, 240);
      super.c(var1, var2, var3, false);
      net.badlion.clientcommon.util.aF.cGd = var9;
      aDC.cvz = null;
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (var6) {
         var5.LM();
         var5.LN();
      }

      this.cxN = false;
   }

   private Vector4f a(Vg var1, aNL var2) {
      float var3 = var2.bqZ();
      float var4 = var2.bra();
      float var5 = var2.brb();
      float var6 = var2.getAlpha();
      return var3 == 0.0F && var4 == 0.0F && var5 == 0.0F && var6 == 0.0F ? this.ax(var1) : net.badlion.clientcommon.util.bi.G(var3, var4, var5, var6);
   }

   private Vector4f ax(Vg var1) {
      if (var1.m(aEp.cxB)) {
         return cxM[1];
      } else if (var1.m(aEp.bGt)) {
         return cxM[2];
      } else if (var1.m(aEp.cxC)) {
         return cxM[3];
      } else if (var1.m(aEp.cxD)) {
         return cxM[4];
      } else {
         return var1.m(aEp.cxE) ? cxM[5] : cxM[0];
      }
   }

   @Override
   protected aEA c(Vg var1, boolean var2) {
      aNM var3 = this.bvE();
      int var4 = var3.bru();
      String var5 = this.bvB();
      if (!this.cxN) {
         return super.c(var1, var2);
      } else {
         aEA var6 = new aEA(var5 + "-glow", "blc/textures/cosmetics/sword/" + var4 + "/glow");
         if (var2) {
            boolean var7 = var3.bHE() == aNT.LINEAR;
            db.jl.a(var6.key, var6.bvR(), var7, var7);
         }

         return var6;
      }
   }

   @Override
   public boolean aq(Vg var1) {
      return !this.cxN ? super.aq(var1) : db.jl.md(this.bvB() + "-glow");
   }
}
