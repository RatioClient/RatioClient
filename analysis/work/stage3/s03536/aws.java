package net.badlion.a;
import mc.*;

import java.util.Collections;
import org.lwjgl.opengl.GL20;

public class aws {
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
         + "\n\nuniform sampler2D baseTexture;\nuniform sampler2D newTexture;\n\n"
         + (aNB.cTj ? "out vec4 fragColor;\n" : "")
         + aNB.cTk
         + "vec2 uv;\n\nvoid main() {\n\tvec4 baseColor = "
         + aNB.anw
         + "(baseTexture, uv);\n\tvec4 newColor = "
         + aNB.anw
         + "(newTexture, uv);\n\tif (all(equal(baseColor, newColor))) {\n"
         + (aNB.cTj ? "fragColor" : "gl_FragColor")
         + "= vec4(0.0);\n\t} else {\n"
         + (aNB.cTj ? "fragColor" : "gl_FragColor")
         + "= newColor;\n\t}\n}\n";
   }

   public static OP bki() {
      if (Vx == null) {
         Vx = new OP(bkg(), bkh(), Collections.singletonList("pos"));
         Vx.dp("baseTexture");
         Vx.dp("newTexture");
         Vx.enable();
         GL20.glUniform1i(Vx.dq("baseTexture"), 5);
         GL20.glUniform1i(Vx.dq("newTexture"), 6);
         Vx.disable();
      }

      return Vx;
   }
}
