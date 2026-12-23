package net.badlion.a;
import mc.*;

public class aEo implements aDA {
   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      aEr var4 = aEq.cxG.get(var3.brK());
      if (var4 != null) {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         var2.a(Wa.a.BIPED_BODY, 0.0625F);
         this.s(var1.lL(), var1.bsZ());
         net.badlion.clientcommon.util.aF.glScaled(0.4, 0.4, 0.4);
         boolean var5 = var4.a(db.minecraft.UP(), aEp.cxD, net.badlion.clientcommon.util.aV.NONE, false, var3);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         return var5;
      } else {
         return false;
      }
   }

   private void s(boolean var1, boolean var2) {
      db.iW.z(0.0, 0.16, 0.16);
      if (var2) {
         db.iW.s(0.0F, 0.0F, 0.02F);
      }

      db.iW.A(90.0F, 0.0F, 1.0F, 0.0F);
      db.iW.A(45.0F, 1.0F, 0.0F, 0.0F);
      db.iW.A(var1 ? -3.0F : 0.0F, 1.0F, 0.0F, 0.0F);
   }
}
