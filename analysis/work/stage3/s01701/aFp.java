package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class aFp extends aFg<aFp.a> {
   protected void a(aFp.a var1, aEJ.a<?> var2) {
      if (!var1.cyb.cB()) {
         float var3 = var1.xOffset;
         float var4 = var1.yOffset;
         float var5 = var1.zOffset;
         aHs var6 = var1.cyg;
         Vector3f var7 = net.badlion.clientcommon.util.bi.N(var3, -var4, var5);
         if (var2.cxY == NP.class) {
            float var8 = var6.byE().byd();
            if (var8 > 5.7 && var8 < 6.7) {
               var7.x *= 0.95F;
               var7.add(0.0F, 0.25F, 0.3F);
               aHo var9 = var6.byE().byc().get(0);
               var7.add(var9.cAm.x * 0.1F, var9.cAm.z * 0.1F, var9.cAm.y * 0.1F);

               for (int var10 = 0; var10 < 3; var10++) {
                  NP var11 = (NP)var2.b(var1);
                  var11.c(var1.cyb.btv());
                  var11.a(var1.cyb.btD());
                  var11.a(var7);
                  this.a(var11);
               }
            }
         } else if (var2.cxY == Ow.class) {
            float var12 = var6.byE().byd();
            if (var12 > 6.3 && var12 < 6.4) {
               Vector3f var14 = net.badlion.clientcommon.util.bi.i(var7).add(0.025F, 0.45F, 0.0F);

               for (int var15 = 0; var15 < 8; var15++) {
                  NH var16 = var2.b(var1);
                  var16.c(var1.cyb.btv());
                  var16.a(var1.cyb.btD());
                  var16.a(var14.add(0.0F, 0.0F, 0.1F));
                  this.a(var16);
               }
            }
         } else {
            NH var13 = var2.b(var1);
            var13.c(var1.cyb.btv());
            var13.a(var1.cyb.btD());
            var13.a(var7);
            this.a(var13);
         }
      }
   }

   public static class a extends aFj {
      public final aHs<?> cyg;
      public final float xOffset;
      public final float yOffset;
      public final float zOffset;

      public a(aCU var1, aCZ var2, aHs var3, float var4, float var5, float var6) {
         super(var1, var2);
         this.cyg = var3;
         this.xOffset = var4;
         this.yOffset = var5;
         this.zOffset = var6;
      }
   }
}
