package net.badlion.a;
import mc.*;

public class Ep extends Ei<Ep> {
   private final aFJ Em;

   public Ep(String var1, aFJ var2) {
      super(var2.hs(false), var1, null);
      this.Em = var2;
      this.f(new Eq(this, var2));
   }

   @Override
   public void a(IR var1) {
      this.Em.getKey();
      super.a(var1);
   }
}
