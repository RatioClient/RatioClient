package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;

public class axZ extends axT {
   public axZ(String var1) {
      super(var1);
   }

   @Override
   public Collection<axS> bmA() {
      String[] var1 = this.data.split("\n");
      if (var1.length == 0) {
         throw new IOException();
      } else {
         axS var2 = new axS();
         var2.lc("CSV Import");
         var2.bmx().b(net.badlion.a.ayv.TYPE).setValue(false);

         for (String var6 : var1) {
            String[] var7 = var6.split("[, ]");
            if (var7.length != 3) {
               throw new IOException();
            }

            double var8 = Double.parseDouble(var7[0]);
            double var10 = Double.parseDouble(var7[1]);
            double var12 = Double.parseDouble(var7[2]);
            axR var14 = new axR();
            var14.B(var8);
            var14.C(var10);
            var14.D(var12);
            var2.a(var14);
         }

         return Collections.singletonList(var2);
      }
   }
}
