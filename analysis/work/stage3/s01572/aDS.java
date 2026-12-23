package net.badlion.a;
import mc.*;

import java.util.Map;

public class aDS implements aDA {
   private final aCX kd;

   public aDS(aCX var1) {
      this.kd = var1;
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      aNM var4 = this.kd.a(var3.bru(), var3.brv());
      if (var4 == null) {
         return false;
      } else {
         Map var5 = this.kd.bsB().btT().get(var3.brv());
         if (var5 == null) {
            return false;
         } else {
            aDl var6 = (aDl)var5.get(var4.bHI());
            if (var6 != null && var6.bum()) {
               db.iW.aes();
               if (var1.lL() && db.getInstance().fr() != aBS.v1_7 && !db.getInstance().fr().is1_15AndUp()) {
                  db.iW.s(0.0F, 0.2F, 0.0F);
               }

               if (var3.brH().bua() == aDh.a.LEFT) {
                  var2.a(Wa.a.BIPED_LEFT_ARM, 0.0625F);
               } else {
                  var2.a(Wa.a.BIPED_RIGHT_ARM, 0.0625F);
               }

               db.iW.A(180.0F, 0.0F, 1.0F, 1.0F);
               db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
               db.iW.A(-90.0F, 1.0F, 0.0F, 0.0F);
               boolean var7 = var1.bpx();
               if (var3.brH().bua() == aDh.a.LEFT) {
                  db.iW.s(var7 ? -0.032F : -0.062F, 0.4F, 0.0F);
               } else {
                  db.iW.s(var7 ? 0.032F : 0.062F, 0.4F, 0.0F);
               }

               db.iW.y(var7 ? 0.048 : 0.063, 0.06, 0.064);
               db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
               db.iW.adW();
               db.iW.r(var7 ? 1.15F : 1.13F, 1.13F, 1.13F);
               var6.t(0, false);
               aCX var8 = db.getInstance().eY();
               aNM var9 = var8.M(var3);
               if (var9 == null) {
                  db.iW.adV();
                  db.iW.aet();
                  return false;
               } else {
                  boolean var10 = var9.bHO();
                  if (var10) {
                     if (!var8.a(var3, var9, true)) {
                        db.iW.adV();
                        db.iW.aet();
                        return false;
                     }

                     aDC.cvy = true;
                     var6.a(0, false, var3);
                     aDC.cvy = false;
                  }

                  db.iW.adV();
                  db.iW.aet();
                  return false;
               }
            } else {
               return false;
            }
         }
      }
   }
}
