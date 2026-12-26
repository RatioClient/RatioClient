package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;

class cd implements Function<bY.b, String> {
   public String apply(net.badlion.clientcommon.mods.render.bY.b var1) {
      return this.b(var1);
   }
   private final bY cdv;
   cd(bY var1) {
      this.cdv = var1;
   }

   public String b(bY.b var1) {
      return var1.getDisplay();
   }
}
