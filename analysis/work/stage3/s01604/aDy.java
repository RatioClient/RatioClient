package net.badlion.a;
import mc.*;

import java.util.Map;

public class aDy {
   private final aCX kd;

   public aDy(aCX var1) {
      this.kd = var1;
   }

   public boolean a(UP var1, aCU var2, aDh.a var3) {
      aNM var4 = this.kd.a(var2.bru(), var2.brv());
      if (var4 == null) {
         return false;
      } else {
         Map var5 = this.kd.bsB().btT().get(var2.brv());
         if (var5 == null) {
            return false;
         } else {
            aDl var6 = (aDl)var5.get(var4.bHI());
            if (var6 == null || !var6.bum()) {
               return false;
            } else if (!this.kd.Q(var2)) {
               return false;
            } else {
               db.iW.aes();
               Wa var7 = var1.Zw();
               boolean var8 = var1.Zv().equals("slim");
               if (var2.brH().bua() == aDh.a.LEFT) {
                  var7.a(Wa.a.BIPED_LEFT_ARM, 0.0625F);
               } else {
                  var7.a(Wa.a.BIPED_RIGHT_ARM, 0.0625F);
               }

               if (var3.equals(aDh.a.LEFT)) {
                  db.iW.s(var8 ? 0.032F : 0.062F, 0.4F, 0.0F);
                  db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
               } else {
                  db.iW.s(var8 ? -0.032F : -0.062F, 0.4F, 0.0F);
                  db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
               }

               db.iW.y(var8 ? 0.048 : 0.063, 0.06, 0.064);
               db.iW.r(var8 ? 1.15F : 1.13F, 1.13F, 1.13F);
               var6.t(0, false);
               aCX var9 = db.getInstance().eY();
               aNM var10 = var9.M(var2);
               if (var10 == null) {
                  db.iW.aet();
                  return true;
               } else {
                  boolean var11 = var10.bHO();
                  if (var11) {
                     if (!var9.a(var2, var10, true)) {
                        db.iW.adV();
                        db.iW.aet();
                        return false;
                     }

                     aDC.cvy = true;
                     var6.a(0, false, var2);
                     aDC.cvy = false;
                  }

                  db.iW.aet();
                  return true;
               }
            }
         }
      }
   }
}
