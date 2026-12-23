package net.badlion.clientcommon.mods.render;
import mc.*;

class bi extends net.badlion.a.aug {
   bi(bh var1) {
      this.cca = var1;
   }

   @Override
   public String getText() {
      long var1 = Runtime.getRuntime().maxMemory();
      long var3 = Runtime.getRuntime().totalMemory();
      long var5 = Runtime.getRuntime().freeMemory();
      long var7 = var3 - var5;
      return String.valueOf(var7 * 100L / var1);
   }
}
