package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class aDC {
   private static final Logger LOGGER = LogManager.getLogger(aDC.class);
   public static final Vector3f cve = new Vector3f();
   private static boolean cvf;
   private static OP dS;
   private static OP cvg;
   private static boolean cvh;
   private static int amQ;
   private static int crd;
   private static int cvi;
   private static int cvj;
   private static int crf;
   private static int crg;
   private static int cvk;
   private static int cvl;
   private static int cvm;
   private static int cvn;
   private static int cvo;
   private static int aBj;
   private static int aBk;
   private static int atT;
   private static int cvp;
   private static int color;
   private static int time;
   private static int cvq;
   private static int cvr;
   private static int cvs;
   private static int cvt;
   private static int cvu;
   private static long startTime = System.currentTimeMillis();
   public static boolean cvv = false;
   public static float cH;
   public static float cI;
   public static int cvw;
   public static boolean cvx = false;
   public static boolean cvy;
   public static Vector4f cvz;
   private static final ExecutorService cvA = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Model Buffer Thread").build());
   private final WJ WC;
   private final boolean flipUVs;
   private aED cvB;
   private Integer cvC;
   private Integer cvD;
   private Future<aED> cvE;
   private ByteBuffer cvF;

   public aDC(WJ var1) {
      this(var1, false);
   }

   public aDC(WJ var1, boolean var2) {
      this.WC = var1;
      this.flipUVs = var2;
   }

   public static boolean buN() {
      if (!cvf && db.iW.aeC()) {
         boolean var0 = !db.getInstance().fr().is1_17AndUp();
         dS = new OP(C(var0), D(var0), false, false);
         if (dS.getProgram() == -1) {
            dS = null;
         } else {
            GL20.glBindAttribLocation(dS.getProgram(), 0, "position");
            GL20.glBindAttribLocation(dS.getProgram(), 1, "normal");
            GL20.glBindAttribLocation(dS.getProgram(), 2, "texCoord");
            dS.RE();
            if (dS.getProgram() == -1) {
               dS = null;
            } else {
               dS.enable();
               amQ = GL20.glGetUniformLocation(dS.getProgram(), "projectionMatrix");
               crd = GL20.glGetUniformLocation(dS.getProgram(), "modelViewMatrix");
               cvi = GL20.glGetUniformLocation(dS.getProgram(), "textureSampler");
               cvj = GL20.glGetUniformLocation(dS.getProgram(), "lightSampler");
               crf = GL20.glGetUniformLocation(dS.getProgram(), "lightDirection0");
               crg = GL20.glGetUniformLocation(dS.getProgram(), "lightDirection1");
               cvk = GL20.glGetUniformLocation(dS.getProgram(), "lightMapCoords");
               cvm = GL20.glGetUniformLocation(dS.getProgram(), "enchantOverlay");
               cvn = GL20.glGetUniformLocation(dS.getProgram(), "enchantOffsets");
               cvo = GL20.glGetUniformLocation(dS.getProgram(), "enchantColor");
               aBj = GL20.glGetUniformLocation(dS.getProgram(), "FogStart");
               aBk = GL20.glGetUniformLocation(dS.getProgram(), "FogEnd");
               atT = GL20.glGetUniformLocation(dS.getProgram(), "FogColor");
               cvl = GL20.glGetUniformLocation(dS.getProgram(), "previewMode");
               cvp = GL20.glGetUniformLocation(dS.getProgram(), "colorize");
               color = GL20.glGetUniformLocation(dS.getProgram(), "color");
               time = GL20.glGetUniformLocation(dS.getProgram(), "time");
               cvq = GL20.glGetUniformLocation(dS.getProgram(), "saturation");
               cvr = GL20.glGetUniformLocation(dS.getProgram(), "entityPosition");
               cvs = GL20.glGetUniformLocation(dS.getProgram(), "shieldFX");
               cvu = GL20.glGetUniformLocation(dS.getProgram(), "bandanaFX");
               cvt = GL20.glGetUniformLocation(dS.getProgram(), "iTime");
               dS.disable();
            }
         }

         cvf = true;
      }

      return dS != null;
   }

   public boolean buO() {
      if (this.isLoaded()) {
         return true;
      } else if (this.cvE != null && this.cvE.isDone()) {
         try {
            aED var2 = this.cvE.get();
            if (var2 == null) {
               LOGGER.error("Failed to load model");
               this.cvC = -1;
               return false;
            }

            this.cvB = var2;
         } catch (Exception var3) {
            throw new RuntimeException(var3);
         }

         this.cvC = GL15.glGenBuffers();
         boolean var4 = buN();
         if (var4) {
            this.cvD = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(this.cvD);
            GL15.glBindBuffer(34962, this.cvC);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 32, 0L);
            GL20.glEnableVertexAttribArray(2);
            GL20.glVertexAttribPointer(2, 2, 5126, false, 32, 12L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 3, 5126, false, 32, 20L);
            GL30.glBindVertexArray(db.iW.aeI());
         } else if (db.iW.aeA()) {
            this.cvD = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(this.cvD);
            GL15.glBindBuffer(34962, this.cvC);
            GL11.glEnableClientState(32884);
            GL11.glEnableClientState(32888);
            GL11.glEnableClientState(32885);
            GL11.glVertexPointer(3, 5126, 32, 0L);
            GL11.glTexCoordPointer(2, 5126, 32, 12L);
            GL11.glNormalPointer(5126, 32, 20L);
            GL30.glBindVertexArray(db.iW.aeI());
         } else {
            GL15.glBindBuffer(34962, this.cvC);
         }

         GL15.glBufferData(34962, this.cvB.bvY(), 35044);
         GL15.glBindBuffer(34962, db.iW.aeJ());
         return true;
      } else {
         if (this.cvB == null && this.cvE == null) {
            this.cvE = cvA.submit(() -> {
               aED var1 = aDE.e(this.WC, this.flipUVs);
               if (var1 == null) {
                  LOGGER.warn("Null loaded model! {}", this.WC.ais());
                  return null;
               } else {
                  return var1;
               }
            });
         }

         return false;
      }
   }

   public void aj(aCU var1) {
      this.b(var1, null);
   }

   public void b(aCU var1, aCN var2) {
      if (!this.isLoaded()) {
         this.buO();
      } else if (this.cvC != -1) {
         if (var1 != null && var1.getModColor() != null) {
            var2 = var1.getModColor();
         }

         if (net.badlion.clientcommon.hooks.k.KV() > 0) {
            net.badlion.clientcommon.hooks.k.aoS
               .renderAsEntity(new net.badlion.clientcommon.hooks.k.b<>(this.cvB.bvp(), this.cvB.bwa(), this.cvB.bvr(), null, false, var2));
         } else {
            boolean var3 = !db.getInstance().fr().is1_17AndUp() && WF.aif();
            if (!var3) {
               if (dS != null) {
                  dS.enable();
                  db.iW.dh(33985);
                  net.badlion.clientcommon.util.aF.bindLightmap();
                  db.iW.dh(33984);
                  this.c(var1, var2);
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  GL30.glBindVertexArray(this.cvD);
                  GL11.glDrawArrays(4, 0, this.cvB.bvZ());
                  GL30.glBindVertexArray(db.iW.aeI());
                  dS.disable();
                  return;
               }

               if (db.iW.aeA()) {
                  if (cvz != null) {
                     db.iW.color(cvz.x, cvz.y, cvz.z, cvz.w);
                  }

                  GL13.glMultiTexCoord2f(33985, net.badlion.clientcommon.util.aF.cGd.x, net.badlion.clientcommon.util.aF.cGd.y);
                  GL30.glBindVertexArray(this.cvD);
                  GL11.glDrawArrays(4, 0, this.cvB.bvZ());
                  GL30.glBindVertexArray(db.iW.aeI());
                  return;
               }
            }

            OP var4 = null;
            if (var1 != null && (var1.bru() == 250 && var1.brv() == aNH.SHIELD || var1.bru() == 345 && var1.brv() == aNH.BANDANA)) {
               var4 = buR();
            }

            if (var4 != null) {
               var4.enable();
               GL20.glUniform1f(var4.dq("iTime"), (float)(System.currentTimeMillis() - startTime) / 1000.0F);
               GL20.glUniform1i(var4.dq("shieldFX"), var1.bru() == 250 && var1.brv() == aNH.SHIELD ? 1 : 0);
               GL20.glUniform1i(var4.dq("bandanaFX"), var1.bru() == 345 && var1.brv() == aNH.BANDANA ? 1 : 0);
               GL20.glUniform1f(var4.dq("FogStart"), OP.aEk ? 20000.0F : db.iW.aee());
               GL20.glUniform1f(var4.dq("FogEnd"), db.iW.aef());
               GL20.glUniform4f(var4.dq("FogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
            }

            boolean var5 = this.M(var2);
            if (var5) {
               GL11.glShadeModel(7425);
            }

            if (cvz != null) {
               db.iW.color(cvz.x, cvz.y, cvz.z, cvz.w);
            }

            net.badlion.clientcommon.mods.render.aL var6 = null;
            boolean var7 = false;
            if (db.minecraft.kA() == null) {
               var6 = db.getInstance().getActiveModProfile().getFullbright();
               if (!var6.isEnabled()) {
                  var6.setEnabled(true);
                  var7 = true;
               }
            }

            int var8 = 240;
            int var9 = 240;
            if (!cvx) {
               var8 = net.badlion.clientcommon.util.aF.cGd.x;
               var9 = net.badlion.clientcommon.util.aF.cGd.y;
            }

            db.iW.dh(33985);
            net.badlion.clientcommon.util.aF.bindLightmap();
            db.iW.dh(33984);
            GL13.glMultiTexCoord2f(33985, var8, var9);
            if (var7) {
               var6.setEnabled(false);
            }

            GL15.glBindBuffer(34962, this.cvC);
            GL11.glVertexPointer(3, 5126, 32, 0L);
            GL11.glEnableClientState(32884);
            GL11.glTexCoordPointer(2, 5126, 32, 12L);
            GL11.glEnableClientState(32888);
            GL11.glNormalPointer(5126, 32, 20L);
            GL11.glEnableClientState(32885);
            GL13.glMultiTexCoord2f(33985, net.badlion.clientcommon.util.aF.cGd.x, net.badlion.clientcommon.util.aF.cGd.y);
            GL11.glDrawArrays(4, 0, this.cvB.bvZ());
            GL11.glDisableClientState(32884);
            GL11.glDisableClientState(32888);
            GL11.glDisableClientState(32885);
            if (var5) {
               GL11.glDisableClientState(32886);
               GL11.glShadeModel(7424);
            }

            GL15.glBindBuffer(34962, db.iW.aeJ());
            if (var4 != null) {
               var4.disable();
            }
         }
      }
   }

   private boolean M(aCN var1) {
      if (!cvy) {
         return false;
      } else if (var1 == null) {
         return false;
      } else if (var1.brj()) {
         ByteBuffer var2 = this.cvF;
         if (var2 == null) {
            var2 = BufferUtils.createByteBuffer(this.cvB.bvZ() * 4);
            this.cvF = var2;
         }

         FloatBuffer var3 = this.cvB.bvY();
         int var4 = this.cvB.bvZ();
         ((Buffer)var2).clear();
         Vector3f var5 = net.badlion.clientcommon.util.bi.bBQ();
         float var6 = (0.99F - var1.brd()) * 200.0F;
         float var7 = net.badlion.clientcommon.hooks.f.KQ() % var6 / var6;
         float var8 = net.badlion.clientcommon.util.W.O(var1);
         Matrix4f var9 = net.badlion.clientcommon.util.aF.getMatrix(5888);
         Matrix4f var10 = net.badlion.clientcommon.util.aF.getMatrix(5889);
         Matrix4f var11 = var9.mul(var10, net.badlion.clientcommon.util.bi.bBW());
         Vector4f var12 = net.badlion.clientcommon.util.bi.bBT();

         for (int var13 = 0; var13 < var4; var13++) {
            int var14 = var13 * 8;
            float var15 = var3.get(var14);
            float var16 = var3.get(var14 + 1);
            float var17 = var3.get(var14 + 2);
            var12.set(var15, var16, var17, 1.0F);
            var11.transform(var12);
            var12.normalize();
            var5.x = XG.N(var12.x + var12.y + var7, 1.0F);
            var5.y = var8;
            var5.z = 1.0F;
            net.badlion.clientcommon.util.W.g(var5);
            int var18 = (int)(var5.x * 255.0F);
            int var19 = (int)(var5.y * 255.0F);
            int var20 = (int)(var5.z * 255.0F);
            int var21;
            if (var2.order() == ByteOrder.LITTLE_ENDIAN) {
               var21 = 0xFF000000 | var20 << 16 | var19 << 8 | var18;
            } else {
               var21 = var18 << 24 | var19 << 16 | var20 << 8 | 0xFF;
            }

            var2.putInt(var21);
         }

         ((Buffer)var2).flip();
         GL11.glColorPointer(4, 5121, 4, var2);
         GL11.glEnableClientState(32886);
         return true;
      } else {
         return false;
      }
   }

   public void buP() {
      if (this.cvE != null) {
         if (this.cvE.isDone() && this.cvC != null && this.cvC != -1) {
            GL15.glDeleteBuffers(this.cvC);
            if (this.cvD != null) {
               GL30.glDeleteVertexArrays(this.cvD);
            }
         } else {
            this.cvE.cancel(true);
         }
      }

      this.cvC = null;
      this.cvB = null;
      this.cvE = null;
   }

   private void c(aCU var1, aCN var2) {
      net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
      db.jh.glUniformMatrix4(amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
      net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
      db.jh.glUniformMatrix4(crd, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
      GL20.glUniform1i(cvi, 0);
      GL20.glUniform1i(cvj, 1);
      GL20.glUniform3f(crf, net.badlion.clientcommon.util.aF.cFZ.x, net.badlion.clientcommon.util.aF.cFZ.y, net.badlion.clientcommon.util.aF.cFZ.z);
      GL20.glUniform3f(crg, net.badlion.clientcommon.util.aF.cGa.x, net.badlion.clientcommon.util.aF.cGa.y, net.badlion.clientcommon.util.aF.cGa.z);
      GL20.glUniform2i(cvk, net.badlion.clientcommon.util.aF.cGd.x, net.badlion.clientcommon.util.aF.cGd.y);
      GL20.glUniform1i(cvl, cvx ? 1 : 0);
      GL20.glUniform1f(aBj, OP.aEk ? 20000.0F : db.iW.aee());
      GL20.glUniform1f(aBk, db.iW.aef());
      GL20.glUniform4f(atT, VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
      if (var2 != null) {
         net.badlion.clientcommon.util.U var3 = var2.Ay();
         float var4 = var3.getAlpha() / 255.0F;
         GL20.glUniform1i(cvp, 1);
         if (cvy) {
            if (var2.brj()) {
               float var5 = (0.99F - var2.brd()) * 200.0F;
               float var6 = net.badlion.clientcommon.hooks.f.KQ() % var5 / var5;
               GL20.glUniform1f(time, var6);
               float var7 = net.badlion.clientcommon.util.W.O(var2);
               GL20.glUniform1f(cvq, var7);
               GL20.glUniform4f(color, 1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               GL20.glUniform4f(color, var3.getRed() / 255.0F, var3.getGreen() / 255.0F, var3.getBlue() / 255.0F, var4);
               GL20.glUniform1f(cvq, -1.0F);
            }
         } else {
            GL20.glUniform4f(color, 1.0F, 1.0F, 1.0F, var4);
            GL20.glUniform1f(cvq, -1.0F);
         }
      } else {
         GL20.glUniform1i(cvp, 0);
         GL20.glUniform4f(color, 1.0F, 1.0F, 1.0F, 1.0F);
         GL20.glUniform1f(cvq, -1.0F);
      }

      if (cvz != null) {
         GL20.glUniform1i(cvp, 1);
         GL20.glUniform4f(color, cvz.x, cvz.y, cvz.z, cvz.w);
         GL20.glUniform1f(cvq, -1.0F);
      }

      float var8 = (cvw >> 16 & 0xFF) / 255.0F;
      float var9 = (cvw >> 8 & 0xFF) / 255.0F;
      float var10 = (cvw & 0xFF) / 255.0F;
      GL20.glUniform4f(cvo, var8, var9, var10, 1.0F);
      GL20.glUniform1i(cvm, cvv ? 1 : 0);
      GL20.glUniform2f(cvn, cH, cI);
      GL20.glUniform3f(cvr, cve.x, cve.y, cve.z);
      GL20.glUniform1f(cvt, (float)(System.currentTimeMillis() - startTime) / 1000.0F);
      GL20.glUniform1i(cvs, var1 != null && var1.bru() == 250 && var1.brv() == aNH.SHIELD ? 1 : 0);
      GL20.glUniform1i(cvu, var1 != null && var1.bru() == 345 && var1.brv() == aNH.BANDANA ? 1 : 0);
   }

   private static String buQ() {
      return "\nuniform float iTime;\nuniform bool shieldFX;\n\n#define PI 3.1415926538\n#define blur 0.99\n#define timeMul 2.0\n#define boxCount 10.0\n#define height 1.0\n#define verticalStretch 20.0\n\nuniform bool bandanaFX;\n\n#define bandanaRounding 0.05\n#define bandanaBlur 0.95\n#define bandanaTimeMul 2.0\n#define bandanaHeight 1.0\n#define bandanaBoxCount 5.0\n#define bandanaVerticalStretch 5.0\n\nfloat atan2(vec2 vector) {\n    float theta = atan(vector.y / vector.x);\n    if (vector.x > 0.0) {\n        return theta;\n    }\n    if (vector.y >= 0.0) {\n        return theta + PI;\n    }\n     return theta - PI;\n    \n    return atan(vector.y / vector.x);\n}\n\nfloat sdfRoundedBox(vec2 uv, vec2 mid, vec2 dimensions, float rounding) {\n    vec2 offset = abs(mid - uv);\n    dimensions -= rounding * 2.0;\n    vec2 dif = offset - (dimensions * 0.5);\n    return length(max(dif, 0.0));\n}\n";
   }

   private static String hl(boolean var0) {
      String var1 = var0 ? "gl_FragColor" : "fragColor";
      return "    if (shieldFX) {\n        vec2 uv = outTexCoord;\n        uv.y *= 0.5;\n        vec2 mid = vec2(0.25, 0.25);\n        vec2 vec = mid - uv;\n        float theta = atan2(vec);\n        float x = ((theta + PI) * 0.5) / PI;\n        float y = (0.25 - length(vec)) * 4.0;\n        float inverseX = abs(vec.x);\n        \n        if (y > 0.0) {\n            float rounding = 0.1;\n            vec2 uv2 = vec2(x,y);\n            uv2 *= vec2(boxCount, verticalStretch);\n            uv2.x = fract(uv2.x);\n            if (uv2.y < height) {\n                uv2.y = fract(uv2.y);\n            }\n            \n            float time = fract(iTime * timeMul);\n            \n            float y = min(time * 2.0, 1.0) / 2.0;\n            float x = max(time * 2.0 - 1.0, 0.0) / 2.0;\n            \n            float sdf1 = sdfRoundedBox(uv2, vec2(0.25 + x, 0.25 + y), vec2(0.5), rounding);\n            float sdf2 = sdfRoundedBox(uv2, vec2(0.75 - x, 0.75 - y), vec2(0.5), rounding);\n            \n            if (sdf1 <= rounding) {\n                "
         + var1
         + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(rounding * blur, rounding, sdf1));\n                "
         + var1
         + " = linear_fog("
         + var1
         + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n            if (sdf2 <= rounding) {\n                "
         + var1
         + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(rounding * blur, rounding, sdf2));\n                "
         + var1
         + " = linear_fog("
         + var1
         + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n        }\n    }\n    if (bandanaFX) {\n        vec2 uv = outTexCoord;\n        \n        float dif = min(0.6, uv.y);\n        float units = min(floor(dif / 0.15), 3.0);\n        \n        vec2 mid = vec2(0.5, 0.075 + units * 0.15);\n        vec2 dimensions = vec2(1.0 / 3.0, 0.15);\n        float halfHeight = dimensions.y / 2.0;\n        float bot = mid.y - halfHeight;\n        float right = mid.x + dimensions.x / 2.0;\n        \n        float sdf = sdfRoundedBox(uv, mid, dimensions, 0.0);\n        \n        if (sdf <= 0.0) {\n            float yDif = (halfHeight - abs(mid.y - uv.y)) / halfHeight;\n            float xDif = (right - uv.x) / dimensions.x;\n            \n            vec2 uv2 = vec2(xDif, yDif);\n            \n            uv2 *= vec2(bandanaBoxCount, bandanaVerticalStretch);\n            uv2.x = fract(uv2.x);\n            if (uv2.y < bandanaHeight) {\n                uv2.y = fract(uv2.y);\n            }\n            \n            float time = fract(iTime * bandanaTimeMul);\n            \n            float y = min(time * 2.0, 1.0) / 2.0;\n            float x = max(time * 2.0 - 1.0, 0.0) / 2.0;\n            \n            float sdf1 = sdfRoundedBox(uv2, vec2(0.25 + x, 0.25 + y), vec2(0.5), bandanaRounding);\n            float sdf2 = sdfRoundedBox(uv2, vec2(0.75 - x, 0.75 - y), vec2(0.5), bandanaRounding);\n            \n            if (sdf1 <= bandanaRounding) {\n                "
         + var1
         + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(bandanaRounding * bandanaBlur, bandanaRounding, sdf1));\n                "
         + var1
         + " = linear_fog("
         + var1
         + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n            if (sdf2 <= bandanaRounding) {\n                "
         + var1
         + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(bandanaRounding * bandanaBlur, bandanaRounding, sdf2));\n                "
         + var1
         + " = linear_fog("
         + var1
         + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n        }\n    }\n";
   }

   private static String C(boolean var0) {
      return "#version 150"
         + (var0 ? " compatibility\n" : "\n")
         + "\nin vec3 position;\nin vec3 normal;\nin vec2 texCoord;\n\nout vec3 outNormal;\nout vec2 outTexCoord;\nout float vertexDistance;\nout vec4 chroma;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform float time;\nuniform float saturation;\nuniform vec3 entityPosition;\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\nvec3 rgb2hsv(vec3 c)\n{\n    vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);\n    vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));\n    vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));\n\n    float d = q.x - min(q.w, q.y);\n    float e = 1.0e-10;\n    return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);\n}\n\nvoid main()\n{\n    outNormal = normal;\n    outTexCoord = texCoord;\n    vec3 srcPosition = position;\n"
         + (
            var0
               ? "    vec4 vertexVec = gl_ModelViewMatrix * vec4(position, 1.0);\n    vertexDistance = length((gl_ModelViewMatrix * vec4(position, 1.0)).xyz);\n    gl_Position = gl_ProjectionMatrix * gl_ModelViewMatrix * vec4(position.x, position.y, position.z, 1.0);\n"
               : "    vec4 vertexVec = modelViewMatrix * vec4(position, 1.0);\n    vertexDistance = length((modelViewMatrix * vec4(position, 1.0)).xyz);\n    gl_Position = projectionMatrix * modelViewMatrix * vec4(position.x, position.y, position.z, 1.0);\n"
         )
         + "    if (saturation != -1.0) {\n        float distance = length(entityPosition - srcPosition);\n        float red = mod(srcPosition.x, 8.0) / 8.0;\n        float green = mod(srcPosition.y, 8.0) / 8.0;\n        float blue = mod(srcPosition.z, 8.0) / 8.0;\n        if (srcPosition.x > 8) {\n            red = 1 - red;        }\n        if (srcPosition.y > 8) {\n            green = 1 - green;        }\n        if (srcPosition.z > 8) {\n            blue = 1 - blue;        }\n        vec3 hsv = rgb2hsv(vec3(red, green, blue));\n        hsv.x = mod(hsv.x + time, 1.0);\n        hsv.y = saturation;\n        hsv.z = min(1.0, distance);\n        vec3 rgb = hsv2rgb(hsv);\n        chroma = vec4(rgb, 1.0);\n    } else {        chroma = vec4(1.0, 1.0, 1.0, 1.0);\n    }\n}\n";
   }

   private static String D(boolean var0) {
      return "#version 150"
         + (var0 ? " compatibility\n" : "\n")
         + "\n#define MINECRAFT_LIGHT_POWER   (0.2)\n#define MINECRAFT_AMBIENT_LIGHT (0.8)\n\nin vec3 outNormal;\nin vec2 outTexCoord;\nin float vertexDistance;\nin vec4 chroma;\n\nout vec4 fragColor;\n\nuniform sampler2D textureSampler;\nuniform sampler2D lightSampler;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform ivec2 lightMapCoords;\nuniform bool enchantOverlay;\nuniform vec2 enchantOffsets;\nuniform vec4 enchantColor;\nuniform bool previewMode;\nuniform bool colorize;\nuniform vec4 color;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\n"
         + buQ()
         + "\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\nvec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {\n    return texture(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main() {\n"
         + hl(false)
         + "    vec4 c = enchantOverlay ? texture(textureSampler, (outTexCoord + enchantOffsets)) : texture(textureSampler, outTexCoord);\n    \n    if (c.a < 0.00390625) {\n        discard;\n    }\n    \n    if (enchantOverlay) {\n        vec4 color = c * enchantColor;\n        fragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    } else {\n        if (colorize) {\n            c *= color;\n        }\n    \n        if (!previewMode) {\n            vec4 lightMapColor = minecraft_sample_lightmap(lightSampler, lightMapCoords);\n            vec4 color = lightMapColor * minecraft_mix_light(lightDirection0, lightDirection1, outNormal, c);\n            fragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n        } else {\n            fragColor = minecraft_mix_light(vec3(-1, -1, -1), vec3(1, -1, 1), outNormal, c);\n        }\n    }\n    if (colorize) {\n       fragColor = fragColor * chroma;\n    }\n}";
   }

   private static OP buR() {
      if (!cvh) {
         cvg = new OP(buS(), buT(), false);
         int var0 = cvg.getProgram();
         if (var0 != -1) {
            cvg.enable();
            cvg.dp("texture");
            cvg.dp("lightMap");
            cvg.dp("shieldFX");
            cvg.dp("bandanaFX");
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
         + buQ()
         + "\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n    \n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\nvoid main() {\n"
         + hl(true)
         + "    vec4 color = texture2D(texture, outTexCoord) * colorModulator * texture2D(lightMap, (lightCoord + vec2(8.0)) / 256.0);\n    gl_FragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n}\n";
   }

   private boolean isLoaded() {
      return this.cvC != null;
   }

   static {
      cvA.execute(new aDD());
   }
}
