package net.badlion.a;
import mc.*;

public class aRu<A, B> {
   private A a;
   private B b;

   public aRu(A var1, B var2) {
      this.a = (A)var1;
      this.b = (B)var2;
   }

   public A getA() {
      return this.a;
   }

   public void setA(A var1) {
      this.a = (A)var1;
   }

   public B getB() {
      return this.b;
   }

   public void setB(B var1) {
      this.b = (B)var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (!(var1 instanceof aRu)) {
         return false;
      } else {
         aRu var2 = (aRu)var1;
         return this.a.equals(var2.getA()) && this.b.equals(var2.getB());
      }
   }

   @Override
   public int hashCode() {
      int var1 = 17;
      var1 = var1 * 31 + this.a.hashCode();
      return var1 * 31 + this.b.hashCode();
   }

   public static aRu<Integer, Integer> nu(String var0) {
      String[] var1 = var0.split(",");
      return new aRu<>(Integer.parseInt(var1[0]), Integer.parseInt(var1[1]));
   }

   @Override
   public String toString() {
      return this.a + "," + this.b;
   }

   public static <A, B> aRu<A, B> e(A var0, B var1) {
      return new aRu<>((A)var0, (B)var1);
   }
}
