package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL20;

public class aHr {
   private static boolean cvf;
   public static OP dS;
   public static int amQ;
   public static int crd;
   public static int cwD;
   public static int cvi;
   public static int cvj;
   public static int crf;
   public static int crg;
   public static int cvk;
   public static int cvl;
   public static int cvp;
   public static int color;
   public static int cAC;
   public static int time;
   public static int cvq;
   public static final net.badlion.clientcommon.util.aK cAD = new net.badlion.clientcommon.util.aK();
   private final int cAf;
   private final int cAE;
   private final List<aHr.a> cAF;
   private final List<aHr.b> cAG;

   public aHr(int var1, int var2, List<aHr.a> var3, List<aHr.b> var4) {
      this.cAf = var1;
      this.cAE = var2;
      this.cAF = var3;
      this.cAG = var4;
   }

   public static boolean buN() {
      if (!cvf && db.iW.aeC()) {
         dS = new OP(getVertexShader(), getFragmentShader(), false, false);
         if (dS.getProgram() == -1) {
            dS = null;
         } else {
            GL20.glBindAttribLocation(dS.getProgram(), 0, "position");
            GL20.glBindAttribLocation(dS.getProgram(), 1, "normal");
            GL20.glBindAttribLocation(dS.getProgram(), 2, "texCoord");
            GL20.glBindAttribLocation(dS.getProgram(), 3, "weightValues1");
            GL20.glBindAttribLocation(dS.getProgram(), 4, "weightValues2");
            GL20.glBindAttribLocation(dS.getProgram(), 5, "jointIndexes1");
            GL20.glBindAttribLocation(dS.getProgram(), 6, "jointIndexes2");
            dS.RE();
            if (dS.getProgram() == -1) {
               dS = null;
            } else {
               dS.enable();
               int var0 = dS.getProgram();
               amQ = GL20.glGetUniformLocation(var0, "projectionMatrix");
               crd = GL20.glGetUniformLocation(var0, "modelViewMatrix");
               cwD = GL20.glGetUniformLocation(var0, "textureMatrix");
               cvi = GL20.glGetUniformLocation(var0, "textureSampler");
               cvj = GL20.glGetUniformLocation(var0, "lightSampler");
               crf = GL20.glGetUniformLocation(var0, "lightDirection0");
               crg = GL20.glGetUniformLocation(var0, "lightDirection1");
               cvk = GL20.glGetUniformLocation(var0, "lightMapCoords");
               cvl = GL20.glGetUniformLocation(var0, "previewMode");
               cvp = GL20.glGetUniformLocation(var0, "colorize");
               color = GL20.glGetUniformLocation(var0, "color");
               cAC = GL20.glGetUniformLocation(var0, "skeleton");
               time = GL20.glGetUniformLocation(var0, "time");
               cvq = GL20.glGetUniformLocation(var0, "saturation");
               dS.dp("fogStart");
               dS.dp("fogEnd");
               dS.dp("fogColor");
               if (!db.getInstance().fr().is1_17AndUp()) {
                  dS.dp("fogDensity");
                  dS.dp("fogType");
               }

               dS.disable();
            }
         }

         cvf = true;
      }

      return dS != null;
   }

   public void init() {
      for (aHr.b var2 : this.cAG) {
         var2.aM(this.cAF);
      }
   }

   public List<aHr.b> byn() {
      return this.cAG;
   }

   public static void a(aHt var0, List<aHr.a> var1) {
      List var2 = var0.byH();
      var2.clear();
      List var3 = var0.byI();
      var3.clear();
      aHr.b var4 = var0.byG();
      Vector3f var5 = net.badlion.clientcommon.util.bi.bBQ();
      Vector3f var6 = net.badlion.clientcommon.util.bi.bBQ();

      for (aHu var8 : var0.bys()) {
         aHr.d var9 = var8.cBg;
         var8.position.zero();
         var8.awk.zero();

         for (int var10 = 0; var10 < var9.cAO; var10++) {
            aHr.e var11 = var4.qp.get(var9.cAN + var10);
            aHr.a var12 = (aHr.a)var1.get(var11.cAP);
            var5.zero();
            var6.zero();
            Vector3f var13 = var11.position.rotate(var12.cAH, var5);
            var8.position.add(var12.position.add(var13, var6).mul(var11.cAQ));
         }

         var2.add(var8.position);
         var3.add(var9.cAM);
      }
   }

   public List<aHr.a> byo() {
      return this.cAF;
   }

   public boolean byp() {
      return dS != null && (!WF.aif() || db.getInstance().fr().is1_17AndUp());
   }

   public static String getVertexShader() {
      boolean var0 = !db.getInstance().fr().is1_17AndUp();
      return "#version 150"
         + (var0 ? " compatibility\n" : "\n")
         + "\nin vec3 position;\nin vec3 normal;\nin vec2 texCoord;\nin vec4 weightValues1;\nin vec4 weightValues2;\nin ivec4 jointIndexes1;\nin ivec4 jointIndexes2;\n\nout vec3 outNormal;\nout vec2 outTexCoord;\nout float vertexDistance;\nout vec4 chroma;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform mat4 textureMatrix;\nuniform mat4 skeleton[50];\nuniform float time;\nuniform float saturation;\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\n\nvoid main() {\n    outTexCoord = (textureMatrix * vec4(texCoord.x, texCoord.y, 0.0, 1.0)).xy;\n\n    vec4 resultVertex = vec4(0.0);\n    vec3 resultNormal = vec3(0.0);\n    int count = 0;\n\n    for (int i = 0; i < 4; i++) {\n        float weight = weightValues1[i];\n        if (weight > -1.0) {\n            int jointIndex = jointIndexes1[i];\n            mat4 bonetransform = skeleton[jointIndex];\n            resultVertex += bonetransform * vec4(position, 1.0) * weight;\n            resultNormal += mat3(bonetransform) * normal * weight;\n            count++;\n        } else {\n            break;\n        }\n    }\n    for (int i = 0; i < 4; i++) {\n        float weight = weightValues2[i];\n        if (weight > -1.0) {\n            int jointIndex = jointIndexes2[i];\n            mat4 bonetransform = skeleton[jointIndex];\n            resultVertex += bonetransform * vec4(position, 1.0) * weight;\n            resultNormal += mat3(bonetransform) * normal * weight;\n            count++;\n        } else {\n            break;\n        }\n    }\n    if (count == 0) {\n        resultVertex = vec4(position, 1.0);\n        resultNormal = normal;\n    }\n\n"
         + (
            var0
               ? "      vertexDistance = length((gl_ModelViewMatrix * resultVertex).xyz);\n        gl_Position = gl_ModelViewProjectionMatrix * resultVertex;\n        outNormal = resultNormal;"
               : "        vertexDistance = length((modelViewMatrix * resultVertex).xyz);\n        gl_Position = projectionMatrix * modelViewMatrix * resultVertex;\n        outNormal = resultNormal;"
         )
         + "    if (saturation != -1.0) {\n        float hue = mod(length(gl_Position) + time, 1.0);\n        chroma = vec4(hsv2rgb(vec3(hue, saturation, 1.0)), 1.0);\n     } else {       chroma = vec4(1.0, 1.0, 1.0, 1.0);\n     }\n}";
   }

   public static String getFragmentShader() {
      return "#version 150\n\n#define MINECRAFT_LIGHT_POWER   (0.2)\n#define MINECRAFT_AMBIENT_LIGHT (0.8)\n\nin vec3 outNormal;\nin vec2 outTexCoord;\nin float vertexDistance;\nin vec4 chroma;\n\nout vec4 fragColor;\n\nuniform sampler2D textureSampler;\nuniform sampler2D lightSampler;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform ivec2 lightMapCoords;\nuniform bool enchantOverlay;\nuniform vec2 enchantOffsets;\nuniform vec4 enchantColor;\nuniform bool previewMode;\nuniform bool colorize;\nuniform vec4 color;\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\n"
         + (db.getInstance().fr().is1_17AndUp() ? "\n" : "uniform float fogDensity;\nuniform int fogType;\n")
         + "\n"
         + (db.getInstance().fr().is1_17AndUp() ? aNB.bHc() : aNB.bHb())
         + "\nvec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {\n    return texture(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main()\n{\n    vec4 c = enchantOverlay ? texture(textureSampler, (outTexCoord + enchantOffsets)) : texture(textureSampler, outTexCoord);\n\n    if (c.a < 0.1) {\n        discard;\n    }\n\n    if (enchantOverlay) {\n        vec4 color = c * enchantColor;\n        fragColor = color;\n"
         + (
            db.getInstance().fr().is1_17AndUp()
               ? " fragColor = " + aNB.ao("fragColor", "vertexDistance")
               : "  fragColor = " + aNB.an("fragColor", "vertexDistance")
         )
         + "    } else {\n        if (colorize) {\n            c *= color;\n        }\n\n        if (!previewMode) {\n            vec4 lightMapColor = minecraft_sample_lightmap(lightSampler, lightMapCoords);\n            vec4 color = lightMapColor * minecraft_mix_light(lightDirection0, lightDirection1, outNormal, c);\n            fragColor = color;\n"
         + (
            db.getInstance().fr().is1_17AndUp()
               ? "  fragColor = " + aNB.ao("fragColor", "vertexDistance")
               : "  fragColor = " + aNB.an("fragColor", "vertexDistance")
         )
         + "        } else {\n            fragColor = minecraft_mix_light(vec3(-1, -1, -1), vec3(1, -1, 1), outNormal, c);\n        }\n    }\n    fragColor = fragColor * chroma;\n}";
   }

   public static class a {
      private final String pz;
      private final int cAr;
      private final Vector3f position;
      private final Quaternionf cAH;

      public a(String var1) {
         String[] var2 = var1.split("\\s+");
         this.pz = var2[1].replace("\"", "");
         this.cAr = Integer.parseInt(var2[2]);
         this.position = new Vector3f(Float.parseFloat(var2[4]), Float.parseFloat(var2[5]), Float.parseFloat(var2[6]));
         float var3 = 1.0F
            - Float.parseFloat(var2[9]) * Float.parseFloat(var2[9])
            - Float.parseFloat(var2[10]) * Float.parseFloat(var2[10])
            - Float.parseFloat(var2[11]) * Float.parseFloat(var2[11]);
         var3 = var3 < 0.0F ? 0.0F : (float)(-Math.sqrt(var3));
         this.cAH = new Quaternionf(Float.parseFloat(var2[9]), Float.parseFloat(var2[10]), Float.parseFloat(var2[11]), var3);
      }

      public Vector3f getPosition() {
         return this.position;
      }

      public Quaternionf byq() {
         return this.cAH;
      }
   }

   public static class b {
      private final String cAI;
      private final List<aHr.d> pX;
      private final List<aHr.c> cAJ;
      private final List<aHr.e> qp;
      private final List<Matrix4f> cAK = new ArrayList<>();

      public b(String var1, List<aHr.d> var2, List<aHr.c> var3, List<aHr.e> var4) {
         this.cAI = var1;
         this.pX = var2;
         this.cAJ = var3;
         this.qp = var4;
      }

      public int byr() {
         return this.pX.size();
      }

      public List<aHr.d> bys() {
         return this.pX;
      }

      public List<aHr.e> byt() {
         return this.qp;
      }

      public List<Matrix4f> byu() {
         return this.cAK;
      }

      public List<aHr.c> byv() {
         return this.cAJ;
      }

      public void aM(List<aHr.a> var1) {
         for (aHr.a var3 : var1) {
            Matrix4f var4 = new Matrix4f().translate(var3.getPosition());
            Matrix4f var5 = new Matrix4f().rotation(var3.byq());
            Matrix4f var6 = var4.mul(var5).invert();
            this.cAK.add(var6);
         }
      }
   }

   public static class c {
      private final int index;
      private final Vector3i cAL;

      public c(String var1) {
         String[] var2 = var1.split("\\s+");
         this.index = Integer.parseInt(var2[2]);
         this.cAL = new Vector3i(Integer.parseInt(var2[3]), Integer.parseInt(var2[4]), Integer.parseInt(var2[5]));
      }

      public int getIndex() {
         return this.index;
      }

      public Vector3i byw() {
         return this.cAL;
      }
   }

   public static class d {
      private final int index;
      private final Vector2f cAM;
      private final int cAN;
      private final int cAO;

      public d(String var1) {
         String[] var2 = var1.split("\\s+");
         this.index = Integer.parseInt(var2[2]);
         this.cAM = new Vector2f(Float.parseFloat(var2[4]), Float.parseFloat(var2[5]));
         this.cAN = Integer.parseInt(var2[7]);
         this.cAO = Integer.parseInt(var2[8]);
      }

      public int byx() {
         return this.cAO;
      }

      public int byy() {
         return this.cAN;
      }
   }

   public static class e {
      private final int index;
      private final int cAP;
      private final float cAQ;
      private final Vector3f position;

      public e(String var1) {
         String[] var2 = var1.split("\\s+");
         this.index = Integer.parseInt(var2[2]);
         this.cAP = Integer.parseInt(var2[3]);
         this.cAQ = Float.parseFloat(var2[4]);
         this.position = new Vector3f(Float.parseFloat(var2[6]), Float.parseFloat(var2[7]), Float.parseFloat(var2[8]));
      }

      public int byz() {
         return this.cAP;
      }

      public Vector3f getPosition() {
         return this.position;
      }

      public float byA() {
         return this.cAQ;
      }
   }
}
