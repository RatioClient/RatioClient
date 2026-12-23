package net.badlion.a;
import mc.*;

class Ai implements net.badlion.clientcommon.util.cu<String> {
   Ai(Ah var1, float var2, Jm var3) {
      this.XY = var1;
      this.XW = var2;
      this.XX = var3;
   }

   public float cc(String var1) {
      return Ah.a(this.XY, var1, this.XW, this.XX);
   }
}
