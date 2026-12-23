package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL42;

public final class LE {
   private static boolean lF;
   private OP dS;
   private net.badlion.clientcommon.manager.buffer.c asg;
   private final Map<Object, LE.c> ash = new IdentityHashMap<>();
   private final List<LE.a> asi = new ArrayList<>();
   private final List<LE.a> asj = new ArrayList<>();
   private net.badlion.clientcommon.util.aJ ask = new net.badlion.clientcommon.util.aJ();
   private net.badlion.clientcommon.util.aJ asl = new net.badlion.clientcommon.util.aJ();
   private net.badlion.clientcommon.util.aJ asm = new net.badlion.clientcommon.util.aJ();
   private int asn;
   private int aso = -1;
   private int asp;
   private int asq = -1;

   public LE() {
      if (!db.iW.aeF()) {
         lF = false;
      } else {
         this.asg = new net.badlion.clientcommon.manager.buffer.c("item-batch-manager", true, 128000, new LE.b(null));
         this.asg.bind();
         this.asp = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, this.asp);
         GL20.glEnableVertexAttribArray(3);
         GL20.glVertexAttribPointer(3, 4, 5121, false, 16, 0L);
         GL33.glVertexAttribDivisor(3, 1);
         GL20.glEnableVertexAttribArray(4);
         GL30.glVertexAttribIPointer(4, 1, 5125, 16, 4L);
         GL33.glVertexAttribDivisor(4, 1);
         GL20.glEnableVertexAttribArray(5);
         GL30.glVertexAttribIPointer(5, 1, 5125, 16, 8L);
         GL33.glVertexAttribDivisor(5, 1);
         GL20.glEnableVertexAttribArray(6);
         GL30.glVertexAttribIPointer(6, 1, 5125, 16, 12L);
         GL33.glVertexAttribDivisor(6, 1);
         this.asn = GL15.glGenBuffers();
         GL15.glBindBuffer(37074, this.asn);
         GL30.glBindBufferBase(37074, 7, this.asn);
         GL30.glBindVertexArray(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(37074, 0);
         this.Mj();
      }
   }

   private void Mj() {
      this.dS = new OP(LG.getVertexShader(), LG.getFragmentShader(), false, false);
      if (this.dS.getProgram() != -1) {
         this.dS.RE();
         lF = true;
         this.dS.enable();
         this.dS.dp("viewMatrix");
         this.dS.dp("modelMatrix");
         this.dS.dp("defaultSampler");
         this.dS.dp("lightmapSampler");
         this.dS.dp("glintTexture");
         this.dS.dp("glintMatrixFirst");
         this.dS.dp("glintMatrixSecond");
         this.dS.dp("fogStart");
         this.dS.dp("fogEnd");
         this.dS.dp("fogColor");
         this.dS.dp("fogDensity");
         this.dS.dp("fogType");
         this.dS.dp("projectionMatrix");
         GL20.glUniform1i(this.dS.dq("defaultSampler"), 0);
         GL20.glUniform1i(this.dS.dq("lightmapSampler"), 1);
         GL20.glUniform1i(this.dS.dq("glintTexture"), 2);
         this.dS.disable();
      }
   }

   public void render() {
      if (!this.asi.isEmpty()) {
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         db.iW.dM(true);
         db.iW.adY();
         db.iW.dh(33986);
         db.iW.aem();
         db.minecraft.UM().q(WN.aMz);
         db.iW.dh(33984);
         this.dS.enable();
         this.gt();
         this.asg.bind();
         this.updateUniforms();
         net.badlion.clientcommon.util.aF.glPushMatrix(false);
         Matrix4f var1 = net.badlion.clientcommon.util.aF.getMatrix(5888);
         FloatBuffer var2 = net.badlion.clientcommon.util.aF.getMatrixBuffer(5888);
         int var3 = this.dS.dq("modelMatrix");
         int var4 = this.asi.size();

         for (int var5 = 0; var5 < var4; var5++) {
            LE.a var6 = this.asi.get(var5);
            net.badlion.clientcommon.manager.buffer.h var7 = var6.asu.asw.asU;
            var1.set(var6.ast);
            net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
            db.jh.glUniformMatrix4(var3, false, var2);
            GL42.glDrawArraysInstancedBaseInstance(7, var7.start / 24, var7.length / 24, 1, var5);
         }

         int var9 = 0;

         for (int var10 = this.asj.size(); var9 < var10; var9++) {
            LE.a var11 = this.asj.get(var9);
            net.badlion.clientcommon.manager.buffer.h var8 = var11.asu.asw.asU;
            var1.set(var11.ast);
            net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
            db.jh.glUniformMatrix4(var3, false, var2);
            GL42.glDrawArraysInstancedBaseInstance(7, var8.start / 24, var8.length / 24, 1, var9 + var4);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix(false);
         GL30.glBindVertexArray(db.iW.aeI());
         this.dS.disable();
         db.iW.aea();
         db.iW.dh(33986);
         db.iW.aen();
         db.iW.dh(33984);
         this.asi.clear();
         this.asj.clear();
         this.asm.clear();
      }
   }

   private void gt() {
      try {
         this.asl.clear();
         this.v(this.asi);
         this.v(this.asj);
         this.asl.flip();
         GL15.glBindBuffer(34962, this.asp);
         int var1 = this.asl.getByteBuffer().remaining();
         if (this.asq != -1 && var1 <= this.asq && var1 >= this.asq / 2) {
            GL15.glBufferSubData(34962, 0L, this.asl.getByteBuffer());
         } else {
            GL15.glBufferData(34962, this.asl.getByteBuffer(), 35048);
            this.asq = var1;
         }

         GL15.glBindBuffer(34962, db.iW.aeJ());
         this.asm.flip();
         GL15.glBindBuffer(37074, this.asn);
         var1 = this.asm.getByteBuffer().remaining();
         if (this.aso != -1 && var1 <= this.aso && var1 >= this.aso / 2) {
            GL15.glBufferSubData(37074, 0L, this.asm.getByteBuffer());
         } else {
            GL15.glBufferData(37074, this.asm.getByteBuffer(), 35048);
            this.aso = var1;
         }

         GL15.glBindBuffer(37074, 0);
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   public void v(List<LE.a> var1) {
      for (LE.a var3 : var1) {
         int var4 = (var3.asu.asx ? 1 : 0) << 24 | (var3.ass ? 1 : 0) << 16 | var3.asr;
         int var5 = var3.color;
         int var6 = var5 >> 16 & 0xFF;
         int var7 = var5 >> 8 & 0xFF;
         int var8 = var5 & 0xFF;
         var5 = 0xFF000000 | var8 << 16 | var7 << 8 | var6;
         this.asl.putInt(var4);
         this.asl.putInt(var3.asu.asx ? var3.asv : var5);
         this.asl.putInt(var3.asu.asw.asU.start / 24);
         net.badlion.clientcommon.util.U var9 = var3.glintColor.Ay();
         this.asl.putInt(var9.getAlpha() | var9.getBlue() << 16 | var9.getGreen() << 8 | var9.getRed());
      }
   }

   public LE.c m(Object var1) {
      return this.ash.get(var1);
   }

   public LE.c b(Object var1, boolean var2) {
      this.ask.flip();
      net.badlion.clientcommon.manager.buffer.e var3 = this.asg.b(this.ask.getByteBuffer());
      this.ask.clear();
      LE.c var4 = new LE.c(var3, var2);
      this.ash.put(var1, var4);
      return var4;
   }

   public void a(int var1, int var2, boolean var3, aCN var4, boolean var5, LE.c var6, Matrix4f var7, int var8) {
      if (var5) {
         this.asi.add(new LE.a(var1, var2, var3, var4, var7, var6, var8));
      } else {
         this.asj.add(new LE.a(var1, var2, var3, var4, var7, var6, var8));
      }
   }

   private void updateUniforms() {
      net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
      db.jh.glUniformMatrix4(this.dS.dq("viewMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
      net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
      db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      net.badlion.clientcommon.mods.render.f var2 = var1.getAnimations();
      boolean var3 = var2.isEnabled() && var2.bcW().isTrue();
      long var4 = var3 ? 2000L : 3000L;
      long var6 = System.currentTimeMillis();
      float var8 = (float)(var6 % 4873L) / 4873.0F / 4.0F;
      float var9 = var3 ? var8 : -var8;
      Matrix4f var10 = net.badlion.clientcommon.util.bi.bBW();
      var10.scale(8.0F);
      var10.translate((float)(var6 % var4) / (float)var4 / 8.0F, 0.0F, 0.0F);
      var10.rotate((float)Math.toRadians(var3 ? -120.0 : -50.0), 0.0F, 0.0F, 1.0F);
      Matrix4f var11 = net.badlion.clientcommon.util.bi.bBW();
      var11.scale(var3 ? 4.0F : 8.0F);
      var11.translate(var9, 0.0F, 0.0F);
      var11.rotate((float)Math.toRadians(10.0), 0.0F, 0.0F, 1.0F);
      net.badlion.clientcommon.util.aF.glPushMatrix(false);
      net.badlion.clientcommon.util.aF.getMatrix(5888).set(var10);
      net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
      db.jh.glUniformMatrix4(this.dS.dq("glintMatrixFirst"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
      net.badlion.clientcommon.util.aF.getMatrix(5888).set(var11);
      net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
      db.jh.glUniformMatrix4(this.dS.dq("glintMatrixSecond"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
      net.badlion.clientcommon.util.aF.glPopMatrix(false);
      GL20.glUniform1f(this.dS.dq("fogStart"), db.iW.aee());
      GL20.glUniform1f(this.dS.dq("fogEnd"), db.iW.aef());
      GL20.glUniform4f(this.dS.dq("fogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
      GL20.glUniform1f(this.dS.dq("fogDensity"), db.iW.aeg());
      GL20.glUniform1i(this.dS.dq("fogType"), !VQ.adC() ? 0 : db.iW.aed().ordinal());
   }

   public void reload() {
      this.dS.delete();
      this.Mj();
   }

   public net.badlion.clientcommon.util.aJ Mk() {
      return this.ask;
   }

   public net.badlion.clientcommon.util.aJ Ml() {
      return this.asm;
   }

   public static boolean Mm() {
      return lF
         && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()
         && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().booleanValue()
         && !WF.aif()
         && (db.minecraft.US() == null || db.minecraft.US() != null && !db.minecraft.US().afJ().isInventoryType());
   }

   private static class a {
      int color;
      int asr;
      boolean ass;
      aCN glintColor;
      Matrix4f ast;
      LE.c asu;
      int asv;

      public a(int var1, int var2, boolean var3, aCN var4, Matrix4f var5, LE.c var6, int var7) {
         this.color = var1;
         this.asr = var2;
         this.ass = var3;
         this.glintColor = var4;
         this.ast = var5;
         this.asu = var6;
         this.asv = var7;
      }
   }

   private static class b implements Runnable {
      private b() {
      }

      @Override
      public void run() {
         byte var1 = 24;
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, var1, 0L);
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 2, 5126, false, var1, 12L);
         GL20.glEnableVertexAttribArray(2);
         GL20.glVertexAttribPointer(2, 4, 5120, true, var1, 20L);
      }
   }

   public static class c {
      net.badlion.clientcommon.manager.buffer.e asw;
      boolean asx;

      public c(net.badlion.clientcommon.manager.buffer.e var1, boolean var2) {
         this.asw = var1;
         this.asx = var2;
      }

      public boolean Mn() {
         return this.asx;
      }
   }
}
