package net.badlion.a;
import mc.*;

public class zT<T extends zT<?>> extends zu<T> {
   public zT() {
      this.c(Kc.RENDER);
      this.Wg = false;
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
   }

   @Override
   public void a(IR var1) {
      this.R(db.minecraft.UH(), db.minecraft.UI());
   }

   private void R(int var1, int var2) {
      if (this.x < 0.0F) {
         float var3 = 0.0F;
         float var4 = var3 - this.x;
         this.x = var3;
         this.z(var4, 0.0F);
      }

      if (this.x + this.width > var1) {
         float var5 = var1 - this.width;
         float var8 = var5 - this.x;
         this.x = var5;
         this.z(var8, 0.0F);
      }

      if (this.y < 0.0F) {
         float var6 = 0.0F;
         float var9 = var6 - this.y;
         this.y = var6;
         this.z(0.0F, var9);
      }

      if (this.y + this.height > var2) {
         float var7 = var2 - this.height;
         float var10 = var7 - this.y;
         this.y = var7;
         this.z(0.0F, var10);
      }
   }

   private void z(float var1, float var2) {
      for (zu var4 : this.getChildren()) {
         var4.x(var1, var2);
      }
   }
}
