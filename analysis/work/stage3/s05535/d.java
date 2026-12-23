package net.badlion.clientcommon.mods.render.mousestrokes;
import mc.*;

import net.badlion.a.Iq;

class d implements Iq.a {
   d(MouseStrokes var1) {
      this.ckN = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      int var3 = (int)var2;
      if (MouseStrokes.c(this.ckN).jt() != var3) {
         MouseStrokes.c(this.ckN).V(var3);
      }
   }
}
