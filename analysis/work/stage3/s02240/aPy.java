package net.badlion.a;
import mc.*;

public class aPy implements VO {
   private final du cVE;

   public aPy(du var1) {
      this.cVE = var1;
   }

   @Override
   public int adA() {
      return this.cVE.c();
   }

   @Override
   public VN cY(int var1) {
      return new aPx(this.cVE.b(var1));
   }

   @Override
   public String cZ(int var1) {
      return this.cVE.f(var1);
   }

   @Override
   public Object da(int var1) {
      eb var2 = this.cVE.g(var1);
      if (var2.a() == 10) {
         return new aPx((dn)var2);
      } else {
         return var2.a() == 9 ? new aPy((du)var2) : null;
      }
   }

   @Override
   public Object get(int var1) {
      return this.cVE.g(var1);
   }

   @Override
   public void g(VN var1) {
      this.cVE.a(((aPx)var1).bJp());
   }

   @Override
   public void a(int var1, VN var2) {
      if (var1 >= this.cVE.c()) {
         this.cVE.a(((aPx)var2).bJp());
      } else {
         this.cVE.a(var1, ((aPx)var2).bJp());
      }
   }

   @Override
   public void f(int var1, String var2) {
      if (var1 >= this.cVE.c()) {
         this.cVE.a(new ea(var2));
      } else {
         this.cVE.a(var1, new ea(var2));
      }
   }

   public du bJq() {
      return this.cVE;
   }
}
