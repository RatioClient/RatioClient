package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;

class avf implements Iq.a {
   avf(avd var1, net.badlion.a.avo var2, Ah var3, DecimalFormat var4) {
      this.cix = var1;
      this.ciw = var2;
      this.ciy = var3;
      this.ciz = var4;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      this.ciw.localKeyGraphicModeSettings.js().setValue(var2);
      this.ciy.ca(this.ciz.format(var2));
   }
}
