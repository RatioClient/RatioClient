package net.badlion.a;
import mc.*;

import java.util.function.Function;

public enum avI {
   HALF(LC.cW("Half"), avK::new),
   FULL(LC.cW("Complete"), avJ::new);

   private final String name;
   private final Function<Double, net.badlion.clientcommon.mods.render.keystrokes.animations.f> factory;

   private avI(String var3, Function<Double, net.badlion.clientcommon.mods.render.keystrokes.animations.f> var4) {
      this.name = var3;
      this.factory = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public net.badlion.clientcommon.mods.render.keystrokes.animations.f create(double var1) {
      return this.factory.apply(var1);
   }
}
