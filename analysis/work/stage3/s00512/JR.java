package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public class JR extends JN {
   private Nd lC;

   public JR() {
      super(
         JN.anq
            + "\n"
            + JN.anu
            + "\n"
            + JN.ant
            + "vec2 fragmentUv;\nuniform sampler2D image;\nvoid main()\n{\n    vec4 col = "
            + JN.anw
            + "(image, fragmentUv);\n    if (col.a <= 0.2) {\n        discard;\n    }\n    float lum = dot(col.rgb, vec3(0.2126, 0.7152, 0.0722));\n    "
            + JN.anv
            + " = vec4(vec3(lum), col.a);\n}\n"
      );
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      if (!this.JZ()) {
         int var5 = db.minecraft.UI();
         int var6 = db.minecraft.UH();
         this.am((int)var3, (int)var4);
         Nf.at(Nf.GL_READ_FRAMEBUFFER, db.minecraft.Vv().getId());
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.lC.getId());
         GL11.glClear(16640);
         Nf.b(0, 0, var6, var5, 0, 0, var6, var5, 16384, 9729);
         Nf.b((int)var1, (int)(var5 - (var2 + var4)), (int)(var1 + var3), (int)(var5 - var2), 0, (int)var4, (int)var3, 0, 16384, 9729);
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, db.minecraft.Vv().getId());
         db.iW.cw(this.lC.cd(0).getId());
         super.r(var1, var2, var3, var4);
      }
   }

   private void am(int var1, int var2) {
      if (this.lC == null || this.lC.getWidth() != var1 || this.lC.getHeight() != var2) {
         if (this.lC != null) {
            db.jm.c(this.lC);
         }

         JS var3 = new JS(this);
         this.lC = db.jm.a(var1, var2, var3);
      }
   }

   @Override
   protected void JW() {
      this.a(new Po("image"));
   }

   @Override
   protected void updateUniforms() {
      this.<Integer>dr("image").r(0);
   }

   private boolean JZ() {
      return !db.minecraft.Vv().isEnabled() || !Nf.isSupported();
   }
}
