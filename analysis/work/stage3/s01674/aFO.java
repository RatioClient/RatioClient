package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL20;

public class aFO implements aDA {
   public static boolean czd;
   private Wb cze;
   private Wb czf;
   private aFs czg;
   private static OP awR;
   private static boolean initialized;

   public void b(Wa var1) {
      if (!db.getInstance().fr().is1_14()) {
         var1.b("wing.skin", -56, 88);
         var1.b("wingtip.skin", -56, 144);
         var1.b("wing.bone", 112, 88);
         var1.b("wingtip.bone", 112, 136);
      }

      this.cze = db.jd.a(var1, "wing");
      this.cze.aZ(256, 256);
      this.cze.t(-12.0F, 5.0F, 2.0F);
      this.cze.a("bone", -56.0F, -4.0F, -4.0F, 56, 8, 8, 112, 88);
      this.cze.a("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56, -56, 88);
      var1.a(this.cze);
      this.czf = db.jd.a(var1, "wingtip");
      this.czf.aZ(256, 256);
      this.czf.t(-56.0F, 0.0F, 0.0F);
      this.czf.a("bone", -56.0F, -2.0F, -2.0F, 56, 4, 4, 112, 136);
      this.czf.a("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56, -56, 144);
      this.cze.a("tip", this.czf);
      var1.a(this.czf);
      this.czg = new aFs();
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      db.iW.aes();
      db.iW.aeo();
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.adT();
      if (var1.cB()) {
         var2.a(Wa.a.BIPED_BODY, 0.0625F);
      }

      double var4 = var1.bte();
      double var6 = var1.btg();
      float var8 = var1.bth();
      double var9 = XG.sin(var8 * (float) Math.PI / 180.0F);
      double var11 = -XG.cos(var8 * (float) Math.PI / 180.0F);
      float var13 = (float)(var4 * var9 + var6 * var11);
      float var14 = (float)(var4 * var11 - var6 * var9);
      float var15 = 1.0F - (var13 * 0.5F + var14 * 0.5F);
      aDd var16 = var1.c(var3.brK());
      long var17 = System.currentTimeMillis();
      if (xt.Sb) {
         var15 += 0.7F;
      } else if (!db.minecraft.Vs()) {
         long var19 = System.nanoTime() - var16.ckq;
         double var21 = var19 / 1.0E7;
         if (var21 >= 20.0) {
            var21 = 0.0;
         } else {
            var21 *= 2.0;
         }

         var16.cux += 0.001 * var21;
         long var23 = var17 - var16.cuw;
         if (var23 <= 600L) {
            double var25 = 1.0 - var23 / 600.0;
            var25 *= var25;
            var16.cux = var16.cux + (0.003 * var21 + var16.cux * 0.016 * var21 * var25);
         }

         if (var1.Xi() > 0.1) {
            var16.cuw = var17;
         }
      }

      var16.cux %= 1.0;
      var15 = (float)(var15 + var16.cux);
      var15 = net.badlion.a.aip.cW(var15);
      float var35 = (float)(XG.sin(var15 * (float) Math.PI * 2.0F - 1.0F) + 1.0);
      var35 = (var35 * var35 * 1.0F + var35 * 2.0F) * 0.05F;
      db.iW.s(0.0F, -2.05F, -2.98F);
      db.iW.A(var35 * 2.0F, 1.0F, 0.0F, 0.0F);
      float var20 = 1.5F;
      float var38 = 0.0F;
      db.iW.aes();
      db.getInstance().eY().W(var3);
      float var22 = var1.lL() ? 0.2F : 0.0F;
      db.iW.s(-0.04F, 1.1F + var22, -0.04F);
      db.iW.A(-var38 * var20 * 1.0F, 0.0F, 0.0F, 1.0F);
      db.iW.s(0.0F, -0.9F, 0.0F);
      db.iW.A(-50.0F, 1.0F, 0.0F, 0.0F);
      db.iW.s(0.043F, -1.25F, 3.43F);
      boolean var39 = db.getInstance().fr().ordinal() >= aBS.v1_15.ordinal();
      double var24 = var39 ? 0.16 : 0.01;
      db.iW.y(var24, var24, var24);
      float var26 = db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
      db.iW.r(var26, var26, var26);
      aCN var27 = var3.getModColor();
      boolean var28 = var27.brj();
      boolean var29 = !db.getInstance().fr().is1_17AndUp();
      if (var28) {
         float var30 = (0.99F - var27.brd()) * 2000.0F;
         float var31 = net.badlion.clientcommon.hooks.f.KQ() % var30 / var30;
         float var32 = net.badlion.clientcommon.util.W.O(var27);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (var29) {
            if (!buN()) {
               var28 = false;
            } else {
               awR.enable();
               GL20.glUniform1f(awR.dq("time"), var31);
               GL20.glUniform1f(awR.dq("saturation"), var32);
            }
         } else {
            net.badlion.clientcommon.hooks.i.F(var31, var32);
         }
      }

      for (int var41 = 0; var41 < 2; var41++) {
         db.iW.aei();
         float var42 = var15 * (float) Math.PI * 2.0F;
         this.cze.cj(0.025F - (float)XG.cos(var42) * 0.2F);
         this.cze.ck(0.25F);
         this.cze.cl((float)(XG.sin(var42) + 0.125) * 0.8F);
         if (this.cze.aeY() < -0.1) {
            this.cze.cl(-0.1F);
         }

         this.czf.cl(-((float)(XG.sin(var42 + 2.0F) + 0.5)) * 0.75F);
         this.cze.d(1.0F, var1.dH());
         db.iW.s(var39 ? -0.16875F : -2.7F, 0.0F, 0.0F);
         db.iW.r(-1.0F, 1.0F, 1.0F);
         if (var41 == 0) {
            db.iW.de(1028);
         }

         this.czg.o(new aFs.a(var3, var1, (float)(-Math.toDegrees(Math.min(var42 * 0.9F, 9.5F))), -0.2F, var41 == 0));
      }

      if (var28 && var29) {
         awR.disable();
      }

      net.badlion.clientcommon.hooks.i.KU();
      db.iW.y(1.0 / var24, 1.0 / var24, 1.0 / var24);
      db.iW.aet();
      db.iW.de(1029);
      db.iW.aep();
      db.iW.aet();
      var16.ckq = System.nanoTime();
      return true;
   }

   private static boolean buN() {
      if (!initialized) {
         initialized = true;
         awR = new OP(
            "#version 120\nvarying vec2 texCoord;\nvarying vec4 color;\nuniform float time;\nuniform float saturation;\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\n\nvoid main() {\n   gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n   float hue = mod(gl_Position.x + gl_Position.y + time, 1.0);\n   vec4 rgb = vec4(hsv2rgb(vec3(hue, saturation, 1.0)), 1.0);\n   color = gl_Color * rgb;\n   texCoord = gl_MultiTexCoord0.xy;}\n",
            "#version 120\nvarying vec2 texCoord;\nvarying vec4 color;\nuniform sampler2D texture;\nvoid main() {\n   gl_FragColor = texture2D(texture, texCoord) * color;\n}\n",
            false
         );
         if (awR.getProgram() == -1) {
            awR = null;
            return false;
         }

         awR.dp("time");
         awR.dp("texture");
         awR.dp("saturation");
         awR.enable();
         GL20.glUniform1i(awR.dq("texture"), 0);
         awR.disable();
      }

      return awR != null;
   }
}
