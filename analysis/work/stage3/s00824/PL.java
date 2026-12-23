package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PL {
   private final List<PM> aGu = new ArrayList<>();
   private final int aGv;
   private final int aGw;
   private int width;
   private int height;

   public PL(int var1, int var2, int var3, int var4) {
      this.aGv = var3;
      this.aGw = var4;
      this.width = var1;
      this.height = var2;
      this.aGu.add(new PM(0, 0, this.width, this.height));
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public PM aF(int var1, int var2) {
      for (int var3 = this.a(this.aGu, new PM(0, 0, var1, var2)); var3 < this.aGu.size(); var3++) {
         PM var4 = this.aGu.get(var3);
         if (var4.getWidth() >= var1 && var4.getHeight() >= var2) {
            while (var4.getWidth() != var1 || var4.getHeight() != var2) {
               var3 = this.I(var3, var1, var2);
               var4 = this.aGu.get(var3);
            }

            return this.aGu.remove(var3);
         }
      }

      return this.aG(var1, var2);
   }

   private int I(int var1, int var2, int var3) {
      PM var4 = this.aGu.remove(var1--);
      PM var5;
      if (var4.getWidth() - var2 < var4.getHeight() - var3) {
         var5 = new PM(var4.getX(), var4.getY() + var3, var4.getWidth(), var4.getHeight() - var3);
         var4 = new PM(var4.getX(), var4.getY(), var4.getWidth(), var3);
      } else {
         var5 = new PM(var4.getX() + var2, var4.getY(), var4.getWidth() - var2, var4.getHeight());
         var4 = new PM(var4.getX(), var4.getY(), var2, var4.getHeight());
      }

      List var6 = this.aGu.subList(0, var1 + 1);
      var6.add(this.a(var6, var5), var5);
      int var7 = this.a(var6, var4);
      var6.add(var7, var4);
      return var7;
   }

   private PM aG(int var1, int var2) {
      if (this.width + var1 <= this.aGv && var2 <= this.aGw) {
         if (this.height > 0) {
            if (this.height > var2) {
               this.aGu.add(new PM(this.width, var2, var1, this.height - var2));
            } else if (this.height < var2) {
               this.aGu.add(new PM(0, this.height, this.width, var2 - this.height));
            }
         }

         int var4 = this.width;
         this.width += var1;
         this.height = Math.max(this.height, var2);
         return new PM(var4, 0, var1, var2);
      } else if (var1 <= this.aGv && this.height + var2 <= this.aGw) {
         if (this.width > 0) {
            if (this.width > var1) {
               this.aGu.add(new PM(var1, this.height, this.width - var1, var2));
            } else if (this.width < var1) {
               this.aGu.add(new PM(this.width, 0, var1 - this.width, this.height));
            }
         }

         int var3 = this.height;
         this.height += var2;
         this.width = Math.max(this.width, var1);
         return new PM(0, var3, var1, var2);
      } else {
         return null;
      }
   }

   private int a(List<PM> var1, PM var2) {
      int var3 = Collections.binarySearch(var1, var2);
      if (var3 < 0) {
         var3 = -(var3 + 1);
      }

      return var3;
   }

   public void reset() {
      this.aGu.clear();
      this.width = 0;
      this.height = 0;
   }
}
