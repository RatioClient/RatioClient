package net.badlion.a;
import mc.*;

public class aFm extends aFg<aFm.a> {
   protected void a(aFm.a var1, aEJ.a<?> var2) {
      if (!var1.cyb.cB()) {
         int var3 = 1;
         aNM var4 = db.getInstance().eY().a(var1.Cf.brK());
         if (var4 != null) {
            var3 = var4.bHT();
         }

         for (int var5 = 0; var5 < var3; var5++) {
            aCZ var6 = var1.cyb;
            NH var7 = var2.b(var1);
            var7.a(net.badlion.clientcommon.util.bi.cGO);
            if (var1.cG) {
               var7.c(var6.bts());
               var7.a(var6.btA());
            } else {
               var7.c(var6.btr());
               var7.a(var6.btz());
            }

            this.a(var7);
         }
      }
   }

   public static class a extends aFj {
      public final boolean cG;

      public a(aCU var1, aCZ var2, boolean var3) {
         super(var1, var2);
         this.cG = var3;
      }
   }
}
