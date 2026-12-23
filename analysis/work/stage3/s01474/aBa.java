package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.Queue;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class aBa {
   private static final Logger LOGGER = LogManager.getLogger(aBa.class);
   private final Queue<aBf> cqZ = new ArrayDeque<>();
   private net.badlion.clientcommon.manager.buffer.c cra;
   private boolean crb;
   private OP awR;
   private int amQ;
   private int crd;
   private int cre;
   private int crf;
   private int crg;
   private int axY;
   private boolean lF = aKl.cKt;

   public aBa() {
      if (!this.lF) {
         LOGGER.error("User does not support glCopySubBufferData");
      } else {
         boolean var1 = !SystemUtils.IS_OS_MAC_OSX || db.getInstance().fr().is1_17AndUp();
         this.crb = db.iW.aeC() && var1;
         this.awR = new OP(aBg.C(this.crb), aBg.D(this.crb), false, false);
         this.cra = this.crb
            ? new net.badlion.clientcommon.manager.buffer.c("skin-overlay", new aBa.a(null))
            : new net.badlion.clientcommon.manager.buffer.c("skin-overlay", false);
         if (this.awR.getProgram() == -1) {
            LOGGER.error("Quad Renderer Failed to create program");
         } else {
            if (this.crb) {
               GL20.glBindAttribLocation(this.awR.getProgram(), 0, "position");
               GL20.glBindAttribLocation(this.awR.getProgram(), 1, "color");
               GL20.glBindAttribLocation(this.awR.getProgram(), 2, "normal");
            }

            this.awR.RE();
            this.awR.enable();
            this.amQ = GL20.glGetUniformLocation(this.awR.getProgram(), "projectionMatrix");
            this.crd = GL20.glGetUniformLocation(this.awR.getProgram(), "modelViewMatrix");
            this.cre = GL20.glGetUniformLocation(this.awR.getProgram(), "lightCoords");
            this.crf = GL20.glGetUniformLocation(this.awR.getProgram(), "lightDirection0");
            this.crg = GL20.glGetUniformLocation(this.awR.getProgram(), "lightDirection1");
            this.axY = GL20.glGetUniformLocation(this.awR.getProgram(), "colorModulator");
            this.awR.dp("fogStart");
            this.awR.dp("fogEnd");
            this.awR.dp("fogColor");
            if (!db.getInstance().fr().is1_17AndUp()) {
               this.awR.dp("fogDensity");
               this.awR.dp("fogType");
            }

            int var2 = GL20.glGetUniformLocation(this.awR.getProgram(), "lightTexture");
            GL20.glUniform1i(var2, 1);
            this.awR.disable();
            this.lF = true;
         }
      }
   }

   public void JM() {
      db.iW.n(770, 771, 1, 0);
      db.iW.adZ();
      db.iW.aei();
      db.iW.dM(true);
      db.iW.adY();
      db.iW.aeq();
      boolean var1 = db.iW.adU();
      if (!var1) {
         db.iW.adV();
      }

      db.iW.aeo();
      db.iW.aen();
      db.iW.dh(33985);
      net.badlion.clientcommon.util.aF.bindLightmap();
      db.iW.dh(33984);
      this.awR.enable();
      Pair var2 = Pair.of(0, 0);
      if (this.crb) {
         this.cra.bind();
         if (db.getInstance().fr().is1_17AndUp()) {
            var2 = db.jh.dc(this.cra.asJ / 4 * 6);
            GL15.glBindBuffer(34963, (Integer)var2.getA());
         }
      } else {
         GL15.glBindBuffer(34962, this.cra.Mx());
         GL11.glEnableClientState(32884);
         GL11.glEnableClientState(32886);
         GL11.glEnableClientState(32885);
         GL11.glVertexPointer(3, 5126, 20, 0L);
         GL11.glColorPointer(4, 5121, 20, 12L);
         GL11.glNormalPointer(5120, 20, 16L);
      }

      db.jh.glUniformMatrix4(this.amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
      GL20.glUniform3f(this.crf, net.badlion.clientcommon.util.aF.cFZ.x, net.badlion.clientcommon.util.aF.cFZ.y, net.badlion.clientcommon.util.aF.cFZ.z);
      GL20.glUniform3f(this.crg, net.badlion.clientcommon.util.aF.cGa.x, net.badlion.clientcommon.util.aF.cGa.y, net.badlion.clientcommon.util.aF.cGa.z);
      GL20.glUniform1f(this.awR.dq("fogStart"), db.iW.aee());
      GL20.glUniform1f(this.awR.dq("fogEnd"), db.iW.aef());
      GL20.glUniform4f(this.awR.dq("fogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
      if (!db.getInstance().fr().is1_17AndUp()) {
         GL20.glUniform1f(this.awR.dq("fogDensity"), db.iW.aeg());
         GL20.glUniform1i(this.awR.dq("fogType"), !VQ.adC() ? 0 : db.iW.aed().ordinal());
      }

      aBf var3;
      while ((var3 = this.cqZ.poll()) != null) {
         net.badlion.clientcommon.util.aF.glPushMatrix(!this.crb);
         net.badlion.clientcommon.util.aF.multMatrix(var3.bpH(), !this.crb);
         net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
         db.jh.glUniformMatrix4(this.crd, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
         GL20.glUniform2f(this.cre, var3.bpG() & 0xFF, var3.bpG() >> 16 & 0xFF);
         if (var3.ls().YR() <= 0 && var3.ls().Yo() <= 0) {
            GL20.glUniform4f(this.axY, 0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            net.badlion.clientcommon.util.U var4 = db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
            GL20.glUniform4f(this.axY, var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, var4.getAlpha() / 255.0F);
         }

         for (aAE var5 : aAE.types()) {
            aAI var6 = var3.bpF().b(var5);
            net.badlion.clientcommon.manager.buffer.e var7 = var6.bpz();
            if (var7 != null) {
               net.badlion.clientcommon.manager.buffer.h var8 = var7.asU;
               if (db.getInstance().fr().is1_17AndUp()) {
                  int var9 = Me.bH((Integer)var2.getB());
                  int var10 = var8.start / 20 * 6 / 4 * var9;
                  int var11 = var8.length / 20 * 6 / 4;
                  GL11.glDrawElements(4, var11, (Integer)var2.getB(), var10);
               } else {
                  GL11.glDrawArrays(7, var8.start / 20, var8.length / 20);
               }
            }
         }

         net.badlion.clientcommon.util.aF.glPopMatrix(!this.crb);
      }

      if (this.crb) {
         this.cra.My();
         if (db.getInstance().fr().is1_17AndUp()) {
            GL15.glBindBuffer(34963, db.iW.aeK());
         }
      } else {
         GL11.glDisableClientState(32884);
         GL11.glDisableClientState(32886);
         GL11.glDisableClientState(32885);
         GL15.glBindBuffer(34962, db.iW.aeJ());
      }

      this.awR.disable();
      if (!var1) {
         db.iW.adW();
      }

      db.iW.aem();
      db.iW.dh(33985);
      db.iW.cw(0);
      db.iW.dh(33984);
   }

   public boolean isSupported() {
      return this.lF && !WF.aif();
   }

   public void bpD() {
      if (this.lF) {
         this.cqZ.clear();
         this.cra.reset();
      }
   }

   public void a(aBf var1) {
      aAH var2 = var1.bpF();
      if (var2 != null && var2.isCompleted()) {
         this.b(var1);
         this.cqZ.add(var1);
         var2.a(this.cra);
      }
   }

   private void b(aBf var1) {
      float var2;
      if (!db.minecraft.Vs() && (!db.getInstance().fC().ayv() || !db.getInstance().fC().ayt().isPaused())) {
         var2 = db.minecraft.UR().ake();
      } else {
         var2 = db.minecraft.VT();
      }

      UP var3 = var1.ls();
      aAw var4 = var1.bpi();
      float var5 = 0.0625F;
      Matrix4f var6 = var1.bpH();
      var6.identity();
      float var7 = (float)db.minecraft.getRenderManager().acs();
      float var8 = (float)db.minecraft.getRenderManager().act();
      float var9 = (float)db.minecraft.getRenderManager().acu();
      float var10 = (float)(var3.WD() + (var3.lO() - var3.WD()) * var2);
      float var11 = (float)(var3.WE() + (var3.lP() - var3.WE()) * var2);
      float var12 = (float)(var3.WF() + (var3.lQ() - var3.WF()) * var2);
      var6.translate(var10 - var7, var11 - var8, var12 - var9);
      boolean var13 = db.minecraft.UP() != var3;
      if ((db.getInstance().fr().is1_12AndUp() || var13) && var3.lL()) {
         float var14 = -0.125F;
         var6.translate(0.0F, var14, 0.0F);
      }

      float var29 = XG.y(var2, var3.Yn(), var3.Ym());
      float var15 = XG.y(var2, var3.Yy(), var3.Yz());
      if (var3.XM()) {
         UI var16 = var3.Xe();
         if (var16 != null && var16.WA()) {
            var29 = XG.y(var2, ((UO)var16).Yn(), ((UO)var16).Ym());
            float var17 = var15 - var29;
            float var18 = XG.cz(var17);
            if (var18 < -85.0F) {
               var18 = -85.0F;
            }

            if (var18 >= 85.0F) {
               var18 = 85.0F;
            }

            var29 = var15 - var18;
            if (var18 * var18 > 2500.0F) {
               var29 += var18 * 0.2F;
            }
         }
      }

      if (var3.YA() && var3.Yu() && !db.getInstance().fr().is1_19AndUp()) {
         var6.translate(var3.Zj(), var3.Zk(), var3.Zl());
      }

      if (var3.Yu() && db.getInstance().fr().is1_17AndUp()) {
         UA var31 = var3.Yv();
         if (var31 != null) {
            float var37 = var3.Yw() - 0.1F;
            var6.translate(-var31.getStepX() * var37, 0.0F, -var31.getStepZ() * var37);
         }
      }

      if (var3.Yx()) {
         var29 += (float)(XG.cos(var3.WZ() * 3.25) * Math.PI * 0.4F);
      }

      if (db.getInstance().fr().is1_16AndUp()) {
         if (!var3.Yu()) {
            var6.rotate(org.joml.Math.toRadians(180.0F - var29), 0.0F, 1.0F, 0.0F);
         }
      } else if (var3.YA() && var3.Yu()) {
         UA var32 = var3.Yv();
         var6.rotate(org.joml.Math.toRadians(UA.sleepDirectionToRotation(var32)), 0.0F, 1.0F, 0.0F);
         var6.rotate(org.joml.Math.toRadians(90.0F), 0.0F, 0.0F, 1.0F);
         var6.rotate(org.joml.Math.toRadians(270.0F), 0.0F, 1.0F, 0.0F);
      } else {
         var6.rotate(org.joml.Math.toRadians(180.0F - var29), 0.0F, 1.0F, 0.0F);
      }

      if (var3.Yo() > 0) {
         float var33 = (var3.Yo() + var2 - 1.0F) / 20.0F * 1.6F;
         var33 = org.joml.Math.sqrt(var33);
         if (var33 > 1.0F) {
            var33 = 1.0F;
         }

         var6.rotate(org.joml.Math.toRadians(var33 * 90.0F), 0.0F, 0.0F, 1.0F);
      } else if (var3.Yt()) {
         var6.rotateX(org.joml.Math.toRadians(-90.0F - var3.WH()));
         var6.rotateY(org.joml.Math.toRadians((var3.WZ() + var2) * -75.0F));
      } else if (var3.Yu() && db.getInstance().fr().is1_16AndUp()) {
         UA var35 = var3.Yv();
         float var38 = var35 != null ? UA.sleepDirectionToRotation(var35) : var29;
         var6.rotateY(org.joml.Math.toRadians(var38));
         var6.rotateZ(org.joml.Math.toRadians(var3.ca(var2)));
         var6.rotateY(org.joml.Math.toRadians(270.0F));
      }

      float var36 = var3.bZ(var2);
      if (var3.Yq()) {
         float var39 = var3.Yr() + var2;
         float var43 = org.joml.Math.clamp(0.0F, 1.0F, var39 * var39 / 100.0F);
         if (!var3.Yt()) {
            var6.rotateX(org.joml.Math.toRadians(var43 * (-90.0F - var3.WH())));
         }

         Vector3dc var19 = var3.bY(var2);
         Vector3dc var20 = var3.Yp();
         double var21 = k(var20);
         double var23 = k(var19);
         if (var21 > 0.0 && var23 > 0.0) {
            double var25 = (var20.x() * var19.x() + var20.z() * var19.z()) / org.joml.Math.sqrt(var21 * var23);
            double var27 = var20.x() * var19.z() - var20.z() * var19.x();
            var6.rotateY((float)(XG.signum(var27) * org.joml.Math.acos(org.joml.Math.max(-1.0, org.joml.Math.min(1.0, var25)))));
         }
      } else if (var36 > 0.0F) {
         float var40 = var3.Xg() ? -90.0F - var3.WH() : -90.0F;
         float var44 = XG.e(var36, 0.0F, var40);
         var6.rotateX(org.joml.Math.toRadians(var44));
         if (var3.Ys()) {
            var6.translate(0.0F, -1.0F, 0.3F);
         }
      }

      var6.scale(-1.0F, -1.0F, 1.0F);
      var6.scale(0.9375F, 0.9375F, 0.9375F);
      if (ais.s(var3)) {
         float var41 = ais.t(var3);
         var6.scale(var41);
      }

      float var42 = -1.5078125F;
      if (db.getInstance().fr().is1_15AndUp()) {
         var42 = -1.501F;
      }

      var6.translate(0.0F, var42, 0.0F);
      if (!db.getInstance().fr().is1_15AndUp() && var3.lL()) {
         var6.translate(0.0F, 0.2F, 0.0F);
      }

      Wb var45 = var3.Zw().a(var4.bps());
      float var46 = var45.aeZ();
      float var47 = var45.afa();
      float var48 = var45.afb();
      float var22 = var45.aeW();
      float var49 = var45.aeX();
      float var24 = var45.aeY();
      var6.translate(var46 * var5, var47 * var5, var48 * var5);
      if (var24 != 0.0F) {
         var6.rotate(var24, 0.0F, 0.0F, 1.0F);
      }

      if (var49 != 0.0F) {
         var6.rotate(var49, 0.0F, 1.0F, 0.0F);
      }

      if (var22 != 0.0F) {
         var6.rotate(var22, 1.0F, 0.0F, 0.0F);
      }

      var6.scale(var5);
      var6.translate(var4.bpo(), var4.bpp(), var4.bpq());
      var6.scale(var4.bil(), var4.bim(), var4.bpr());
   }

   private static double k(Vector3dc var0) {
      return var0.x() * var0.x() + var0.z() * var0.z();
   }

   private static class a implements Runnable {
      private a() {
      }

      @Override
      public void run() {
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, 20, 0L);
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 4, 5121, true, 20, 12L);
         GL20.glEnableVertexAttribArray(2);
         GL20.glVertexAttribPointer(2, 4, 5120, true, 20, 16L);
      }
   }
}
