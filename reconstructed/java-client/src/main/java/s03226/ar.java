package net.badlion.a;
import mc.*;
import mc.auh.a;
import mc.adm;
import mc.afh;
import mc.alz;
import mc.ams;
import mc.arm;
import mc.auh;
import mc.aui;
import mc.ave;
import mc.cj;
import mc.cq;


import java.util.ArrayList;
import java.util.List;

public class ar extends aFH {
   @Override
   public aFK cZ() {
      auh var1 = ave.A().s;
      if (var1 != null && var1.a == a.b) {
         cj var2 = var1.a();
         afh var3 = ave.A().f.p(var2).c();
         if (var3.t() == arm.a || !ave.A().f.af().a(var2)) {
            return null;
         } else if (!var3.v()) {
            return null;
         } else {
            aFL var4 = db.getInstance().eY().bsE();
            aFJ var5 = var4.bwH();
            if (var5 == null) {
               return null;
            } else {
               Xe var6 = Xe.values()[var1.b.ordinal()];
               return db.getInstance().eY().bsE().bwI().a(var1.c.a, var1.c.b, var1.c.c, var6, new aQt(var1.a()), var5, aFK.bwo(), true)
                  ? new aFK(var1.c.a, var1.c.b, var1.c.c, var6, var1.a().n(), var1.a().o(), var1.a().p(), var5.bru())
                  : null;
            }
         }
      } else {
         return null;
      }
   }

   @Override
   public List<Xk> a(Xk var1, Xk var2) {
      ArrayList var3 = new ArrayList();
      bdb var4 = ave.A().f;

      for (cj var6 : cj.a(((aQt)var1).bJG(), ((aQt)var2).bJG())) {
         afh var7 = var4.p(var6).c();
         if (var7.b() != -1 && var7.d()) {
            var3.add(new aQt(var6));
         }
      }

      return var3;
   }
}
