package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;

class cf implements Function<bY.a, String> {
   public String apply(net.badlion.clientcommon.mods.render.bY.a var1) {
      return this.b(var1);
   }
   private final bY cdv;
   cf(bY var1) {
      this.cdv = var1;
   }

   public String b(bY.a var1) {
      return var1.getDisplay();
   }
}
