package net.badlion.a;
import mc.*;

import org.joml.Vector2f;

public class zb extends yW {
   private final Vector2f Vb;

   public zb(float var1, float var2, long var3) {
      this(var1, var2, var3, 0L);
   }

   public zb(float var1, float var2, long var3, long var5) {
      super(var3, var5);
      this.Vb = new Vector2f(var1, var2);
   }

   @Override
   public boolean r(zu<?> var1) {
      Vector2f var2 = new Vector2f(var1.nt(), var1.nu());
      Vector2f var3 = new Vector2f(var1.nt(), var1.nu()).add(this.Vb);
      Vector2f var4 = var2.lerp(var3, (float)Math.pow(this.Ar(), 0.3), new Vector2f());
      var1.moveTo(var4.x, var4.y);
      return super.r(var1);
   }

   @Override
   public void s(zu<?> var1) {
      Vector2f var2 = new Vector2f(var1.nt(), var1.nu()).add(this.Vb);
      var1.moveTo(var2.x, var2.y);
      super.s(var1);
   }
}
