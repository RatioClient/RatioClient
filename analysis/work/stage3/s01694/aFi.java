package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.lwjgl.opengl.GL30;

public class aFi {
   private final List<NH> particles = new ArrayList<>();
   private final List<NH> cxZ = new ArrayList<>();
   private final List<NH> cya = new ArrayList<>();

   public void bwb() {
      if (!this.particles.isEmpty() || !this.cxZ.isEmpty()) {
         float var1 = db.minecraft.UR().ake();
         this.Qt();
         NI.QX().LK();
         db.iW.adY();
         db.iW.adZ();
         db.iW.adT();
         db.iW.i(516, 0.0F);
         db.iW.dM(false);
         db.iW.aej();
         boolean var2 = db.minecraft.Va().adM();
         db.minecraft.Va().dK(true);
         if (!this.particles.isEmpty()) {
            NJ.QZ().QY().Ti();
            this.a(this.particles, var1, true);
         }

         if (!this.cxZ.isEmpty()) {
            db.iW.aem();
            db.minecraft.UM().q(NJ.aCC);
            this.a(this.cxZ, var1, true);
         }

         this.dT(var1);
         db.minecraft.Va().dK(var2);
         db.iW.dM(true);
         db.iW.i(516, 0.1F);
         NI.QX().LN();
      }
   }

   private void a(List<? extends NH> var1, float var2, boolean var3) {
      Wf.a var4 = var3 ? Wf.a.POSITION_TEX_COLOR_LIGHTMAP : Wf.a.POSITION_TEX_COLOR;
      db.ja.a(7, var4);
      Iterator var5 = var1.iterator();

      while (var5.hasNext()) {
         NH var6 = (NH)var5.next();
         if (!var6.isDead()) {
            if (!var6.QK()) {
               var6.bL(var2);
               if (var6.QS()) {
                  var6.f(var2, var3);
               }

               var6.d(var2, var3);
            }
         } else {
            var5.remove();
         }
      }

      db.ja.RH();
   }

   public void tick() {
      for (int var1 = 0; var1 < this.particles.size(); var1++) {
         this.particles.get(var1).tick();
      }

      for (int var2 = 0; var2 < this.cxZ.size(); var2++) {
         this.cxZ.get(var2).tick();
      }
   }

   public void b(NH var1) {
      Pa var2 = db.jA;
      if (var2 == null || !var2.ei()) {
         if (!db.iV.isPresent() || !db.iV.get().Wa()) {
            if (var1 instanceof NQ) {
               this.cxZ.add(var1);
            } else {
               this.particles.add(var1);
               if (var1 instanceof NN && var1.QS()) {
                  this.cya.add(var1);
               }
            }
         }
      }
   }

   private void Qt() {
      if (db.minecraft.getGameSettings().agu() && db.iX != null) {
         VV var1 = db.iX.afd();
         if (var1 != null) {
            VV var2 = db.minecraft.Vv();
            db.iX.a(var1, var2);
            GL30.glBindFramebuffer(36008, db.minecraft.Vv().getId());
         }
      }
   }

   private void dT(float var1) {
      if (this.QS()) {
         NJ.QZ().QY().Ti();
         NI.QX().LL();
         this.a(this.cya, var1, false);
         NI.QX().LM();
      }
   }

   public boolean QS() {
      return !this.cya.isEmpty();
   }
}
