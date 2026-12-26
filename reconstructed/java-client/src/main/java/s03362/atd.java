package net.badlion.a;
import mc.*;


class atd implements zJ.a {
   private final asZ.a bYv;
    final asY bYs;
   private final zJ bYt;
   private final aeN bYu;
   atd(asZ.a var1, asY var2, zJ var3, aeN var4) {
      this.bYv = var1;
      this.bYs = var2;
      this.bYt = var3;
      this.bYu = var4;
   }

   @Override
   public boolean q(int var1, int var2, int var3) {
      if (var3 == 0) {
         if (this.bYs.bbV()) {
            this.bYt.bT("survival-stack-active");
         } else {
            this.bYt.bU("survival-stack-active");
         }

         this.bYt.nx();
         return true;
      } else if (var3 == 1) {
         yQ var4 = db.getInstance().fI();
         if (var4.q(qp.class)) {
            var4.o(qp.class);
         }

         var4.f(
            new qp(
               Integer.toString(this.bYs.aSk()),
               LC.b("{0} Durability", this.bYu.BB().getDisplayName()),
               LC.b("Minimum Durability: "),
               LC.b("Cancel"),
               LC.b("Confirm"),
               null,
               new ate(this)
            )
         );
         return true;
      } else {
         return false;
      }
   }
}
