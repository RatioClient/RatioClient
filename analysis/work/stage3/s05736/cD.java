package net.badlion.clientcommon.util;
import mc.*;

import java.nio.FloatBuffer;
import net.badlion.a.OP;
import net.badlion.a.XH;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class cD {
   private final FloatBuffer cBu = aF.createDirectFloatBuffer(16);
   private Boolean cJC;
   private OP dS;
   private int amQ;
   private int cBd;
   private aK aqg;
   private aK cJD;
   private int amN = -1;
   private int cJE = -1;
   private int aqh = 0;

   public void bDl() {
      if (this.cJC == null) {
         this.cJC = db.iW.aeC();
         if (this.cJC) {
            this.dS = new OP("blc/shaders/a/pcv.glsl", "blc/shaders/a/pcf.glsl", true, false);
            if (this.dS.getProgram() == 0) {
               return;
            }

            GL20.glBindAttribLocation(this.dS.getProgram(), 0, "position");
            GL20.glBindAttribLocation(this.dS.getProgram(), 1, "color");
            this.dS.RE();
            if (this.dS.getProgram() == -1) {
               this.cJC = false;
            }
         }
      }

      if (this.aqg != null) {
         this.aqg.clear();
      } else {
         this.aqg = new aK(49152);
         this.aqg.flip();
         if (this.cJC) {
            this.cBd = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(this.cBd);
         }

         this.amN = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, this.amN);
         GL15.glBufferData(34962, this.aqg.bBz(), 35048);
         if (this.cJC) {
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 0, 0L);
         }

         GL15.glBindBuffer(34962, db.iW.aeJ());
         this.aqg.clear();
      }

      if (this.cJD != null) {
         this.cJD.clear();
      } else {
         this.cJD = new aK(65536);
         this.cJD.flip();
         this.cJE = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, this.cJE);
         GL15.glBufferData(34962, this.cJD.bBz(), 35044);
         if (this.cJC) {
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 4, 5126, false, 0, 0L);
            GL30.glBindVertexArray(db.iW.aeI());
            this.dS.enable();
            this.amQ = GL20.glGetUniformLocation(this.dS.getProgram(), "projectionMatrix");
            this.dS.disable();
         }

         GL15.glBindBuffer(34962, db.iW.aeJ());
         this.cJD.clear();
      }

      this.aqh = 0;
   }

   public void bDm() {
      this.aqg.flip();
      this.cJD.flip();
      GL15.glBindBuffer(34962, this.amN);
      GL15.glBufferData(34962, this.aqg.bBz(), 35048);
      GL15.glBindBuffer(34962, this.cJE);
      GL15.glBufferData(34962, this.cJD.bBz(), 35048);
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public void ee(float var1) {
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      double var2 = db.minecraft.getRenderManager().acs();
      double var4 = db.minecraft.getRenderManager().act();
      double var6 = db.minecraft.getRenderManager().acu();
      aF.glPushMatrix();
      aF.glTranslated(-var2, -var4, -var6);
      db.iW.aen();
      db.iW.adX();
      db.iW.adZ();
      if (this.cJC != null && this.cJC) {
         this.dS.enable();
         Matrix4f var8 = bi.a(aF.getMatrix(5889));
         var8.mul(aF.getMatrix(5888));
         var8.get(this.cBu);
         db.jh.glUniformMatrix4(this.amQ, false, this.cBu);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         GL30.glBindVertexArray(this.cBd);
         GL11.glLineWidth(var1);
         GL15.glBindBuffer(34963, db.iW.aeK());
         GL11.glDrawArrays(1, 0, this.aqh);
         GL30.glBindVertexArray(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(34963, db.iW.aeK());
         this.dS.disable();
      } else {
         GL15.glBindBuffer(34962, this.amN);
         GL11.glVertexPointer(3, 5126, 0, 0L);
         GL15.glBindBuffer(34962, this.cJE);
         GL11.glColorPointer(4, 5126, 0, 0L);
         GL11.glLineWidth(var1);
         GL11.glEnableClientState(32884);
         GL11.glEnableClientState(32886);
         GL11.glDrawArrays(1, 0, this.aqh);
         GL11.glDisableClientState(32886);
         GL11.glDisableClientState(32884);
         GL15.glBindBuffer(34962, db.iW.aeJ());
      }

      db.iW.aea();
      db.iW.adY();
      db.iW.aem();
      aF.glPopMatrix();
      GL11.glLineWidth(1.0F);
   }

   public void a(XH var1, XH var2, aCN var3) {
      float var4 = Math.min(var1.getX(), var2.getX());
      float var5 = Math.min(var1.getY(), var2.getY());
      float var6 = Math.min(var1.getZ(), var2.getZ());
      float var7 = Math.max(var1.getX() + 1, var2.getX() + 1);
      float var8 = Math.max(var1.getY() + 1, var2.getY() + 1);
      float var9 = Math.max(var1.getZ() + 1, var2.getZ() + 1);
      this.f(var4, var5, var6, var7, var8, var9, var3);

      for (float var10 = var4 + 1.0F; var10 < var7; var10++) {
         this.f(var10, var5, var6, var10, var8, var6, var3);
         this.f(var10, var5, var9, var10, var8, var9, var3);
         this.f(var10, var5, var6, var10, var5, var9, var3);
         this.f(var10, var8, var6, var10, var8, var9, var3);
      }

      for (float var11 = var6 + 1.0F; var11 < var9; var11++) {
         this.f(var4, var5, var11, var4, var8, var11, var3);
         this.f(var7, var5, var11, var7, var8, var11, var3);
         this.f(var4, var5, var11, var7, var5, var11, var3);
         this.f(var4, var8, var11, var7, var8, var11, var3);
      }

      for (float var12 = var5 + 1.0F; var12 < var8; var12++) {
         this.f(var4, var12, var6, var7, var12, var6, var3);
         this.f(var4, var12, var9, var7, var12, var9, var3);
         this.f(var4, var12, var6, var4, var12, var9, var3);
         this.f(var7, var12, var6, var7, var12, var9, var3);
      }
   }

   public void a(XH var1, aCN var2) {
      this.f(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1, var2);
   }

   public void f(float var1, float var2, float var3, float var4, float var5, float var6, aCN var7) {
      this.f(var1, var4, var3, var6, var2, var7);
      this.f(var1, var4, var3, var6, var5, var7);
      this.g(var1, var2, var3, var4, var5, var6, var7);
   }

   public void g(float var1, float var2, float var3, float var4, float var5, float var6, aCN var7) {
      this.h(var1, var2, var3, var1, var5, var3, var7);
      this.h(var1, var2, var6, var1, var5, var6, var7);
      this.h(var4, var2, var3, var4, var5, var3, var7);
      this.h(var4, var2, var6, var4, var5, var6, var7);
   }

   public void f(float var1, float var2, float var3, float var4, float var5, aCN var6) {
      this.h(var1, var5, var3, var2, var5, var3, var6);
      this.h(var1, var5, var3, var1, var5, var4, var6);
      this.h(var2, var5, var3, var2, var5, var4, var6);
      this.h(var1, var5, var4, var2, var5, var4, var6);
   }

   public void h(float var1, float var2, float var3, float var4, float var5, float var6, aCN var7) {
      this.aqg.ed(var1);
      this.aqg.ed(var2);
      this.aqg.ed(var3);
      this.aqg.ed(var4);
      this.aqg.ed(var5);
      this.aqg.ed(var6);
      this.aqh += 2;
      this.R(var7);
   }

   private void R(aCN var1) {
      U var2 = var1.Ay();
      this.cJD.ed(var2.getRed() / 255.0F);
      this.cJD.ed(var2.getGreen() / 255.0F);
      this.cJD.ed(var2.getBlue() / 255.0F);
      this.cJD.ed(var2.getAlpha() / 255.0F);
      this.cJD.ed(var2.getRed() / 255.0F);
      this.cJD.ed(var2.getGreen() / 255.0F);
      this.cJD.ed(var2.getBlue() / 255.0F);
      this.cJD.ed(var2.getAlpha() / 255.0F);
   }
}
