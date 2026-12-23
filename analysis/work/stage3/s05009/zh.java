package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class zh {
   private Integer Vw;
   private Nd lC;
   private OP Vx;
   private int resolution;
   private int Vy;
   private int direction;
   private boolean Vz = false;
   private boolean VA = false;
   private int VB = -1;
   private int VC = -1;
   private int VD = -1;
   private OQ VE;

   public zh() {
      this(null);
   }

   public zh(Integer var1) {
      this.Vw = var1;
      if (aKq.bDS() || aKq.bDT()) {
         this.Vx = this.AF();
         if (this.Vx.getProgram() == -1) {
            return;
         }

         this.Vz = true;
         this.resolution = GL20.glGetUniformLocation(this.Vx.getProgram(), "resolution");
         int var2 = GL20.glGetUniformLocation(this.Vx.getProgram(), "image");
         this.Vy = GL20.glGetUniformLocation(this.Vx.getProgram(), "radius");
         this.direction = GL20.glGetUniformLocation(this.Vx.getProgram(), "direction");
         this.Vx.enable();
         GL20.glUniform1i(var2, 0);
         this.Vx.disable();
         this.VA = db.iW.aeA() || db.iW.aeH();
         if (this.VA) {
            this.lC = db.jm.ax(db.minecraft.UH(), db.minecraft.UI());
            if (db.getInstance().fr().is1_17AndUp()) {
               this.VE = new OQ();
            }
         }
      }
   }

   public void an(float var1) {
      if (this.Vz && this.VA) {
         int var2 = db.minecraft.UH();
         int var3 = db.minecraft.UI();
         if (this.lC.getWidth() != var2 || this.lC.getHeight() != var3) {
            this.lC.as(var2, var3);
         }

         this.Vx.enable();
         db.iW.aej();
         db.iW.adZ();
         db.iW.o(770, 771, 770, 771);
         db.iW.adT();
         GL20.glUniform2f(this.resolution, var2, var3);
         GL20.glUniform2f(this.resolution, var2, var3);
         GL20.glUniform1f(this.Vy, var1);

         for (int var4 = 0; var4 < 2; var4++) {
            this.aF(Nf.GL_READ_FRAMEBUFFER);
            db.jm.aA(Nf.GL_DRAW_FRAMEBUFFER, this.lC.getId());
            GL11.glClear(16640);
            db.jm.b(0, 0, var2, var3, 0, 0, var2, var3, 16384, 9728);
            this.aF(Nf.GL_DRAW_FRAMEBUFFER);
            GL20.glUniform2f(this.direction, 1 - var4, var4);
            db.iW.aes();
            db.iW.cw(this.lC.cd(0).getId());
            this.AE();
            db.iW.aet();
         }

         this.Vx.disable();
      }
   }

   public void a(float var1, int var2, int var3, int var4, int var5) {
      if (this.Vz) {
         int var6 = db.minecraft.UH();
         int var7 = db.minecraft.UI();
         if (this.VC == var6 && this.VD == var7 && this.VB != -1) {
            db.iW.cw(this.VB);
         } else {
            if (this.VB != -1) {
               GL11.glDeleteTextures(this.VB);
            }

            this.VB = GL11.glGenTextures();
            this.VC = var6;
            this.VD = var7;
            db.iW.cw(this.VB);
            GL11.glTexImage2D(3553, 0, 32856, var6, var7, 0, 6408, 5121, (ByteBuffer)null);
            GL11.glTexParameteri(3553, 10241, 9728);
            GL11.glTexParameteri(3553, 10240, 9728);
            GL11.glTexParameteri(3553, 10242, 33071);
            GL11.glTexParameteri(3553, 10243, 33071);
         }

         db.iW.aej();
         db.iW.adZ();
         db.iW.o(770, 771, 770, 771);
         db.iW.adT();
         GL11.glCopyTexImage2D(3553, 0, 6408, 0, 0, var6, var7, 0);
         GL11.glClear(256);
         net.badlion.clientcommon.util.cc.V(var2, var3, var4, var5);
         this.Vx.enable();
         GL20.glUniform2f(this.resolution, var6, var7);
         GL20.glUniform1f(this.Vy, var1);

         for (int var8 = 0; var8 < 2; var8++) {
            GL20.glUniform2f(this.direction, 1 - var8, var8);
            db.iW.cw(this.VB);
            this.AE();
            GL11.glCopyTexImage2D(3553, 0, 6408, 0, 0, var6, var7, 0);
         }

         this.Vx.disable();
         net.badlion.clientcommon.util.cc.bCY();
         db.iW.cw(0);
      }
   }

   private void aF(int var1) {
      int var2 = db.minecraft.Vv().getId();
      if (WF.aic() && db.getInstance().fr().is1_8AndUp() && !db.getInstance().fr().is1_14AndUp()) {
         var2 = 0;
      }

      db.jm.aA(var1, this.Vw == null ? var2 : this.Vw);
   }

   public void b(int var1, int var2, int var3, int var4, int var5) {
      if (this.Vz && var1 != -1 && !WF.aic()) {
         db.jm.aA(Nf.GL_READ_FRAMEBUFFER, var1);
         this.aF(Nf.GL_DRAW_FRAMEBUFFER);
         GL11.glClear(16640);
         db.jm.b(var2, var3, var2 + var4, var3 + var5, var2, var3, var2 + var4, var3 + var5, 16384, 9728);
         db.jm.aA(Nf.GL_FRAMEBUFFER, var1);
      }
   }

   public void c(int var1, int var2, int var3, int var4, int var5) {
      if (this.Vz && var1 != -1 && !WF.aic()) {
         this.aF(Nf.GL_READ_FRAMEBUFFER);
         db.jm.aA(Nf.GL_DRAW_FRAMEBUFFER, var1);
         db.jm.b(var2, var3, var2 + var4, var3 + var5, var2, var3, var2 + var4, var3 + var5, 16384, 9728);
         db.jm.aA(Nf.GL_FRAMEBUFFER, var1);
      }
   }

   public void j(int var1, int var2) {
      this.lC.as(var1, var2);
   }

   public boolean AD() {
      return this.Vz && this.VA;
   }

   public void f(Integer var1) {
      this.Vw = var1;
   }

   private void AE() {
      if (this.VE != null) {
         this.VE.RH();
      } else {
         Wf var1 = db.ja;
         var1.a(7, Wf.a.POSITION);
         var1.A(-1.0, 1.0, 0.0).endVertex();
         var1.A(1.0, 1.0, 0.0).endVertex();
         var1.A(1.0, -1.0, 0.0).endVertex();
         var1.A(-1.0, -1.0, 0.0).endVertex();
         var1.RH();
      }
   }

   private OP AF() {
      return aKq.bDU()
         ? new OP(
            "#version 120\n\nattribute vec3 position;\n\nvarying vec2 blurTextureCoords[11];\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n    vec2 centerTextureCoords = position.xy * 0.5 + 0.5;\n\n    float pixelSizeX = (1.0 / resolution.x) * direction.x;\n    float pixelSizeY = (1.0 / resolution.y) * direction.y;\n\n    for (int i=-5; i<=5; i++){\n        vec2 texCoord = centerTextureCoords + vec2(pixelSizeX * i * radius, pixelSizeY * i * radius);\n        blurTextureCoords[i+5] = texCoord;\n    }\n}",
            "#version 120\n\nvarying vec2 blurTextureCoords[11];\n\nuniform sampler2D image;\n\nvoid main() {\n    vec4 color = vec4(0.0);\n    color += texture2D(image, blurTextureCoords[0]) * 0.0093;\n    color += texture2D(image, blurTextureCoords[1]) * 0.028002;\n    color += texture2D(image, blurTextureCoords[2]) * 0.065984;\n    color += texture2D(image, blurTextureCoords[3]) * 0.121703;\n    color += texture2D(image, blurTextureCoords[4]) * 0.175713;\n    color += texture2D(image, blurTextureCoords[5]) * 0.198596;\n    color += texture2D(image, blurTextureCoords[6]) * 0.175713;\n    color += texture2D(image, blurTextureCoords[7]) * 0.121703;\n    color += texture2D(image, blurTextureCoords[8]) * 0.065984;\n    color += texture2D(image, blurTextureCoords[9]) * 0.028002;\n    color += texture2D(image, blurTextureCoords[10]) * 0.0093;\n    gl_FragColor = vec4(color.rgb, 1.0);\n}",
            false
         )
         : new OP(
            "#version 150\n\nin vec3 position;\n\nout vec2 blurTextureCoords[11];\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n    vec2 centerTextureCoords = position.xy * 0.5 + 0.5;\n\n    float pixelSizeX = (1.0 / resolution.x) * direction.x;\n    float pixelSizeY = (1.0 / resolution.y) * direction.y;\n\n    for (int i=-5; i<=5; i++){\n        vec2 texCoord = centerTextureCoords + vec2(pixelSizeX * i * radius, pixelSizeY * i * radius);\n        blurTextureCoords[i+5] = texCoord;\n    }\n}",
            "#version 150\n\nin vec2 blurTextureCoords[11];\n\nout vec4 FragColor;\n\nuniform sampler2D image;\n\nvoid main() {\n    vec4 color = vec4(0.0);\n    color += texture(image, blurTextureCoords[0]) * 0.0093;\n    color += texture(image, blurTextureCoords[1]) * 0.028002;\n    color += texture(image, blurTextureCoords[2]) * 0.065984;\n    color += texture(image, blurTextureCoords[3]) * 0.121703;\n    color += texture(image, blurTextureCoords[4]) * 0.175713;\n    color += texture(image, blurTextureCoords[5]) * 0.198596;\n    color += texture(image, blurTextureCoords[6]) * 0.175713;\n    color += texture(image, blurTextureCoords[7]) * 0.121703;\n    color += texture(image, blurTextureCoords[8]) * 0.065984;\n    color += texture(image, blurTextureCoords[9]) * 0.028002;\n    color += texture(image, blurTextureCoords[10]) * 0.0093;\n    FragColor = vec4(color.rgb, 1.0);\n}",
            false
         );
   }
}
