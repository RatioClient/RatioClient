package net.badlion.a;
import mc.*;

public class JH {
   private final float[] amn = new float[54];
   public float x1;
   public float y1;
   public float x2;
   public float y2;
   public float amz;
   public float amA;
   public float amB;
   public float amC;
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
   public float amD;
   public boolean amE;
   public String textureKey;
   public WJ amF;
   public float amG;
   public float amH;
   public float amI;
   public float amJ;
   public net.badlion.clientcommon.util.cc.a amy;

   public JH(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, aCN var10, float var11) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var10, var10, var10, var11, false, null, null, -1.0F, -1.0F, -1.0F, -1.0F);
   }

   public JH(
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
      float var14,
      boolean var15,
      WJ var16,
      String var17,
      float var18,
      float var19,
      float var20,
      float var21
   ) {
      this(
         var1,
         var2,
         var1,
         var2 + var5,
         var1 + var4,
         var2 + var5,
         var1 + var4,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21
      );
   }

   public JH(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      aCN var16,
      aCN var17,
      aCN var18,
      aCN var19,
      float var20,
      boolean var21,
      WJ var22,
      String var23,
      float var24,
      float var25,
      float var26,
      float var27
   ) {
      this.x1 = Math.round(var1);
      this.y1 = Math.round(var2);
      this.x2 = Math.round(var3);
      this.y2 = Math.round(var4);
      this.amz = Math.round(var5);
      this.amA = Math.round(var6);
      this.amB = Math.round(var7);
      this.amC = Math.round(var8);
      this.z = var9;
      this.width = var10;
      this.height = var11;
      this.amo = var12;
      this.amp = var13;
      this.amq = var14;
      this.amr = var15;
      this.ams = var16;
      this.amu = var16;
      this.amv = var16;
      this.amw = var16;
      this.amD = var20;
      this.amE = var21;
      this.amF = var22;
      this.textureKey = var23;
      this.amG = var24;
      this.amH = var25;
      this.amI = var26;
      this.amJ = var27;
      this.amy = net.badlion.clientcommon.util.cc.bCZ();
      int[] var28 = a(var16, var17, var18, var19, 0.0F, 0.0F, var10, var11);
      int var29 = var28[0];
      int var30 = 0;
      this.amn[var30++] = this.x1;
      this.amn[var30++] = this.y1;
      this.amn[var30++] = this.z;
      this.amn[var30++] = 0.0F;
      this.amn[var30++] = 0.0F;
      this.amn[var30++] = (var29 >> 16 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 8 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 24 & 0xFF) / 255.0F;
      var29 = var28[1];
      this.amn[var30++] = this.x2;
      this.amn[var30++] = this.y2;
      this.amn[var30++] = this.z;
      this.amn[var30++] = 0.0F;
      this.amn[var30++] = 1.0F;
      this.amn[var30++] = (var29 >> 16 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 8 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 24 & 0xFF) / 255.0F;
      var29 = var28[2];
      this.amn[var30++] = this.amz;
      this.amn[var30++] = this.amA;
      this.amn[var30++] = this.z;
      this.amn[var30++] = 1.0F;
      this.amn[var30++] = 1.0F;
      this.amn[var30++] = (var29 >> 16 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 8 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 24 & 0xFF) / 255.0F;
      var29 = var28[2];
      this.amn[var30++] = this.amz;
      this.amn[var30++] = this.amA;
      this.amn[var30++] = this.z;
      this.amn[var30++] = 1.0F;
      this.amn[var30++] = 1.0F;
      this.amn[var30++] = (var29 >> 16 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 8 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 24 & 0xFF) / 255.0F;
      var29 = var28[3];
      this.amn[var30++] = this.amB;
      this.amn[var30++] = this.amC;
      this.amn[var30++] = this.z;
      this.amn[var30++] = 1.0F;
      this.amn[var30++] = 0.0F;
      this.amn[var30++] = (var29 >> 16 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 8 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 24 & 0xFF) / 255.0F;
      var29 = var28[0];
      this.amn[var30++] = this.x1;
      this.amn[var30++] = this.y1;
      this.amn[var30++] = this.z;
      this.amn[var30++] = 0.0F;
      this.amn[var30++] = 0.0F;
      this.amn[var30++] = (var29 >> 16 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 >> 8 & 0xFF) / 255.0F;
      this.amn[var30++] = (var29 & 0xFF) / 255.0F;
      this.amn[var30] = (var29 >> 24 & 0xFF) / 255.0F;
   }

   public static int[] a(aCN var0, aCN var1, aCN var2, aCN var3, float var4, float var5, float var6, float var7) {
      if (var0.bqU() == aCN.a.CHROMA) {
         int var12 = net.badlion.clientcommon.util.W.a(var0.brd(), var4, var5);
         int var14 = net.badlion.clientcommon.util.W.a(var0.brd(), var4, var5 + var7);
         int var16 = net.badlion.clientcommon.util.W.a(var0.brd(), var4 + var6, var5 + var7);
         int var18 = net.badlion.clientcommon.util.W.a(var0.brd(), var4 + var6, var5);
         var12 = net.badlion.clientcommon.util.W.o(var12, var0.getAlpha());
         var14 = net.badlion.clientcommon.util.W.o(var14, var1.getAlpha());
         var16 = net.badlion.clientcommon.util.W.o(var16, var2.getAlpha());
         var18 = net.badlion.clientcommon.util.W.o(var18, var3.getAlpha());
         return new int[]{var12, var14, var16, var18};
      } else if (var0.bqU() == aCN.a.GRADIENT) {
         int var8 = var0.a(aCN.b.TOP_LEFT, var4, var5, var6, var7);
         int var9 = var0.a(aCN.b.BOTTOM_LEFT, var4, var5, var6, var7);
         int var10 = var0.a(aCN.b.BOTTOM_RIGHT, var4, var5, var6, var7);
         int var11 = var0.a(aCN.b.TOP_RIGHT, var4, var5, var6, var7);
         return new int[]{var8, var9, var10, var11};
      } else {
         return new int[]{var0.brc(), var1.brc(), var2.brc(), var3.brc()};
      }
   }

   public float[] getData() {
      return this.amn;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof JH)) {
         return false;
      } else {
         JH var2 = (JH)var1;
         return this.x1 == var2.x1
            && this.y1 == var2.y1
            && this.x2 == var2.x2
            && this.y2 == var2.y2
            && this.amz == var2.amz
            && this.amA == var2.amA
            && this.amB == var2.amB
            && this.amC == var2.amC
            && this.z == var2.z
            && this.width == var2.width
            && this.height == var2.height
            && this.amo == var2.amo
            && this.amp == var2.amp
            && this.amq == var2.amq
            && this.amr == var2.amr
            && this.ams.equals(var2.ams)
            && this.amu.equals(var2.amu)
            && this.amv.equals(var2.amv)
            && this.amw.equals(var2.amw);
      }
   }
}
