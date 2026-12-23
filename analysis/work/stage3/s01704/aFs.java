package net.badlion.a;
import mc.*;

import org.joml.Math;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class aFs extends aFg<aFs.a> {
   protected void a(aFs.a var1, aEJ.a<?> var2) {
      if (!var1.cyb.cB()) {
         aCZ var3 = var1.cyb;
         int var4 = 1;
         aNM var5 = db.getInstance().eY().a(var1.Cf.brK());
         if (var5 != null) {
            var4 = var5.bHT();
         }

         Wa var6 = var3.ls().Zw();
         Wb var7 = var6.a(Wa.a.BIPED_BODY);
         Vector3f var8 = var3.a(var7, new Vector3f());
         var8.add(0.0F, var1.offsetY, -0.75F);
         float var9 = 270.0F - var1.cyj;
         var9 = var1.aJn ? var9 : -var9;
         Quaternionf var10 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(Math.toRadians(var9), 0.0F, 0.8F, 0.0F));
         float var11 = db.minecraft.UR().ake();
         float var12 = var3.btl() + (var3.btm() - var3.btl()) * var11;
         Quaternionf var13 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(-Math.toRadians(var12), 0.0F, 1.0F, 0.0F));
         var8.rotate(var10);
         var8.rotate(var13);
         var8.add((float)var3.btb(), (float)var3.btc(), (float)var3.btd());

         for (int var14 = 0; var14 < var4; var14++) {
            NH var15 = var2.b(var1);
            var15.a(new Vector3f(var8));
            this.a(var15);
         }
      }
   }

   public static class a extends aFj {
      public final float cyj;
      public final float offsetY;
      public final boolean aJn;

      public a(aCU var1, aCZ var2, float var3, float var4, boolean var5) {
         super(var1, var2);
         this.cyj = var3;
         this.offsetY = var4;
         this.aJn = var5;
      }
   }
}
