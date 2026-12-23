package net.badlion.a;
import mc.*;

import org.joml.Vector2i;

public class ani {
   private final anh bAD;
   private final int offsetX;
   private final int offsetY;
   private final ank bAE;

   public ani(anh var1, int var2, int var3, ank var4) {
      this.bAD = var1;
      this.offsetX = var2;
      this.offsetY = var3;
      this.bAE = var4;
   }

   public int getWidth() {
      return this.bAE.isSwapXY() ? this.bAD.getHeight() : this.bAD.getWidth();
   }

   public int getHeight() {
      return this.bAE.isSwapXY() ? this.bAD.getWidth() : this.bAD.getHeight();
   }

   public Vector2i bu(int var1, int var2) {
      return this.bAE.transform(var1 - this.offsetX, var2 - this.offsetY, this.bAD.getWidth(), this.bAD.getHeight());
   }

   public boolean matches(int var1, int var2) {
      Vector2i var3 = this.bu(var1, var2);
      return var3.x >= 0 && var3.x < this.bAD.getWidth() && var3.y >= 0 && var3.y < this.bAD.getHeight() ? this.bAD.matches(var3.x, var3.y) : false;
   }

   public boolean a(ang var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         for (int var3 = 0; var3 < 6; var3++) {
            anl var4 = var1.bt(var2, var3);
            if (var4 != anl.UNKNOWN) {
               boolean var5 = this.matches(var2, var3);
               if (var5 && var4 == anl.EMPTY || !var5 && var4 == anl.FOSSIL) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ani var2 = (ani)var1;
         if (this.offsetX == var2.offsetX && this.offsetY == var2.offsetY && this.bAD == var2.bAD) {
            if (this.bAE == var2.bAE) {
               return true;
            } else {
               for (int var3 = 0; var3 < this.getWidth(); var3++) {
                  for (int var4 = 0; var4 < this.getHeight(); var4++) {
                     if (this.matches(var3, var4) != var2.matches(var3, var4)) {
                        return false;
                     }
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
