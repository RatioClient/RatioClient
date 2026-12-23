package net.badlion.a;
import mc.*;

public class zC extends zu<zC> {
   private final aND WD = new aND(1.0F, 20.0F);
   private final aND WE = new aND(1.0F, 20.0F);
   private net.badlion.clientcommon.util.cx<Boolean> WF;

   public zC() {
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      if (this.WF != null) {
         boolean var2 = this.H(this.Bm(), this.Bn());
         this.WF.update(var2);
      }

      this.WD.update();
      this.WE.update();
      this.moveTo(this.sU + this.WD.bHo(), this.sV + this.WE.bHo());
      super.a(var1);
   }

   @Override
   public boolean H(int var1, int var2) {
      float var3 = Math.abs(this.WD.bHo()) + 1.0F;
      float var4 = Math.abs(this.WE.bHo()) + 1.0F;
      boolean var5 = net.badlion.clientcommon.util.ap.b(var1, var2, this.x - var3, this.y - var4, this.width + var3 * 2.0F, this.height + var4 * 2.0F);
      if (this.We != null) {
         var5 &= net.badlion.clientcommon.util.ap.b(var1, var2, this.We.x1, this.We.y1, this.We.x2 - this.We.x1, this.We.y2 - this.We.y1);
      }

      return var5;
   }

   public zC y(float var1, float var2) {
      this.WD.g(var1);
      this.WE.g(var2);
      return this;
   }

   public zC d(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.WF = var1;
      return this;
   }
}
