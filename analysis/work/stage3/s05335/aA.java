package net.badlion.clientcommon.mods.render;
import mc.*;

import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.badlion.a.Iq;

class aA implements Iq.a {
   aA(aw var1) {
      this.cbv = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      if (aw.beq() != null) {
         FloatControl var3 = (FloatControl)aw.beq().getControl(Type.MASTER_GAIN);
         aw.b(var2, var3);
         aw.b(this.cbv).setValue(var2);
      }
   }
}
