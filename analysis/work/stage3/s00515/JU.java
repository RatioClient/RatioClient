package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class JU extends JN {
   private static final String anb = JN.anq
      + "\n"
      + JN.anu
      + "\n"
      + JN.ant
      + "vec2 fragmentUv;\nuniform vec2 iResolution;\nuniform float time;\nuniform float GRID_SIZE;\nuniform float FOG;\nuniform vec3 COLOR;\nuniform float SPEED;uniform bool PAUSED;\nfloat circle(vec2 uv, float r){\n\treturn 1.0-smoothstep(r-(r*0.01), r+(r*0.01), dot(uv,uv)*4.0);\n}\nfloat grid(vec2 uv)\n{\n    uv.y = 3.0 / (abs(uv.y) + 0.2);\n    uv.x *= uv.y * 1.0;\n    vec2 size = vec2(uv.y, uv.y * uv.y * 0.3) * 0.005;if (!PAUSED) {\n\n    uv += vec2(0.0, -time * SPEED);\n}\n    uv = abs(fract(uv * GRID_SIZE) - 0.5);\n    vec2 lines = smoothstep(size, vec2(0.0), uv);\n    lines += smoothstep(size, vec2(0.0), uv);\n    lines += circle(uv, 0.06);\n    return clamp(lines.x + lines.y, 0.0, 1.0);\n}\nvoid main()\n{\n    vec4 fragColor = vec4(0.0);\n    vec2 uv = fragmentUv - 0.5;\n    uv.x *= iResolution.x / iResolution.y;\n    float fog = 1.0 - smoothstep(FOG, 0.0, abs(uv.y));\n    float vignette = smoothstep(1.1, 0.65, length(uv));\n    fragColor = vec4(mix(fragColor.rgb, COLOR, grid(uv)), 1.0);\n    fragColor *= fog;\n"
      + JN.anv
      + " = fragColor;\n}";
   private float anO = 2.1F;
   private float anS = 0.4F;
   private float pv = 0.5F;
   private final Vector3f anK = new Vector3f(0.0F, 0.48235294F, 0.92156863F);
   private boolean cx = false;

   public JU() {
      super(anb);
   }

   @Override
   protected void JW() {
      this.a(new Pm("GRID_SIZE"));
      this.a(new Pm("FOG"));
      this.a(new Pm("SPEED"));
      this.a(new Pu("COLOR"));
      this.a(new Pm("time"));
      this.a(new Pl("PAUSED"));
   }

   @Override
   protected void updateUniforms() {
      this.<Float>dr("time").r((float)db.getInstance().eW().bAp());
      this.<Float>dr("GRID_SIZE").r(this.anO);
      this.<Float>dr("FOG").r(this.anS);
      this.<Float>dr("SPEED").r(this.pv);
      this.<Vector3f>dr("COLOR").r(this.anK);
      this.<Boolean>dr("PAUSED").r(this.cx);
   }

   public void bh(float var1) {
      this.anO = var1;
   }

   public void bm(float var1) {
      this.anS = var1;
   }

   public void bn(float var1) {
      this.pv = var1;
   }

   public void a(Vector3f var1) {
      this.anK.set(var1);
   }

   public void cT(boolean var1) {
      this.cx = var1;
   }
}
