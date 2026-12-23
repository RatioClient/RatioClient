package net.badlion.a;
import mc.*;

public class aew {
   private final float aZn;
   private final float aZo;
   private final double x;
   private final double y;
   private final double z;
   private final double aZp;

   public aew(float var1, float var2, double var3, double var5, double var7, double var9) {
      this.aZn = var1;
      this.aZo = var2;
      this.x = var3;
      this.y = var5;
      this.z = var7;
      this.aZp = var9;
   }

   public static aew avl() {
      return new aew(
         db.minecraft.getRenderManager().acv(),
         db.minecraft.getRenderManager().acw(),
         db.minecraft.getRenderManager().acs(),
         db.minecraft.getRenderManager().act(),
         db.minecraft.getRenderManager().acu(),
         db.minecraft.getRenderManager().acB()
      );
   }

   public boolean a(aew var1) {
      return var1 == null
         ? false
         : XG.F(this.aZn, var1.aZn, 1.0)
            && XG.F(this.aZo, var1.aZo, 1.0)
            && XG.F(this.x, var1.x, 4.0)
            && XG.F(this.y, var1.y, 4.0)
            && XG.F(this.z, var1.z, 4.0)
            && XG.F(this.aZp, var1.aZp, 1.0E-4);
   }
}
