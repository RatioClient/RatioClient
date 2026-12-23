package net.badlion.a;
import mc.*;

import org.lwjgl.input.Mouse;

class az implements net.badlion.clientcommon.util.ac<PW> {
   az(av var1, int var2, int var3) {
      this.eQ = var1;
      this.eR = var2;
      this.eS = var3;
   }

   public void a(PW var1) {
      int var2 = 0;
      if (var1.aK(this.eR, this.eS)) {
         var2 = Mouse.getDWheel();
      }

      var1.a(this.eQ.l, this.eQ.m, this.eR, this.eS, var2, av.a(this.eQ));
   }
}
