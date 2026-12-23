package net.badlion.a;
import mc.*;

import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class NT extends NN {
   protected final Vector4f aCP;
   private Vector3f aCT;

   public NT(UP var1, aCU var2) {
      super(var1, var2);
      aCN var3 = var2.getModColor();
      this.aCo.set(var3.bqZ(), var3.bra(), var3.brb(), 0.6F);
      this.aCP = new Vector4f(this.aCo);
   }

   @Override
   public void a(Vector3fc var1) {
      super.a(var1);
      this.setSize(0.35F);
      this.b(var1);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      this.aCM.getModColor().awq();
      this.aCo.lerp(this.aCP, var1);
      NH.a(NJ.dk("blur"), this.aCn);
      if (this.ri.Zr() != null) {
         Vector3f var2 = this.ri.Zr().btK();
         if (this.aCT == null) {
            this.aCT = new Vector3f(var2);
         } else {
            Vector3f var3 = new Vector3f(var2);
            Vector3f var4 = new Vector3f();
            var3.sub(this.aCT, var4);
            this.aCT = var3;
            this.position.add(var4.x, var4.y, var4.z);
            this.aCi.add(var4.x, var4.y, var4.z);
         }
      }
   }

   @Override
   public void tick() {
      super.tick();
      float var1 = (float)this.ri.lO();
      float var2 = (float)this.ri.lP();
      float var3 = (float)this.ri.lQ();
      Vector3f var4 = new Vector3f();
      this.aCj.normalize(var4);
      Vector3f var5 = new Vector3f();
      Vector3f var6 = new Vector3f(var1, var2, var3);
      var6.sub(this.position, var5);
      this.aCj.x = this.aCj.x + var5.x * 0.05F;
      this.aCj.z = this.aCj.z + var5.z * 0.05F;
      this.aCP.w = Math.max(this.aCo.w - 0.02F, 0.0F);
   }
}
