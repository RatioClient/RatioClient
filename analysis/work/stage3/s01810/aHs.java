package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public final class aHs<T extends aHm> {
   private static final Logger LOGGER = LogManager.getLogger(aHs.class);
   private final aHr cAR;
   private final List<aHt> cAG;
   private float transitionTime;
   private float cAS;
   private List<aHo> cAT;
   private List<aHo> cAU;
   private boolean cAV;
   private int cuB;
   private T cAW;
   private final BitSet cAX = new BitSet();

   public aHs(aHr var1) {
      this.cAR = var1;
      List var2 = var1.byn();
      ArrayList var3 = new ArrayList(var2.size());

      for (aHr.b var5 : var2) {
         var3.add(new aHt(var5));
      }

      this.cAG = var3;
   }

   public void init(int var1) {
      this.cuB = var1;
      this.init();
   }

   public void init() {
      List var1 = this.cAR.byo();

      for (aHt var3 : this.cAG) {
         aHr.a(var3, var1);
         this.b(var3);
         this.c(var3);
         this.d(var3);
      }
   }

   public void free() {
      for (aHt var2 : this.cAG) {
         var2.free();
      }
   }

   public void a(T var1) {
      this.cAW = (T)var1;
      this.dW(1.0E-6F);
   }

   public void a(T var1, float var2) {
      if (this.cAW == null) {
         this.a((T)var1);
      } else {
         if (this.cAV) {
            this.cAU = this.cAT;
         }

         this.cAV = true;
         this.cAS = 0.0F;
         this.transitionTime = var2;
         this.cAW = (T)var1;
      }
   }

   public void b(T var1) {
      this.a((T)var1, 0.2F);
   }

   public void cM(float var1) {
      this.d(var1, true);
   }

   public void a(float var1, aCN var2) {
      this.b(var1, true, var2);
   }

   public void d(float var1, boolean var2) {
      this.b(var1, var2, aCN.afV);
   }

   public void b(float var1, boolean var2, aCN var3) {
      net.badlion.clientcommon.util.aF.glPushMatrix();

      try {
         boolean var4 = true;
         if (this.cAW != null) {
            if (var2) {
               var4 = this.dW(var1);
            } else if (this.cAW.byd() != 0.0F) {
               this.cAW.byb();
               this.dW(0.0F);

               for (aHt var6 : this.cAG) {
                  this.b(var6, this.cAW.byc());
               }
            } else {
               var4 = false;
            }
         }

         for (aHt var13 : this.cAG) {
            if (var13.byK() == 0) {
               return;
            }

            if (var4 || !var13.cBe) {
               var13.cBe = true;
               this.a(var13);
            }

            this.a(var13, var3, null);
            if (!this.cAV) {
               this.cAU = this.byB();
            }
         }
      } catch (Exception var10) {
         LOGGER.error("MD5 animation failed to render", var10);
      } finally {
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   public void a(boolean var1, boolean var2, float var3, aCU var4) {
      net.badlion.clientcommon.util.aF.glPushMatrix();

      try {
         boolean var5 = true;
         if (this.cAW != null) {
            var5 = this.dW(var3);
            if (!var5) {
               aHt var6 = this.cAG.get(0);
               Boolean var7 = var6.byO();
               if (Boolean.TRUE.equals(var7) && !this.cAR.byp()) {
                  var5 = true;
               }
            }
         }

         for (aHt var14 : this.cAG) {
            if (var14.aZz == 0) {
               return;
            }

            if (var1 || this.cAG.indexOf(var14) == this.cuB) {
               if (this.cAW instanceof aHp && var2 && this.cAG.indexOf(var14) == this.cuB) {
                  ((aHp)this.cAW).dX(30.0F);
               }

               if (var5 || !var14.cBe) {
                  var14.cBe = true;
                  this.a(var14);
               }

               this.a(var14, aCN.afV, var4);
               if (this.cAW instanceof aHp && var2 && this.cAG.indexOf(var14) == this.cuB) {
                  ((aHp)this.cAW).dX(-30.0F);
               }
            }
         }
      } catch (Exception var11) {
         LOGGER.error("MD5 cloak animation failed to render", var11);
      } finally {
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   private void a(aHt var1) {
      if (!this.cAR.byp()) {
         List var2 = var1.bys();
         List var3 = var1.byH();
         List var4 = var1.byJ();
         List var5 = var1.byI();
         ByteBuffer var6 = var1.buffer;
         int var7 = 0;

         for (int var8 = var2.size(); var7 < var8; var7++) {
            Vector3f var9 = (Vector3f)var3.get(var7);
            Vector3f var10 = (Vector3f)var4.get(var7);
            Vector2f var11 = (Vector2f)var5.get(var7);
            var6.putFloat(var9.x);
            var6.putFloat(var9.y);
            var6.putFloat(var9.z);
            var6.putFloat(var10.x);
            var6.putFloat(var10.y);
            var6.putFloat(var10.z);
            var6.putFloat(var11.x);
            var6.putFloat(var11.y);
         }

         ((Buffer)var6).flip();
         GL15.glBindBuffer(34962, var1.aZz);
         GL15.glBufferSubData(34962, 0L, var6);
         GL15.glBindBuffer(34962, db.iW.aeJ());
      }
   }

   private void a(aHt var1, aCN var2, aCU var3) {
      db.iW.de(1028);
      if (!var2.brj()) {
         db.iW.color(var2.bqZ(), var2.bra(), var2.brb(), var2.getAlpha());
      }

      aHr var4 = this.cAR;
      boolean var5 = var4.byp();
      var1.a(var5, var4.byo());
      if (net.badlion.clientcommon.hooks.k.KV() > 0) {
         Runnable var6 = () -> {
            GL15.glBindBuffer(34963, var1.axg);
            GL11.glDrawElements(4, var1.cBc.limit(), 5125, 0L);
            GL15.glBindBuffer(34963, db.iW.aeK());
         };
         net.badlion.clientcommon.hooks.k.aoS
            .renderAsEntity(
               new net.badlion.clientcommon.hooks.k.b<>(
                     new aKp<>(var1.byH().iterator(), Vector3f::set),
                     new aKp<>(var1.byI().iterator(), Vector2f::set),
                     new aKp<>(var1.byJ().iterator(), Vector3f::set),
                     var6,
                     false,
                     var2
                  )
                  .a(var3 == null ? null : var3.brT())
            );
      } else if (var5) {
         aHr.dS.enable();
         db.iW.dh(33985);
         net.badlion.clientcommon.util.aF.bindLightmap();
         db.iW.dh(33984);
         this.a(var2, var1);
         db.iW.adZ();
         db.iW.adY();
         GL30.glBindVertexArray(var1.byN());
         GL15.glBindBuffer(34963, var1.byL());
         GL11.glDrawElements(4, var1.byM().limit(), 5125, 0L);
         if (var3 != null && var3.brS()) {
            GL20.glUniform1i(aHr.cvp, 1);
            aDV var7 = aDV.bve();
            var7.a(() -> GL11.glDrawElements(4, var1.byM().limit(), 5125, 0L), aHr.cwD, aHr.color, var3.getGlintColor());
         }

         GL30.glBindVertexArray(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(34963, db.iW.aeK());
         aHr.dS.disable();
      } else {
         db.iW.dh(33986);
         db.iW.aem();
         db.iW.dh(33984);
         GL13.glMultiTexCoord2f(33986, net.badlion.clientcommon.util.aF.cGd.x, net.badlion.clientcommon.util.aF.cGd.y);
         GL15.glBindBuffer(34962, var1.byK());
         GL15.glBindBuffer(34963, var1.byL());
         GL11.glVertexPointer(3, 5126, 32, 0L);
         GL11.glEnableClientState(32884);
         GL11.glNormalPointer(5126, 32, 12L);
         GL11.glEnableClientState(32885);
         GL11.glTexCoordPointer(2, 5126, 32, 24L);
         GL11.glEnableClientState(32888);
         GL11.glDrawElements(4, var1.byM().limit(), 5125, 0L);
         if (var3 != null && var3.brS()) {
            aDV var8 = aDV.bve();
            var8.a(() -> GL11.glDrawElements(4, var1.byM().limit(), 5125, 0L), var3.getGlintColor());
         }

         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(34963, db.iW.aeK());
         GL11.glDisableClientState(32884);
         GL11.glDisableClientState(32888);
         GL11.glDisableClientState(32885);
         db.iW.dh(33986);
         db.iW.aen();
         db.iW.dh(33984);
      }

      db.iW.de(1029);
      if (!db.getInstance().fr().is1_17AndUp()) {
         db.iW.aej();
      }
   }

   private boolean dW(float var1) {
      if (this.cAV) {
         List var10 = this.byC();
         List var11 = this.cAW.byc();
         ArrayList var12 = new ArrayList(var10.size());
         float var5 = XG.w(0.0F, 1.0F, this.cAS / this.transitionTime);

         for (int var6 = 0; var6 < var10.size(); var6++) {
            aHo var7 = (aHo)var10.get(var6);
            aHo var8 = (aHo)var11.get(var6);
            aHo var9 = aHo.a(var7, var8, var5);
            var12.add(var9);
         }

         this.cAT = var12;
         if (!this.cAR.byp()) {
            for (aHt var14 : this.cAG) {
               this.b(var14, var12);
            }
         }

         this.cAS += var1;
         if (this.cAS >= this.transitionTime) {
            this.cAV = false;
         }

         return true;
      } else if (!this.cAW.dW(var1)) {
         return false;
      } else {
         if (!this.cAR.byp() || net.badlion.clientcommon.hooks.k.KV() > 0) {
            List var2 = this.cAW.byc();

            for (aHt var4 : this.cAG) {
               this.b(var4, var2);
            }
         }

         return true;
      }
   }

   private void b(aHt var1, List<aHo> var2) {
      if (!this.cAR.byp() || net.badlion.clientcommon.hooks.k.KV() > 0) {
         aHr.b var3 = var1.byG();
         List var4 = var1.bys();
         List var5 = var1.byH();
         List var6 = var1.byJ();
         BitSet var7 = this.cAX;
         Vector3f var8 = net.badlion.clientcommon.util.bi.bBQ();
         Vector3f var9 = net.badlion.clientcommon.util.bi.bBQ();
         int var10 = 0;

         for (int var11 = var4.size(); var10 < var11; var10++) {
            aHu var12 = (aHu)var4.get(var10);
            aHr.d var13 = var12.cBg;
            Vector3f var14 = (Vector3f)var5.get(var10);
            Vector3f var15 = (Vector3f)var6.get(var10);
            var14.zero();
            var15.zero();
            int var16 = var13.byy();
            List var17 = var3.byt();
            int var18 = 0;

            for (int var19 = var13.byx(); var18 < var19; var18++) {
               aHr.e var20 = (aHr.e)var17.get(var16 + var18);
               int var21 = var20.byz();
               aHo var22 = (aHo)var2.get(var20.byz());
               var20.getPosition().rotate(var22.cAv, var8.zero());
               if (!var7.get(var21)) {
                  var14.add(var22.cAm.add(var8, var9.zero()).mul(var20.byA()));
               } else {
                  var14.set(0.0F, 0.0F, 0.0F);
               }

               var15.add(var12.awk.rotate(var22.cAv, var9.zero()).mul(var20.byA()));
            }
         }
      }
   }

   private void a(aCN var1, aHt var2) {
      if (db.getInstance().fr().is1_17AndUp()) {
         net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
         db.jh.glUniformMatrix4(aHr.amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
         net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
         db.jh.glUniformMatrix4(aHr.crd, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
      }

      net.badlion.clientcommon.util.aF.matrixToBuffer(5890);
      db.jh.glUniformMatrix4(aHr.cwD, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5890));
      GL20.glUniform1i(aHr.cvi, 0);
      GL20.glUniform1i(aHr.cvj, 1);
      GL20.glUniform3f(aHr.crf, net.badlion.clientcommon.util.aF.cFZ.x, net.badlion.clientcommon.util.aF.cFZ.y, net.badlion.clientcommon.util.aF.cFZ.z);
      GL20.glUniform3f(aHr.crg, net.badlion.clientcommon.util.aF.cGa.x, net.badlion.clientcommon.util.aF.cGa.y, net.badlion.clientcommon.util.aF.cGa.z);
      GL20.glUniform2i(aHr.cvk, net.badlion.clientcommon.util.aF.cGd.x, net.badlion.clientcommon.util.aF.cGd.y);
      GL20.glUniform1i(aHr.cvl, aDC.cvx ? 1 : 0);
      GL20.glUniform1i(aHr.cvp, var1.Ay().equals(net.badlion.clientcommon.util.U.cEf) ? 0 : 1);
      if (var1.brj()) {
         float var3 = (0.99F - var1.brd()) * 2000.0F;
         float var4 = net.badlion.clientcommon.hooks.f.KQ() % var3 / var3;
         float var5 = net.badlion.clientcommon.util.W.O(var1);
         GL20.glUniform1f(aHr.time, var4);
         GL20.glUniform1f(aHr.cvq, var5);
      } else {
         GL20.glUniform4f(aHr.color, var1.bqZ(), var1.bra(), var1.brb(), var1.getAlpha());
         GL20.glUniform1f(aHr.cvq, -1.0F);
      }

      List var12 = this.byB();
      if (var12.size() > 50) {
         LOGGER.error("skeleton exceeds uniform array size");
      }

      aHr.cAD.clear();
      float[] var13 = new float[16];
      BitSet var14 = this.cAX;
      List var6 = var2.byG().byu();
      Matrix4f var7 = net.badlion.clientcommon.util.bi.bBW();
      Matrix4f var8 = net.badlion.clientcommon.util.bi.bBW();

      for (int var9 = 0; var9 < var12.size(); var9++) {
         aHo var10 = (aHo)var12.get(var9);
         var7.identity().translate(var10.cAm);
         var8.identity().rotation(var10.cAv);
         Matrix4f var11 = var7.mul(var8);
         if (var14.get(var9)) {
            net.badlion.clientcommon.util.bi.cGL.get(var13);
         } else {
            var11.mul((Matrix4fc)var6.get(var9)).get(var13);
         }

         aHr.cAD.d(var13);
      }

      aHr.cAD.flip();
      db.jh.glUniformMatrix4(aHr.cAC, false, aHr.cAD.bBz());
      GL20.glUniform1f(aHr.dS.dq("fogStart"), db.iW.aee());
      GL20.glUniform1f(aHr.dS.dq("fogEnd"), db.iW.aef());
      GL20.glUniform4f(aHr.dS.dq("fogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
      if (!db.getInstance().fr().is1_17AndUp()) {
         GL20.glUniform1f(aHr.dS.dq("fogDensity"), db.iW.aeg());
         GL20.glUniform1i(aHr.dS.dq("fogType"), VQ.adC() && !OP.aEk ? db.iW.aed().ordinal() : 0);
      }
   }

   private void b(aHt var1) {
      var1.byJ().clear();
      aHr.b var2 = var1.byG();
      List var3 = var1.bys();
      List var4 = var1.byJ();
      Vector3f var5 = net.badlion.clientcommon.util.bi.bBQ();
      Vector3f var6 = net.badlion.clientcommon.util.bi.bBQ();
      Vector3f var7 = net.badlion.clientcommon.util.bi.bBQ();

      for (aHr.c var9 : var2.byv()) {
         Vector3i var10 = var9.byw();
         Vector3f var11 = ((aHu)var3.get(var10.x)).position;
         Vector3f var12 = ((aHu)var3.get(var10.y)).position;
         Vector3f var13 = ((aHu)var3.get(var10.z)).position;
         Vector3f var14 = var13.sub(var11, var5.zero()).cross(var12.sub(var11, var6.zero()), var7.zero());
         ((aHu)var3.get(var10.x)).awk.add(var14);
         ((aHu)var3.get(var10.y)).awk.add(var14);
         ((aHu)var3.get(var10.z)).awk.add(var14);
      }

      List var19 = var2.byt();
      List var20 = this.cAR.byo();

      for (aHu var22 : var3) {
         Vector3f var23 = var22.awk.normalize(new Vector3f());
         var4.add(var23);
         var22.awk.zero();
         aHr.d var24 = var22.cBg;
         int var25 = var24.byy();
         int var15 = 0;

         for (int var16 = var24.byx(); var15 < var16; var15++) {
            aHr.e var17 = (aHr.e)var19.get(var25 + var15);
            aHr.a var18 = (aHr.a)var20.get(var17.byz());
            var22.awk.add(var23.rotate(var18.byq(), new Vector3f()).mul(var17.byA()));
         }
      }
   }

   private void c(aHt var1) {
      aHr.b var2 = var1.byG();
      List var3 = var2.byv();
      var1.cBc = BufferUtils.createIntBuffer(var3.size() * 3);

      for (aHr.c var5 : var3) {
         Vector3i var6 = var5.byw();
         var1.cBc.put(var6.x);
         var1.cBc.put(var6.y);
         var1.cBc.put(var6.z);
      }

      ((Buffer)var1.cBc).flip();
   }

   private void d(aHt var1) {
      db.minecraft.q(() -> {
         boolean var1x = aHr.buN();
         int var2 = (var1x ? 24 : 8) * 4;
         var1.buffer = BufferUtils.createByteBuffer(var1.bys().size() * var2);
         var1.aZz = GL15.glGenBuffers();
         if (!var1x) {
            GL15.glBindBuffer(34962, var1.aZz);
            GL15.glBufferData(34962, (long)var1.bys().size() * var2, 35048);
            GL15.glBindBuffer(34962, db.iW.aeJ());
         }

         var1.axg = GL15.glGenBuffers();
         GL15.glBindBuffer(34963, var1.axg);
         GL15.glBufferData(34963, var1.cBc, 35044);
         GL15.glBindBuffer(34963, db.iW.aeK());
         if (var1x) {
            var1.cBd = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(var1.cBd);
            GL15.glBindBuffer(34962, var1.aZz);
            var1.byF();
            ((Buffer)var1.buffer).flip();
            GL15.glBufferData(34962, var1.buffer, 35044);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, var2, 0L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 3, 5126, false, var2, 12L);
            GL20.glEnableVertexAttribArray(2);
            GL20.glVertexAttribPointer(2, 2, 5126, false, var2, 24L);
            GL20.glEnableVertexAttribArray(3);
            GL20.glVertexAttribPointer(3, 4, 5126, false, var2, 32L);
            GL20.glEnableVertexAttribArray(4);
            GL20.glVertexAttribPointer(4, 4, 5126, false, var2, 48L);
            GL20.glEnableVertexAttribArray(5);
            GL30.glVertexAttribIPointer(5, 4, 5124, var2, 64L);
            GL20.glEnableVertexAttribArray(6);
            GL30.glVertexAttribIPointer(6, 4, 5124, var2, 80L);
            GL30.glBindVertexArray(db.iW.aeI());
            GL15.glBindBuffer(34962, db.iW.aeJ());
         }

         var1.a(var1x, null);
      });
   }

   private List<aHo> byB() {
      return this.cAV ? this.cAT : this.cAW.byc();
   }

   private List<aHo> byC() {
      return this.cAU != null ? this.cAU : this.cAW.byc();
   }

   public aHr byD() {
      return this.cAR;
   }

   public List<aHt> byn() {
      return this.cAG;
   }

   public T byE() {
      return this.cAW;
   }

   public void c(T var1) {
      this.cAW = (T)var1;
   }

   public void hZ(int var1) {
      this.cAX.set(var1);
   }

   public void ia(int var1) {
      this.cAX.clear(var1);
   }
}
