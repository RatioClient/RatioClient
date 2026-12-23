package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class OY extends OX {
   public OY() {
      super("blc/shaders/shaders/terrainshadowv.glsl", "blc/shaders/shaders/terrainshadowf.glsl");
   }

   @Override
   protected void RX() {
      this.a(new Px("blocks"));
      this.a(new Pr("modelViewMatrix"));
      this.a(new Pr("projectionMatrix"));
      this.a(new Pu("chunkOffset"));
      this.a(new Pm("time"));
      this.a(new Pl("waving"));
      this.a(new Pm("plantSpeed"));
      this.a(new Pu("cameraPosition"));
   }

   @Override
   public void a(OW var1, Vector3f var2) {
      axb var3 = db.getInstance().getWrapper().getActiveModProfile().getShaders();
      this.enable();
      ((Buffer)this.aEM).rewind();
      ((Buffer)this.aEL).rewind();
      this.<Matrix4f>dr("modelViewMatrix").r(new Matrix4f(this.aEM));
      this.<Matrix4f>dr("projectionMatrix").r(new Matrix4f(this.aEL));
      this.<Float>dr("time").r(db.jx.RV());
      this.<Boolean>dr("waving").r(var3.bkS() && var1 == OW.CHUNK_SHADOW_CUTOUT);
      this.<Float>dr("plantSpeed").r(XG.e((var3.bkU() - 1.0F) / 10.0F, 1.0F, 1.5F));
      this.<Vector3f>dr("cameraPosition").r(var2);
      if (this.aql) {
         this.<FloatBuffer>dr("blocks").r(OX.aEJ);
         this.aql = false;
      }
   }
}
