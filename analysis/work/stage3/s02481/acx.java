package net.badlion.a;
import mc.*;

public class acx {
   private final acB aVZ;
   private final String aWa;

   acx(acB var1, String var2) {
      this.aVZ = var1;
      this.aWa = var2;
   }

   public acw k(String var1, Object... var2) {
      return this.aVZ.k(this.ab(var1), var2);
   }

   public acx asX() {
      this.aVZ.asZ();
      return this;
   }

   public acx fs(String var1) {
      this.aVZ.n(var1);
      return this;
   }

   public acx l(String var1, Object... var2) {
      this.aVZ.m(this.ft(var1), var2);
      return this;
   }

   public acx a(String var1, adM<acx.a> var2) {
      var2.accept(new acx.a(this, var1));
      return this;
   }

   public String ab(String var1) {
      return this.aVZ.ab(this.ft(var1));
   }

   private String ft(String var1) {
      return this.aWa + "." + var1;
   }

   public static class a {
      private final acx aWb;
      private final String aWc;

      a(acx var1, String var2) {
         this.aWb = var1;
         this.aWc = var2;
      }

      public acw h(Object... var1) {
         return this.aWb.k(this.aWc, var1);
      }

      public acx.a i(Object... var1) {
         this.aWb.l(this.aWc, var1);
         return this;
      }

      public String ab(String var1) {
         return this.aWb.ab(var1);
      }
   }
}
