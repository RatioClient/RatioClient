package net.badlion.a;
import mc.*;

public class aOT implements Vk {
   private final yg cUD;
   private Vd cUE;

   public aOT(yg var1) {
      this.cUD = var1;
   }

   @Override
   public int kX() {
      return this.cUD.e;
   }

   @Override
   public int abs() {
      return this.cUD.a;
   }

   @Override
   public Vd abt() {
      if (this.cUE == null) {
         if (this.cUD.d instanceof wm) {
            this.cUE = new aOQ((wm)this.cUD.d);
         } else {
            this.cUE = new aOH(this.cUD.d);
         }
      }

      return this.cUE;
   }

   @Override
   public int getX() {
      return this.cUD.f;
   }

   @Override
   public int getY() {
      return this.cUD.g;
   }

   @Override
   public boolean abu() {
      return this.cUD.e();
   }

   @Override
   public Vg la() {
      return this.cUD.d() == null ? aOE.cUp : this.cUD.d().getBadlionItemStack();
   }

   @Override
   public int n(Vg var1) {
      return this.cUD.b((zx)var1.aaV());
   }
}
