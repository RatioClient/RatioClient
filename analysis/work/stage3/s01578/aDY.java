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

public class aDY {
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
   private static OP cvg;
   private static boolean cvh;
   private static long cwF = 0L;
   private static long cwG = 0L;
   private final int amN;
   private final int cwH;
   private int cwI;
   private final FloatBuffer amO;
   private final FloatBuffer cwJ;
   private int pm = 0;
   private float cwK = 0.0F;
   private float cwL = 0.0F;
   private float cwM = 0.0F;
   private boolean deleted = false;
   private final Vector3f cwN = new Vector3f();
   private float cwO;
   private float cwP;
   private boolean ayk = false;
   public static boolean cvy;
   private final Vector3f cwQ = new Vector3f();
   private final Vector3f cwR = new Vector3f();
   private final Vector3f cwS = new Vector3f();
   private final Vector3f cwT = new Vector3f();
   private final Vector3f cwU = new Vector3f();
   private final Vector3f cwV = new Vector3f();
   private final Vector3f cwW = new Vector3f();
   private final Vector3f cwX = new Vector3f();
   private final Vector3f cwY = new Vector3f();
   private final Vector3f cwZ = new Vector3f();

   public aDY() {
      if (!cvf && db.iW.aeC() && db.getInstance().fr().is1_17AndUp()) {
         dS = new OP(bvg(), bvh(), false, false);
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

      boolean var3 = dS != null;
      if (var3) {
         this.cwI = GL30.glGenVertexArrays();
         GL30.glBindVertexArray(this.cwI);
      }

      this.amO = BufferUtils.createFloatBuffer(294);
      ((Buffer)this.amO).flip();
      this.amN = GL15.glGenBuffers();
      GL15.glBindBuffer(34962, this.amN);
      GL15.glBufferData(34962, this.amO, 35048);
      if (var3) {
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
      }

      this.cwJ = BufferUtils.createFloatBuffer(196);
      ((Buffer)this.cwJ).flip();
      this.cwH = GL15.glGenBuffers();
      GL15.glBindBuffer(34962, this.cwH);
      GL15.glBufferData(34962, this.cwJ, 35044);
      if (var3) {
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 2, 5126, false, 8, 0L);
         GL30.glBindVertexArray(db.iW.aeI());
      }

      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public static void ay(long var0) {
      if (var0 - cwG > 16666666L) {
         cwG = var0;
         cwF++;
      }
   }

   public void d(float var1, float var2, boolean var3) {
      var1 /= 55.0F;
      float var4 = (float)cwF / 10.0F;
      float var5 = var1;
      float var6 = 1.5F;
      if (!this.deleted) {
         if (var3 || var1 != this.cwK || var2 != this.cwL || this.cwM != var1 || var1 != 0.0F) {
            this.cwM = var1;
            ((Buffer)this.amO).clear();
            this.pm = 0;
            if (var3) {
               ((Buffer)this.cwJ).clear();
            }

            float var7 = 22.0F;
            float var8 = 23.0F;
            float var9 = 1.0F / var8;
            float var10 = 17.0F / var8;
            float var11 = 1.0F / var7;
            float var12 = 11.0F / var7;
            float var13 = 12.0F / var7;
            float var14 = 22.0F / var7;
            float var15 = 21.0F / var7;
            Vector3f var16 = this.cwQ.set(0.0F, 0.0F, 5.0F);
            Vector3f var17 = this.cwR.set(0.0F, -16.0F, 5.0F);
            Vector3f var18 = this.cwS.set(0.0F, -16.0F, -5.0F);
            Vector3f var19 = this.cwT.set(0.0F, 0.0F, -5.0F);
            Vector3f var20 = this.cwU.set(1.0F, 0.0F, 5.0F);
            Vector3f var21 = this.cwV.set(1.0F, -16.0F, 5.0F);
            Vector3f var22 = this.cwW.set(1.0F, -16.0F, -5.0F);
            Vector3f var23 = this.cwX.set(1.0F, 0.0F, -5.0F);
            Vector3f var24 = this.cwY.set(0.0F, -10.0F, -5.0F);
            Vector3f var25 = this.cwZ.set(0.0F, -10.0F, -5.0F);
            float var26 = 10.0F;
            boolean var27 = true;
            this.cwO = (float)Math.sin(Math.PI * var6 + var4) * var1;
            float var28 = -this.cwO;
            this.cwP = (float)Math.sin(0.0 * var6 + var4) * var1 + 1.0F + var28;

            for (int var29 = 0; var29 <= var26; var29++) {
               float var30 = var29 / var26;
               float var31 = (1.0F - var30) * (1.0F - var30) * var22.x + 2.0F * (1.0F - var30) * var30 * var24.x + var30 * var30 * var23.x;
               float var32 = (1.0F - var30) * (1.0F - var30) * var22.y + 2.0F * (1.0F - var30) * var30 * var24.y + var30 * var30 * var23.y;
               if (var27) {
                  var31 = (float)Math.sin(var30 * Math.PI * var6 + var4) * var5 + 1.0F + var28;
               }

               if (var3) {
                  float var33 = XG.v(1.0F - (var19.y - var32) / (var19.y - var18.y), 0.0F, 1.0F);
                  this.cwJ.put(new float[]{var11, var10 - (var10 - var9) * var33});
                  this.cwJ.put(new float[]{var12, var10 - (var10 - var9) * var33});
               }

               this.amO.put(new float[]{var31, var32, var20.z});
               this.amO.put(new float[]{var31, var32, var23.z});
               this.pm += 2;
               this.cwN.set((float)Math.sin(var30 * Math.PI * var6 + var4) * var5 + 1.0F + var28, -var21.y + var5, var21.z);
            }

            if (var3) {
               this.cwJ.put(new float[]{0.045454547F, 0.04347826F});
               this.cwJ.put(new float[]{0.5F, 0.04347826F});
               this.cwJ.put(new float[]{0.045454547F, 0.0F});
               this.cwJ.put(new float[]{0.5F, 0.0F});
            }

            this.amO.put(new float[]{var20.x, var20.y, var20.z});
            this.amO.put(new float[]{var23.x, var23.y, var23.z});
            this.amO.put(new float[]{var16.x, var16.y, var16.z});
            this.amO.put(new float[]{var19.x, var19.y, var19.z});
            this.pm += 4;

            for (int var36 = 0; var36 <= var26; var36++) {
               float var38 = var36 / var26;
               float var41 = (1.0F - var38) * (1.0F - var38) * var19.x + 2.0F * (1.0F - var38) * var38 * var25.x + var38 * var38 * var18.x;
               float var45 = (1.0F - var38) * (1.0F - var38) * var19.y + 2.0F * (1.0F - var38) * var38 * var25.y + var38 * var38 * var18.y;
               if (var27) {
                  var41 = (float)Math.sin((1.0F - var38) * Math.PI * var6 + var4) * var5 + var28;
               }

               if (var3) {
                  float var51 = XG.v((var19.y - var45) / (var19.y - var18.y), 0.0F, 1.0F);
                  this.cwJ.put(new float[]{var13, var9 + (var10 - var9) * var51});
                  this.cwJ.put(new float[]{var12, var9 + (var10 - var9) * var51});
               }

               this.amO.put(new float[]{var41, var45, var23.z});
               var41 = (1.0F - var38) * (1.0F - var38) * var23.x + 2.0F * (1.0F - var38) * var38 * var24.x + var38 * var38 * var22.x;
               var45 = (1.0F - var38) * (1.0F - var38) * var23.y + 2.0F * (1.0F - var38) * var38 * var24.y + var38 * var38 * var22.y;
               if (var27) {
                  var41 = (float)Math.sin((1.0F - var38) * Math.PI * var6 + var4) * var5 + 1.0F + var28;
               }

               this.amO.put(new float[]{var41, var45, var23.z});
               this.pm += 2;
            }

            if (var3) {
               this.cwJ.put(new float[]{0.95454544F, 0.0F});
               this.cwJ.put(new float[]{0.5F, 0.0F});
               this.cwJ.put(new float[]{0.95454544F, 0.04347826F});
               this.cwJ.put(new float[]{0.5F, 0.04347826F});
            }

            float var37 = 0.0F;
            if (var27) {
               var37 = (float)Math.sin(0.0 * var6 + var4) * var5 + var28;
            }

            this.amO.put(new float[]{var22.x + var37, var22.y, var22.z});
            this.amO.put(new float[]{var21.x + var37, var21.y, var21.z});
            this.amO.put(new float[]{var18.x + var37, var18.y, var18.z});
            this.amO.put(new float[]{var17.x + var37, var17.y, var17.z});
            this.pm += 4;

            for (int var39 = 0; var39 <= var26; var39++) {
               float var43 = var39 / var26;
               float var47 = (1.0F - var43) * (1.0F - var43) * var18.x + 2.0F * (1.0F - var43) * var43 * var25.x + var43 * var43 * var19.x;
               float var52 = (1.0F - var43) * (1.0F - var43) * var18.y + 2.0F * (1.0F - var43) * var43 * var25.y + var43 * var43 * var19.y;
               if (var27) {
                  var47 = (float)Math.sin(var43 * Math.PI * var6 + var4) * var5 + var28;
               }

               if (var3) {
                  float var34 = XG.v(1.0F - (var19.y - var52) / (var19.y - var18.y), 0.0F, 1.0F);
                  this.cwJ.put(new float[]{var13, var10 - (var10 - var9) * var34});
                  this.cwJ.put(new float[]{var14, var10 - (var10 - var9) * var34});
               }

               this.amO.put(new float[]{var47, var52, var23.z});
               this.amO.put(new float[]{var47, var52, var20.z});
               this.pm += 2;
            }

            for (int var40 = 0; var40 <= var26; var40++) {
               float var44 = var40 / var26;
               if (var40 == 0) {
                  float var48 = (1.0F - var44) * (1.0F - var44) * var19.x + 2.0F * (1.0F - var44) * var44 * var25.x + var44 * var44 * var18.x;
                  float var53 = (1.0F - var44) * (1.0F - var44) * var19.y + 2.0F * (1.0F - var44) * var44 * var25.y + var44 * var44 * var18.y;
                  if (var27) {
                  }

                  if (var3) {
                     float var56 = XG.v((var19.y - var53) / (var19.y - var18.y), 0.0F, 1.0F);
                     this.cwJ.put(new float[]{0.0F, var9 + (var10 - var9) * var56});
                     this.cwJ.put(new float[]{0.0F, var9 + (var10 - var9) * var56});
                  }

                  this.amO.put(new float[]{var48, var53, var20.z});
                  this.amO.put(new float[]{var48, var53, var20.z});
                  this.pm += 2;
               }

               float var49 = (1.0F - var44) * (1.0F - var44) * var23.x + 2.0F * (1.0F - var44) * var44 * var24.x + var44 * var44 * var22.x;
               float var54 = (1.0F - var44) * (1.0F - var44) * var23.y + 2.0F * (1.0F - var44) * var44 * var24.y + var44 * var44 * var22.y;
               if (var27) {
                  var49 = (float)Math.sin((1.0F - var44) * Math.PI * var6 + var4) * var5 + 1.0F + var28;
               }

               if (var3) {
                  float var57 = XG.v((var19.y - var54) / (var19.y - var18.y), 0.0F, 1.0F);
                  this.cwJ.put(new float[]{var11, var9 + (var10 - var9) * var57});
                  this.cwJ.put(new float[]{0.0F, var9 + (var10 - var9) * var57});
               }

               this.amO.put(new float[]{var49, var54, var20.z});
               var49 = (1.0F - var44) * (1.0F - var44) * var19.x + 2.0F * (1.0F - var44) * var44 * var25.x + var44 * var44 * var18.x;
               var54 = (1.0F - var44) * (1.0F - var44) * var19.y + 2.0F * (1.0F - var44) * var44 * var25.y + var44 * var44 * var18.y;
               if (var27) {
                  var49 = (float)Math.sin((1.0F - var44) * Math.PI * var6 + var4) * var5 + var28;
               }

               this.amO.put(new float[]{var49, var54, var20.z});
               this.pm += 2;
            }

            ((Buffer)this.amO).flip();
            if (var3) {
               GL15.glBindBuffer(34962, this.amN);
               GL15.glBufferData(34962, this.amO, 35048);
               ((Buffer)this.cwJ).flip();
               GL15.glBindBuffer(34962, this.cwH);
               GL15.glBufferData(34962, this.cwJ, 35044);
               GL15.glBindBuffer(34962, db.iW.aeJ());
            } else {
               this.ayk = true;
            }

            this.cwK = var1;
            this.cwL = var2;
         }
      }
   }

   public void ao(aCU var1) {
      if (!this.deleted) {
         if (net.badlion.clientcommon.hooks.k.KV() > 0) {
            net.badlion.clientcommon.hooks.k.aoS
               .renderAsEntity(
                  new net.badlion.clientcommon.hooks.k.b<>(this.bvp(), this.bvq(), this.bvr(), null, false, var1 == null ? null : var1.getModColor())
                     .a(var1 == null ? null : var1.brT())
               );
         } else if (dS != null) {
            if (this.ayk) {
               GL15.glBindBuffer(34962, this.amN);
               GL15.glBufferSubData(34962, 0L, this.amO);
               GL15.glBindBuffer(34962, db.iW.aeJ());
               this.ayk = false;
            }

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
               net.badlion.clientcommon.util.U var2 = var1.getModColor().Ay();
               float var3 = var2.getAlpha() / 255.0F;
               if (cvy) {
                  GL20.glUniform4f(color, var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var3);
               } else {
                  GL20.glUniform4f(color, 1.0F, 1.0F, 1.0F, var3);
               }
            } else {
               GL20.glUniform4f(color, 1.0F, 1.0F, 1.0F, 1.0F);
            }

            int var8 = 240;
            int var10 = 240;
            if (!aDC.cvx) {
               var8 = net.badlion.clientcommon.util.aF.cGd.x;
               var10 = net.badlion.clientcommon.util.aF.cGd.y;
            }

            db.iW.dh(33985);
            net.badlion.clientcommon.util.aF.bindLightmap();
            db.iW.dh(33984);
            GL20.glUniform2f(cre, var8, var10);
            db.iW.adZ();
            GL30.glBindVertexArray(this.cwI);
            GL11.glDrawArrays(5, 0, this.pm);
            if (var1 != null && var1.brS()) {
               aDV var4 = aDV.bve();
               var4.a(() -> GL11.glDrawArrays(5, 0, this.pm), cwD, color, var1.getGlintColor());
            }

            GL30.glBindVertexArray(db.iW.aeI());
            db.iW.aea();
            dS.disable();
         } else {
            OP var9 = null;
            if (var1 != null && var1.bru() == 891) {
               var9 = buR();
            }

            if (var9 != null) {
               var9.enable();
               GL20.glUniform1f(var9.dq("iTime"), (float)(System.currentTimeMillis() - startTime) / 1000.0F);
               GL20.glUniform1i(var9.dq("cloakFX"), 1);
               GL20.glUniform1f(var9.dq("FogStart"), OP.aEk ? 20000.0F : db.iW.aee());
               GL20.glUniform1f(var9.dq("FogEnd"), db.iW.aef());
               GL20.glUniform4f(var9.dq("FogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
            }

            db.iW.adZ();
            if (var1 != null && var1.getModColor() != null && cvy) {
               var1.getModColor().bind();
            } else {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            }

            net.badlion.clientcommon.mods.render.aL var11 = null;
            boolean var12 = false;
            if (db.minecraft.kA() == null) {
               var11 = db.getInstance().getActiveModProfile().getFullbright();
               if (!var11.isEnabled()) {
                  var11.setEnabled(true);
                  var12 = true;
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
            if (var12) {
               var11.setEnabled(false);
            }

            GL15.glBindBuffer(34962, this.amN);
            if (this.ayk) {
               GL15.glBufferSubData(34962, 0L, this.amO);
               this.ayk = false;
            }

            GL11.glVertexPointer(3, 5126, 0, 0L);
            GL15.glBindBuffer(34962, this.cwH);
            GL11.glTexCoordPointer(2, 5126, 0, 0L);
            GL11.glEnableClientState(32884);
            GL11.glEnableClientState(32888);
            GL11.glDrawArrays(5, 0, this.pm);
            if (var1 != null && var1.brS()) {
               aDV var7 = aDV.bve();
               var7.a(() -> GL11.glDrawArrays(5, 0, this.pm), var1.getGlintColor());
            }

            GL11.glDisableClientState(32888);
            GL11.glDisableClientState(32884);
            GL15.glBindBuffer(34962, db.iW.aeJ());
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.aea();
            if (var9 != null) {
               var9.disable();
            }
         }
      }
   }

   public static String bvg() {
      return "#version 150\n\nin vec3 position;\nin vec2 texCoord;\n\nout vec2 outTexCoord;\nout float vertexDistance;\nflat out vec4 lightColor;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform sampler2D lightTexture;\nuniform vec2 lightCoords;\nuniform mat4 textureMatrix;\n\nvoid main()\n{\n    lightColor = texelFetch(lightTexture, ivec2(lightCoords / 16.0), 0);\n    outTexCoord = (textureMatrix * vec4(texCoord.x, texCoord.y, 0.0, 1.0)).xy;\n    vertexDistance = length((modelViewMatrix * vec4(position, 1.0)).xyz);\n\n    gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0);\n}";
   }

   public static String bvh() {
      return "#version 150\n\nin vec2 outTexCoord;\nin float vertexDistance;\nflat in vec4 lightColor;\n\nout vec4 fragColor;\n\nuniform sampler2D textureSampler;\nuniform vec4 color;\n\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\n\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\n"
         + bvi()
         + "\nvoid main()\n{\n"
         + hm(false)
         + "    vec4 c = texture(textureSampler, outTexCoord).rgba;\n    if (c.a == 0.0) {\n        discard;\n    }\n    \n    c *= lightColor;\n    \n    fragColor = linear_fog(c * color, vertexDistance, FogStart, FogEnd, FogColor);\n}";
   }

   private static String bvi() {
      return "\nuniform float iTime;\nuniform bool cloakFX;\n\n#define PI 3.1415926538\n#define cloakRounding 0.05\n#define cloakBlur 0.95\n#define cloakTimeMul 2.0\n#define cloakHeight 1.0\n#define cloakBoxCount 5.0\n#define cloakVerticalStretch 20.0\n\nfloat sdfRoundedBox(vec2 uv, vec2 mid, vec2 dimensions, float rounding) {\n    vec2 offset = abs(mid - uv);\n    dimensions -= rounding * 2.0;\n    vec2 dif = offset - (dimensions * 0.5);\n    return length(max(dif, 0.0));\n}\n";
   }

   private static String hm(boolean var0) {
      String var1 = var0 ? "gl_FragColor" : "fragColor";
      return "\nif (cloakFX) {\n    vec2 uv = outTexCoord;\n    \n    vec2 mid = vec2((160.0 + 32.0) / 704.0, (256.0 + 32.0) / 736.0);\n    vec2 dimensions = vec2(320.0 / 704.0, 512.0 / 736.0);\n    float halfHeight = dimensions.y / 2.0;\n    float bot = mid.y - halfHeight;\n    float right = mid.x + dimensions.x / 2.0;\n    \n    float sdf = sdfRoundedBox(uv, mid, dimensions, 0.0);\n    \n    if (sdf <= 0.0) {\n        float yDif = (halfHeight - abs(mid.y - uv.y)) / halfHeight;\n        float xDif = (right - uv.x) / dimensions.x;\n        \n        vec2 uv2 = vec2(xDif, yDif);\n        \n        uv2 *= vec2(cloakBoxCount, cloakVerticalStretch);\n        uv2.x = fract(uv2.x);\n        if (uv2.y < cloakHeight) {\n            uv2.y = fract(uv2.y);\n        }\n        \n        float time = fract(iTime * cloakTimeMul);\n        \n        float y = min(time * 2.0, 1.0) / 2.0;\n        float x = max(time * 2.0 - 1.0, 0.0) / 2.0;\n        \n        float sdf1 = sdfRoundedBox(uv2, vec2(0.25 + x, 0.25 + y), vec2(0.5), cloakRounding);\n        float sdf2 = sdfRoundedBox(uv2, vec2(0.75 - x, 0.75 - y), vec2(0.5), cloakRounding);\n        \n        if (sdf1 <= cloakRounding) {\n            "
         + var1
         + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(cloakRounding * cloakBlur, cloakRounding, sdf1));\n            "
         + var1
         + " = linear_fog("
         + var1
         + ", vertexDistance, FogStart, FogEnd, FogColor);\n            return;\n        }\n        if (sdf2 <= cloakRounding) {\n            "
         + var1
         + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(cloakRounding * cloakBlur, cloakRounding, sdf2));\n            "
         + var1
         + " = linear_fog("
         + var1
         + ", vertexDistance, FogStart, FogEnd, FogColor);\n            return;\n        }\n    }\n}\n";
   }

   public static OP buR() {
      if (!cvh) {
         cvg = new OP(buS(), buT(), false);
         int var0 = cvg.getProgram();
         if (var0 != -1) {
            cvg.enable();
            cvg.dp("texture");
            cvg.dp("lightMap");
            cvg.dp("cloakFX");
            cvg.dp("iTime");
            cvg.dp("FogStart");
            cvg.dp("FogEnd");
            cvg.dp("FogColor");
            GL20.glUniform1i(cvg.dq("texture"), 0);
            GL20.glUniform1i(cvg.dq("lightMap"), 1);
            cvg.disable();
         }

         cvh = true;
      }

      return cvg;
   }

   private static String buS() {
      return "#version 120\n\nvarying vec2 outTexCoord;\nvarying vec4 colorModulator;\nvarying vec2 lightCoord;\nvarying float vertexDistance;\n\nvoid main() {\n    gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n    outTexCoord = gl_MultiTexCoord0.xy;\n    colorModulator = gl_Color;\n    lightCoord = gl_MultiTexCoord1.xy;\n    vertexDistance = length((gl_ModelViewMatrix * gl_Vertex).xyz);\n}\n";
   }

   private static String buT() {
      return "#version 120\n\nvarying vec2 outTexCoord;\nvarying vec4 colorModulator;\nvarying vec2 lightCoord;\nvarying float vertexDistance;\n\nuniform sampler2D texture;\nuniform sampler2D lightMap;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\n\n"
         + bvi()
         + "\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n    \n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\nvoid main() {\n"
         + hm(true)
         + "    vec4 color = texture2D(texture, outTexCoord) * colorModulator * texture2D(lightMap, (lightCoord + vec2(8.0)) / 256.0);\n    gl_FragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n}\n";
   }

   public void buP() {
      this.deleted = true;
      GL15.glDeleteBuffers(this.amN);
      GL15.glDeleteBuffers(this.cwH);
   }

   public float bvj() {
      return this.cwP;
   }

   public float bvk() {
      return this.cwO;
   }

   public float bvl() {
      return this.cwM;
   }

   public float bvm() {
      return this.cwL;
   }

   public float bvn() {
      return this.cwK;
   }

   public Vector3f bvo() {
      return this.cwN;
   }

   public aKu<Vector3f> bvp() {
      return new aDZ(this, (this.pm - 2) * 3, 1, 0, this.amO);
   }

   public aKu<Vector2f> bvq() {
      return new aEa(this, (this.pm - 2) * 3, 1, 0, this.cwJ);
   }

   public aKu<Vector3f> bvr() {
      return new aEb(this, (this.pm - 2) * 3, 1, 0, this.amO);
   }
}
