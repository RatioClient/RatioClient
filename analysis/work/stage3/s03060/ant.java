package net.badlion.a;
import mc.*;

import org.joml.Vector2d;

public class ant extends anu {
   public ant() {
      super(new Vector2d(0.4, 0.4), true);
   }

   @Override
   protected net.badlion.clientcommon.util.U aPR() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.glowingMushroomColor.Ay();
   }

   @Override
   protected boolean aPS() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.highlightGlowingMushrooms.isTrue();
   }

   @Override
   protected void b(ft var1) {
      if (var1.lq().XT()) {
         if (XG.F(Math.abs(var1.lk() % 1.0), 0.5, 0.01)) {
            if (XG.F(Math.abs(var1.lm() % 1.0), 0.5, 0.01)) {
               if (XG.F(Math.abs(var1.ll() % 1.0), 0.0999, 0.01)) {
                  if (asw.getCurrentLocation() == asw.GLOWING_MUSHROOM_CAVE) {
                     Xk var2 = db.minecraft.Vr().T((int)Math.floor(var1.lk()), (int)Math.floor(var1.ll()), (int)Math.floor(var1.lm()));
                     if (db.minecraft.kA().k(var2).alW().ali()) {
                        this.A(var2);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   protected boolean z(Xk var1) {
      if (asw.getCurrentLocation() != asw.GLOWING_MUSHROOM_CAVE) {
         return false;
      } else {
         return db.minecraft.UP().a(var1) > 2500.0 ? false : db.minecraft.kA().k(var1).alW().ali();
      }
   }
}
