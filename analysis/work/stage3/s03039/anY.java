package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class anY extends aiP {
   private static final aCN bqK = new aCN(-16711936);
   private static final aCN bCO = new aCN(1677786880);
   private final Set<Xk> bCU = new HashSet<>();

   @aiG
   private void a(ft var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 != null && asw.isInTheRift()) {
         if (var1.lq().Yb() && var1.lq().Yc() < 0.1 && var1.lq().Ye() < 0.1 && var1.lq().Yd() > 0.7) {
            Xk[] var3 = new Xk[]{
               db.minecraft.Vr().T((int)Math.floor(var1.lk()), (int)Math.floor(var1.ll()) - 1, (int)Math.floor(var1.lm())),
               db.minecraft.Vr().T((int)Math.floor(var1.lk()) + 1, (int)Math.floor(var1.ll()) - 1, (int)Math.floor(var1.lm())),
               db.minecraft.Vr().T((int)Math.floor(var1.lk()), (int)Math.floor(var1.ll()) - 1, (int)Math.floor(var1.lm()) + 1),
               db.minecraft.Vr().T((int)Math.floor(var1.lk()) + 1, (int)Math.floor(var1.ll()) - 1, (int)Math.floor(var1.lm()) + 1)
            };

            for (Xk var7 : var3) {
               if (var2.k(var7).alW().akX()) {
                  this.bCU.add(var7);
               }
            }
         }
      }
   }

   @aiG
   private void c(fY var1) {
      float var2 = var1.lY();
      ais var3 = aiP.getSkyblockAddons();
      if (!var3.riftLeechSafe.isFalse()) {
         for (Xk var5 : this.bCU) {
            net.badlion.clientcommon.util.ci.a(var5.getX(), var5.getY() + 0.6, var5.getZ(), 1.0, 0.0, 1.0, bqK, true, true, var2);
         }

         for (Xk var7 : this.bCU) {
            net.badlion.clientcommon.util.ci.a(var7.getX() + 0.01, var7.getY() + 0.99, var7.getZ() + 0.01, 0.98, 0.0, 0.98, bCO, true, true, var2);
         }
      }
   }

   @aiG
   private void e(fT var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 == null) {
         this.bCU.clear();
      } else {
         ArrayList var3 = new ArrayList();

         for (Xk var5 : this.bCU) {
            if (!var2.k(var5).alW().akX()) {
               var3.add(var5);
            }
         }

         for (Xk var7 : var3) {
            this.bCU.remove(var7);
         }
      }
   }

   @aiG
   private void b(fo var1) {
      if (var1.lb()) {
         this.bCU.clear();
      }
   }
}
