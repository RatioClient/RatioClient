package net.badlion.a;
import mc.*;

public class CW extends zu<CW> {
   private final float abL;
   private CW.a abM = CW.a.HORIZONTAL;
   private float abN = 0.2F;
   private float abO = 0.2F;
   private float abP = 0.6F;

   public CW(float var1) {
      this.abL = var1;
      this.c(Kc.RENDER);
   }

   public CW(float var1, CW.a var2) {
      this(var1);
      this.abM = var2;
   }

   @Override
   public void a(IR var1) {
      float var2 = this.abL;
      if (this.abM == CW.a.HORIZONTAL) {
         float var3 = Math.round(this.abN * this.width);
         float var4 = Math.round(this.abO * this.width);
         float var5 = Math.round(this.abP * this.width);
         gI.a(this.x, this.y + this.height / 2.0F - var2 / 2.0F, var3, var2, new aCN(-14826497));
         gI.a(this.x + var3, this.y + this.height / 2.0F - var2 / 2.0F, var4, var2, new aCN(-592138));
         gI.a(this.x + var3 + var4, this.y + this.height / 2.0F - var2 / 2.0F, var5, var2, new aCN(-741078));
      } else {
         float var6 = Math.round(this.abN * this.height);
         float var7 = Math.round(this.abO * this.height);
         float var8 = Math.round(this.abP * this.height);
         gI.a(this.x + this.width / 2.0F - var2 / 2.0F, this.y, var2, var6, new aCN(-14826497));
         gI.a(this.x + this.width / 2.0F - var2 / 2.0F, this.y + var6, var2, var7, new aCN(-592138));
         gI.a(this.x + this.width / 2.0F - var2 / 2.0F, this.y + var6 + var7, var2, var8, new aCN(-741078));
      }

      super.a(var1);
   }

   public CW g(float var1, float var2, float var3) {
      if (var1 + var2 + var3 > 1.0F) {
         var3 = 1.0F - var1 - var2;
      }

      this.abN = var1;
      this.abO = var2;
      this.abP = var3;
      return this;
   }

   public static enum a {
      HORIZONTAL,
      VERTICAL;
   }
}
