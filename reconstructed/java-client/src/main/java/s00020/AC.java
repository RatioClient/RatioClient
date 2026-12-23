package net.badlion.a;
import mc.*;

public class AC<T extends AC<?>> extends Ay<T> {
   protected final Ae<?> CF;
   protected net.badlion.clientcommon.util.co<gN> YB;

   public AC(String var1) {
      this("", var1);
   }

   public AC(String var1, String var2) {
      this(var1, var2, new String[0]);
   }

   public AC(gN var1) {
      this(var1 != null ? var1.nz() : null);
   }

   public AC(String var1, gN var2) {
      this(var1, var2 != null ? var2.nz() : null);
   }

   public AC(String var1, String var2, String... var3) {
      this.bT("transparent-icon-button-btn");
      this.c(Kc.TICK);
      if (var3 != null && var3.length > 0) {
         for (String var7 : var3) {
            this.bT(var7 + "-btn");
         }
      }

      this.bT(var1 + "-btn").y(this.CF = new Ae<Ae<?>>(var2).bT("transparent-icon-button-btn-icon"));
      if (var3 != null && var3.length > 0) {
         for (String var11 : var3) {
            this.CF.bT(var11 + "-btn-icon");
         }
      }

      this.CF.bT(var1 + "-btn-icon").bx(true).a(Ae.a.BOTH).d(new AD(this));
   }

   public AC(String var1, gN var2, String... var3) {
      this(var1, var2.nz(), var3);
   }

   @Override
   public void tick() {
      super.tick();
      if (this.YB != null) {
         this.CF.a(this.YB.get());
      }
   }

   public Ae<?> Ca() {
      return this.CF;
   }

   public T b(Ae.a var1) {
      this.CF.bx(true).a(var1);
      return (T)this;
   }

   public T h(net.badlion.clientcommon.util.co<aCN> var1) {
      this.CF.d(var1);
      return (T)this;
   }

   public T i(net.badlion.clientcommon.util.co<gN> var1) {
      this.YB = var1;
      return (T)this;
   }

   public T S(int var1, int var2) {
      this.Ca().p(var1, var2);
      return (T)this;
   }

   public T aJ(int var1) {
      this.Ca().M(var1);
      return (T)this;
   }

   public T aK(int var1) {
      this.Ca().N(var1);
      return (T)this;
   }

   public T as(float var1) {
      this.Ca().K(var1);
      return (T)this;
   }

   public T at(float var1) {
      this.Ca().L(var1);
      return (T)this;
   }
}
