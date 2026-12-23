package net.badlion.a;
import mc.*;

import mc.io.netty.buffer.Unpooled;

public class bc extends bb {
   @Override
   public boolean a(wn var1, adm var2, cj var3, adm var4, cj var5) {
      akw var6 = var2.s(var3);
      akw var7 = var4.s(var5);
      if (var6 instanceof akz && var7 instanceof akz) {
         adc var8 = ((akz)var6).b();
         adc var9 = ((akz)var7).b();
         if (!var8.l().equals(var9.l())) {
            em var10 = new em(Unpooled.buffer());
            var10.writeByte(var9.i());
            var9.a(var10);
            var10.a(var8.l());
            var10.writeBoolean(var9.m());
            return this.c(new im("MC|AdvCmd", var10));
         }
      }

      return false;
   }
}
