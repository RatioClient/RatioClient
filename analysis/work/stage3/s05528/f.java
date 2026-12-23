package net.badlion.clientcommon.mods.render.keystrokes.animations;
import mc.*;

public interface f {
   float bjs();

   float bjt();

   void bju();

   void bjv();

   default boolean isDone() {
      return this.bjt() == 2.0F;
   }
}
