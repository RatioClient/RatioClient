package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class aKm {
   private final aCN color = new aCN(0);

   public aCN a(aCN var1, aCN var2, float var3) {
      if (var3 < 0.5F) {
         this.color.K(var1);
      } else {
         this.color.K(var2);
      }

      Vector3f var4 = new Vector3f(var1.bqZ(), var1.bra(), var1.brb());
      Vector3f var5 = new Vector3f(var2.bqZ(), var2.bra(), var2.brb());
      net.badlion.clientcommon.util.W.h(var4);
      net.badlion.clientcommon.util.W.h(var5);
      var4.lerp(var5, var3);
      net.badlion.clientcommon.util.W.g(var4);
      float var6 = (var2.getAlpha() - var1.getAlpha()) * var3 + var1.getAlpha();
      this.color.setColor(net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(var4.x, var4.y, var4.z, var6)));
      return this.color;
   }
}
