package net.badlion.a;
import mc.*;

public class aqt extends aqh {
   public aqt(aqg var1) {
      super(var1);
   }

   public void a(String var1, int var2, int var3, boolean var4, float var5) {
      if (this.aWd().bNY) {
         float var6 = this.cq(var1) * var5;
         db.iW.aes();
         db.iW.r(var5, var5, 1.0F);
         db.minecraft.UO().c(var1, (var2 - var6 / 2.0F + 1.0F) / var5, (var3 - 5) / var5, -1, var4);
         db.iW.aet();
      }
   }

   public void b(String var1, int var2, int var3, boolean var4, float var5) {
      if (this.aWd().bNY) {
         db.iW.aes();
         db.iW.r(var5, var5, 1.0F);
         db.minecraft.UO().c(var1, var2 / var5, var3 / var5, -1, var4);
         db.iW.aet();
      }
   }

   public int cq(String var1) {
      return db.minecraft.UO().cq(var1);
   }

   public float f(String var1, int var2, int var3) {
      float var4 = (float)var2 / this.cq(var1);
      float var5 = var3 / 10.0F;
      return Math.min(var4, var5);
   }
}
