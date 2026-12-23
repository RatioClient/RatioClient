package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class JT extends JN {
   private static final String anJ = ""
      + JN.anq
      + "\n"
      + JN.anu
      + "\n"
      + JN.ant
      + "vec2 fragmentUv;\n\nuniform vec2 iResolution;\nuniform float time;\nuniform vec3 fillColor;\nuniform vec3 lineColor;\nuniform float gridSize;\nuniform float fov;\nuniform float animationSpeed;\nuniform float tilt;\nuniform float lineThickness;\n\nvec4 projectGrid (vec4 fragCoord) {\n    vec2 uv = fragmentUv - 0.5;\n    uv.x *= iResolution.x / iResolution.y;\n    float x = uv.x;\n    float y = uv.y;\n    y = abs(y) + tilt;\n    float z = fov / y;\n    x *= z;\n    z += time * animationSpeed;\n    float xGrid = (mod(x * 0.75, gridSize));\n    float yGrid = (mod(z * 0.75, gridSize));\n    xGrid = min(xGrid, gridSize - xGrid) * (1.0 / lineThickness);\n    yGrid = min(yGrid, gridSize - yGrid) * (1.0 / lineThickness);\n    float pixelBrightness = min(xGrid, yGrid);\n    pixelBrightness = 1.0 - clamp(pixelBrightness, 0.0, 1.0);\n    return pixelBrightness == 0.0 ? vec4(fillColor, 1.0) : vec4(lineColor * pixelBrightness, 1.0);\n}\n\nvoid main() {\n    vec4 fragColor = vec4(0);\n    fragColor += projectGrid(gl_FragCoord + vec4(0, 0, 0, 0));\n    //fragColor += projectGrid(gl_FragCoord + vec4(-0.5, -0.5, 0, 0));\n    //fragColor += projectGrid(gl_FragCoord + vec4(-0.5, 0, 0, 0));\n    //fragColor += projectGrid(gl_FragCoord + vec4(0, -0.5, 0, 0));\n    //fragColor /= 4.0;\n    float fog = 1.0 - smoothstep(0.5, 0.0, abs(fragmentUv.y - 0.5));\n    fog *= fog;\n    fog *= fog;\n    fragColor *= fog;\n    float vignette  = 1.0 - length(fragmentUv - 0.5);\n    vignette *= vignette;\n    vignette *= 3.8;\n    fragColor.rgb *= vignette;\n    fragColor.rgb *= 1.5;\n    fragColor.a = 1.0;\n"
      + JN.anv
      + " = fragColor;\n}";
   private final Vector3f anM = new Vector3f(0.0F, 0.01F, 0.1F);
   private final Vector3f anN = new Vector3f(0.5F, 0.7F, 1.0F);
   private float anO = 16.0F;
   private float anP = 32.0F;
   private float anQ = -16.0F;
   private float anR = 0.0F;
   private float abL = 1.0F;

   public JT() {
      super(anJ);
   }

   @Override
   protected void JW() {
      this.a(new Pm("time"));
      this.a(new Pu("fillColor"));
      this.a(new Pu("lineColor"));
      this.a(new Pm("gridSize"));
      this.a(new Pm("fov"));
      this.a(new Pm("animationSpeed"));
      this.a(new Pm("tilt"));
      this.a(new Pm("lineThickness"));
   }

   @Override
   protected void updateUniforms() {
      this.<Float>dr("time").r((float)db.getInstance().eW().bAp());
      this.<Vector3f>dr("fillColor").r(this.anM);
      this.<Vector3f>dr("lineColor").r(this.anN);
      this.<Float>dr("gridSize").r(this.anO);
      this.<Float>dr("fov").r(this.anP);
      this.<Float>dr("animationSpeed").r(this.anQ);
      this.<Float>dr("tilt").r(this.anR);
      this.<Float>dr("lineThickness").r(this.abL);
   }

   public void i(float var1, float var2, float var3) {
      this.anM.set(var1, var2, var3);
   }

   public void j(float var1, float var2, float var3) {
      this.anN.set(var1, var2, var3);
   }

   public void bh(float var1) {
      this.anO = var1;
   }

   public void bi(float var1) {
      this.anP = var1;
   }

   public void bj(float var1) {
      this.anQ = var1;
   }

   public void bk(float var1) {
      this.anR = var1;
   }

   public void bl(float var1) {
      this.abL = var1;
   }
}
