package net.badlion.clientcommon.mods.render.keystrokes.animations;
import mc.*;

import net.badlion.a.XG;
import net.badlion.a.aCN;

public class d {
   private final f ciK;
   private final e ciL;
   private final a timingFunction;

   public d(f var1, e var2, a var3) {
      this.ciK = var1;
      this.ciL = var2;
      this.timingFunction = var3;
   }

   public void a(net.badlion.a.avo var1, aCN var2) {
      float var3 = this.timingFunction.compute(XG.v(this.ciK.bjs(), 0.0F, 1.0F));
      this.ciL.a(var1, var3, var2);
   }

   public f bjr() {
      return this.ciK;
   }
}
