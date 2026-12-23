package net.badlion.a;
import mc.*;

import org.joml.Vector2f;

public class za extends yW {
   private final Vector2f Vb;
   private Vector2f Vc;

   public za(float var1, float var2, long var3) {
      this(var1, var2, var3, 0L);
   }

   public za(float var1, float var2, long var3, long var5) {
      super(var3, var5);
      this.Vb = new Vector2f(var1, var2);
   }

   @Override
   public boolean r(zu<?> var1) {
      if (this.Vc == null) {
         this.Vc = new Vector2f(var1.nt(), var1.nu()).add(this.Vb);
      }

      Vector2f var2 = new Vector2f(var1.nt(), var1.nu());
      Vector2f var3 = this.Vc.lerp(var2, (float)Math.pow(this.Ar(), 0.3), new Vector2f());
      var1.moveTo(var3.x, var3.y);
      return super.r(var1);
   }

   @Override
   public void s(zu<?> var1) {
      var1.moveTo(var1.nt(), var1.nu());
      super.s(var1);
   }
}
