package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

public class PB {
   private final OP Vx = this.SH();
   private int resolution;
   private int aFL;
   private int aFM;
   private int aFN;
   private int aFO;
   private OQ VE;

   public PB() {
      if (this.Vx.getProgram() != -1) {
         this.VE = new OQ();
         this.SJ();
      }
   }

   public void a(int var1, int var2, float var3, aCN var4) {
      int var5 = db.minecraft.UH();
      int var6 = db.minecraft.UI();
      this.Vx.enable();
      GL11.glBindTexture(3553, var1);
      GL13.glActiveTexture(33989);
      GL11.glBindTexture(3553, var2);
      GL13.glActiveTexture(33984);
      GL20.glUniform2f(this.resolution, var5, var6);
      GL20.glUniform1i(this.aFL, 0);
      GL20.glUniform1i(this.aFM, 5);
      GL20.glUniform1f(this.aFN, var3);
      GL20.glUniform4f(this.aFO, var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha());
      db.iW.aej();
      db.iW.adZ();
      db.iW.o(770, 771, 770, 771);
      db.iW.adT();
      this.VE.RH();
      this.Vx.disable();
   }

   private void SJ() {
      this.Vx.enable();
      this.resolution = GL20.glGetUniformLocation(this.Vx.getProgram(), "resolution");
      this.aFL = GL20.glGetUniformLocation(this.Vx.getProgram(), "texture0");
      this.aFM = GL20.glGetUniformLocation(this.Vx.getProgram(), "texture1");
      this.aFN = GL20.glGetUniformLocation(this.Vx.getProgram(), "combine");
      this.aFO = GL20.glGetUniformLocation(this.Vx.getProgram(), "glowColor");
      this.Vx.disable();
   }

   private OP SH() {
      return aKq.bDU()
         ? new OP(
            "#version 120\n\nattribute vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}",
            "#version 120\n\nuniform vec2 resolution;\nuniform sampler2D texture0;\nuniform sampler2D texture1;\nuniform float combine;\nuniform vec4 glowColor;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 texture0Color = texture2D(texture0, uv);\n    vec4 texture1Color = texture2D(texture1, uv);\n    if (glowColor.a == 1.0)\n    {\n        gl_FragColor = texture0Color + texture1Color * combine * glowColor;\n    }\n    else\n    {\n        gl_FragColor = texture0Color + texture1Color * combine;\n    }\n}",
            false
         )
         : new OP(
            "#version 150\n\nin vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}",
            "#version 150\n\nout vec4 FragColor;\n\nuniform vec2 resolution;\nuniform sampler2D texture0;\nuniform sampler2D texture1;\nuniform float combine;\nuniform vec4 glowColor;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 texture0Color = texture(texture0, uv);\n    vec4 texture1Color = texture(texture1, uv);\n    if (glowColor.a == 1.0)\n    {\n        FragColor = texture0Color + texture1Color * combine * glowColor;\n    }\n    else\n    {\n        FragColor = texture0Color + texture1Color * combine;\n    }\n}",
            false
         );
   }
}
