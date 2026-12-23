package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class aEc {
   private static boolean cvf;
   private static OP dS;
   private static int amQ;
   private static int crd;
   private static int cwD;
   private static int color;
   private static int aBj;
   private static int aBk;
   private static int atT;
   private static int cre;
   private static int cwE;
   private static int cvt;
   private static long startTime = System.currentTimeMillis();
   private final int cxf;
   private final float cxg;
   private final float cxh;
   private Integer cxi = null;
   private int cwI = -1;
   private FloatBuffer aFF;
   private int cxj;
   public static boolean cvy;

   public aEc(int var1, float var2, float var3) {
      this.cxf = var1;
      this.cxg = var2;
      this.cxh = var3;
   }

   private void bvu() {
      this.cxi = GL11.glGenLists(1);
      float var1 = 22.0F;
      float var2 = 23.0F;
      float var3 = 1.0F / var2;
      float var4 = 17.0F / var2;
      float var5 = 1.0F / var1;
      float var6 = 11.0F / var1;
      float var7 = 12.0F / var1;
      float var8 = 22.0F / var1;
      float var9 = 21.0F / var1;
      Vector3f var10 = net.badlion.clientcommon.util.bi.N(0.0F, 0.0F, 5.0F);
      Vector3f var11 = net.badlion.clientcommon.util.bi.N(0.0F + this.cxg, -16.0F + this.cxh, 5.0F);
      Vector3f var12 = net.badlion.clientcommon.util.bi.N(0.0F + this.cxg, -16.0F + this.cxh, -5.0F);
      Vector3f var13 = net.badlion.clientcommon.util.bi.N(0.0F, 0.0F, -5.0F);
      Vector3f var14 = net.badlion.clientcommon.util.bi.N(1.0F, 0.0F, 5.0F);
      Vector3f var15 = net.badlion.clientcommon.util.bi.N(1.0F + this.cxg, -16.0F + this.cxh, 5.0F);
      Vector3f var16 = net.badlion.clientcommon.util.bi.N(1.0F + this.cxg, -16.0F + this.cxh, -5.0F);
      Vector3f var17 = net.badlion.clientcommon.util.bi.N(1.0F, 0.0F, -5.0F);
      Vector3f var18 = net.badlion.clientcommon.util.bi.N(0.0F, -10.0F, -5.0F);
      Vector3f var19 = net.badlion.clientcommon.util.bi.N(0.0F, -10.0F, -5.0F);
      GL11.glNewList(this.cxi, 4864);
      db.ja.a(5, Wf.a.POSITION_TEX);

      for (int var20 = 0; var20 <= this.cxf; var20++) {
         float var21 = (float)var20 / this.cxf;
         float var22 = (1.0F - var21) * (1.0F - var21) * var16.x + 2.0F * (1.0F - var21) * var21 * var18.x + var21 * var21 * var17.x;
         float var23 = (1.0F - var21) * (1.0F - var21) * var16.y + 2.0F * (1.0F - var21) * var21 * var18.y + var21 * var21 * var17.y;
         db.ja.A(var22, var23, var14.z).b(var5, var4 - (var4 - var3) * var21).endVertex();
         db.ja.A(var22, var23, var17.z).b(var6, var4 - (var4 - var3) * var21).endVertex();
      }

      db.ja.A(var14.x, var14.y, var14.z).b(var5, var3).endVertex();
      db.ja.A(var17.x, var17.y, var17.z).b(var6, var3).endVertex();
      db.ja.A(var10.x, var10.y, var10.z).b(var5, 0.0).endVertex();
      db.ja.A(var13.x, var13.y, var13.z).b(var6, 0.0).endVertex();

      for (int var24 = 0; var24 <= this.cxf; var24++) {
         float var27 = (float)var24 / this.cxf;
         float var30 = (1.0F - var27) * (1.0F - var27) * var13.x + 2.0F * (1.0F - var27) * var27 * var19.x + var27 * var27 * var12.x;
         float var36 = (1.0F - var27) * (1.0F - var27) * var13.y + 2.0F * (1.0F - var27) * var27 * var19.y + var27 * var27 * var12.y;
         db.ja.A(var30, var36, var17.z).b(var7, var3 + (var4 - var3) * var27).endVertex();
         var30 = (1.0F - var27) * (1.0F - var27) * var17.x + 2.0F * (1.0F - var27) * var27 * var18.x + var27 * var27 * var16.x;
         var36 = (1.0F - var27) * (1.0F - var27) * var17.y + 2.0F * (1.0F - var27) * var27 * var18.y + var27 * var27 * var16.y;
         db.ja.A(var30, var36, var17.z).b(var6, var3 + (var4 - var3) * var27).endVertex();
      }

      db.ja.A(var16.x, var16.y, var16.z).b(var9, 0.0).endVertex();
      db.ja.A(var15.x, var15.y, var15.z).b(var6, 0.0).endVertex();
      db.ja.A(var12.x, var12.y, var12.z).b(var9, var3).endVertex();
      db.ja.A(var11.x, var11.y, var11.z).b(var6, var3).endVertex();

      for (int var25 = 0; var25 <= this.cxf; var25++) {
         float var28 = (float)var25 / this.cxf;
         float var32 = (1.0F - var28) * (1.0F - var28) * var12.x + 2.0F * (1.0F - var28) * var28 * var19.x + var28 * var28 * var13.x;
         float var38 = (1.0F - var28) * (1.0F - var28) * var12.y + 2.0F * (1.0F - var28) * var28 * var19.y + var28 * var28 * var13.y;
         db.ja.A(var32, var38, var17.z).b(var7, var4 - (var4 - var3) * var28).endVertex();
         db.ja.A(var32, var38, var14.z).b(var8, var4 - (var4 - var3) * var28).endVertex();
      }

      for (int var26 = 0; var26 <= this.cxf; var26++) {
         float var29 = (float)var26 / this.cxf;
         if (var26 == 0) {
            float var33 = (1.0F - var29) * (1.0F - var29) * var13.x + 2.0F * (1.0F - var29) * var29 * var19.x + var29 * var29 * var12.x;
            float var39 = (1.0F - var29) * (1.0F - var29) * var13.y + 2.0F * (1.0F - var29) * var29 * var19.y + var29 * var29 * var12.y;
            db.ja.A(var33, var39, var14.z).b(0.0, var3 + (var4 - var3) * var29).endVertex();
            db.ja.A(var33, var39, var14.z).b(0.0, var3 + (var4 - var3) * var29).endVertex();
         }

         float var34 = (1.0F - var29) * (1.0F - var29) * var17.x + 2.0F * (1.0F - var29) * var29 * var18.x + var29 * var29 * var16.x;
         float var40 = (1.0F - var29) * (1.0F - var29) * var17.y + 2.0F * (1.0F - var29) * var29 * var18.y + var29 * var29 * var16.y;
         db.ja.A(var34, var40, var14.z).b(var5, var3 + (var4 - var3) * var29).endVertex();
         var34 = (1.0F - var29) * (1.0F - var29) * var13.x + 2.0F * (1.0F - var29) * var29 * var19.x + var29 * var29 * var12.x;
         var40 = (1.0F - var29) * (1.0F - var29) * var13.y + 2.0F * (1.0F - var29) * var29 * var19.y + var29 * var29 * var12.y;
         db.ja.A(var34, var40, var14.z).b(0.0, var3 + (var4 - var3) * var29).endVertex();
      }

      db.ja.RH();
      GL11.glEndList();
   }

   private boolean buN() {
      if (!cvf && db.iW.aeC() && db.getInstance().fr().is1_17AndUp()) {
         dS = new OP(aDY.bvg(), aDY.bvh(), false, false);
         if (dS.getProgram() == -1) {
            dS = null;
         } else {
            GL20.glBindAttribLocation(dS.getProgram(), 0, "position");
            GL20.glBindAttribLocation(dS.getProgram(), 1, "texCoord");
            dS.RE();
            if (dS.getProgram() == -1) {
               dS = null;
            } else {
               dS.enable();
               int var1 = dS.getProgram();
               amQ = GL20.glGetUniformLocation(var1, "projectionMatrix");
               crd = GL20.glGetUniformLocation(var1, "modelViewMatrix");
               cwD = GL20.glGetUniformLocation(var1, "textureMatrix");
               color = GL20.glGetUniformLocation(var1, "color");
               aBj = GL20.glGetUniformLocation(var1, "FogStart");
               aBk = GL20.glGetUniformLocation(var1, "FogEnd");
               atT = GL20.glGetUniformLocation(var1, "FogColor");
               cre = GL20.glGetUniformLocation(var1, "lightCoords");
               cwE = GL20.glGetUniformLocation(var1, "cloakFX");
               cvt = GL20.glGetUniformLocation(var1, "iTime");
               int var2 = GL20.glGetUniformLocation(var1, "lightTexture");
               GL20.glUniform1i(var2, 1);
               dS.disable();
            }
         }

         cvf = true;
      }

      if (dS != null && this.cwI == -1) {
         this.cwI = GL30.glGenVertexArrays();
         GL30.glBindVertexArray(this.cwI);
         this.bvv();
         GL15.glBindBuffer(34962, GL15.glGenBuffers());
         GL15.glBufferData(34962, this.aFF, 35044);
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, 20, 0L);
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 2, 5126, false, 20, 12L);
         GL30.glBindVertexArray(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
      }

      return dS != null;
   }

   public void bvv() {
      FloatBuffer var1 = BufferUtils.createFloatBuffer((12 + (this.cxf + 1) * 8) * 5);
      float var2 = 22.0F;
      float var3 = 23.0F;
      float var4 = 1.0F / var3;
      float var5 = 17.0F / var3;
      float var6 = 1.0F / var2;
      float var7 = 11.0F / var2;
      float var8 = 12.0F / var2;
      float var9 = 22.0F / var2;
      float var10 = 21.0F / var2;
      Vector3f var11 = net.badlion.clientcommon.util.bi.N(0.0F, 0.0F, 5.0F);
      Vector3f var12 = net.badlion.clientcommon.util.bi.N(0.0F + this.cxg, -16.0F + this.cxh, 5.0F);
      Vector3f var13 = net.badlion.clientcommon.util.bi.N(0.0F + this.cxg, -16.0F + this.cxh, -5.0F);
      Vector3f var14 = net.badlion.clientcommon.util.bi.N(0.0F, 0.0F, -5.0F);
      Vector3f var15 = net.badlion.clientcommon.util.bi.N(1.0F, 0.0F, 5.0F);
      Vector3f var16 = net.badlion.clientcommon.util.bi.N(1.0F + this.cxg, -16.0F + this.cxh, 5.0F);
      Vector3f var17 = net.badlion.clientcommon.util.bi.N(1.0F + this.cxg, -16.0F + this.cxh, -5.0F);
      Vector3f var18 = net.badlion.clientcommon.util.bi.N(1.0F, 0.0F, -5.0F);
      Vector3f var19 = net.badlion.clientcommon.util.bi.N(0.0F, -10.0F, -5.0F);
      Vector3f var20 = net.badlion.clientcommon.util.bi.N(0.0F, -10.0F, -5.0F);

      for (int var21 = 0; var21 <= this.cxf; var21++) {
         float var22 = (float)var21 / this.cxf;
         float var23 = (1.0F - var22) * (1.0F - var22) * var17.x + 2.0F * (1.0F - var22) * var22 * var19.x + var22 * var22 * var18.x;
         float var24 = (1.0F - var22) * (1.0F - var22) * var17.y + 2.0F * (1.0F - var22) * var22 * var19.y + var22 * var22 * var18.y;
         var1.put(var23);
         var1.put(var24);
         var1.put(var15.z);
         var1.put(var6);
         var1.put(var5 - (var5 - var4) * var22);
         var1.put(var23);
         var1.put(var24);
         var1.put(var18.z);
         var1.put(var7);
         var1.put(var5 - (var5 - var4) * var22);
      }

      var1.put(var15.x);
      var1.put(var15.y);
      var1.put(var15.z);
      var1.put(var6);
      var1.put(var4);
      var1.put(var18.x);
      var1.put(var18.y);
      var1.put(var18.z);
      var1.put(var7);
      var1.put(var4);
      var1.put(var11.x);
      var1.put(var11.y);
      var1.put(var11.z);
      var1.put(var6);
      var1.put(0.0F);
      var1.put(var14.x);
      var1.put(var14.y);
      var1.put(var14.z);
      var1.put(var7);
      var1.put(0.0F);

      for (int var25 = 0; var25 <= this.cxf; var25++) {
         float var28 = (float)var25 / this.cxf;
         float var31 = (1.0F - var28) * (1.0F - var28) * var14.x + 2.0F * (1.0F - var28) * var28 * var20.x + var28 * var28 * var13.x;
         float var37 = (1.0F - var28) * (1.0F - var28) * var14.y + 2.0F * (1.0F - var28) * var28 * var20.y + var28 * var28 * var13.y;
         var1.put(var31);
         var1.put(var37);
         var1.put(var18.z);
         var1.put(var8);
         var1.put(var4 + (var5 - var4) * var28);
         var31 = (1.0F - var28) * (1.0F - var28) * var18.x + 2.0F * (1.0F - var28) * var28 * var19.x + var28 * var28 * var17.x;
         var37 = (1.0F - var28) * (1.0F - var28) * var18.y + 2.0F * (1.0F - var28) * var28 * var19.y + var28 * var28 * var17.y;
         var1.put(var31);
         var1.put(var37);
         var1.put(var18.z);
         var1.put(var7);
         var1.put(var4 + (var5 - var4) * var28);
      }

      var1.put(var17.x);
      var1.put(var17.y);
      var1.put(var17.z);
      var1.put(var10);
      var1.put(0.0F);
      var1.put(var16.x);
      var1.put(var16.y);
      var1.put(var16.z);
      var1.put(var7);
      var1.put(0.0F);
      var1.put(var13.x);
      var1.put(var13.y);
      var1.put(var13.z);
      var1.put(var10);
      var1.put(var4);
      var1.put(var12.x);
      var1.put(var12.y);
      var1.put(var12.z);
      var1.put(var7);
      var1.put(var4);

      for (int var26 = 0; var26 <= this.cxf; var26++) {
         float var29 = (float)var26 / this.cxf;
         float var33 = (1.0F - var29) * (1.0F - var29) * var13.x + 2.0F * (1.0F - var29) * var29 * var20.x + var29 * var29 * var14.x;
         float var39 = (1.0F - var29) * (1.0F - var29) * var13.y + 2.0F * (1.0F - var29) * var29 * var20.y + var29 * var29 * var14.y;
         var1.put(var33);
         var1.put(var39);
         var1.put(var18.z);
         var1.put(var8);
         var1.put(var5 - (var5 - var4) * var29);
         var1.put(var33);
         var1.put(var39);
         var1.put(var15.z);
         var1.put(var9);
         var1.put(var5 - (var5 - var4) * var29);
      }

      for (int var27 = 0; var27 <= this.cxf; var27++) {
         float var30 = (float)var27 / this.cxf;
         if (var27 == 0) {
            float var34 = (1.0F - var30) * (1.0F - var30) * var14.x + 2.0F * (1.0F - var30) * var30 * var20.x + var30 * var30 * var13.x;
            float var40 = (1.0F - var30) * (1.0F - var30) * var14.y + 2.0F * (1.0F - var30) * var30 * var20.y + var30 * var30 * var13.y;
            var1.put(var34);
            var1.put(var40);
            var1.put(var15.z);
            var1.put(0.0F);
            var1.put(var4 + (var5 - var4) * var30);
            var1.put(var34);
            var1.put(var40);
            var1.put(var15.z);
            var1.put(0.0F);
            var1.put(var4 + (var5 - var4) * var30);
         }

         float var35 = (1.0F - var30) * (1.0F - var30) * var18.x + 2.0F * (1.0F - var30) * var30 * var19.x + var30 * var30 * var17.x;
         float var41 = (1.0F - var30) * (1.0F - var30) * var18.y + 2.0F * (1.0F - var30) * var30 * var19.y + var30 * var30 * var17.y;
         var1.put(var35);
         var1.put(var41);
         var1.put(var15.z);
         var1.put(var6);
         var1.put(var4 + (var5 - var4) * var30);
         var35 = (1.0F - var30) * (1.0F - var30) * var14.x + 2.0F * (1.0F - var30) * var30 * var20.x + var30 * var30 * var13.x;
         var41 = (1.0F - var30) * (1.0F - var30) * var14.y + 2.0F * (1.0F - var30) * var30 * var20.y + var30 * var30 * var13.y;
         var1.put(var35);
         var1.put(var41);
         var1.put(var15.z);
         var1.put(0.0F);
         var1.put(var4 + (var5 - var4) * var30);
      }

      ((Buffer)var1).flip();
      this.aFF = var1;
      this.cxj = this.aFF.limit() / 5;
   }

   public void ap(aCU var1) {
      if (net.badlion.clientcommon.hooks.k.KV() > 0) {
         if (this.aFF == null) {
            this.bvv();
         }

         net.badlion.clientcommon.hooks.k.aoS
            .renderAsEntity(
               new net.badlion.clientcommon.hooks.k.b<>(this.bvp(), this.bvq(), this.bvr(), null, false, var1 == null ? null : var1.getModColor())
                  .a(var1 == null ? null : var1.brT())
            );
      } else if (db.iW.aeC() && this.buN()) {
         dS.enable();
         net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
         db.jh.glUniformMatrix4(amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
         net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
         db.jh.glUniformMatrix4(crd, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
         net.badlion.clientcommon.util.aF.matrixToBuffer(5890);
         db.jh.glUniformMatrix4(cwD, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5890));
         GL20.glUniform1f(aBj, OP.aEk ? 20000.0F : db.iW.aee());
         GL20.glUniform1f(aBk, db.iW.aef());
         GL20.glUniform4f(atT, VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
         GL20.glUniform1i(cwE, var1 != null && var1.bru() == 891 ? 1 : 0);
         GL20.glUniform1f(cvt, (float)(System.currentTimeMillis() - startTime) / 1000.0F);
         if (var1 != null && var1.getModColor() != null) {
            net.badlion.clientcommon.util.U var8 = var1.getModColor().Ay();
            float var10 = var8.getAlpha() / 255.0F;
            if (cvy) {
               GL20.glUniform4f(color, var8.getRed() / 255.0F, var8.getGreen() / 255.0F, var8.getBlue() / 255.0F, var10);
            } else {
               GL20.glUniform4f(color, 1.0F, 1.0F, 1.0F, var10);
            }
         } else {
            GL20.glUniform4f(color, 1.0F, 1.0F, 1.0F, 1.0F);
         }

         int var9 = 240;
         int var11 = 240;
         if (!aDC.cvx) {
            var9 = net.badlion.clientcommon.util.aF.cGd.x;
            var11 = net.badlion.clientcommon.util.aF.cGd.y;
         }

         db.iW.dh(33985);
         net.badlion.clientcommon.util.aF.bindLightmap();
         db.iW.dh(33984);
         GL20.glUniform2f(cre, var9, var11);
         db.iW.adZ();
         GL30.glBindVertexArray(this.cwI);
         GL11.glDrawArrays(5, 0, this.cxj);
         if (var1 != null && var1.brS()) {
            aDV var12 = aDV.bve();
            var12.a(() -> GL11.glDrawArrays(5, 0, this.cxj), cwD, color, var1.getGlintColor());
         }

         GL30.glBindVertexArray(db.iW.aeI());
         db.iW.aea();
         dS.disable();
      } else {
         if (this.cxi == null) {
            this.bvu();
         }

         OP var2 = null;
         if (var1 != null && var1.bru() == 891) {
            var2 = aDY.buR();
         }

         if (var2 != null) {
            var2.enable();
            GL20.glUniform1f(var2.dq("iTime"), (float)(System.currentTimeMillis() - startTime) / 1000.0F);
            GL20.glUniform1i(var2.dq("cloakFX"), 1);
            GL20.glUniform1f(var2.dq("FogStart"), OP.aEk ? 20000.0F : db.iW.aee());
            GL20.glUniform1f(var2.dq("FogEnd"), db.iW.aef());
            GL20.glUniform4f(var2.dq("FogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
         }

         db.iW.adZ();
         if (var1 != null && var1.getModColor() != null && aDY.cvy) {
            var1.getModColor().bind();
         } else {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         net.badlion.clientcommon.mods.render.aL var3 = null;
         boolean var4 = false;
         if (db.minecraft.kA() == null) {
            var3 = db.getInstance().getActiveModProfile().getFullbright();
            if (!var3.isEnabled()) {
               var3.setEnabled(true);
               var4 = true;
            }
         }

         int var5 = 240;
         int var6 = 240;
         if (!aDC.cvx) {
            var5 = net.badlion.clientcommon.util.aF.cGd.x;
            var6 = net.badlion.clientcommon.util.aF.cGd.y;
         }

         db.iW.dh(33985);
         net.badlion.clientcommon.util.aF.bindLightmap();
         db.iW.dh(33984);
         GL13.glMultiTexCoord2f(33985, var5, var6);
         if (var4) {
            var3.setEnabled(false);
         }

         GL11.glCallList(this.cxi);
         if (var1 != null && var1.brS()) {
            aDV var7 = aDV.bve();
            var7.a(() -> GL11.glCallList(this.cxi), var1.getGlintColor());
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aea();
         if (var2 != null) {
            var2.disable();
         }
      }
   }

   public aKu<Vector3f> bvp() {
      return new aEd(this, (this.cxj - 2) * 3, 1, 0, this.aFF);
   }

   public aKu<Vector2f> bvq() {
      return new aEe(this, (this.cxj - 2) * 3, 1, 0, this.aFF);
   }

   public aKu<Vector3f> bvr() {
      return new aEf(this, (this.cxj - 2) * 3, 1, 0, this.aFF);
   }
}
