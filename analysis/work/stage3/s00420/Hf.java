package net.badlion.a;
import mc.*;

public class Hf extends Db<String, Hf> {
   private final boolean aiT;

   public Hf(String var1, boolean var2, net.badlion.clientcommon.util.cx<String> var3) {
      super(var1, var1.isEmpty() ? LC.b("Default") : var1, var3, new Hg());
      this.aiT = var2;
   }

   @Override
   public void init() {
      this.Dv();
      this.nk().a(this.Bd(), this.Bg(), this, Kj.a.WIDTH);
      this.nl().a(this.Bd(), this.Bh(), this, Kj.a.HEIGHT);
      int var1 = db.getInstance().fC().ayj().azj().size();
      int var2 = 0;

      for (String var4 : db.getInstance().fC().ayj().azj().keySet()) {
         DE var5 = new DE<>(var4, new Hh(this)).s(this.nk().Ky(), this.nl().Ky());
         var5.y(((Ah)((Ah)new Ah((String)this.YJ.apply(var4)).bT("dropdown-segment-text")).b(this.nl())).aH(6));
         if (var2 == 1) {
            var5.bT("dropdown-segment-top");
         } else if (var2 == var1) {
            var5.bT("dropdown-segment-bottom");
         }

         this.a(var5);
         var2++;
      }

      if (this.aiT) {
         DE var6 = new DE<>("", new Hi(this)).s(this.nk().Ky(), this.nl().Ky());
         var6.d(new zu[]{((Ah)((Ah)new Ah(LC.b("Manage layers")).bT("dropdown-segment-text-highlight")).b(this.nl())).aH(6)});
         this.a(var6);
      }

      super.init();
   }

   @Override
   public void bX(boolean var1) {
      if (var1) {
         this.Bl();
      }

      super.bX(var1);
   }
}
