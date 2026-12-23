package net.badlion.a;
import mc.*;

import java.util.concurrent.Future;
import net.minecraft.realms.RealmsBridge;

public class M extends Vo {
   private final ave mc = ave.A();

   @Override
   public String cM() {
      return bnq.a("menu.returnToGame", new Object[0]);
   }

   @Override
   public String getOptions() {
      return bnq.a("menu.options", new Object[0]);
   }

   @Override
   public void cN() {
      this.mc.a(new ayf(this.cU(), this.mc.h.x()));
   }

   @Override
   public void cO() {
      this.mc.a(new aye(this.cU(), this.mc.h.x()));
   }

   @Override
   public void cP() {
      this.mc.a(new axw(this.cU()));
   }

   @Override
   public void cQ() {
      this.mc.a(new axn(this.cU(), this.mc.t));
   }

   @Override
   public void cR() {
      this.mc.a(null);
      this.mc.n();
   }

   @Override
   public void cS() {
      boolean var1 = this.mc.E();
      boolean var2 = this.mc.al();
      this.mc.f.H();
      this.mc.a(null, var1 ? LC.b("Saving world") : "");
      if (var1) {
         this.mc.a(new aPT(yQ.Aj()));
      } else if (var2) {
         RealmsBridge var3 = new RealmsBridge();
         var3.switchToRealms(new aPT(yQ.Aj()));
      } else {
         this.mc.a(new aPT(pJ.class));
      }
   }

   @Override
   public Future<?> cT() {
      this.mc.e();
      return null;
   }

   public axu cU() {
      return new aPT(yQ.Am());
   }
}
