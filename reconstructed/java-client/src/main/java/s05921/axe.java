package mc;
import static mc.a.o;
import net.badlion.a.aPT;
import net.badlion.a.yQ;

public class axe extends axu implements awx {
   private int a;
   private boolean f = false;

   @Override
   public void b() {
      this.n.clear();
      if (this.j.f.P().t()) {
         if (this.j.E()) {
            this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 96, bnq.a("deathScreen.deleteWorld", new Object[0])));
         } else {
            this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 96, bnq.a("deathScreen.leaveServer", new Object[0])));
         }
      } else {
         this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 72, bnq.a("deathScreen.respawn", new Object[0])));
         this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 96, bnq.a("deathScreen.titleScreen", new Object[0])));
         if (this.j.L() == null) {
            this.n.get(1).l = false;
         }
      }

      for (avs var2 : this.n) {
         var2.l = false;
      }
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   protected void a(avs var1) {
      switch (var1.k) {
         case 0:
            this.j.h.cb();
            this.j.a((axu)null);
            break;
         case 1:
            if (this.j.f.P().t()) {
               if (this.j.f != null) {
                  this.j.f.H();
                  this.j.a((bdb)null);
               }

               this.j.a(new aPT(yQ.Aj()));
            } else {
               awy var2 = new awy(
                  this,
                  bnq.a("deathScreen.quit.confirm", new Object[0]),
                  "",
                  bnq.a("deathScreen.titleScreen", new Object[0]),
                  bnq.a("deathScreen.respawn", new Object[0]),
                  0
               );
               this.j.a(var2);
               var2.b(20);
            }
      }
   }

   @Override
   public void a(boolean var1, int var2) {
      if (var1) {
         if (this.j.f != null) {
            this.j.f.H();
         }

         this.j.a((bdb)null);
         this.j.a(new aPT(yQ.Aj()));
      } else {
         if (this.j.h != null) {
            this.j.h.cb();
         }

         this.j.a((axu)null);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.a(0, 0, this.l, this.m, 1615855616, -1602211792);
      bfl.E();
      bfl.a(2.0F, 2.0F, 2.0F);
      boolean var4 = this.j.f.P().t();
      String var5 = var4 ? bnq.a("deathScreen.title.hardcore", new Object[0]) : bnq.a("deathScreen.title", new Object[0]);
      this.a(this.q, var5, this.l / 2 / 2, 30, 16777215);
      bfl.F();
      if (var4) {
         this.a(this.q, bnq.a("deathScreen.hardcoreInfo", new Object[0]), this.l / 2, 144, 16777215);
      }

      this.a(this.q, bnq.a("deathScreen.score", new Object[0]) + ": " + o + this.j.h.bX(), this.l / 2, 100, 16777215);
      super.a(var1, var2, var3);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public void e() {
      super.e();
      this.a++;
      if (this.a == 20) {
         for (avs var2 : this.n) {
            var2.l = true;
         }
      }
   }
}
