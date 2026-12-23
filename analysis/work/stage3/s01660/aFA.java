package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class aFA {
   private final List<NH> particles = new ArrayList<>();

   public void dV(float var1) {
      float var2 = db.minecraft.UR().ake();
      if (!this.particles.isEmpty() && (!xt.Sb || xt.Sc)) {
         db.iW.adT();
         db.iW.adZ();
         db.iW.A(180.0F, 0.0F, 0.0F, 1.0F);
         db.iW.s(0.0F, -1.4F, 0.0F);
         db.iW.A(180.0F + var1, 0.0F, 1.0F, 0.0F);
         Object var3 = null;
         if (xt.Sb) {
            db.iW.aej();
            var3 = db.getInstance().fI().r(xt.class);
         }

         db.iW.aej();
         db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
         Iterator var4 = this.particles.iterator();
         boolean var5 = NI.QX().isSupported();

         while (var4.hasNext()) {
            NH var6 = (NH)var4.next();
            if (var6.isDead()) {
               var4.remove();
            } else {
               var6.bL(1.0F);
               if (var6 instanceof NQ) {
                  db.minecraft.UM().q(NJ.aCC);
               } else {
                  NJ.QZ().QY().Ti();
               }

               var6.e(var2, false);
               if (var5) {
                  var6.a(var2, false, true);
               }
            }
         }

         db.ja.RH();
      }
   }

   public void tick() {
      for (NH var2 : this.particles) {
         var2.tick();
      }
   }

   public void c(NH var1) {
      this.particles.add(var1);
   }

   public void clear() {
      this.particles.clear();
   }
}
