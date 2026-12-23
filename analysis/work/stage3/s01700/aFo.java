package net.badlion.a;
import mc.*;

public class aFo extends aFg<aFo.a> {
   protected void a(aFo.a var1, aEJ.a<?> var2) {
      if (!var1.cyb.cB()) {
         aCZ var3 = var1.cyb;
         int var4 = 1;
         aNM var5 = db.getInstance().eY().a(var1.Cf.brK());
         if (var5 != null) {
            var4 = var5.bHT();
         }

         for (int var6 = 0; var6 < var4; var6++) {
            NH var7 = var2.b(var1);
            var7.a(net.badlion.clientcommon.util.bi.cGO);
            var7.c(var3.btw());
            var7.a(var3.btE());
            this.a(var7);
         }
      }
   }

   public static class a extends aFj {
      public final float xOffset;
      public final float yOffset;
      public final float zOffset;

      public a(aCU var1, aCZ var2, float var3, float var4, float var5) {
         super(var1, var2);
         this.xOffset = var3;
         this.yOffset = var4;
         this.zOffset = var5;
      }
   }
}
