package net.badlion.a;
import mc.*;

import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;

public class awk {
   private static final float cka = 2.0F;
   private final awl ckb;
   private final avQ ckc;
   private final awg ckd;
   private final Vector2f cke = new Vector2f();
   private final aND ckf = new aND(2.0F, 10.0F);
   private XT cjX;

   public awk(avQ var1) {
      this.ckb = new awl(this);
      this.ckc = var1;
      this.ckd = new awg(var1.bjF());
   }

   public void render(int var1, int var2, int var3, int var4) {
      this.ckf.update();
      Vector2f var5 = this.bI(var3, var4);
      Vector2f var6 = this.bJ(var3, var4);
      int var7 = (int)Math.floor(var5.x / 16.0F / 16.0F);
      int var8 = (int)Math.floor(var5.y / 16.0F / 16.0F);
      int var9 = (int)Math.ceil(var6.x / 16.0F / 16.0F);
      int var10 = (int)Math.ceil(var6.y / 16.0F / 16.0F);
      this.ckd.a(var7, var8, var9, var10, this.cjX);
      net.badlion.clientcommon.util.cc.V(var1, var2, var3, var4);
      db.iW.adZ();
      db.iW.aes();
      awj var11 = new awj();

      for (int var12 = var7; var12 < var9; var12++) {
         for (int var13 = var8; var13 < var10; var13++) {
            awn var14 = this.ckd.a(var11.bG(var12, var13));
            if (var14 != null && !var14.isEmpty()) {
               Vector2f var15 = new Vector2f(var11.bjU(), var11.bjV());
               this.a(var14, var15, var1, var2, var3, var4);
            }
         }
      }

      this.K(var1, var2, var3, var4);
      this.ckb.L(var1, var2, var3, var4);
      db.iW.aet();
      net.badlion.clientcommon.util.cc.bCY();
   }

   private void a(awn var1, Vector2f var2, int var3, int var4, int var5, int var6) {
      Vector2f var7 = new Vector2f(16.0F, 16.0F).mul(16.0F).mul(this.bjW());
      Vector2f var8 = this.a(var2, var5, var6);
      float var9 = var8.x + var3;
      float var10 = var8.y + var4;
      db.iW.aem();
      db.iW.cw(var1.Da());
      Wf var11 = db.ja;
      var11.a(7, Wf.a.POSITION_TEX);
      var11.A(var9, var10 + var7.y, 0.0).b(0.0, 1.0).endVertex();
      var11.A(var9 + var7.x, var10 + var7.y, 0.0).b(1.0, 1.0).endVertex();
      var11.A(var9 + var7.x, var10, 0.0).b(1.0, 0.0).endVertex();
      var11.A(var9, var10, 0.0).b(0.0, 0.0).endVertex();
      var11.RH();
   }

   private void K(int var1, int var2, int var3, int var4) {
      aCN var5 = this.ckc.bjE().bjK();
      float var6 = this.ckc.bjE().bjL().floatValue();
      if (var5.isEnabled() && var5.getAlpha() > 0.0F) {
         Vector2f var7 = this.bI(var3, var4);
         Vector2f var8 = this.bJ(var3, var4);
         Vector2i var9 = new Vector2i((int)Math.floor(var7.x / 16.0F), (int)Math.floor(var7.y / 16.0F));
         Vector2i var10 = new Vector2i((int)Math.ceil(var8.x / 16.0F), (int)Math.ceil(var8.y / 16.0F));
         net.badlion.clientcommon.util.U var11 = var5.Ay();
         int var12 = (int)Math.floor(var6 / 2.0F);
         int var13 = (int)Math.ceil(var6 / 2.0F);
         db.iW.aen();
         Wf var14 = db.ja;
         var14.a(7, Wf.a.POSITION_COLOR);

         for (int var15 = var9.x; var15 <= var10.x; var15++) {
            float var16 = (var15 * 16 - var7.x) * this.bjW();
            float var17 = var1 + var16 - var12;
            float var18 = var1 + var16 + var13;
            float var19 = var2;
            float var20 = var2 + var4;
            var14.A(var17, var19, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
            var14.A(var17, var20, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
            var14.A(var18, var20, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
            var14.A(var18, var19, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
         }

         for (int var21 = var9.y; var21 <= var10.y; var21++) {
            float var22 = (var21 * 16 - var7.y) * this.bjW();
            float var23 = var1;
            float var24 = var1 + var3;
            float var25 = var2 + var22 - var12;
            float var26 = var2 + var22 + var13;
            var14.A(var23, var25, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
            var14.A(var23, var26, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
            var14.A(var24, var26, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
            var14.A(var24, var25, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
         }

         var14.RH();
      }
   }

   private Vector2f bI(int var1, int var2) {
      Vector2f var3 = new Vector2f(var1 / this.bjW(), var2 / this.bjW());
      return this.cke.sub(var3.div(2.0F, new Vector2f()), new Vector2f());
   }

   private Vector2f bJ(int var1, int var2) {
      Vector2f var3 = new Vector2f(var1 / this.bjW(), var2 / this.bjW());
      return this.cke.add(var3.div(2.0F, new Vector2f()), new Vector2f());
   }

   public Vector2f a(Vector2fc var1, int var2, int var3) {
      Vector2f var4 = this.bI(var2, var3);
      Vector2f var5 = new Vector2f(var1.x(), var1.y()).sub(var4);
      return var5.mul(this.bjW());
   }

   public Vector2f b(Vector2fc var1, int var2, int var3) {
      Vector2f var4 = this.bI(var2, var3);
      var4.add(var1.x() / this.bjW(), var1.y() / this.bjW());
      return var4;
   }

   public void a(Vector2i var1) {
      this.cke.set(var1);
   }

   public void move(int var1, int var2) {
      this.cke.add(-var1 / this.bjW(), var2 / this.bjW());
   }

   public void dz(float var1) {
      float var2 = this.ckf.bHp();
      float var3 = XG.v(var1, 0.3F, 10.0F);
      if (var3 != var2) {
         this.ckf.g(var3);
      }
   }

   public void d(XT var1) {
      if (this.cjX != var1) {
         this.cjX = var1;
         this.ckd.clear();
         UP var2 = db.minecraft.UP();
         if (var1 == var2.kA().ani()) {
            this.cke.set((int)var2.lO(), (int)var2.lQ());
         } else {
            this.cke.set(0.0F, 0.0F);
         }
      }
   }

   public void reset() {
      this.ckd.clear();
      this.ckf.h(2.0F);
      this.ckf.g(2.0F);
      UP var1 = db.minecraft.UP();
      this.cke.set(var1.lO(), var1.lQ());
   }

   public float bjW() {
      return this.ckf.bHo();
   }

   public float bjX() {
      return this.ckf.bHp();
   }

   public awg bjY() {
      return this.ckd;
   }

   public avQ bjZ() {
      return this.ckc;
   }

   public XT bka() {
      return this.cjX;
   }
}
