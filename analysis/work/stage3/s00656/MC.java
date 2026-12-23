package net.badlion.a;
import mc.*;

import java.util.List;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class MC {
   private boolean axz;
   private int axA;
   private int axB = 0;
   private long axC;
   private int axD;
   private Mx.b axE;
   private Matrix4f[] axF;
   private Matrix4f[] axG;
   private Matrix4f[] axH;
   private Mz axI;
   private int axJ;
   private int axK;
   private Mz axL;
   private int axM;
   private int axN;
   private Mz axO;
   private int axP;
   private int axQ;
   private UI qw;
   private String texture;
   private String axR;
   private String axS;
   private String axT;
   private MC[] axU;
   private MC axV;
   private MC axW;
   private boolean axX;
   private int axY;
   private byte axZ;
   private byte aya;
   private byte ayb = 0;
   private int ayc = -1;
   private int ayd = -1;
   private int aye;
   private int ayf;
   private float ayg;
   private int ayh;
   private int ayi;
   private int ayj;
   private int asr;
   private boolean ayk = false;
   private ME.a ayl = null;
   private float[] aym = new float[6];
   private List<MC> ayn;

   public MC(Mx.b var1, UI var2, String var3) {
      this.axz = true;
      this.axE = var1;
      this.qw = var2;
      this.texture = var3;
      this.a(null);
   }

   public void a(Mx.b var1, String var2) {
      if (var2 != this.texture) {
         String var3 = this.texture;
         this.texture = var2;
         this.da(var3);
      }

      if (this.axE != var1) {
         Mx.b var5 = this.axE;
         this.axE = var1;
         this.a(var5);
      }

      int var6 = net.badlion.clientcommon.hooks.f.KS();
      int var4 = var6 - this.axA;
      if (var4 > 1) {
         this.axB = 0;
      }

      if (var4 > 0) {
         this.axA = var6;
         this.axz = true;
         this.axC = 0L;
         this.axR = null;
         this.a(null, false, 0.0F);
         this.ayb = 0;
         this.axZ = 0;
         this.aya = 0;
         this.ayj = 0;
      } else {
         this.axz = false;
      }

      this.aye = -1;
      this.asr = net.badlion.clientcommon.util.aF.cGd.y << 16 | net.badlion.clientcommon.util.aF.cGd.x & 0xFF;
   }

   public void a(Vector4f var1, boolean var2, float var3) {
      if (this.axz) {
         if (var1 == null) {
            this.axY = -1;
         } else {
            int var4 = (int)(var1.x * 255.0F);
            int var5 = (int)(var1.y * 255.0F);
            int var6 = (int)(var1.z * 255.0F);
            int var7 = (int)(var1.w * 255.0F);
            this.axY = var7 << 24 | var6 << 16 | var5 << 8 | var4;
         }

         if (var2) {
            aCN var8 = db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor();
            this.ayh = net.badlion.clientcommon.util.W.S(var8.Ay().getAlpha(), var8.Ay().getBlue(), var8.Ay().getGreen(), var8.Ay().getRed());
            this.ayi = 1;
         } else {
            this.ayh = -1;
            this.ayi = 0;
         }

         this.ayg = var3;
      }
   }

   public void finish() {
      if (this.axz) {
         this.axB++;
      }
   }

   public MC bS(int var1) {
      return this.axU == null ? null : this.axU[var1];
   }

   public MC a(int var1, Mx.b var2, String var3) {
      if (this.axU == null) {
         this.axU = new MC[4];
      }

      MC var4 = this.axU[var1];
      if (var4 == null) {
         var4 = new MC(var2, null, var3);
         this.axU[var1] = var4;
      }

      return var4;
   }

   private void a(Mx.b var1) {
      int var2 = this.axE.axc.size();
      this.axF = new Matrix4f[var2];
      this.axG = new Matrix4f[var2];
      this.axH = new Matrix4f[var2];
      this.axB = 0;
      this.axC = 0L;
      this.axD = var2;
      this.ayn = null;
   }

   private void da(String var1) {
      this.ayn = null;
   }

   public void a(int var1, Matrix4f var2) {
      if (!this.axz) {
         throw new RuntimeException("Should not be capturing transforms");
      } else {
         this.axF[var1] = this.axG[var1];
         Matrix4f var3 = new Matrix4f(var2);
         this.axG[var1] = var3;
         Mx var4 = Mx.Ok();
         UI var5 = db.minecraft.Vj();
         double var6 = var4.awV - var5.lO();
         double var8 = var4.awW - var5.lP();
         double var10 = var4.awX - var5.lQ();
         var3.m30((float)(var3.m30() + var6));
         var3.m31((float)(var3.m31() + var8));
         var3.m32((float)(var3.m32() + var10));
         this.bV(var1);
         if (this.axB >= 1) {
            Matrix4f var12 = this.axH[var1];
            if (var12 == null) {
               var12 = new Matrix4f();
               this.axH[var1] = var12;
            }

            var12.identity();
            net.badlion.clientcommon.util.bj.a(this.axF[var1], this.axG[var1], var12);
         }
      }
   }

   public void a(int var1, Vector3f var2) {
      Matrix4f var3 = this.axH[var1];
      if (var3 != null) {
         var3.m00(var2.x);
         var3.m01(var2.y);
         var3.m02(var2.z);
         var3.m20(var2.x);
         var3.m21(var2.y);
         var3.m22(var2.z);
         this.ayk = true;
      }
   }

   public void Ou() {
      this.axJ = this.axK;
      this.axK = net.badlion.clientcommon.hooks.f.KS();
      if (this.axI == null) {
         this.axI = new Mz();
      }

      Mx var1 = Mx.Ok();
      this.axI.a(net.badlion.clientcommon.util.aF.cFW.bzy().bBy(), var1.awV, var1.awW, var1.awX);
   }

   public void bT(int var1) {
      this.axM = this.axN;
      if (var1 != this.ayc) {
         this.axM = 0;
         this.ayc = var1;
      }

      this.axN = net.badlion.clientcommon.hooks.f.KS();
      if (this.axL == null) {
         this.axL = new Mz();
      }

      Mx var2 = Mx.Ok();
      this.axL.a(net.badlion.clientcommon.util.aF.cFW.bzy().bBy(), var2.awV, var2.awW, var2.awX);
   }

   public void bU(int var1) {
      this.axP = this.axQ;
      if (var1 != this.ayd) {
         this.axP = 0;
         this.ayd = var1;
      }

      this.axQ = net.badlion.clientcommon.hooks.f.KS();
      if (this.axO == null) {
         this.axO = new Mz();
      }

      Mx var2 = Mx.Ok();
      this.axO.a(net.badlion.clientcommon.util.aF.cFW.bzy().bBy(), var2.awV, var2.awW, var2.awX);
   }

   public void a(net.badlion.clientcommon.util.aK var1) {
      var1.a(this.aym, 0, 6);
      this.axX = false;
   }

   public void Ov() {
      this.aym[0] = Float.intBitsToFloat(this.ayj);
      int var1 = (this.asr & 0xFF) << 24 | (this.asr >> 16 & 0xFF) << 16;
      var1 |= (this.ayb << 3 | this.aya << 2 | this.axZ << 1 | this.ayi) << 8;
      var1 |= (byte)((this.aye != -1 ? this.aye << 1 : 0) | (this.aye == -1 ? 0 : 1));
      this.aym[1] = Float.intBitsToFloat(Integer.reverseBytes(var1));
      this.aym[2] = this.ayf;
      this.aym[3] = Float.intBitsToFloat(this.axY);
      this.aym[4] = Float.intBitsToFloat(this.ayh);
      this.aym[5] = this.ayg;
   }

   public void invalidate() {
      this.axB = 0;
      this.axJ = -1;
      this.axK = -1;
      this.axM = -1;
      this.axN = -1;
      this.axP = -1;
      this.axQ = -1;
   }

   private void bV(int var1) {
      this.axC |= 1L << var1;
   }

   public void db(String var1) {
      this.axR = var1;
   }

   public String Ow() {
      return this.axR;
   }

   public boolean Ox() {
      return this.axz;
   }

   public boolean Oy() {
      return net.badlion.clientcommon.hooks.f.KS() != this.axA;
   }

   public String getTexture() {
      return this.texture;
   }

   public Mx.b Oz() {
      return this.axE;
   }

   public UI kw() {
      return this.qw;
   }

   public MC[] OA() {
      if (this.axU == null) {
         this.axU = new MC[4];
      }

      return this.axU;
   }

   public boolean OB() {
      return this.axB >= 2;
   }

   public boolean OC() {
      return this.axX;
   }

   public void OD() {
      this.axX = true;
      if (this.axz) {
         this.ayk = true;
      }
   }

   public MC OE() {
      return this.axV;
   }

   public MC OF() {
      return this.axW;
   }

   public MC b(Mx.b var1, String var2) {
      if (this.axV == null) {
         this.axV = new MC(var1, null, var2);
      }

      return this.axV;
   }

   public MC c(Mx.b var1, String var2) {
      if (this.axW == null) {
         this.axW = new MC(var1, null, var2);
      }

      return this.axW;
   }

   public void dd(boolean var1) {
      this.axZ = (byte)(var1 ? 1 : 0);
   }

   public void de(boolean var1) {
      this.aya = (byte)(var1 ? 1 : 0);
   }

   public void aS(boolean var1) {
      this.ayb = (byte)(var1 ? 1 : 0);
   }

   public boolean OG() {
      return this.ayb == 1;
   }

   public void bW(int var1) {
      this.axY = var1;
   }

   public void bX(int var1) {
      this.aye = var1;
   }

   public void bY(int var1) {
      this.ayf = var1;
   }

   public void bZ(int var1) {
      this.ayj = var1;
   }

   public long OH() {
      return this.axC;
   }

   public int On() {
      return this.axD;
   }

   public Matrix4f[] OI() {
      return this.axG;
   }

   public void b(byte var1) {
      this.axZ = var1;
   }

   public byte OJ() {
      return this.axZ;
   }

   public boolean OK() {
      return this.axI != null;
   }

   public void b(float var1, Matrix4f var2) {
      this.axI.a(var1, var2);
   }

   public void c(float var1, Matrix4f var2) {
      this.axL.a(var1, var2);
   }

   public void d(float var1, Matrix4f var2) {
      this.axO.a(var1, var2);
   }

   public int OL() {
      return this.aye;
   }

   public void dc(String var1) {
      this.axS = var1;
   }

   public String OM() {
      return this.axS;
   }

   public void dd(String var1) {
      this.axT = var1;
   }

   public String ON() {
      return this.axT;
   }

   public Matrix4f[] OO() {
      return this.axH;
   }

   public boolean OP() {
      return this.axK == net.badlion.clientcommon.hooks.f.KS() && this.axJ == this.axK - 1;
   }

   public boolean OQ() {
      return this.axN == net.badlion.clientcommon.hooks.f.KS() && this.axM == this.axN - 1;
   }

   public boolean OR() {
      return this.axQ == net.badlion.clientcommon.hooks.f.KS() && this.axP == this.axQ - 1;
   }

   public int OS() {
      return this.ayc;
   }

   public int OT() {
      return this.ayd;
   }

   public boolean OU() {
      return this.ayk;
   }

   public void df(boolean var1) {
      this.ayk = var1;
   }

   public ME.a OV() {
      return this.ayl;
   }

   public void a(ME.a var1) {
      this.ayl = var1;
   }

   public void A(List<MC> var1) {
      this.ayn = var1;
   }

   public List<MC> OW() {
      return this.ayn;
   }

   public boolean OX() {
      return this.axA == net.badlion.clientcommon.hooks.f.KS() && this.OB();
   }

   @Override
   public String toString() {
      return "RenderInstance{captureTransforms="
         + this.axz
         + ", continousTicksCaptured="
         + this.axB
         + ", boxCount="
         + this.axD
         + ", layerLerpCache="
         + this.axI
         + ", heldLayerCache="
         + this.axL
         + ", hatLayerCache="
         + this.axO
         + ", texture="
         + this.texture
         + ", playerSkullTexture="
         + this.axT
         + ", entityClass="
         + this.axE.Oo().getName()
         + ", spectator="
         + (this.aya == 1)
         + ", invisible="
         + (this.ayb == 1)
         + '}';
   }
}
