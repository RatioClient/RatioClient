package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3f;

public class aFl extends aFg<aFl.a> {
   protected void a(aFl.a var1, aEJ.a<?> var2) {
      switch (var1.Cf.bru()) {
         case 1:
            this.c(var1, var2);
            break;
         case 2:
            this.b(var1, var2);
            this.b(var1, var2);
      }
   }

   private void b(aFl.a var1, aEJ.a<?> var2) {
      aCZ var3 = var1.cyb;
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      Vector3f var5 = var3.btK();
      NH var6 = var2.b(var1);
      var6.a(var5);
      float var7 = (var4.nextFloat() * 6.0F - 3.0F) * 0.25F;
      float var8 = (var4.nextFloat() * 6.0F - 3.0F) * 0.25F;
      var6.c(new Vector3f(var5.x() + var7, var5.y() + 1.78F, var5.z() + var8));
      this.a(var6);
   }

   private void c(aFl.a var1, aEJ.a<?> var2) {
      aCZ var3 = var1.cyb;
      Vector3f var4 = var3.btK();
      double var5 = 0.4;
      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      double var8 = 0.0;

      for (int var10 = 16; var10 >= 0; var10--) {
         NH var11 = var2.b(var1);
         var11.a(var4);
         var8 += Math.PI / 8;
         float var12 = (float)(var5 * Math.cos(var8)) + (var7.nextInt(100) - 50) * 0.001F;
         float var13 = (float)(var5 * Math.sin(var8)) + (var7.nextInt(100) - 50) * 0.001F;
         var11.cn(var7.nextInt(5) + 22);
         var11.c(new Vector3f(var12, 0.0F, var13));
         var11.b(new Vector3f(var12 * 0.1F, 0.12F, var13 * 0.1F));
         this.a(var11);
      }
   }

   public static class a extends aFj {
      public a(aCU var1, aCZ var2) {
         super(var1, var2);
      }
   }
}
