package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;
import org.joml.Vector2f;

class aEe extends aKo<Vector2f> {
   aEe(aEc var1, int var2, int var3, int var4, FloatBuffer var5) {
      super(var2, var3, var4, var5);
      this.cxk = var1;
   }

   public void a(Vector2f var1, int var2, FloatBuffer var3) {
      int var4 = var2 / 3;
      int var5 = var2 % 3;
      int var6 = var4 * 5 + 3;
      if (var4 % 2 == 0) {
         var1.set(var6 + var5 * 5, var3);
      } else {
         switch (var5) {
            case 0:
               var1.set(var6 + 5, var3);
               break;
            case 1:
               var1.set(var6, var3);
               break;
            case 2:
               var1.set(var6 + 10, var3);
         }
      }
   }
}
