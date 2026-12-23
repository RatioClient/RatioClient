package net.badlion.a;
import mc.*;

public class aDH extends aDG {
   private final aDL.b cvP = new aDL.b("rect.md5anim", 30);
   private final aDL.b cvQ = new aDL.b("curved.md5anim", 30);
   private final aDL.b cvR = new aDL.b("dynamic.md5anim", 30, 45, 36);
   private final aFk cvS = new aFk();

   public aDH(aDL var1, aCX var2) {
      super("assets/minecraft/blc/textures/cosmetics/cloak/models/", var1, var2);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public aDL.b b(aCZ var1, aCU var2) {
      dF.c var3 = dF.c.DYNAMIC_CURVE;
      if (var2 != null && var2.brE() != null) {
         var3 = var2.brE().bub();
      }

      switch (var3) {
         case RECTANGLE:
            return this.cvP;
         case CURVED_RECTANGLE:
            return this.cvQ;
         case DYNAMIC_CURVE:
            return this.cvR;
         default:
            return null;
      }
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3, aDL.c var4) {
      float var5 = var1.lL() ? 1.5F : 0.0F;
      float var6 = var1.lL() ? -0.6F : 0.0F;
      float var7 = var1.bsZ() ? 0.9F : 0.0F;
      net.badlion.clientcommon.util.aF.glPushMatrix();
      if (var1.cB()) {
         var2.a(Wa.a.BIPED_BODY, 0.0625F);
      }

      if (var1.bsV() == null || var1.bsV().getLeastSignificantBits() == 0L) {
         net.badlion.clientcommon.util.aF.glScaled(0.9, 0.9, 0.9);
      }

      net.badlion.clientcommon.util.aF.glScaled(0.055, 0.055, 0.055);
      if (!db.getInstance().fr().is1_8AndUp() && var1.lL()) {
         db.iW.s(0.0F, -3.5F, 0.0F);
      }

      db.iW.s(0.0F, 0.4F, 3.0F);
      if (var1.lL()) {
         db.iW.A(30.0F, 1.0F, 0.0F, 0.0F);
      }

      db.iW.s(0.0F, var5, 0.15F + var7 + var6);
      db.iW.A(90.0F, 1.0F, 0.0F, 0.0F);
      aNM var8 = db.getInstance().eY().a(var3.bru(), var3.brv());
      if (var8 != null) {
         aOa var9 = var8.bHy();
         if (var9 != null) {
            db.iW.s(var9.bpo(), var9.bpp(), var9.bpq());
            db.iW.r(var9.getScale(), var9.getScale(), var9.getScale());
         }
      }

      boolean var20 = true;
      if (var3.brE() != null) {
         var20 = var3.brE().buc();
      }

      var20 &= !var1.bsZ();
      super.a(var1, var3);
      aDf var10 = var1.c(var4);
      aCP var11 = var10.btW();
      double var12 = Math.pow(var1.bte(), 2.0) + Math.pow(var1.btg(), 2.0) + Math.pow(var1.Xi(), 2.0) * 2.5;
      boolean var14 = var12 >= var11.csx / 2.0 && var12 > (var1.lL() ? 0.03 : 0.1);
      long var15 = (long)(((double)db.getInstance().eY().aAi() + db.minecraft.UR().ake()) * 50.0);
      var11.csx = var12;
      var11.csw = var11.csw == -1L ? var15 : var11.csw;
      boolean var17 = db.minecraft.Vs();
      aHs var18 = var10.btU();
      float var19 = var17 ? 0.0F : (var14 ? 1.2F : -1.6F) * (float)(var15 - var11.csw) / (var1.lL() ? 2000.0F : 1000.0F);
      var18.a(var20, var1.lL(), var19, var3);
      var11.csw = var15;
      if (var8 != null && var8.bHK() != null) {
         this.cvS.o(new aFk.a(var3, var1, var18, var2));
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
      return true;
   }
}
