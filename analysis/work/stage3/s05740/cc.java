package net.badlion.clientcommon.util;
import mc.*;

import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;

public class cc {
   public static final cc.a cJe = new cc.a(-5000, -5000, 0, 0, null);
   private static final Deque<cc.a> cJf = new LinkedBlockingDeque<>();

   public static void V(int var0, int var1, int var2, int var3) {
      cc.a var4;
      if (cJf.isEmpty()) {
         var4 = new cc.a(var0, var1, var2, var3, null);
         GL11.glEnable(3089);
      } else {
         cc.a var5 = cJf.getFirst();
         var4 = var5.W(var0, var1, var2, var3);
      }

      cJf.addFirst(var4);
      GL11.glScissor(var4.x, db.minecraft.UI() - var4.y - var4.height, var4.width, var4.height);
   }

   public static void bCY() {
      if (cJf.isEmpty()) {
         throw new IllegalStateException("Scissor stack is empty");
      } else {
         cJf.removeFirst();
         if (cJf.isEmpty()) {
            GL11.glDisable(3089);
         } else {
            cc.a var0 = cJf.getFirst();
            GL11.glScissor(var0.x, db.minecraft.UI() - var0.y - var0.height, var0.width, var0.height);
         }
      }
   }

   public static cc.a bCZ() {
      return cJf.peek();
   }

   public static class a {
      private final int x;
      private final int y;
      private final int width;
      private final int height;

      private a(int var1, int var2, int var3, int var4) {
         this.x = var1;
         this.y = var2;
         this.width = var3;
         this.height = var4;
      }

      public cc.a W(int var1, int var2, int var3, int var4) {
         int var5 = this.x;
         int var6 = this.y;
         int var7 = var5 + this.width;
         int var8 = var6 + this.height;
         int var9 = var1 + var3;
         int var10 = var2 + var4;
         if (var5 < var1) {
            var5 = var1;
         }

         if (var6 < var2) {
            var6 = var2;
         }

         if (var7 > var9) {
            var7 = var9;
         }

         if (var8 > var10) {
            var8 = var10;
         }

         var7 -= var5;
         var8 -= var6;
         return var7 > 0 && var8 > 0 ? new cc.a(var5, var6, var7, var8) : cc.cJe;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            cc.a var2 = (cc.a)var1;
            return this.x == var2.x && this.y == var2.y && this.width == var2.width && this.height == var2.height;
         } else {
            return false;
         }
      }

      public int getX() {
         return this.x;
      }

      public int getY() {
         return this.y;
      }

      public int getWidth() {
         return this.width;
      }

      public int getHeight() {
         return this.height;
      }
   }
}
