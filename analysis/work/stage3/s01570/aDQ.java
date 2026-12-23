package net.badlion.a;
import mc.*;

public class aDQ extends aDG {
   private final aDL.b cwu = new aDL.b("flapping.md5anim", 80, false);

   public aDQ(aDL var1, aCX var2) {
      super("assets/minecraft/blc/textures/cosmetics/wing/models/", var1, var2);
   }

   @Override
   public aDL.b b(aCZ var1, aCU var2) {
      return this.cwu;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3, aDL.c var4) {
      aDf var5 = var1.c(var4);
      aCS var6 = var5.btZ();
      long var7 = System.currentTimeMillis();
      long var9 = var6.csy;
      if (var9 == -1L) {
         super.a(var1, var3);
      }

      aHs var11 = var5.btU();
      if (var11.byE() == null) {
         return false;
      } else {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         if (var1.cB()) {
            var2.a(Wa.a.BIPED_BODY, 0.0625F);
         }

         net.badlion.clientcommon.util.aF.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.165F, -0.15F);
         net.badlion.clientcommon.util.aF.glScaled(0.1, 0.1, 0.1);
         if (var1.lL()) {
            net.badlion.clientcommon.util.aF.glRotatef(30.0F, 1.0F, 0.0F, 0.0F);
         }

         float var12 = var1.lL() ? 1.4F : 0.0F;
         float var13 = var1.bsZ() ? 0.5F : 0.0F;
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, var13, -var12);
         float var14 = db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
         db.iW.r(var14, var14, var14);
         var6.csy = var6.csy == -1L ? var7 : var6.csy;
         long var15 = var7 - var6.csy;
         aCN var17 = db.getInstance().eY().X(var3);
         switch (this.c(var1, var3)) {
            case SINGLE:
            default:
               if (db.getInstance().fr().is1_17AndUp()) {
                  db.iW.aej();
               }

               net.badlion.clientcommon.util.aF.glTranslatef(-1.25F, 0.0F, 0.0F);
               var11.a((float)var15 / 1000.0F, var17);
               db.iW.r(-1.0F, 1.0F, 1.0F);
               net.badlion.clientcommon.util.aF.glTranslatef(-2.5F, 0.0F, 0.0F);
               var11.a(0.0F, var17);
               if (db.getInstance().fr().is1_17AndUp()) {
                  db.iW.aei();
               }
               break;
            case DOUBLE:
               var11.a((float)var15 / 1000.0F, var17);
         }

         var6.csy = var7;
         net.badlion.clientcommon.util.aF.glPopMatrix();
         return true;
      }
   }

   protected aDQ.a c(aCZ var1, aCU var2) {
      return aDQ.a.SINGLE;
   }

   protected static enum a {
      SINGLE,
      DOUBLE;
   }
}
