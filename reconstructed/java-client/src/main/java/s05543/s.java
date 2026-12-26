package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;

class s implements Function<g.a, String> {
   public String apply(net.badlion.clientcommon.mods.render.g.a var1) {
      return this.b(var1);
   }
   private final o bZA;
   s(o var1) {
      this.bZA = var1;
   }

   public String b(g.a var1) {
      return var1.getText();
   }
}
