package net.badlion.a;
import mc.*;

import java.util.Collections;
import org.lwjgl.opengl.GL20;

public class awr {
   private static OP Vx;

   private static String bkg() {
      return "#version "
         + aNB.VERSION
         + "\n\n"
         + aNB.cHc
         + "vec2 pos;\n\n"
         + aNB.cTl
         + "vec2 uv;\n\nvoid main() {\n\tgl_Position = vec4(pos.x, pos.y, 0.0, 1.0);\n\tuv = (pos + 1.0) / 2.0;\n}\n";
   }

   private static String bkh() {
      return "#version "
         + aNB.VERSION
         + "\n\nuniform sampler2D accumulationTexture;\nuniform sampler2D entityTexture;\nuniform float dim;\n\n"
         + (aNB.cTj ? "out vec4 fragColor;\n" : "")
         + aNB.cTk
         + "vec2 uv;\n\nvoid main() {\n\tvec4 accumulationColor = "
         + aNB.anw
         + "(accumulationTexture, uv);\n\tvec4 entityColor = "
         + aNB.anw
         + "(entityTexture, uv);\n\tif (entityColor.a > 0.0) {\n"
         + (aNB.cTj ? "fragColor" : "gl_FragColor")
         + " = vec4(entityColor.rgb, 1.0);\n\t} else {\n"
         + (aNB.cTj ? "fragColor" : "gl_FragColor")
         + " = vec4(accumulationColor.rgb, accumulationColor.a * dim);\n\t}\n}\n";
   }

   public static OP bki() {
      if (Vx == null) {
         OP var0 = new OP(bkg(), bkh(), Collections.singletonList("pos"));
         var0.dp("accumulationTexture");
         var0.dp("entityTexture");
         var0.dp("dim");
         var0.enable();
         GL20.glUniform1i(var0.dq("accumulationTexture"), 5);
         GL20.glUniform1i(var0.dq("entityTexture"), 6);
         var0.disable();
         Vx = var0;
      }

      return Vx;
   }
}
