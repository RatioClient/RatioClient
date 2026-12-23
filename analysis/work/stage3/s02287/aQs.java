package net.badlion.a;
import mc.*;

import java.util.Objects;

public class aQs implements Xi {
   private final aug cXj;

   public aQs(aug var1) {
      this.cXj = var1;
   }

   @Override
   public double aje() {
      return this.cXj.a;
   }

   @Override
   public double ajf() {
      return this.cXj.b;
   }

   @Override
   public double ajg() {
      return this.cXj.c;
   }

   @Override
   public double ajh() {
      return this.cXj.d;
   }

   @Override
   public double aji() {
      return this.cXj.e;
   }

   @Override
   public double ajj() {
      return this.cXj.f;
   }

   @Override
   public Xi B(double var1, double var3, double var5) {
      return new aQs(this.cXj.a(var1, var3, var5));
   }

   @Override
   public Xi C(double var1, double var3, double var5) {
      return new aQs(this.cXj.b(var1, var3, var5));
   }

   @Override
   public Xi D(double var1, double var3, double var5) {
      return new aQs(this.cXj.c(var1, var3, var5));
   }

   @Override
   public boolean b(Xi var1) {
      return this.cXj.b((aug)var1.ajk());
   }

   @Override
   public Object ajk() {
      return this.cXj;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aQs var2 = (aQs)var1;
         return Double.compare(var2.aje(), this.aje()) == 0
            && Double.compare(var2.ajf(), this.ajf()) == 0
            && Double.compare(var2.ajg(), this.ajg()) == 0
            && Double.compare(var2.ajh(), this.ajh()) == 0
            && Double.compare(var2.aji(), this.aji()) == 0
            && Double.compare(var2.ajj(), this.ajj()) == 0;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.aje(), this.ajf(), this.ajg(), this.ajh(), this.aji(), this.ajj());
   }
}
