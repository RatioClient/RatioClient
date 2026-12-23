package net.badlion.clientcommon.mods.render;
import mc.*;

import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineEvent.Type;

class ay implements LineListener {
   ay(ax var1) {
      this.cbu = var1;
   }

   @Override
   public void update(LineEvent var1) {
      if (var1.getType() == Type.STOP) {
         aw.ber();
      }
   }
}
