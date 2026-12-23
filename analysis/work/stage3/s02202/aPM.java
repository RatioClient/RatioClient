package net.badlion.a;
import mc.*;

import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aPM extends Wl {
   private aQl cVU;

   @Override
   public WJ afp() {
      if (this.cVU == null) {
         this.cVU = new aQl(avp.d);
      }

      return this.cVU;
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
      net.badlion.clientcommon.util.aP.a(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8) {
      net.badlion.clientcommon.util.aP.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, List<String> var10) {
      net.badlion.clientcommon.util.aP.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8, List<String> var9) {
      net.badlion.clientcommon.util.aP.a(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @Override
   public void b(int var1, int var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      avp.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void f(int var1, int var2, int var3, int var4, int var5) {
      avp.a(var1, var2, var3, var4, var5);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, aCN var5) {
      if (var5.isEnabled()) {
         if (var5.bqU() != aCN.a.CHROMA && var5.bqU() != aCN.a.GRADIENT) {
            this.f(var1, var2, var3, var4, var5.brc());
         } else {
            avp.drawChromaRect(var1, var2, var3, var4, var5);
         }
      }
   }

   @Override
   public void b(int var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10) {
      avp.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   @Override
   public void drawScaledCustomSizeModalRect(
      double var1, double var3, float var5, float var6, double var7, double var9, double var11, double var13, float var15, float var16
   ) {
      avp.drawScaledCustomSizeModalRect(var1, var3, var5, var6, var7, var9, var11, var13, var15, var16);
   }
}
