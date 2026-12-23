package net.badlion.clientcommon.util;
import mc.*;

import java.util.Iterator;
import java.util.NoSuchElementException;
import net.badlion.a.MT;
import net.badlion.a.WY;
import net.badlion.a.db;

public class bc implements Iterator<String> {
   private final float agb;
   private final float cGz;
   private final String text;
   private final float azA;
   private final MT azx;
   private final boolean cGA;
   private int cGB;
   private String cGC;

   public bc(float var1, MT var2, String var3, float var4, float var5) {
      this(var1, var2, var3, var4, var5, false);
   }

   public bc(float var1, MT var2, String var3, float var4, float var5, boolean var6) {
      this.agb = var4;
      this.cGz = var5;
      this.text = var3;
      this.azA = var1;
      this.azx = var2;
      this.cGA = var6;
      this.cGC = "";
   }

   @Override
   public boolean hasNext() {
      return this.cGB < this.text.length();
   }

   public String next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return this.bBM();
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException("remove");
   }

   private String bBM() {
      float var1 = this.cGz;
      int var2 = this.cGB;
      int var3 = var2;
      int var4 = var2;
      int var5 = -1;
      int var6 = -1;
      boolean var7 = false;
      String var8 = this.cGC;

      while (true) {
         if (this.cGB >= this.text.length()) {
            var4 = this.text.length();
            break;
         }

         char var9 = this.text.charAt(this.cGB);
         if (var6 != -1) {
            if (var9 != 888) {
               this.cGB++;
               continue;
            }

            var6 = -1;
            var1 += 30.0F;
            if (var1 <= this.agb) {
               var3 = ++this.cGB;
               continue;
            }
         } else {
            if (var9 == 888) {
               var3 = this.cGB;
               var6 = this.cGB++;
               continue;
            }

            if (var9 == '\n') {
               break;
            }

            if (var9 == 167 && this.text.length() > this.cGB + 1) {
               this.cGB += 2;
               continue;
            }

            var1 += this.f(var9);
         }

         if (Character.isWhitespace(var9)) {
            var3 = this.cGB + 1;
         } else if (var5 != -1) {
            if (var1 > this.agb) {
               if (var3 == var2) {
                  var7 = this.d(var1, var5);
               } else {
                  this.cGB = var3;
               }

               var4 = this.cGB;
               break;
            }
         } else {
            var5 = this.cGB;
         }

         this.cGB++;
         if (this.cGB >= this.text.length()) {
            var4 = this.text.length();
            break;
         }
      }

      if (var4 == var2) {
         var4 = this.cGB++;
      }

      String var10 = var8 + this.text.substring(var2, var4) + (var7 ? "-" : "");
      this.cGC = WY.getLastColors(var10);
      return var10;
   }

   private boolean d(float var1, int var2) {
      if (this.text.charAt(this.cGB - 1) == 888) {
         return false;
      } else {
         var1 += this.f('-');

         for (boolean var3 = false; this.cGB > var2; this.cGB--) {
            if (this.bBN()) {
               this.cGB--;
            } else {
               if (var3) {
                  break;
               }

               var1 -= this.f(this.text.charAt(this.cGB));
               if (var1 <= this.agb) {
                  var3 = true;
               }
            }
         }

         this.cGB++;
         return true;
      }
   }

   private boolean bBN() {
      return this.cGB == 0 ? false : this.text.charAt(this.cGB - 1) == 167;
   }

   private float f(char var1) {
      if (this.cGA) {
         int var2 = db.minecraft.UO().h(var1);
         float var3 = db.minecraft.UO().abU();
         int var4 = Math.round(this.azA / var3);
         return var2 * var4;
      } else {
         return db.customFontManager.a(this.azx, this.azA, var1);
      }
   }
}
