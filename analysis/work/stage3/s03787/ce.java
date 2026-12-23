package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;

public class ce extends bdb implements awP {
   private static final adp gN = new adp(0L, adp.a.c, false, false, adr.c);
   private awF gO;
   private final XH gP = new XH();
   private boolean gQ = false;
   private awQ gR = awQ.ALL;
   private int gS = 0;

   public ce(awF var1) {
      super(null, gN, 0, oj.a, ave.A().A);
      this.gO = var1;

      for (UT var3 : var1.bkN()) {
         this.a(var3);
      }
   }

   private static XH eg() {
      return df.gf().kZ;
   }

   @Override
   public alz p(cj var1) {
      if (!this.gR.shouldUseLayer(this, var1.o())) {
         return afi.a.Q();
      } else {
         XH var2 = eg();
         var2.Q(var1.n(), var1.o(), var1.p());
         return ((aQE)this.gO.k(var2)).bJL();
      }
   }

   @Override
   public boolean a(cj var1, alz var2, int var3) {
      XH var4 = eg();
      var4.Q(var1.n(), var1.o(), var1.p());
      return this.gO.a(var4, new aQE(var2));
   }

   @Override
   public akw s(cj var1) {
      if (!this.gR.shouldUseLayer(this, var1.o())) {
         return null;
      } else {
         XH var2 = eg();
         var2.Q(var1.n(), var1.o(), var1.p());
         UT var3 = this.gO.l(var2);
         return var3 == null ? null : ((aOy)var3).bJg();
      }
   }

   @Override
   public void a(cj var1, akw var2) {
      XH var3 = eg();
      var3.Q(var1.n(), var1.o(), var1.p());
      this.gO.a(var3, new aOy(var2));
   }

   @Override
   public void t(cj var1) {
      XH var2 = eg();
      var2.Q(var1.n(), var1.o(), var1.p());
      this.gO.J(var2);
   }

   @Override
   public int getLightFromNeighborsFor(ads var1, int var2, int var3, int var4) {
      return 15;
   }

   @Override
   public int a(ads var1, cj var2) {
      return 15;
   }

   @Override
   public float o(cj var1) {
      return 1.0F;
   }

   @Override
   public boolean d(cj var1, boolean var2) {
      return this.p(var1).c().u();
   }

   @Override
   public void B() {
   }

   @Override
   protected void C() {
   }

   @Override
   public void B(cj var1) {
   }

   @Override
   protected int q() {
      return 0;
   }

   @Override
   public boolean d(cj var1) {
      alz var2 = this.p(var1);
      return var2.c().t() == arm.a;
   }

   @Override
   public ady b(cj var1) {
      return ady.K;
   }

   @Override
   public int U() {
      return this.gO.getHeight();
   }

   @Override
   protected amv k() {
      this.v = new cf(this);
      return this.v;
   }

   @Override
   public pk a(int var1) {
      return null;
   }

   @Override
   public void a(awF var1) {
      this.gO = var1;
   }

   @Override
   public awF eh() {
      return this.gO;
   }

   @Override
   public boolean ei() {
      return this.gQ;
   }

   @Override
   public awQ ej() {
      return this.gR;
   }

   @Override
   public void a(awQ var1) {
      this.gR = var1;
   }

   @Override
   public void a(UT var1) {
      akw var2 = ((aOy)var1).bJg();
      var2.a(this);
      var2.w();

      try {
         var2.y();
         var2.D();
      } catch (Exception var4) {
         LogManager.getLogger().warn("TileEntity validation for " + var2.getClass() + " failed!", var4);
      }
   }

   @Override
   public boolean ek() {
      this.gQ = !this.gQ;
      return this.gQ;
   }

   @Override
   public int el() {
      return this.gS;
   }

   @Override
   public void H(int var1) {
      this.gS = var1;
   }

   @Override
   public XH em() {
      return this.gP;
   }

   public boolean I(cj var1) {
      int var2 = var1.n();
      int var3 = var1.o();
      int var4 = var1.p();
      return var2 >= 0 && var3 >= 0 && var4 >= 0 && var2 < this.eh().getWidth() && var3 < this.U() && var4 < this.eh().getLength();
   }
}
