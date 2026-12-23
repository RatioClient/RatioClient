package net.badlion.clientcommon.mods.render;
import mc.*;

class bk extends net.badlion.a.aug {
   bk(bh var1) {
      this.cca = var1;
   }

   @Override
   public String getText() {
      long var1 = Runtime.getRuntime().totalMemory();
      return String.valueOf(var1 / 1000000L);
   }
}
