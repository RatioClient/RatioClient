package net.badlion.a;
import mc.*;

import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public abstract class NH {
   private static final Vector4f aCh = new Vector4f(0.0F, 0.0F, 0.125F, 0.125F);
   protected final Vector3f position = new Vector3f();
   protected final Vector3f aCi = new Vector3f();
   protected final Vector3f aCj = new Vector3f();
   protected int aCk = 0;
   protected int aCl = 40;
   protected float aCm = 0.0F;
   protected float Vh = 0.0F;
   protected float size = 0.1F;
   protected final Vector4f aCn = new Vector4f();
   protected final Vector4f aCo = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
   protected int aCp;
   protected final boolean hasGlow;
   private final Vector3f aCq = new Vector3f();
   protected Vector3f aCr = new Vector3f(0.0F, 0.0F, 1.0F);
   private Vector3f aCs = new Vector3f();
   private Quaternionf aCt = new Quaternionf();
   protected boolean aCu = true;
   private float aCv;
   private float aCw;

   public NH(boolean var1) {
      this.aCp = aDC.cvx ? 15728880 : net.badlion.clientcommon.util.aF.cGd.y << 16 | net.badlion.clientcommon.util.aF.cGd.x & 65535;
      this.hasGlow = var1;
   }

   public final void d(float var1, boolean var2) {
      float var3 = this.size;
      Vector3f var4 = net.badlion.clientcommon.util.bi.N(var3 / 2.0F, var3 / 2.0F, 0.0F);
      Vector3f var5 = net.badlion.clientcommon.util.bi.N(var3 / 2.0F, -var3 / 2.0F, 0.0F);
      Vector3f var6 = net.badlion.clientcommon.util.bi.N(-var3 / 2.0F, -var3 / 2.0F, 0.0F);
      Vector3f var7 = net.badlion.clientcommon.util.bi.N(-var3 / 2.0F, var3 / 2.0F, 0.0F);
      Vector3f var8 = this.bM(var1);
      float var9 = 0.0F;
      float var10 = (float)Math.toRadians(-90.0);
      Vw var11 = db.minecraft.getRenderManager();
      if (db.minecraft.kA() != null) {
         var9 = (float)Math.toRadians(-var11.getPlayerViewY());
         var10 = (float)Math.toRadians(var11.getPlayerViewX());
      }

      Quaternionf var12 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(var9, 0.0F, 1.0F, 0.0F));
      Quaternionf var13 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(var10, 1.0F, 0.0F, 0.0F));
      float var14 = (float)var11.acs();
      float var15 = (float)var11.act();
      float var16 = (float)var11.acu();
      Vector3f var17 = net.badlion.clientcommon.util.bi.N(var14, var15, var16);
      Quaternionf var18 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(this.bN(var1), this.aCr.x(), this.aCr.y(), this.aCr.z()));
      var4.rotate(var18).rotate(var13).rotate(var12).add(var8);
      var5.rotate(var18).rotate(var13).rotate(var12).add(var8);
      var6.rotate(var18).rotate(var13).rotate(var12).add(var8);
      var7.rotate(var18).rotate(var13).rotate(var12).add(var8);
      if (this instanceof NN) {
         UP var19 = ((NN)this).ls();
         if (var19 != null && ais.s(var19)) {
            float var20 = ais.t(var19);
            Vector3f var21 = new Vector3f((float)var19.bV(var1), (float)var19.bW(var1), (float)var19.bX(var1));
            var4.sub(var21).mul(var20).add(var21);
            var5.sub(var21).mul(var20).add(var21);
            var6.sub(var21).mul(var20).add(var21);
            var7.sub(var21).mul(var20).add(var21);
         }
      }

      var4.sub(var17);
      var5.sub(var17);
      var6.sub(var17);
      var7.sub(var17);
      Vector4f var22 = this.aCo;
      int var23 = this.aCp;
      Vector4f var24 = this.aCn;
      db.ja.A(var4.x, var4.y, var4.z).b(var24.x, var24.y).B(var22.x, var22.y, var22.z, var22.w);
      if (var2) {
         db.ja.dk(var23);
      }

      db.ja.endVertex();
      db.ja.A(var5.x, var5.y, var5.z).b(var24.x, var24.w).B(var22.x, var22.y, var22.z, var22.w);
      if (var2) {
         db.ja.dk(var23);
      }

      db.ja.endVertex();
      db.ja.A(var6.x, var6.y, var6.z).b(var24.z, var24.w).B(var22.x, var22.y, var22.z, var22.w);
      if (var2) {
         db.ja.dk(var23);
      }

      db.ja.endVertex();
      db.ja.A(var7.x, var7.y, var7.z).b(var24.z, var24.y).B(var22.x, var22.y, var22.z, var22.w);
      if (var2) {
         db.ja.dk(var23);
      }

      db.ja.endVertex();
   }

   public void e(float var1, boolean var2) {
      float var3 = this.size;
      Vector3f var4 = net.badlion.clientcommon.util.bi.N(var3 / 2.0F, var3 / 2.0F, 0.0F);
      Vector3f var5 = net.badlion.clientcommon.util.bi.N(var3 / 2.0F, -var3 / 2.0F, 0.0F);
      Vector3f var6 = net.badlion.clientcommon.util.bi.N(-var3 / 2.0F, -var3 / 2.0F, 0.0F);
      Vector3f var7 = net.badlion.clientcommon.util.bi.N(-var3 / 2.0F, var3 / 2.0F, 0.0F);
      float var8 = this.bM(var1).x();
      float var9 = this.bM(var1).y();
      float var10 = this.bM(var1).z() + 0.1F;
      Quaternionf var11 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(this.bN(var1), 0.0F, 0.0F, 1.0F));
      var4.rotate(var11).add(var8, var9, var10);
      var5.rotate(var11).add(var8, var9, var10);
      var6.rotate(var11).add(var8, var9, var10);
      var7.rotate(var11).add(var8, var9, var10);
      Vector4f var12 = this.aCo;
      Vector4f var13 = this.aCn;
      int var14 = this.aCp;
      db.ja.A(var4.x, var4.y, var4.z).b(var13.x, var13.y).B(var12.x, var12.y, var12.z, var12.w);
      if (var2) {
         db.ja.dk(var14);
      }

      db.ja.endVertex();
      db.ja.A(var5.x, var5.y, var5.z).b(var13.x, var13.w).B(var12.x, var12.y, var12.z, var12.w);
      if (var2) {
         db.ja.dk(var14);
      }

      db.ja.endVertex();
      db.ja.A(var6.x, var6.y, var6.z).b(var13.z, var13.w).B(var12.x, var12.y, var12.z, var12.w);
      if (var2) {
         db.ja.dk(var14);
      }

      db.ja.endVertex();
      db.ja.A(var7.x, var7.y, var7.z).b(var13.z, var13.y).B(var12.x, var12.y, var12.z, var12.w);
      if (var2) {
         db.ja.dk(var14);
      }

      db.ja.endVertex();
   }

   public abstract void a(Vector3fc var1);

   public void bL(float var1) {
   }

   public void tick() {
      this.aCi.set(this.position);
      this.aCm = this.Vh;
      this.position.add(this.aCj);
      this.aCk++;
   }

   public void f(float var1, boolean var2) {
      this.a(var1, var2, false);
   }

   public void a(float var1, boolean var2, boolean var3) {
      if (this.QS() && NI.QX().isSupported()) {
         Vector4f var4 = net.badlion.clientcommon.util.bi.a(this.aCn);
         Vector4f var5 = net.badlion.clientcommon.util.bi.a(this.aCo);
         float var6 = this.size;
         a(NI.aCx, this.aCn);
         this.a(NI.aCy);
         this.size *= 1.5F;
         if (var3) {
            this.d(var1, var2);
         } else {
            this.e(var1, var2);
         }

         this.aCn.set(var4);
         this.a(var5);
         this.size = var6;
      }
   }

   public boolean QK() {
      return false;
   }

   public boolean isDead() {
      return this.aCk >= this.aCl;
   }

   public Vector3f bM(float var1) {
      this.aCi.lerp(this.position, var1, this.aCq);
      this.aCq.rotate(this.aCt);
      return this.aCq.add(this.aCs);
   }

   public float bN(float var1) {
      return XG.e(var1, this.aCm, this.Vh);
   }

   public final Vector3f QL() {
      return this.position;
   }

   public final Vector3f QM() {
      return this.aCj;
   }

   public final void QN() {
      this.aCi.set(this.position);
   }

   public final <T extends NH> T b(Vector3fc var1) {
      this.aCi.set(var1);
      this.position.set(var1);
      return (T)this;
   }

   public final <T extends NH> T k(float var1, float var2, float var3) {
      this.aCi.set(var1, var2, var3);
      this.position.set(var1, var2, var3);
      return (T)this;
   }

   public Vector3f getPosition() {
      return this.position;
   }

   public final void b(Vector3f var1) {
      this.aCj.set(var1);
   }

   public final void l(float var1, float var2, float var3) {
      this.aCj.set(var1, var2, var3);
   }

   public Vector4f QO() {
      return this.aCo;
   }

   public final void a(Vector4f var1) {
      this.aCo.set(var1);
   }

   public int QP() {
      return this.aCk;
   }

   public void cm(int var1) {
      this.aCk = var1;
   }

   public int QQ() {
      return this.aCk;
   }

   public void cn(int var1) {
      this.aCk = var1;
   }

   public float getSize() {
      return this.size;
   }

   public void setSize(float var1) {
      this.size = var1;
   }

   public Vector4f QR() {
      return this.aCn;
   }

   public boolean QS() {
      return this.hasGlow;
   }

   public Vector3f QT() {
      return this.aCs;
   }

   public void c(Vector3f var1) {
      if (this.aCu) {
         this.aCs = var1;
      } else {
         this.b((Vector3fc)this.getPosition().add(var1));
      }
   }

   public Quaternionf QU() {
      return this.aCt;
   }

   public void a(Quaternionf var1) {
      if (this.aCu) {
         this.aCt = var1;
      }
   }

   public float QV() {
      return this.aCv;
   }

   public float QW() {
      return this.aCw;
   }

   public void H(float var1, float var2) {
      this.aCv = var1;
   }

   protected static Vector4f a(PM var0, Vector4f var1) {
      if (var0 != null) {
         int var2 = NJ.QZ().QY().getTextureWidth();
         int var3 = NJ.QZ().QY().getTextureHeight();
         float var4 = var0.cs(var2);
         float var5 = var0.cu(var2);
         float var6 = var0.ct(var3);
         float var7 = var0.cv(var3);
         return var1.set(var4, var6, var5, var7);
      } else {
         return var1.set(aCh);
      }
   }
}
