package net.badlion.client.mods.render;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.clientcommon.mods.render.a;

@aBP
public class ClearWater extends a {
   @Override
   public void setupWaterFog(Object var1) {
      pk var2 = (pk)var1;
      double var3 = 1.0;
      if (this.isEnabled()) {
         var3 = this.opacity.doubleValue() / 100.0;
      }

      bfl.d(2048);
      if (var2 instanceof pr && ((pr)var2).a(pe.o)) {
         bfl.a((float)(0.01F * var3));
      } else {
         bfl.a((float)((0.1F - ack.a(var2) * 0.03F) * var3));
      }
   }
}
