package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class aKD {
   private final Vector3f cLa;
   private final Vector3f cLb;

   public aKD(Vector3f var1) {
      this.cLa = new Vector3f(var1).div(16.0F);
      this.cLb = new Vector3f(this.cLa);
   }

   public Vector3f bEA() {
      return this.cLa;
   }

   public Vector3f bEB() {
      return this.cLb;
   }
}
