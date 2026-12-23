package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.Us;
import net.badlion.a.db;
import net.badlion.a.yQ;

public class cb {
   private int scaleFactor;
   private double cDE;
   private double cDF;

   public cb() {
      Us var1 = db.minecraft;
      this.scaleFactor = b(var1);
      this.cDE = (double)var1.UH() / this.scaleFactor;
      this.cDF = (double)var1.UI() / this.scaleFactor;
   }

   public int getScaleFactor() {
      return this.scaleFactor;
   }

   public int bCO() {
      return (int)Math.ceil(this.cDE);
   }

   public int bCP() {
      return (int)Math.ceil(this.cDF);
   }

   public float bCQ() {
      return (float)Math.ceil(this.cDE);
   }

   public float bCR() {
      return (float)Math.ceil(this.cDF);
   }

   public static int bCS() {
      Us var0 = db.minecraft;
      return b(var0);
   }

   public static int bCT() {
      Us var0 = db.minecraft;
      return b(var0);
   }

   public static int bCU() {
      return (int)Math.ceil(bCV());
   }

   public static double bCV() {
      Us var0 = db.minecraft;
      int var1 = b(var0);
      return (double)var0.UH() / var1;
   }

   public static int bCW() {
      return (int)Math.ceil(bCX());
   }

   public static double bCX() {
      Us var0 = db.minecraft;
      int var1 = b(var0);
      return (double)var0.UI() / var1;
   }

   private static int b(Us var0) {
      int var1 = var0.UH();
      int var2 = var0.UI();
      int var3 = 1;
      boolean var4 = var0.isUnicode();
      int var5 = var0.getGameSettings().aho();
      if (db.getInstance().fr().is1_16AndUp()) {
         while (var3 != var5 && var3 < var1 && var3 < var2 && var1 / (var3 + 1) >= 320 && var2 / (var3 + 1) >= 240) {
            var3++;
         }

         if (var4 && var3 % 2 != 0) {
            var3++;
         }

         return var3;
      } else {
         if (var5 == 0) {
            var5 = 1000;
         }

         while (var3 < var5 && var1 / (var3 + 1) >= 320 && var2 / (var3 + 1) >= 240) {
            var3++;
         }

         if (var4 && var3 % 2 != 0 && var3 != 1) {
            var3--;
         }

         return var3;
      }
   }

   public static int kY() {
      int var0 = db.minecraft.kY();
      var0 = yQ.aD(var0);
      if (bCT() <= 2.0) {
         var0 = (int)(var0 / 2.0);
      } else {
         var0 /= bCT();
      }

      return var0;
   }

   public static int kZ() {
      int var0 = db.minecraft.UG() - db.minecraft.kZ();
      var0 = yQ.aE(var0);
      if (bCT() <= 2.0) {
         var0 = (int)(var0 / 2.0);
      } else {
         var0 /= bCT();
      }

      return var0;
   }
}
