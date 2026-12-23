package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public final class WX extends WW {
   private final List<WW> aNs = new LinkedList<>();
   private Xl qE;

   @Override
   public void r(Xl var1) {
      this.qE = var1;
   }

   @Override
   public void eD(String var1) {
      this.qE = net.badlion.clientcommon.util.ab.mp(var1);
   }

   @Override
   public void g(String var1, Object... var2) {
      this.qE = net.badlion.clientcommon.util.ab.p(var1, net.badlion.clientcommon.util.ab.n(var2));
   }

   @Override
   public void eE(String var1) {
      this.qE = net.badlion.clientcommon.util.ab.mq(var1);
   }

   @Override
   public void q(String var1, String var2) {
      this.qE = net.badlion.clientcommon.util.ab.p(var1, var2);
   }

   @Override
   public void d(String var1, Xl var2) {
      this.qE = net.badlion.clientcommon.util.ab.f(var1, var2);
   }

   @Override
   public void b(Xu var1) {
      Objects.requireNonNull(this.qE).c(var1);
   }

   @Override
   public WW ajb() {
      WX var1 = new WX();
      this.aNs.add(var1);
      return var1;
   }

   @Override
   public void visitEnd() {
   }

   @Override
   public Xl kE() {
      Xl var1 = this.qE;

      for (WW var3 : this.aNs) {
         Xl var4 = var3.kE();
         if (var4 != null) {
            var1.s(var4);
         }
      }

      return var1;
   }
}
