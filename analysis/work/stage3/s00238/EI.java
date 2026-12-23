package net.badlion.a;
import mc.*;

public class EI<T extends EI<?>> extends Ab<T> {
   private final EC aeP;

   public EI() {
      this("");
   }

   public EI(String var1) {
      this(var1, "", null, null, null);
   }

   public EI(String var1, ET var2) {
      this(var1, "", null, null, var2);
   }

   public EI(String var1, String var2) {
      this(var1, var2, null, null, null);
   }

   public EI(net.badlion.clientcommon.util.cx<String> var1) {
      this("", var1);
   }

   public EI(net.badlion.clientcommon.util.cx<String> var1, net.badlion.clientcommon.util.cx<String> var2) {
      this("", "", var1, var2, null);
   }

   public EI(String var1, net.badlion.clientcommon.util.cx<String> var2) {
      this(var1, "", var2);
   }

   public EI(String var1, String var2, net.badlion.clientcommon.util.cx<String> var3) {
      this(var1, var2, var3, null, null);
   }

   public EI(String var1, String var2, net.badlion.clientcommon.util.cx<String> var3, net.badlion.clientcommon.util.cx<String> var4, ET var5) {
      this(var1, var2, var3, var4, null, var5);
   }

   public EI(
      String var1,
      String var2,
      net.badlion.clientcommon.util.cx<String> var3,
      net.badlion.clientcommon.util.cx<String> var4,
      net.badlion.clientcommon.util.cx<String> var5,
      ET var6
   ) {
      EC.a var7 = new EC.a().cj(var1).v(var3).w(var4).x(var5);
      if (var6 != null) {
         var7.b(var6);
      }

      this.bT("transparent-input-field").d(new zu[]{this.aeP = var7.DX().cf(var2).bT("transparent-input-field-input").ce(EV.aff.equals(var6))});
   }

   public EC Eg() {
      return this.aeP;
   }

   public T f(String... var1) {
      this.aeP.c(var1);
      return (T)this;
   }

   public T n(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.aeP.m(var1);
      return (T)this;
   }

   public T z(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeP.q(var1);
      return (T)this;
   }

   public T A(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeP.r(var1);
      return (T)this;
   }

   public T c(ET var1) {
      this.aeP.a(var1);
      return (T)this;
   }

   public T ck(String var1) {
      this.aeP.cf(var1);
      return (T)this;
   }

   public T bk(int var1) {
      this.aeP.bf(var1);
      return (T)this;
   }

   public T ch(boolean var1) {
      this.aeP.cf(var1);
      return (T)this;
   }

   public T ci(boolean var1) {
      this.aeP.cd(var1);
      return (T)this;
   }
}
