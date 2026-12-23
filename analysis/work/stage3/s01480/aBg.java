package net.badlion.a;
import mc.*;

public final class aBg {
   public static String C(boolean var0) {
      return var0 ? bpK() : bpI();
   }

   public static String D(boolean var0) {
      return var0 ? bpL() : bpJ();
   }

   public static String bpI() {
      return "#version 120\n"
         + aNB.bHi()
         + "\nvarying vec4 vertexColor;\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform sampler2D lightTexture;\nuniform vec2 lightCoords;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform vec4 colorModulator;\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\n"
         + (db.getInstance().fr().is1_17AndUp() ? "\n" : "uniform float fogDensity;\nuniform int fogType;\n")
         + "\n"
         + (db.getInstance().fr().is1_17AndUp() ? aNB.bHc() : aNB.bHb())
         + "\n"
         + aNB.bHf()
         + "\n"
         + aNB.bHe()
         + "\nvoid main() {\n\tgl_Position = projectionMatrix * modelViewMatrix * vec4(gl_Vertex.xyz, 1.0);\n   float vertexDistance = length((modelViewMatrix * vec4(gl_Vertex.xyz, 1.0)).xyz);\n\tvec4 color = "
         + c("lightDirection0", "lightDirection1", "gl_NormalMatrix * gl_Normal", "gl_Color")
         + "\tvec4 lightColor = texture2D(lightTexture, (lightCoords + vec2(8.0)) / 256.0);\n\tcolor = vec4(colorModulator.rgb * colorModulator.a + color.rgb * (1 - colorModulator.a), color.a);\n\tvertexColor = color * lightColor;\n"
         + (
            db.getInstance().fr().is1_17AndUp()
               ? " vertexColor = " + aNB.ao("vertexColor", "vertexDistance")
               : "  vertexColor = " + aNB.an("vertexColor", "vertexDistance")
         )
         + "}";
   }

   public static String bpJ() {
      return "#version 120\nvarying vec4 vertexColor;\nvoid main() {\n\tgl_FragColor = vertexColor;\n}";
   }

   public static String bpK() {
      return "#version 150 "
         + (db.getInstance().fr().is1_17AndUp() ? "" : "compatibility")
         + "\n"
         + aNB.bHi()
         + "\nin vec3 position;\nin vec4 color;\nin vec4 normal;\nout vec4 vertexColor;\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform sampler2D lightTexture;\nuniform vec2 lightCoords;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform vec4 colorModulator;\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\n"
         + (db.getInstance().fr().is1_17AndUp() ? "\n" : "uniform float fogDensity;\nuniform int fogType;\n")
         + "\n"
         + (db.getInstance().fr().is1_17AndUp() ? aNB.bHc() : aNB.bHb())
         + "\n"
         + aNB.bHf()
         + "\n"
         + (db.getInstance().fr().is1_17AndUp() ? "" : aNB.bHe() + "\n")
         + "void main() {\n\tgl_Position = projectionMatrix * modelViewMatrix * vec4(position.xyz, 1.0);\n   float vertexDistance = length((modelViewMatrix * vec4(position.xyz, 1.0)).xyz);\n\tvec4 color = "
         + c("lightDirection0", "lightDirection1", "normalize(transpose(inverse(mat3(modelViewMatrix))) * normal.xyz)", "color")
         + "\tvec4 lightColor = texelFetch(lightTexture, ivec2(lightCoords / 16.0), 0);\n\tcolor = vec4(colorModulator.rgb * colorModulator.a + color.rgb * (1 - colorModulator.a), color.a);\n\tvertexColor = color * lightColor;\n"
         + (
            db.getInstance().fr().is1_17AndUp()
               ? " vertexColor = " + aNB.ao("vertexColor", "vertexDistance")
               : "  vertexColor = " + aNB.an("vertexColor", "vertexDistance")
         )
         + "}";
   }

   public static String bpL() {
      return "#version 150\nin vec4 vertexColor;\nout vec4 fragColor;\nvoid main() {\n\tfragColor = vertexColor;\n}";
   }

   private static String c(String var0, String var1, String var2, String var3) {
      return db.getInstance().fr().is1_17AndUp() ? aNB.d(var0, var1, var2, var3) : aNB.aq(var2, var3);
   }
}
