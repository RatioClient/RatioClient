package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;

public class axY extends axT {
   public axY(String var1) {
      super(var1);
   }

   @Override
   public Collection<axS> bmA() {
      HashMap var1 = new HashMap();
      String[] var2 = this.data.split("\n");
      if (var2.length <= 1) {
         throw new IOException();
      } else if (!var2[0].equals("groupName,waypointName,x,y,z")) {
         throw new IOException();
      } else {
         boolean var3 = true;

         for (String var7 : var2) {
            if (var3) {
               var3 = false;
            } else {
               String[] var8 = var7.split("[, ]");
               String var9 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(var8[0]))).toString();
               String var10 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(var8[1]))).toString();
               double var11 = Double.parseDouble(var8[2]);
               double var13 = Double.parseDouble(var8[3]);
               double var15 = Double.parseDouble(var8[4]);
               axS var17 = var1.computeIfAbsent(var9, var0 -> {
                  axS var1x = new axS();
                  var1x.lc(var0);
                  var1x.bmx().b(net.badlion.a.ayv.TYPE).setValue(false);
                  return var1x;
               });
               axR var18 = new axR();
               var18.setName(var10);
               var18.B(var11);
               var18.C(var13);
               var18.D(var15);
               var17.a(var18);
            }
         }

         return var1.values();
      }
   }
}
