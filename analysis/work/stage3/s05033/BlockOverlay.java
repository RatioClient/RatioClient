package net.badlion.client.mods.misc;
import mc.*;

import net.badlion.a.Xi;
import net.badlion.a.aBP;
import net.badlion.a.aQE;
import net.badlion.a.aQs;
import net.badlion.a.aQt;
import net.badlion.a.aah;
import net.badlion.a.db;

@aBP
public class BlockOverlay extends aah {
   private static final Xi DEFAULT_BOX = new aQs(new aug(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));

   @aBP
   public static boolean drawSelectionBox(auh var0, int var1) {
      if (var1 == 0 && var0.a == auh.a.b && !db.getInstance().eY().bsE().bwG()) {
         cj var2 = var0.a();
         alz var3 = ave.A().f.p(var2);
         afh var4 = var3.c();
         Xi var5 = null;
         if (var4.t() != arm.a && ave.A().f.af().a(var2)) {
            var4.a((adq)ave.A().f, var2);
            var5 = new aQs(var4.b((adm)ave.A().f, var2)).D(-var2.n(), -var2.o(), -var2.p());
            if (!var5.equals(DEFAULT_BOX)) {
               var5.C(0.002F, 0.002F, 0.002F);
            } else {
               var5 = null;
            }
         }

         aah var6 = db.getInstance().getWrapper().getActiveModProfile().getBlockOverlay();
         aQE var7 = new aQE(var3);
         aQt var8 = new aQt(var2);
         return var6.renderBlockOverlay(var7, var8, var5);
      } else {
         return false;
      }
   }
}
