package net.badlion.a;
import mc.*;

import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class NW extends NV {
   public NW(UP var1, aCU var2, aCN var3) {
      super(var1, var2, var3);
      this.aCl = 30;
   }

   @Override
   public void a(Vector3fc var1) {
      super.a(var1);
      this.size *= 0.5F;
   }

   @Override
   public void c(Vector3f var1) {
      this.b((Vector3fc)this.getPosition().add(var1));
   }

   @Override
   public void a(Quaternionf var1) {
   }
}
