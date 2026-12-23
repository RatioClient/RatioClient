package net.badlion.a;
import mc.*;

public class aQt implements Xk {
   private final cj cXk;

   public aQt(cj var1) {
      this.cXk = var1;
   }

   public cj bJG() {
      return this.cXk;
   }

   @Override
   public int getX() {
      return this.cXk.n();
   }

   @Override
   public int getY() {
      return this.cXk.o();
   }

   @Override
   public int getZ() {
      return this.cXk.p();
   }

   @Override
   public Xk M(int var1, int var2, int var3) {
      return new aQt(this.cXk.a(var1, var2, var3));
   }

   @Override
   public Object ajl() {
      return this.cXk;
   }

   @Override
   public int ajm() {
      return this.cXk.hashCode();
   }

   @Override
   public Xk a(Xe var1, int var2) {
      cq var3 = cq.n[var1.ordinal()];
      return (Xk)(var2 == 0 ? this : db.minecraft.Vr().T(this.getX() + var3.g() * var2, this.getY() + var3.h() * var2, this.getZ() + var3.i() * var2));
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof aQt)) {
         return false;
      } else {
         aQt var2 = (aQt)var1;
         return this.getX() == var2.getX() && this.getY() == var2.getY() && this.getZ() == var2.getZ();
      }
   }

   @Override
   public int hashCode() {
      return this.cXk.hashCode();
   }
}
