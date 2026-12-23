package net.badlion.clientcommon.mods.render;
import mc.*;

class bj extends net.badlion.a.aug {
   bj(bh var1) {
      this.cca = var1;
   }

   @Override
   public String getText() {
      long var1 = Runtime.getRuntime().totalMemory();
      long var3 = Runtime.getRuntime().freeMemory();
      long var5 = var1 - var3;
      return String.valueOf(var5 / 1000000L);
   }
}
