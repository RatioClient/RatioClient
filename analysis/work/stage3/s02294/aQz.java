package net.badlion.a;
import mc.*;

import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aQz implements Xw {
   private final auh cXq;

   public aQz(auh var1) {
      this.cXq = var1;
   }

   @Override
   public Xw.a ajU() {
      if (this.cXq != null) {
         auh.a var1 = this.cXq.a;
         if (var1 != null) {
            return Xw.a.valueOf(var1.name());
         }
      }

      return Xw.a.MISS;
   }

   @Override
   public Xk kx() {
      return new aQt(this.cXq.a());
   }

   @Override
   public UI ajV() {
      return this.cXq.d == null ? null : this.cXq.d.getBadlionEntity();
   }

   @Override
   public Vector3dc ajW() {
      aui var1 = this.cXq.c;
      return new Vector3d(var1.a, var1.b, var1.c);
   }

   @Override
   public Xe ajX() {
      return Xe.fromMinecraftFacing(this.cXq.b);
   }
}
