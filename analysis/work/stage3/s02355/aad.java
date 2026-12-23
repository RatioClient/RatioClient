package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

public class aad implements ZS {
   private final String aSS;
   private final Function<Yl, net.badlion.clientcommon.mods.render.bF> aST;
   private double width;

   public aad(String var1) {
      this.aSS = var1;
      this.aST = null;
   }

   public aad(Function<Yl, net.badlion.clientcommon.mods.render.bF> var1) {
      this.aSS = null;
      this.aST = var1;
   }

   public aad y(double var1) {
      this.width = var1;
      return this;
   }

   @Override
   public Yl r(Yl var1) {
      net.badlion.clientcommon.mods.render.bF var2;
      if (this.aSS != null) {
         var2 = (net.badlion.clientcommon.mods.render.bF)var1.getModFromName(this.aSS);
      } else {
         if (this.aST == null) {
            throw new IllegalStateException("migration must have a mod name or function");
         }

         var2 = (net.badlion.clientcommon.mods.render.bF)this.aST.apply(var1);
      }

      if (var2 == null) {
         return var1;
      } else {
         f var3 = var1.getBoxForName(var2.getBoxId());
         if (var3 == null) {
            return var1;
         } else {
            if (var3 instanceof i) {
               gy.a((i)var3, var1);
               var3 = var1.getBoxForName(var2.getBoxId());
            }

            if (this.width <= 0.0) {
               this.width = var2.aDS().getWidth();
            }

            double var4 = var3.getWidth() / this.width;
            if (var4 == 0.0) {
               var4 = 1.0;
            }

            var3.setSize((int)(var2.ayg() * var4), (int)(var2.ayf() * var4));
            return var1;
         }
      }
   }
}
