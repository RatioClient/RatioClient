package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class aFF extends OR implements aFD {
   private int cyI;
   private final OQ VE;

   public aFF() {
      super(getVertexShader(), getFragmentShader(), false);
      this.e(0, "vertexPos");
      this.RE();
      this.cyI = Nf.Qe();
      this.VE = new OQ();
      this.a(new Po("image"));
      this.a(new Pm("saturation"));
      this.validate();
   }

   @Override
   public void a(int var1, aFB var2) {
      this.b(var2);
      this.enable();
      this.<Integer>dr("image").r(0);
      this.<Float>dr("saturation").r(var2.Cv());
      db.iW.cw(var1);
      this.VE.RH();
      this.disable();
      this.bwh();
      var2.complete();
   }

   @Override
   public void cleanUp() {
      if (this.cyI != 0) {
         Nf.cf(this.cyI);
         this.cyI = 0;
      }
   }

   private void b(aFB var1) {
      if (this.cyI == 0) {
         this.cyI = Nf.Qe();
      }

      Nf.at(Nf.GL_FRAMEBUFFER, this.cyI);
      Nf.av(Nf.GL_COLOR_ATTACHMENT0, var1.Da());
      GL11.glViewport(0, 0, var1.getWidth(), var1.getHeight());
      GL11.glClear(16384);
      db.iW.adX();
      db.iW.dM(false);
   }

   private void bwh() {
      VV var1 = db.minecraft.Vv();
      Nf.at(Nf.GL_FRAMEBUFFER, var1.getId());
      GL11.glViewport(0, 0, var1.getWidth(), var1.getHeight());
      db.iW.adY();
      db.iW.dM(true);
   }

   private static FloatBuffer bwi() {
      FloatBuffer var0 = BufferUtils.createFloatBuffer(30)
         .put(-1.0F)
         .put(-1.0F)
         .put(-1.0F)
         .put(1.0F)
         .put(1.0F)
         .put(1.0F)
         .put(1.0F)
         .put(1.0F)
         .put(1.0F)
         .put(-1.0F)
         .put(-1.0F)
         .put(-1.0F);
      ((Buffer)var0).flip();
      return var0;
   }

   private static String getVertexShader() {
      return aNA.anq
         + "\n"
         + aNA.anr
         + "vec3 vertexPos;\n"
         + aNA.ans
         + "vec2 fragmentUv;\nvoid main()\n{\n    gl_Position = vec4(vertexPos, 1.0);\n    fragmentUv = vertexPos.xy * 0.5 + 0.5;\n}";
   }

   private static String getFragmentShader() {
      return aNA.anq
         + "\n"
         + aNA.anu
         + "\n"
         + aNA.ant
         + "vec2 fragmentUv;\nuniform sampler2D image;\nuniform float saturation;\n"
         + aNB.bHl()
         + "\nvoid main() {\n    vec4 color = "
         + aNA.anw
         + "(image, fragmentUv);\n    vec3 hsv = rgb2hsv(color.rgb);\n    hsv[1] *= saturation;\n    color.rgb = hsv2rgb(hsv);\n    "
         + aNA.anv
         + " = color;\n}";
   }
}
