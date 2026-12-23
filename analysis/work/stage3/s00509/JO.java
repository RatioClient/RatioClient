package net.badlion.a;
import mc.*;

import org.joml.Vector2f;

public class JO extends JN {
   private static final String anb = JN.anq
      + "\n"
      + JN.anu
      + "\n"
      + JN.ant
      + "vec2 fragmentUv;\nuniform sampler2D image;\nuniform vec2 iResolution;\nuniform vec2 direction;vec4 blur(vec2 uv) {\n  vec4 color = vec4(0.0);\n  vec2 off1 = vec2(1.411764705882353) * direction;\n  vec2 off2 = vec2(3.2941176470588234) * direction;\n  vec2 off3 = vec2(5.176470588235294) * direction;\n  color += "
      + JN.anw
      + " (image, uv) * 0.1964825501511404;\n  color += "
      + JN.anw
      + " (image, uv + (off1 / iResolution)) * 0.2969069646728344;\n  color += "
      + JN.anw
      + " (image, uv - (off1 / iResolution)) * 0.2969069646728344;\n  color += "
      + JN.anw
      + " (image, uv + (off2 / iResolution)) * 0.09447039785044732;\n  color += "
      + JN.anw
      + " (image, uv - (off2 / iResolution)) * 0.09447039785044732;\n  color += "
      + JN.anw
      + " (image, uv + (off3 / iResolution)) * 0.010381362401148057;\n  color += "
      + JN.anw
      + " (image, uv - (off3 / iResolution)) * 0.010381362401148057;\n  return color;\n}\nvoid main() {\n"
      + JN.anv
      + " = blur(fragmentUv);\n}\n";
   private Nd anG;
   private Nd anH;

   public JO() {
      super(anb);
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      if (this.isSupported()) {
         this.al((int)var3, (int)var4);
         int var5 = db.minecraft.Vv().getId();
         int var6 = db.minecraft.UI();
         Nd var7 = this.anG;
         Nd var8 = this.anH;
         Nf.at(Nf.GL_READ_FRAMEBUFFER, var5);
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, var8.getId());
         Nf.b((int)var1, (int)(var6 - (var2 + var4)), (int)(var1 + var3), (int)(var6 - var2), 0, 0, (int)var3, (int)var4, 16384, 9729);
         int var9 = var8.cd(0).getId();
         byte var10 = 8;
         Pk var11 = this.dr("direction");

         for (int var12 = 0; var12 < var10; var12++) {
            this.enable();
            int var13 = var10 - var12 - 1;
            Nf.at(Nf.GL_FRAMEBUFFER, var7.getId());
            if (var12 == 0) {
               db.iW.cw(var9);
            } else {
               db.iW.cw(var8.cd(0).getId());
            }

            var11.r(var12 % 2 == 0 ? new Vector2f(var13, 0.0F) : new Vector2f(0.0F, var13));
            super.r(var1, var2, var3, var4);
            Nd var14 = var7;
            var7 = var8;
            var8 = var14;
         }

         Nf.at(Nf.GL_FRAMEBUFFER, var5);
         db.iW.cw(var7.cd(0).getId());
         this.enable();
         var11.r(new Vector2f(0.0F, 0.0F));
         super.r(var1, var2, var3, var4);
      }
   }

   private void al(int var1, int var2) {
      if (this.anG == null || this.anG.getWidth() != var1 || this.anG.getHeight() != var2) {
         if (this.anG != null) {
            this.anG.Qd();
            this.anH.Qd();
            db.jm.c(this.anG);
            db.jm.c(this.anH);
         }

         JP var3 = new JP(this);
         this.anG = db.jm.a(var1, var2, var3);
         this.anH = db.jm.a(var1, var2, var3);
      }
   }

   @Override
   protected void updateUniforms() {
      this.<Integer>dr("image").r(0);
   }

   @Override
   protected void JW() {
      this.a(new Pt("direction"));
      this.a(new Po("image"));
   }

   @Override
   public void destroy() {
      super.destroy();
      if (this.anG != null) {
         db.jm.c(this.anG);
         this.anG = null;
      }

      if (this.anH != null) {
         db.jm.c(this.anH);
         this.anH = null;
      }
   }

   private boolean isSupported() {
      return Nf.isSupported();
   }
}
