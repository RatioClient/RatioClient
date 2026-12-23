package net.badlion.a;
import mc.*;

public class AS extends Ab<AS> {
   public AS() {
      this.bT("chat-hover");
      this.Wg = false;
   }

   public AS(float var1) {
      var1 -= 2.0F;
      this.h(1.0F, 1.0F, Float.MAX_VALUE, var1).bT("chat-hover chat-hover-scrollable");
      this.Wg = false;
   }

   @Override
   public void c(IR var1) {
      super.c(var1);
      this.nv().op().cM(false);
      float var2 = db.minecraft.UH();
      float var3 = db.minecraft.UI();
      float var4 = yQ.aD(db.minecraft.kY() + 10);
      float var5 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ() - 20);
      if (var4 + this.width > var2) {
         var4 -= this.width + 20.0F;
      }

      if (var4 < 1.0F) {
         var4 = 1.0F;
      } else if (var4 + this.width > var2) {
         var4 = var2 - this.width;
      }

      if (var5 < 1.0F) {
         var5 = 1.0F;
      } else if (var5 + this.height > var3) {
         var5 = var3 - this.height;
      }

      this.moveTo(var4, var5);
   }

   @Override
   public void a(IR var1) {
      if (db.getInstance().fr().is1_17AndUp()) {
         gI.tc += 100.0F;
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 100.0F);
      }

      super.a(var1);
      if (db.getInstance().fr().is1_17AndUp()) {
         gI.tc -= 100.0F;
      }
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
   }

   @Override
   protected void nR() {
   }
}
