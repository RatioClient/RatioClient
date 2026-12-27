package net.badlion.a;
import mc.*;


import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

public class Ms<T> implements Iterable<T> {
   public Iterator<T> iterator() {
      return this.NW();
   }




   static int b(Ms var0) {
      return var0.awv;
   }

   static int c(Ms var0) {
      return var0.aws;
   }

   static int d(Ms var0) {
      return var0.awt;
   }

   static int e(Ms var0) {
      return var0.awu;
   }

   private int aws;
   private int awt;
   private int awu;
   private int awv = 1;
   private boolean init = false;
   private Object[] aww = new Object[1];

   public void clear() {
      this.init = false;
      if (this.aww != null) {
         Object[] var1 = this.aww;
         int var2 = 0;

         for (int var3 = var1.length; var2 < var3; var2++) {
            var1[var2] = null;
         }
      }
   }

   public T F(int var1, int var2, int var3) {
      if (this.init && this.aww != null) {
         int var4 = var1 - this.aws;
         int var5 = var2 - this.awt;
         int var6 = var3 - this.awu;
         int var7 = this.awv;
         if (var4 >= 0 && var5 >= 0 && var6 >= 0 && var4 <= var7 - 1 && var5 <= var7 - 1 && var6 <= var7 - 1) {
            int var8 = this.awv;
            int var9 = var5 * var8 * var8 + var6 * var8 + var4;
            return (T)this.aww[var9];
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void a(int var1, int var2, int var3, T var4) {
      if (!this.init) {
         this.init = true;
         this.aws = var1;
         this.awt = var2;
         this.awu = var3;
      }

      int var5 = this.aws;
      int var6 = this.awt;
      int var7 = this.awu;
      int var8 = var1 - var5;
      int var9 = var2 - var6;
      int var10 = var3 - var7;
      int var11 = this.awv;
      boolean var12 = var8 < 0 || var9 < 0 || var10 < 0 || var8 > var11 - 1 || var9 > var11 - 1 || var10 > var11 - 1;
      int var13 = var11 * var11;
      int var14 = var9 * var13 + var10 * var11 + var8;
      Object[] var15 = this.aww;
      if (!var12 && var14 < var15.length) {
         var15[var14] = var4;
      } else {
         int var16 = var8 < 0 ? -var8 : var8 - (var11 - 1);
         int var17 = var9 < 0 ? -var9 : var9 - (var11 - 1);
         int var18 = var10 < 0 ? -var10 : var10 - (var11 - 1);
         int var19 = Math.max(var16, Math.max(var17, var18));
         int var20 = var19 + var11;
         Object[] var21 = new Object[var20 * var20 * var20];
         int var22 = Math.min(var1, var5);
         int var23 = Math.min(var2, var6);
         int var24 = Math.min(var3, var7);
         var8 = var1 - var22;
         var9 = var2 - var23;
         var10 = var3 - var24;
         var14 = var9 * var20 * var20 + var10 * var20 + var8;
         var21[var14] = var4;
         int var25 = 0;

         for (int var26 = var15.length; var25 < var26; var25++) {
            int var27 = var25 % var11;
            int var28 = var25 / var13;
            int var29 = var25 % var13 / var11;
            int var30 = var5 + var27;
            int var31 = var6 + var28;
            int var32 = var7 + var29;
            var8 = var30 - var22;
            var9 = var31 - var23;
            var10 = var32 - var24;
            var14 = var9 * var20 * var20 + var10 * var20 + var8;
            var21[var14] = var15[var25];
         }

         this.aww = var21;
         this.awv = var20;
         this.aws = var22;
         this.awt = var23;
         this.awu = var24;
      }
   }

   public T[] NV() {
      return (T[])this.aww;
   }

   @NotNull
   public Ms<T>.a NW() {
      return new Ms.a();
   }

   public class a implements Iterator<T> {
      private int index = 0;
      private int currentIndex = 0;
      private final Vector3i awx = new Vector3i();

      @Override
      public boolean hasNext() {
         int var1 = this.index;
         int var2 = Ms.this.aww.length;

         for (Object[] var3 = Ms.this.aww; var1 < var2; var1++) {
            if (var3[var1] != null) {
               this.currentIndex = var1;
               this.index = var1 + 1;
               return true;
            }
         }

         return false;
      }

      @Override
      public T next() {
         return (T)Ms.this.aww[this.currentIndex];
      }

      public Vector3i NX() {
         int var1 = this.currentIndex;
         int var2 = Ms.this.awv;
         int var3 = var2 * var2;
         int var4 = var1 % var2;
         int var5 = var1 / var3;
         int var6 = var1 % var3 / var2;
         return this.awx.set(var4 + Ms.this.aws, var5 + Ms.this.awt, var6 + Ms.this.awu);
      }
   }
}
