package net.badlion.a;
import mc.*;

public class aMO implements aJV {
   private final aMQ aJG;

   public aMO(aMQ var1) {
      this.aJG = var1;
   }

   @Override
   public Object mJ(String var1) {
      aMR var2 = this.aJG.nh(var1);
      if (var2 == null) {
         throw new aJU("Can't resolve shader option '" + var1 + "' (doesnt exist)");
      } else {
         return var2.bGO();
      }
   }

   @Override
   public Object r(String var1, Object[] var2) {
      throw new aJU("Shader option resolver doesn't support functions!");
   }
}
