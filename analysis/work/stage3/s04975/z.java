package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.main.Launch;
import org.lwjgl.opengl.GL11;

public class z extends net.badlion.clientcommon.util.h {
   @Override
   protected int a(char var1, float var2) {
      int var3 = db.minecraft.UO().abX()[var1] >>> 4;
      int var4 = db.minecraft.UO().abX()[var1] & 15;
      var4++;
      int var5 = net.badlion.clientcommon.util.cb.bCT();
      float var6 = (var2 - 4.0F) / (net.badlion.clientcommon.util.cb.bCT() * 8.0F);
      return (int)(((var4 - var3) / 2.0F + 1.0F) * var6 * var5);
   }

   @Override
   protected float a(char var1, boolean var2, float var3, float var4, int var5) {
      byte[] var6 = db.minecraft.UO().abX();
      if (var6[var1] == 0) {
         return 0.0F;
      } else {
         int var7 = var1 / 256;
         db.minecraft.UO().cU(var7);
         int var8 = var6[var1] >>> 4;
         int var9 = var6[var1] & 15;
         float var10 = var8;
         float var11 = var9 + 1;
         float var12 = var1 % 16 * 16 + var10;
         float var13 = (var1 & 255) / 16 * 16;
         float var14 = var11 - var10 - 0.02F;
         float var15 = var2 ? 1.0F : 0.0F;
         GL11.glBegin(5);
         GL11.glTexCoord2f(var12 / 256.0F, var13 / 256.0F);
         GL11.glVertex3f(var3 + var15, var4, 0.0F);
         GL11.glTexCoord2f(var12 / 256.0F, (var13 + 15.98F) / 256.0F);
         GL11.glVertex3f(var3 - var15, var4 + 7.99F, 0.0F);
         GL11.glTexCoord2f((var12 + var14) / 256.0F, var13 / 256.0F);
         GL11.glVertex3f(var3 + var14 / 2.0F + var15, var4, 0.0F);
         GL11.glTexCoord2f((var12 + var14) / 256.0F, (var13 + 15.98F) / 256.0F);
         GL11.glVertex3f(var3 + var14 / 2.0F - var15, var4 + 7.99F, 0.0F);
         GL11.glEnd();
         return (var11 - var10) / 2.0F + 1.0F;
      }
   }

   @Override
   public float renderUnicodeCharDefaultFontRenderer(char var1, boolean var2) {
      int var3 = db.minecraft.UO().abX()[var1] & 255;
      if (var3 == 0) {
         return 0.0F;
      } else {
         int var4 = var1 / 256;
         db.minecraft.UO().cU(var4);
         int var5 = var3 >>> 4;
         int var6 = var3 & 15;
         float var7 = var5;
         float var8 = var6 + 1;
         float var9 = var1 % 16 * 16 + var7;
         float var10 = (var1 & 255) / 16 * 16;
         float var11 = var8 - var7 - 0.02F;
         float var12 = var2 ? 1.0F : 0.0F;
         GL11.glBegin(5);
         GL11.glTexCoord2f(var9 / 256.0F, var10 / 256.0F);
         Vt var13 = db.minecraft.UO();
         GL11.glVertex3f(var13.abV() + var12, var13.abW(), 0.0F);
         GL11.glTexCoord2f(var9 / 256.0F, (var10 + 15.98F) / 256.0F);
         GL11.glVertex3f(var13.abV() - var12, var13.abW() + 7.99F, 0.0F);
         GL11.glTexCoord2f((var9 + var11) / 256.0F, var10 / 256.0F);
         GL11.glVertex3f(var13.abV() + var11 / 2.0F + var12, var13.abW(), 0.0F);
         GL11.glTexCoord2f((var9 + var11) / 256.0F, (var10 + 15.98F) / 256.0F);
         GL11.glVertex3f(var13.abV() + var11 / 2.0F - var12, var13.abW() + 7.99F, 0.0F);
         GL11.glEnd();
         return (var8 - var7) / 2.0F + 1.0F;
      }
   }

   @Override
   public int getCharWidthDefaultFontRendererInt(char var1) {
      if (db.minecraft.UO().ace() && var1 <= '~' && var1 != ' ') {
         return net.badlion.clientcommon.util.h.k(var1);
      } else if (var1 == 167) {
         return -1;
      } else if (var1 == ' ' && !Launch.OPTIFINE_LOADED) {
         return 4;
      } else {
         int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var1 <= 0 || var2 == -1 || ave.A().k.k && !net.badlion.clientcommon.util.h.cCx) {
            if (ave.A().k.e[var1] == 0) {
               return 0;
            } else if (var1 == ' ') {
               return ave.A().k.d[32] + (ave.A().k.b() ? 3 : 1);
            } else {
               int var3 = ave.A().k.e[var1] & 255;
               int var4 = var3 >>> 4;
               int var5 = var3 & 15;
               var5++;
               return Math.round((var5 - var4) / 2.0F + 1.0F);
            }
         } else {
            return (int)this.x(var2);
         }
      }
   }

   @Override
   public float getCharWidthDefaultFontRendererFloat(char var1) {
      if (db.minecraft.UO().ace() && var1 <= '~' && var1 != ' ') {
         return net.badlion.clientcommon.util.h.k(var1);
      } else if (var1 == 167) {
         return -1.0F;
      } else if (var1 == ' ' && !Launch.OPTIFINE_LOADED) {
         return 4.0F;
      } else {
         int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var1 <= 0 || var2 == -1 || ave.A().k.k && !net.badlion.clientcommon.util.h.cCx) {
            if (ave.A().k.e[var1] == 0) {
               return 0.0F;
            } else if (var1 == ' ') {
               return ave.A().k.d[32] + (ave.A().k.b() ? 3 : 1);
            } else {
               int var3 = ave.A().k.e[var1] & 255;
               int var4 = var3 >>> 4;
               int var5 = var3 & 15;
               var5++;
               return Math.round((var5 - var4) / 2.0F + 1.0F);
            }
         } else {
            return this.x(var2);
         }
      }
   }

   @Override
   public float x(int var1) {
      return db.minecraft.UO().ace() && var1 <= 126 && var1 != 32 ? net.badlion.clientcommon.util.h.k((char)var1) : ave.A().k.d[var1];
   }
}
