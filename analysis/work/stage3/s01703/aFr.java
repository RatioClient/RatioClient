package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class aFr extends aFg<aFr.a> {
   protected void a(aFr.a var1, aEJ.a<?> var2) {
      aCZ var3 = var1.cyb;
      if (!var3.cB()) {
         for (int var4 = 0; var4 < 3; var4++) {
            Vector3f var5 = this.a(var1.cyh, var1.cyi, var1.blocking);
            Vector3f var6 = var5.mul(0.6F);
            NH var7 = var2.b(var1);
            var7.a(var6);
            if (var1.cyh == aDg.ARM) {
               if (var1.cyi == net.badlion.clientcommon.util.aV.THIRD_PERSON_RIGHT_HAND) {
                  var7.c(var3.btq());
                  var7.a(var3.bty());
               } else {
                  var7.c(var3.btp());
                  var7.a(var3.btx());
               }
            } else {
               var7.c(var3.btt());
               var7.a(var3.btB());
            }

            this.a(var7);
         }
      }
   }

   private Vector3f a(aDg var1, net.badlion.clientcommon.util.aV var2, boolean var3) {
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      Vector3f var5;
      if (var1.equals(aDg.ARM)) {
         var5 = net.badlion.clientcommon.util.bi.N(0.0F, var4.nextFloat() - 0.5F, var4.nextFloat() - 0.5F);
      } else {
         var5 = net.badlion.clientcommon.util.bi.N(var4.nextFloat() - 0.5F, var4.nextFloat() - 0.5F, 0.0F);
      }

      if (db.getInstance().fr().is1_12AndUp()) {
         if (var3) {
            float var6 = var2 == net.badlion.clientcommon.util.aV.THIRD_PERSON_LEFT_HAND ? -85.0F : 85.0F;
            Quaternionf var7 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H((float)Math.toRadians(var6), 0.0F, 1.0F, 0.0F));
            var5.rotate(var7);
         } else {
            float var8 = var2 == net.badlion.clientcommon.util.aV.THIRD_PERSON_LEFT_HAND ? -8.0F : 8.0F;
            Quaternionf var9 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H((float)Math.toRadians(var8), 0.0F, 0.0F, 1.0F));
            var5.rotate(var9);
         }
      }

      return var5;
   }

   public static class a extends aFj {
      public final aOa sizingData;
      public final aDg cyh;
      public final net.badlion.clientcommon.util.aV cyi;
      public final boolean blocking;

      public a(aCU var1, aCZ var2, aOa var3, aDg var4, net.badlion.clientcommon.util.aV var5, boolean var6) {
         super(var1, var2);
         this.sizingData = var3;
         this.cyh = var4;
         this.cyi = var5;
         this.blocking = var6;
      }
   }
}
