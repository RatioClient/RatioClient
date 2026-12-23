package net.badlion.a;
import mc.*;

public class aOo implements Uv {
   private final int id;
   private final Xl qE;

   public aOo(int var1, Xl var2) {
      this.id = var1;
      this.qE = var2;
   }

   @Override
   public int getId() {
      return this.id;
   }

   @Override
   public Xl kE() {
      return this.qE;
   }

   @Override
   public void delete() {
      ave.A().q.d().c(this.id);
   }

   @Override
   public void Wl() {
      avo var1 = ave.A().q;
      var1.d().a((eu)this.qE.ajt(), this.id, var1.e(), true);
   }
}
