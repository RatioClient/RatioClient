package net.badlion.a;
import mc.*;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;

public class ayk extends axT {
   public ayk(String var1) {
      super(var1);
   }

   @Override
   public Collection<axS> bmA() {
      byte[] var1 = Base64.getDecoder().decode(this.data);
      DataInputStream var2 = new DataInputStream(new ByteArrayInputStream(var1));
      byte var3 = var2.readByte();
      if (var3 != 1) {
         throw new IOException();
      } else {
         HashMap var4 = new HashMap();
         int var5 = var2.readInt();

         for (int var6 = 0; var6 < var5; var6++) {
            var2.readUTF();
            float var7 = var2.readFloat();
            float var8 = var2.readFloat();
            float var9 = var2.readFloat();
            var2.readByte();
            var2.readByte();
            var2.readByte();
            String var10 = var2.readUTF();
            String var11 = var2.readUTF();
            String var12 = var10.isEmpty() ? "Imported Waypoints" : var10;
            axS var13 = var4.computeIfAbsent(var12, var0 -> {
               axS var1x = new axS();
               var1x.lc(var0);
               axP var2x = var1x.bmx();
               asw.b var3x = null;

               for (asw.b var7x : asw.b.values()) {
                  if (var7x.matches(var0)) {
                     var3x = var7x;
                     break;
                  }
               }

               if (var3x != null) {
                  var2x.a(var3x);
               } else {
                  var2x.b(net.badlion.a.ayv.TYPE).setValue(false);
               }

               return var1x;
            });
            axR var14 = new axR();
            var14.B(var7);
            var14.C(var8);
            var14.D(var9);
            var14.setName(var11);
            var13.a(var14);
         }

         return var4.values();
      }
   }
}
