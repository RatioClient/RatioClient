package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class awq {
   private final Nd ckl;
   private final Nd ckm;
   private final Nd ckn;
   private final Nd cko;
   private final Wj ckp;
   private final int lG;
   private long ckq = -1L;

   public awq() {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      this.ckl = db.jm.aw(var1, var2);
      this.ckm = db.jm.aw(var1, var2);
      this.ckn = this.bK(var1, var2);
      this.cko = this.bK(var1, var2);
      this.lG = GL30.glGenVertexArrays();
      int var3 = GL15.glGenBuffers();
      float[] var4 = new float[]{-1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F};
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4.length);
      var5.put(var4);
      ((Buffer)var5).flip();
      GL30.glBindVertexArray(this.lG);
      GL15.glBindBuffer(34962, var3);
      GL15.glBufferData(34962, var5, 35044);
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 2, 5126, false, 0, 0L);
      GL30.glBindVertexArray(db.iW.aeI());
      GL15.glBindBuffer(34962, 0);
      this.ckp = new Wj().dR(false).dQ(false).dP(false).dO(false).dN(false).q(770, 771, 770, 771);
   }

   private Nd bK(int var1, int var2) {
      return db.jm.a(var1, var2, (net.badlion.clientcommon.util.ac<Nd>)(var0 -> db.jm.a(var0, Nc.b.TEXTURE, Nc.c.COLOR_FLOAT, new Nc.a(), 0)));
   }

   public void bkc() {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      if (this.ckl.getWidth() != var1 || this.ckl.getHeight() != var2) {
         this.ckl.as(var1, var2);
         this.ckm.as(var1, var2);
         this.ckn.as(var1, var2);
         this.cko.as(var1, var2);
      }

      int var3 = this.bkf();
      GL30.glBindFramebuffer(36008, var3);
      GL30.glBindFramebuffer(36009, this.ckl.getId());
      GL30.glBlitFramebuffer(0, 0, var1, var2, 0, 0, var1, var2, 16384, 9728);
      GL30.glBindFramebuffer(36008, db.minecraft.VY());
      GL30.glBindFramebuffer(36009, var3);
   }

   public void dA(float var1) {
      int var2 = db.iW.aeN();
      int var3 = db.minecraft.UH();
      int var4 = db.minecraft.UI();
      int var5 = this.bkf();
      this.bkd();
      this.ckp.setup();
      this.bke();
      GL30.glBindFramebuffer(36008, var5);
      GL30.glBindFramebuffer(36009, this.ckm.getId());
      GL30.glBlitFramebuffer(0, 0, var3, var4, 0, 0, var3, var4, 16384, 9728);
      GL30.glBindFramebuffer(36008, db.minecraft.VY());
      long var6 = System.nanoTime() / 1000L;
      long var8;
      if (this.ckq == -1L) {
         var8 = 33L;
      } else {
         var8 = var6 - this.ckq;
      }

      this.ckq = var6;
      GL30.glBindFramebuffer(36009, this.cko.getId());
      this.dB((float)this.ap((long)((float)var8 * XG.e(var1, 40.0F, 5.0F))));
      GL30.glBindFramebuffer(36008, this.cko.getId());
      GL30.glBindFramebuffer(36009, this.ckn.getId());
      GL30.glBlitFramebuffer(0, 0, var3, var4, 0, 0, var3, var4, 16384, 9728);
      GL30.glBindFramebuffer(36008, db.minecraft.VY());
      GL30.glBindFramebuffer(36009, this.ckl.getId());
      net.badlion.clientcommon.util.aF.matrixMode(5889);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.identity();
      net.badlion.clientcommon.util.aF.matrixMode(5888);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.identity();
      db.iW.adT();
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.cw(this.ckn.cd(0).getId());
      Wf var10 = db.ja;
      var10.a(7, Wf.a.POSITION_TEX_COLOR);
      var10.A(-1.0, 1.0, 0.0).b(0.0, 1.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var10.A(-1.0, -1.0, 0.0).b(0.0, 0.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var10.A(1.0, -1.0, 0.0).b(1.0, 0.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var10.A(1.0, 1.0, 0.0).b(1.0, 1.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var10.RH();
      net.badlion.clientcommon.util.aF.glPopMatrix();
      net.badlion.clientcommon.util.aF.matrixMode(5889);
      net.badlion.clientcommon.util.aF.glPopMatrix();
      net.badlion.clientcommon.util.aF.matrixMode(5888);
      GL30.glBindFramebuffer(36008, this.ckl.getId());
      GL30.glBindFramebuffer(36009, var5);
      GL30.glBlitFramebuffer(0, 0, var3, var4, 0, 0, var3, var4, 16384, 9728);
      GL30.glBindFramebuffer(36008, var2);
      db.iW.cw(0);
      this.ckp.clear();
   }

   private void bkd() {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      int var3 = this.bkf();
      GL30.glBindFramebuffer(36008, var3);
      GL30.glBindFramebuffer(36009, this.ckm.getId());
      GL30.glBlitFramebuffer(0, 0, var1, var2, 0, 0, var1, var2, 16384, 9728);
      GL30.glBindFramebuffer(36008, db.minecraft.VY());
      GL30.glBindFramebuffer(36009, var3);
   }

   private void bke() {
      OP var1 = aws.bki();
      var1.enable();
      db.iW.dh(33989);
      db.iW.cw(this.ckl.cd(0).getId());
      db.iW.dh(33990);
      db.iW.cw(this.ckm.cd(0).getId());
      GL30.glBindVertexArray(this.lG);
      GL11.glDrawArrays(4, 0, 6);
      GL30.glBindVertexArray(db.iW.aeI());
      var1.disable();
      db.iW.cw(0);
      db.iW.dh(33989);
      db.iW.cw(0);
      db.iW.dh(33984);
   }

   private void dB(float var1) {
      OP var2 = awr.bki();
      var2.enable();
      GL20.glUniform1f(var2.dq("dim"), var1);
      db.iW.dh(33989);
      db.iW.cw(this.ckn.cd(0).getId());
      db.iW.dh(33990);
      db.iW.cw(this.ckm.cd(0).getId());
      GL30.glBindVertexArray(this.lG);
      GL11.glDrawArrays(4, 0, 6);
      GL30.glBindVertexArray(db.iW.aeI());
      var2.disable();
      db.iW.cw(0);
      db.iW.dh(33989);
      db.iW.cw(0);
      db.iW.dh(33984);
   }

   private double ap(long var1) {
      double var3 = 0.1;
      int var5 = Math.round(1000000.0F / (float)var1);
      return Math.max(Math.pow(var3, 1.0 / var5), 0.1);
   }

   public int bkf() {
      int var1 = db.minecraft.Vv().getId();
      return var1 == -1 ? 0 : var1;
   }
}
