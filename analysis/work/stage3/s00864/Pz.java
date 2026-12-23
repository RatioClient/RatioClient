package net.badlion.a;
import mc.*;

import org.joml.Vector2f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class Pz {
   private Nd aFI;
   private OP Vx = this.SH();
   private int resolution;
   private int alI;
   private int Vy;
   private int direction;
   private float aFJ;
   private OQ VE;

   public Pz(float var1, Vector2f var2) {
      if (this.Vx.getProgram() != -1) {
         this.resolution = GL20.glGetUniformLocation(this.Vx.getProgram(), "resolution");
         this.alI = GL20.glGetUniformLocation(this.Vx.getProgram(), "image");
         this.Vy = GL20.glGetUniformLocation(this.Vx.getProgram(), "radius");
         this.direction = GL20.glGetUniformLocation(this.Vx.getProgram(), "direction");
         int var3 = (int)(db.minecraft.UH() / var1);
         int var4 = (int)(db.minecraft.UI() / var1);
         this.aFI = db.jm.a(var3, var4, new PA(this));
         Nf.at(Nf.GL_FRAMEBUFFER, 0);
         this.Vx.enable();
         GL20.glUniform2f(this.resolution, var3, var4);
         GL20.glUniform1i(this.alI, 0);
         GL20.glUniform1f(this.Vy, 1.0F);
         GL20.glUniform2f(this.direction, var2.x, var2.y);
         this.Vx.disable();
         this.aFJ = var1;
         this.VE = new OQ();
      }
   }

   public void d(int var1, float var2) {
      this.Vx.enable();
      int var3 = (int)(db.minecraft.UH() / this.aFJ);
      int var4 = (int)(db.minecraft.UI() / this.aFJ);
      if (this.aFI.getWidth() != var3 || this.aFI.getHeight() != var4) {
         this.aFI.as(var3, var4);
         GL20.glUniform2f(this.resolution, var3, var4);
      }

      db.iW.aej();
      db.iW.adZ();
      db.iW.o(770, 771, 770, 771);
      db.iW.adT();
      Nf.at(Nf.GL_FRAMEBUFFER, this.aFI.getId());
      GL11.glViewport(0, 0, this.aFI.getWidth(), this.aFI.getHeight());
      GL11.glClear(16384);
      db.iW.cw(var1);
      GL20.glUniform1f(this.Vy, var2);
      this.VE.RH();
      this.Vx.disable();
   }

   public void bR(float var1) {
      this.aFJ = var1;
   }

   public int SI() {
      return this.aFI.cd(0).getId();
   }

   private OP SH() {
      return aKq.bDU()
         ? new OP(
            "#version 120\n\nattribute vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}",
            "#version 120\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\nuniform sampler2D image;\n\nfloat gaussian(float x, float sigma) {\n    return 0.39894 * exp(-0.5 * x * x / (sigma * sigma)) / sigma;\n}\n\nvoid main() {\n    vec2 uv = gl_FragCoord.xy / resolution;\n    vec2 pixelSize = direction / resolution;\n    float sigma = radius * 0.5;\n    vec3 sum = vec3(0.0);\n    vec3 accumulation = vec3(0.0);\n    for (float i = -radius; i <= radius; i++){\n        float weight = gaussian(i, sigma);\n        accumulation += texture2D(image, uv + pixelSize * i).xyz * weight;\n        sum += weight;\n    }\n    vec3 color = accumulation / sum;\n    gl_FragColor = vec4(color, 1.0);\n}",
            false
         )
         : new OP(
            "#version 150\n\nin vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}",
            "#version 150\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\nuniform sampler2D image;\n\nout vec4 FragColor;\n\nfloat gaussian(float x, float sigma) {\n    return 0.39894 * exp(-0.5 * x * x / (sigma * sigma)) / sigma;\n}\n\nvoid main() {\n    vec2 uv = gl_FragCoord.xy / resolution;\n    vec2 pixelSize = direction / resolution;\n    float sigma = radius * 0.5;\n    vec3 sum = vec3(0.0);\n    vec3 accumulation = vec3(0.0);\n    for (float i = -radius; i <= radius; i++){\n        float weight = gaussian(i, sigma);\n        accumulation += texture(image, uv + pixelSize * i).xyz * weight;\n        sum += weight;\n    }\n    vec3 color = accumulation / sum;\n    FragColor = vec4(color, 1.0);\n}",
            false
         );
   }
}
