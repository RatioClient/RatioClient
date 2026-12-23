package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL20;

public class Py {
   private final OP Vx = this.SH();
   private final OQ VE = new OQ();

   public Py() {
      if (this.Vx.getProgram() != -1) {
         this.Vx.dp("resolution");
         this.Vx.dp("colorTexture");
         this.Vx.dp("depthTexture");
         this.Vx.enable();
         GL20.glUniform2f(this.Vx.dq("resolution"), db.minecraft.UH(), db.minecraft.UI());
         GL20.glUniform1i(this.Vx.dq("colorTexture"), 0);
         GL20.glUniform1i(this.Vx.dq("depthTexture"), 1);
         this.Vx.disable();
      }
   }

   public void d(Nd var1) {
      int var2 = var1.cd(0).getId();
      int var3 = var1.cd(1).getId();
      this.render(var2, var3);
   }

   public void render(int var1, int var2) {
      this.Vx.enable();
      GL20.glUniform2f(this.Vx.dq("resolution"), db.minecraft.UH(), db.minecraft.UI());
      db.iW.cw(var1);
      db.iW.dh(33985);
      db.iW.cw(var2);
      db.iW.dh(33984);
      this.VE.RH();
      this.Vx.disable();
   }

   private OP SH() {
      return aKq.bDU()
         ? new OP(
            "#version 120\n\nattribute vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}",
            "#version 120\n\nuniform vec2 resolution;\nuniform sampler2D colorTexture;\nuniform sampler2D depthTexture;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 color = texture2D(colorTexture, uv);\n    if (color != vec4(0.0)) {\n        float depth = texture2D(depthTexture, uv).r;\n        gl_FragColor = color;\n        gl_FragDepth = depth;\n    } else {\n        discard;\n    }\n}",
            false
         )
         : new OP(
            "#version 150\n\nin vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}",
            "#version 150\n\nout vec4 FragColor;\n\nuniform vec2 resolution;\nuniform sampler2D colorTexture;\nuniform sampler2D depthTexture;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 color = texture(colorTexture, uv);\n    if (color != vec4(0.0)) {\n        float depth = texture(depthTexture, uv).r;\n        FragColor = color;\n        gl_FragDepth = depth;\n    } else {\n        discard;\n    }\n}",
            false
         );
   }
}
