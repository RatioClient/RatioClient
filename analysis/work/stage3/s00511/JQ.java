package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class JQ extends JN {
   private static final String anJ = JN.anq
      + "\n"
      + JN.anu
      + "\n"
      + JN.ant
      + "vec2 fragmentUv;\nuniform vec2 iResolution;\nuniform float time;\nuniform float pulseSpeed;\nuniform float radius;\nuniform vec3 color;\n\nvoid main() {\n    vec2 uv = fragmentUv;\n    vec4 fragColor = vec4(0.0);\n    float aspect = iResolution.x / iResolution.y;\n    float col = smoothstep(0.0, radius, uv.x * aspect);\n    col *= smoothstep(0.0, radius, uv.y);\n    col *= smoothstep(0.0, radius, (1.0 - uv.x) * aspect);\n    col *= smoothstep(0.0, radius, 1.0 - uv.y);\n    col = min(1.0 - col, col);\n    col *= 1.4;\n    float progress = 0.5 + (1.0 + sin(time * pulseSpeed)) / 2.0;\n    col *= progress;\n    fragColor = vec4(color, min(1.0, col));\n"
      + JN.anv
      + " = fragColor;\n}";
   private float amh = 5.0F;
   private float radius = 30.0F;
   private final Vector3f anK = new Vector3f(1.0F, 1.0F, 1.0F);

   public JQ() {
      super(anJ);
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      float var5 = this.radius / 1.8F;
      super.r(var1 - var5, var2 - var5, var3 + var5 * 2.0F, var4 + var5 * 2.0F);
   }

   @Override
   protected void JW() {
      this.a(new Pm("time"));
      this.a(new Pm("pulseSpeed"));
      this.a(new Pm("radius"));
      this.a(new Pu("color"));
   }

   @Override
   protected void updateUniforms() {
      this.<Float>dr("time").r((float)db.getInstance().eW().bAp());
      this.<Float>dr("pulseSpeed").r(this.amh);
      this.<Float>dr("radius").r(this.radius / this.JY());
      this.<Vector3f>dr("color").r(this.anK);
   }

   public void bf(float var1) {
      this.amh = var1;
   }

   public void setColor(float var1, float var2, float var3) {
      this.anK.set(var1, var2, var3);
   }

   public void a(Vector3f var1) {
      this.anK.set(var1.x, var1.y, var1.z);
   }

   public void bg(float var1) {
      this.radius = var1;
   }
}
