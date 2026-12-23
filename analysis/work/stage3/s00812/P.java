package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.LinkedList;
import java.util.List;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.render.Hitboxes;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public class P {
   private static P dE;
   private final List<P.a> dF = new LinkedList<>();
   private final List<P.a> dG = new LinkedList<>();
   private final List<P.b> dH = new LinkedList<>();
   private final int dI = GL15.glGenBuffers();

   public P() {
      GL15.glBindBuffer(34962, this.dI);
      float[] var1 = new float[]{
         0.0F,
         0.0F,
         0.0F,
         1.0F,
         0.0F,
         0.0F,
         1.0F,
         0.0F,
         0.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         0.0F,
         0.0F,
         1.0F,
         0.0F,
         0.0F,
         1.0F,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         1.0F,
         0.0F,
         1.0F,
         0.0F,
         0.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         1.0F,
         1.0F,
         0.0F,
         0.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         1.0F,
         1.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         1.0F,
         0.0F,
         1.0F,
         0.0F
      };
      FloatBuffer var2 = BufferUtils.createFloatBuffer(var1.length);
      var2.put(var1);
      ((Buffer)var2).flip();
      GL15.glBufferData(34962, var2, 35044);
      GL15.glBindBuffer(34962, 0);
   }

   public void b(pr var1, double var2, double var4, double var6, float var8, float var9) {
      if (Hitboxes.isHitBoxesEnabledForEntity(var1)) {
         net.badlion.clientcommon.util.U var10 = Hitboxes.getHitboxColorForEntity(var1);
         P.a var11 = new P.a(Hitboxes.getHitboxSize(var1), var10);
         aug var12 = var1.aR();
         var11.a(var12, var1, var2, var4, var6);
         this.dF.add(var11);
         net.badlion.clientcommon.mods.render.f var13 = Wrapper.getInstance().getActiveModProfile().getAnimations();
         if (!var13.isEnabled() || var13.bcO().isFalse()) {
            float var14 = var1.J / 2.0F;
            aug var15 = new aug(-var14, var1.aS() - 0.01F, -var14, var14, var1.aS() + 0.01F, var14);
            var15 = var15.c(var1.s, var1.t, var1.u);
            P.a var16 = new P.a();
            var16.a(var15, var1, var2, var4, var6);
            this.dG.add(var16);
            float var17 = var1.B + (var1.z - var1.B) * var9;
            float var18 = var1.aL + (var1.aK - var1.aL) * var9;
            P.b var19 = new P.b(var18, var17, 2.0F, (float)var2, (float)var4 + var1.aS(), (float)var6);
            this.dH.add(var19);
         }
      }
   }

   public void finish() {
      if (!this.dF.isEmpty() || !this.dG.isEmpty()) {
         db.iW.dM(false);
         db.iW.aen();
         db.iW.adW();
         db.iW.aej();
         db.iW.aea();
         GL15.glBindBuffer(34962, this.dI);
         GL11.glEnableClientState(32884);
         GL11.glVertexPointer(3, 5126, 12, 0L);
         float var1 = -1.0F;

         for (P.a var3 : this.dF) {
            if (var1 == -1.0F || var1 != var3.dJ) {
               var1 = var3.dJ;
               GL11.glLineWidth(var3.dJ);
            }

            GL11.glPushMatrix();
            db.iW.color(var3.color.getRed() / 255.0F, var3.color.getGreen() / 255.0F, var3.color.getBlue() / 255.0F, var3.color.getAlpha() / 255.0F);
            GL11.glTranslatef(var3.dN, var3.dO, var3.dP);
            GL11.glScalef(var3.dK, var3.dL, var3.dM);
            GL11.glDrawArrays(1, 0, 24);
            GL11.glPopMatrix();
         }

         if (!this.dG.isEmpty()) {
            db.iW.color(1.0F, 0.0F, 0.0F, 1.0F);
            GL11.glLineWidth(1.0F);
         }

         for (P.a var6 : this.dG) {
            GL11.glPushMatrix();
            GL11.glTranslatef(var6.dN, var6.dO, var6.dP);
            GL11.glScalef(var6.dK, var6.dL, var6.dM);
            GL11.glDrawArrays(1, 0, 24);
            GL11.glPopMatrix();
         }

         if (!this.dH.isEmpty()) {
            db.iW.color(0.0F, 0.0F, 1.0F, 1.0F);
            GL11.glLineWidth(1.0F);
         }

         for (P.b var7 : this.dH) {
            GL11.glPushMatrix();
            GL11.glTranslatef(var7.dN, var7.dO, var7.dP);
            GL11.glScalef(var7.dR, var7.dR, var7.dR);
            GL11.glRotatef(-var7.dQ, 0.0F, 1.0F, 0.0F);
            GL11.glRotatef(var7.pitch, 1.0F, 0.0F, 0.0F);
            GL11.glDrawArrays(1, 6, 2);
            GL11.glPopMatrix();
         }

         GL11.glDisableClientState(32884);
         GL15.glBindBuffer(34962, 0);
         db.iW.aem();
         db.iW.adV();
         db.iW.aei();
         db.iW.aea();
         db.iW.dM(true);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.dF.clear();
         this.dG.clear();
         this.dH.clear();
      }
   }

   public static P cV() {
      if (dE == null) {
         dE = new P();
      }

      return dE;
   }

   private static class a {
      float dJ;
      net.badlion.clientcommon.util.U color;
      float dK;
      float dL;
      float dM;
      float dN;
      float dO;
      float dP;

      public a() {
      }

      public a(float var1, net.badlion.clientcommon.util.U var2) {
         this.dJ = var1;
         this.color = var2;
      }

      public void a(aug var1, pr var2, double var3, double var5, double var7) {
         this.dK = (float)(var1.d - var1.a);
         this.dL = (float)(var1.e - var1.b);
         this.dM = (float)(var1.f - var1.c);
         this.dN = (float)(var1.a - var2.s + var3);
         this.dO = (float)(var1.b - var2.t + var5);
         this.dP = (float)(var1.c - var2.u + var7);
      }
   }

   private static class b {
      float dQ;
      float pitch;
      float dR;
      float dN;
      float dO;
      float dP;

      public b(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.dQ = var1;
         this.pitch = var2;
         this.dR = var3;
         this.dN = var4;
         this.dO = var5;
         this.dP = var6;
      }
   }
}
