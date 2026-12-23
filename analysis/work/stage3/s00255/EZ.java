package net.badlion.a;
import mc.*;

public class EZ extends zA {
   private final gN texture;

   public EZ(gN var1, aCN var2, aCN var3, aCN var4, aCN var5) {
      super(var2, var3, var4, var5);
      this.texture = var1;
   }

   @Override
   public void a(IR var1) {
      aCN var2 = new aCN(1090519039);
      float var3 = this.width;
      float var4 = 300.0F;
      float var5 = 285.0F;
      float var6 = var5 / var4;
      float var7 = var3 * var6;
      net.badlion.clientcommon.util.cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
      gI.a(
         this.width / 2.0F - var3 / 2.0F,
         0.0F,
         var3,
         var7,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         var2,
         var2,
         var2,
         var2,
         true,
         false,
         null,
         this.texture.nz(),
         0.0F,
         0.0F,
         1.0F,
         1.0F
      );
      net.badlion.clientcommon.util.cc.bCY();
      super.a(var1);
   }
}
