package net.badlion.a;
import mc.*;

public class aFq extends aFg<aFq.a> {
   protected void a(aFq.a var1, aEJ.a<?> var2) {
      int var3 = 1;
      aNM var4 = db.getInstance().eY().a(var1.Cf.brK());
      if (var4 != null) {
         var3 = var4.bHT();
      }

      for (int var5 = 0; var5 < var3; var5++) {
         NH var6 = var2.b(var1);
         var6.a(net.badlion.clientcommon.util.bi.N(var1.x, var1.y, var1.z));
         this.a(var6);
      }
   }

   public static class a extends aFj {
      public final float x;
      public final float y;
      public final float z;

      public a(aCU var1, aCZ var2, float var3, float var4, float var5) {
         super(var1, var2);
         this.x = var3;
         this.y = var4;
         this.z = var5;
      }
   }
}
