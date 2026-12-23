package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class aHp implements aHm {
   private final List<aHo> cAw = new ArrayList<>();
   private final aHn cAx;
   private int cwd;
   private boolean cAy;
   private float cAz;
   private float cAA;
   private int cwe;
   private int cwf;
   private int cwg;
   private boolean cwh;
   private final aDL.b cAB;

   public aHp(aHn var1, aDL.b var2) {
      this.cAx = var1;
      this.cAB = var2;
   }

   public void init(boolean var1) {
      aHn var2 = this.cAx;
      int var3 = var2.byg();
      int var4 = var2.byf();
      this.cwd = var3;
      this.cAA = (float)(var3 + this.cwd) / var4;
      this.cAz = this.cAA - 0.001F;
      this.cwf = var3;
      this.cwe = this.cwd;
      this.cwh = var1;
      this.byj();
   }

   public void ap(int var1, int var2, int var3) {
      aHn var4 = this.cAx;
      int var5 = var4.byg();
      int var6 = var4.byf();
      this.cAA = (float)var5 / var6;
      this.cAz = 0.0F;
      this.cwf = var2;
      this.cwe = var1;
      this.cwg = var3;
      this.cwh = true;
      this.byj();
   }

   public void u(int var1, boolean var2) {
      aHn var3 = this.cAx;
      int var4 = var3.byg();
      int var5 = var3.byf();
      this.cwd = var1;
      this.cAA = (float)(var4 + this.cwd) / var5;
      this.cAz = this.cAA - 0.001F;
      this.cwf = var4;
      this.cwe = this.cwd;
      this.cwh = var2;
      this.byj();
   }

   public void byj() {
      List var1 = this.cAw;
      var1.clear();
      aHn var2 = this.cAx;
      int var3 = var2.byh();
      List var4 = var2.byi();
      List var5 = (List)var4.get(0);

      for (int var6 = 0; var6 < var3; var6++) {
         var1.add(new aHo().a((aHo)var5.get(var6)));
      }
   }

   public void dX(float var1) {
      float var2 = 20.0F;
      float var3 = this.cAz * this.cAx.byf();
      float var4;
      if (var3 < this.cwe) {
         var4 = this.cwe - var3;
      } else if (var3 > this.cwf) {
         var4 = this.cwf - var3;
      } else {
         var4 = 0.0F;
      }

      var4 = Math.min(var2, Math.abs(var4));
      db.iW.A(var1 * (var2 - var4) / var2, 1.0F, 0.0F, 0.0F);
   }

   public boolean dY(float var1) {
      aHn var2 = this.cAx;
      int var3 = var2.byg();
      int var4 = var2.byf();
      float var5 = this.cAz;
      int var6 = this.cwg;
      int var7 = this.cwf + 1;
      float var8 = (float)this.cwf / var4;
      var1 = (float)(var1 / 1.5);
      if (var1 > 0.0F || !this.cAy && this.cAz > (float)var6 / var4 && this.cAz < (float)(this.cwf + 2) / var4) {
         if (!this.cAy && this.cAz > var8 && this.cAz < (float)(this.cwf + 2) / var4) {
            this.cAz = this.cAz - (float)(this.cwf - this.cwe + 1) / var4;
         } else if (this.cAy && this.cAz > var8) {
            this.cAz -= var1 * 2.0F;
            if (this.cAz < 0.0F) {
               this.cAz = 0.0F;
            }

            if (this.cAz < var8) {
               this.cAy = false;
            }
         }

         this.cAz = this.cAz + Math.abs(var1);
         this.cAz = this.cAz % this.cAA;
      } else if (var1 <= 0.0F) {
         if (this.cAz < (float)(var6 / 2) / var4) {
            if (this.cAz + var1 > 0.0F) {
               this.cAz += var1;
               this.cAy = true;
            } else {
               this.cAy = false;
            }
         } else if (this.cAz + -var1 < this.cAA) {
            if (this.cAz + -var1 > (float)(var6 + 1) / var4 && this.cAz < (float)(var6 + 1) / var4) {
               this.cAz += (float)(var7 - var6 - 1) / var4;
            }

            this.cAz -= var1;
            if (this.cAz >= this.cAA) {
               this.cAz = this.cAA - 0.001F;
            }

            this.cAy = true;
         } else {
            this.cAy = false;
         }
      }

      int var9 = (int)(this.cAz * var4);
      float var10 = this.cAz % (1.0F / var4) * var4;
      if (this.cAy && var9 == var6) {
         this.i(var6, var7, var10);
      } else {
         this.i(var9 % var3, (var9 + 1) % var3, var10);
      }

      return var5 != this.cAz;
   }

   @Override
   public boolean dW(float var1) {
      if (this.cwd == 0) {
         return this.dY(var1);
      } else {
         aHn var2 = this.cAx;
         int var3 = var2.byg();
         if (var3 < 1) {
            return false;
         } else {
            int var4 = var2.byf();
            float var5 = this.cAz;
            if (var1 < 0.0F) {
               if (this.cAz > this.cAA / 2.0F) {
                  if (this.cAz + -var1 < this.cAA) {
                     this.cAz += -var1;
                  }

                  this.cAy = this.cAz + -var1 < this.cAA;
               } else {
                  if (this.cAz + var1 > 0.0F) {
                     this.cAz += var1;
                  }

                  this.cAy = this.cAz + var1 > 0.0F;
               }
            } else if (var1 > 0.0F) {
               if (!this.cAy && this.cAz > (float)var3 / var4) {
                  if (this.cwh) {
                     if (this.cAz < (float)(var3 + this.cwd - 2) / var4) {
                        this.cAz = this.cAz - (float)(var3 - this.cwd) / var4;
                     }
                  } else {
                     this.cAz -= (float)var3 / var4;
                  }
               } else if (this.cAy && this.cAz > this.cAA / 2.0F) {
                  this.cAz = this.cAA - this.cAz;
               }

               this.cAy = false;
               this.cAz += var1;
               this.cAz = this.cAz % this.cAA;
            }

            int var6 = (int)Math.floor(this.cAz * var4);
            float var7 = this.cAz * var4 % 1.0F;
            int var8 = this.hX(var6) % var3;
            int var9 = this.hX(var6 + 1) % var3;
            this.i(var8, var9, var7);
            return var5 != this.cAz;
         }
      }
   }

   public void dZ(float var1) {
      int var2 = this.cAx.byg();
      if (var2 >= 1) {
         this.i(this.hX((int)var1), this.hX((int)var1 + 1) % var2, var1 % 1.0F);
      }
   }

   private void i(int var1, int var2, float var3) {
      aHn var4 = this.cAx;
      List var5 = this.cAw;
      int var6 = var4.byh();
      List var7 = var4.byi();

      for (int var8 = 0; var8 < var6; var8++) {
         aHo var9 = (aHo)((List)var7.get(var1)).get(var8);
         aHo var10 = (aHo)((List)var7.get(var2)).get(var8);
         aHo.a(var9, var10, var3, (aHo)var5.get(var8));
      }
   }

   private int hX(int var1) {
      int var2 = this.cAx.byg();
      var1 %= var2 + this.cwd;
      if (var1 >= var2) {
         if (this.cwh) {
            var1 = var2 + this.cwd - var1;
         } else {
            var1 -= var2;
         }
      }

      return var1;
   }

   @Override
   public void byb() {
      this.cAz = 0.0F;
   }

   @Override
   public float byd() {
      return this.cAz;
   }

   public float byk() {
      return this.cAA;
   }

   @Override
   public List<aHo> byc() {
      return this.cAw;
   }

   public void hY(int var1) {
      this.cwd = var1;
   }

   public aDL.b byl() {
      return this.cAB;
   }

   public aHn bym() {
      return this.cAx;
   }
}
