package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;

public final class WU {
   private final List<WU> aNs = new LinkedList<>();
   private Xl qE;
   private WU aNt;

   private WU(Xl var1, WU var2) {
      this.qE = var1;
      this.aNt = var2;
   }

   private WU(Xl var1) {
      this.qE = var1;
   }

   public WU ez(String var1) {
      this.qE = net.badlion.clientcommon.util.ab.mp(var1);
      return this;
   }

   public WU f(String var1, Object... var2) {
      this.qE = net.badlion.clientcommon.util.ab.p(var1, net.badlion.clientcommon.util.ab.m(var2));
      return this;
   }

   public WU eA(String var1) {
      this.qE = net.badlion.clientcommon.util.ab.mq(var1);
      return this;
   }

   public WU p(String var1, String var2) {
      this.qE = net.badlion.clientcommon.util.ab.af(var1, var2);
      return this;
   }

   public WU c(String var1, Xl var2) {
      this.qE = net.badlion.clientcommon.util.ab.f(var1, var2);
      return this;
   }

   public WU a(Xu var1) {
      this.aiY().c(var1);
      return this;
   }

   public WU a(UW.a var1, Xl var2) {
      this.aiY().b(var1, var2);
      return this;
   }

   public WU a(UV.a var1, String var2) {
      this.aiY().b(var1, var2);
      return this;
   }

   public WU dF(int var1) {
      this.aiY().dJ(var1);
      return this;
   }

   public WU d(WY var1) {
      this.aiY().e(var1);
      return this;
   }

   public WU dG(int var1) {
      this.aiY().dI(var1);
      return this;
   }

   public WU aiN() {
      return this.dF(1);
   }

   public WU aiO() {
      return this.dF(2);
   }

   public WU aiP() {
      return this.dF(4);
   }

   public WU aiQ() {
      return this.dF(8);
   }

   public WU aiR() {
      return this.dF(16);
   }

   public WU aiS() {
      return this.dF(32);
   }

   public WU o(Xl var1) {
      WU var2 = new WU(var1, this);
      this.aNs.add(var2);
      return var2;
   }

   public WU aiT() {
      return this.o(net.badlion.clientcommon.util.ab.bBa());
   }

   public WU eB(String var1) {
      return this.o(net.badlion.clientcommon.util.ab.mp(var1));
   }

   public WU aiU() {
      WU var1 = this.aNt;
      if (var1 == null) {
         throw new IllegalStateException("No parent builder");
      } else {
         return var1;
      }
   }

   public Xl aiV() {
      Xl var1 = this.qE.aju();

      for (WU var3 : this.aNs) {
         var1.s(var3.aiV());
      }

      return var1;
   }

   public Xl aiW() {
      Xl var1 = net.badlion.clientcommon.util.ab.bBa();
      this.q(var1);
      return var1;
   }

   public static WU p(Xl var0) {
      return new WU(var0);
   }

   public static WU aiX() {
      return new WU(net.badlion.clientcommon.util.ab.bBa());
   }

   public static WU eC(String var0) {
      return aiX().ez(var0);
   }

   private void q(Xl var1) {
      var1.s(this.qE.aju());

      for (WU var3 : this.aNs) {
         var3.q(var1);
      }
   }

   private Xl aiY() {
      Xl var1 = this.qE;
      if (var1 == null) {
         throw new IllegalStateException("not building");
      } else {
         return var1;
      }
   }
}
