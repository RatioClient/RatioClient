package net.badlion.a;
import mc.*;

public class aDF {
   private final aND cvG;
   private final aND cvH;
   private final int cvI;
   private final int cvJ;
   private int acd;
   private int ace;
   private int cvK;
   private int cvL;

   public aDF(float var1, int var2, int var3) {
      this.cvI = var2;
      this.cvJ = var3;
      this.cvG = new aND(0.0F, var1);
      this.cvH = new aND(0.0F, var1);
   }

   public aDF(float var1) {
      this(var1, 0, 25);
   }

   public void buV() {
      this.cvG.update();
      this.cvH.update();
   }

   public void bQ(int var1, int var2) {
      this.cvK = var1;
      this.cvL = var2;
   }

   public void i(int var1, int var2, boolean var3) {
      if (!var3) {
         this.acd = var1;
         this.ace = var2;
      } else {
         float var4 = 0.5F;
         if (Math.abs(var1 - this.cvK) >= this.cvI) {
            int var5 = this.acd - var1;
            this.cvG.g(this.cvG.bHp() + var5 * var4);
            this.acd = var1;
         } else {
            this.cvG.g(Math.round(this.cvG.bHo() / 360.0F) * 360.0F);
         }

         if (Math.abs(var2 - this.cvL) >= this.cvJ) {
            int var6 = -(this.ace - var2);
            this.cvH.g(XG.v(this.cvH.bHp() + var6 * var4, -45.0F, 45.0F));
            this.ace = var2;
         } else {
            this.cvH.g(0.0F);
         }
      }
   }

   public float WG() {
      return dS(this.cvG.bHo());
   }

   public float WH() {
      return dS(this.cvH.bHo());
   }

   public float buW() {
      return this.cvG.bHo();
   }

   public void dQ(float var1) {
      this.cvG.g(var1);
   }

   public void dR(float var1) {
      this.cvH.g(var1);
   }

   private static float dS(float var0) {
      var0 %= 360.0F;
      if (var0 < 0.0F) {
         var0 += 360.0F;
      }

      return var0;
   }

   public aND buX() {
      return this.cvH;
   }

   public aND buY() {
      return this.cvG;
   }
}
