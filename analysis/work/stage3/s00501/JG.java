package net.badlion.a;
import mc.*;

public class JG {
   private final float[] amn = new float[JI.amK];
   public float x;
   public float y;
   public float z;
   public float width;
   public float height;
   public float amo;
   public float amp;
   public float amq;
   public float amr;
   public aCN ams;
   public aCN amu;
   public aCN amv;
   public aCN amw;
   public float thickness;
   public boolean amx = true;
   public net.badlion.clientcommon.util.cc.a amy;

   public JG(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      aCN var10,
      aCN var11,
      aCN var12,
      aCN var13,
      float var14
   ) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.width = var4;
      this.height = var5;
      this.amo = var6;
      this.amp = var7;
      this.amq = var8;
      this.amr = var9;
      this.ams = var10;
      this.amu = var11;
      this.amv = var12;
      this.amw = var13;
      this.thickness = var14;
      this.amy = net.badlion.clientcommon.util.cc.bCZ();
      if (this.ams.bqU() == aCN.a.STATIC && this.amu.bqU() == aCN.a.STATIC && this.amv.bqU() == aCN.a.STATIC && this.amw.bqU() == aCN.a.STATIC) {
         this.amx = false;
      }

      float var15 = Math.round(var1 + var4);
      float var16 = Math.round(var2 + var5);
      float var17 = Math.round(var1);
      float var18 = Math.round(var2);
      int[] var19 = this.a(this.ams, this.amu, this.amv, this.amw, var1, var2, var4, var5);
      int var20 = var19[0];
      int var21 = 0;
      this.amn[var21++] = var17;
      this.amn[var21++] = var18;
      this.amn[var21++] = var3;
      this.amn[var21++] = 0.0F;
      this.amn[var21++] = 0.0F;
      this.amn[var21++] = (var20 >> 16 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 8 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 24 & 0xFF) / 255.0F;
      var20 = var19[1];
      this.amn[var21++] = var17;
      this.amn[var21++] = var16;
      this.amn[var21++] = var3;
      this.amn[var21++] = 0.0F;
      this.amn[var21++] = 1.0F;
      this.amn[var21++] = (var20 >> 16 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 8 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 24 & 0xFF) / 255.0F;
      var20 = var19[2];
      this.amn[var21++] = var15;
      this.amn[var21++] = var16;
      this.amn[var21++] = var3;
      this.amn[var21++] = 1.0F;
      this.amn[var21++] = 1.0F;
      this.amn[var21++] = (var20 >> 16 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 8 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 24 & 0xFF) / 255.0F;
      var20 = var19[2];
      this.amn[var21++] = var15;
      this.amn[var21++] = var16;
      this.amn[var21++] = var3;
      this.amn[var21++] = 1.0F;
      this.amn[var21++] = 1.0F;
      this.amn[var21++] = (var20 >> 16 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 8 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 24 & 0xFF) / 255.0F;
      var20 = var19[3];
      this.amn[var21++] = var15;
      this.amn[var21++] = var18;
      this.amn[var21++] = var3;
      this.amn[var21++] = 1.0F;
      this.amn[var21++] = 0.0F;
      this.amn[var21++] = (var20 >> 16 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 8 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 24 & 0xFF) / 255.0F;
      var20 = var19[0];
      this.amn[var21++] = var17;
      this.amn[var21++] = var18;
      this.amn[var21++] = var3;
      this.amn[var21++] = 0.0F;
      this.amn[var21++] = 0.0F;
      this.amn[var21++] = (var20 >> 16 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 >> 8 & 0xFF) / 255.0F;
      this.amn[var21++] = (var20 & 0xFF) / 255.0F;
      this.amn[var21] = (var20 >> 24 & 0xFF) / 255.0F;
   }

   private int[] a(aCN var1, aCN var2, aCN var3, aCN var4, float var5, float var6, float var7, float var8) {
      int var9 = var1.brc();
      if (var1.bqU() == aCN.a.CHROMA) {
         var9 = net.badlion.clientcommon.util.W.getChromaColor(var1.brd(), 0, 0);
      } else if (var1.bqU() == aCN.a.GRADIENT) {
         var9 = var1.a(aCN.b.TOP_LEFT, 0.0F, 0.0F, var7, var8);
      }

      int var10 = var2.brc();
      if (var2.bqU() == aCN.a.CHROMA) {
         var10 = net.badlion.clientcommon.util.W.a(var2.brd(), 0.0, var8);
      } else if (var2.bqU() == aCN.a.GRADIENT) {
         var10 = var2.a(aCN.b.BOTTOM_LEFT, 0.0F, 0.0F, var7, var8);
      }

      int var11 = var3.brc();
      if (var3.bqU() == aCN.a.CHROMA) {
         var11 = net.badlion.clientcommon.util.W.a(var3.brd(), var7, var8);
      } else if (var3.bqU() == aCN.a.GRADIENT) {
         var11 = var3.a(aCN.b.BOTTOM_RIGHT, 0.0F, 0.0F, var7, var8);
      }

      int var12 = var4.brc();
      if (var4.bqU() == aCN.a.CHROMA) {
         var12 = net.badlion.clientcommon.util.W.a(var4.brd(), var7, 0.0);
      } else if (var4.bqU() == aCN.a.GRADIENT) {
         var12 = var4.a(aCN.b.TOP_RIGHT, 0.0F, 0.0F, var7, var8);
      }

      return new int[]{var9, var10, var11, var12};
   }

   public float[] getData() {
      return this.amn;
   }
}
