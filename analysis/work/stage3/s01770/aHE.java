package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.List;

public class aHE {
   public static void a(List<? extends aHF> var0, boolean var1, float var2, Function<aHF, Float> var3) {
      a(var0, var1, var2, var3, null);
   }

   public static void a(List<? extends aHF> var0, boolean var1, float var2, Function<aHF, Float> var3, Runnable var4) {
      for (aHF var6 : var0) {
         float var7 = (Float)var3.apply(var6);
         var6.cO(var7);
      }

      net.badlion.clientcommon.util.aF.glPushMatrix();

      try {
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         db.iW.dg(7425);
         db.iW.i(516, 0.0F);
         String var12 = null;
         db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
         db.iW.dM(false);
         db.iW.adX();

         for (aHF var16 : var0) {
            String var8 = var16.getTexture();
            if (!var8.equals(var12)) {
               db.jl.lZ(var8);
               var12 = var8;
            }

            var16.cM(var2);
         }

         db.ja.RH();
         if (var4 != null) {
            var4.run();
         }

         db.iW.adY();
         db.iW.dM(true);
         if (var1) {
            db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
            var12 = null;

            for (aHF var17 : var0) {
               String var18 = var17.getTexture();
               if (!var18.equals(var12)) {
                  db.jl.lZ(var18);
                  var12 = var18;
               }

               var17.cM(1.0F);
            }

            db.ja.RH();
         }
      } finally {
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }
}
