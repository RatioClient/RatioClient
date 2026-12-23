package net.badlion.a;
import mc.*;

class kT implements net.badlion.clientcommon.util.cx<Boolean> {
   kT(kR var1) {
      this.Do = var1;
   }

   public void f(Boolean var1) {
      if (var1 != null && var1) {
         db.getInstance().fT().c(this.Do.Dl);
         kL.c(this.Do.Dm).ca(LC.b("{0} downloads", this.Do.Dl.anN() + 1));
         kL.b(this.Do.Dm).setLabel(LC.b("Downloaded Pack"));
         kL.b(this.Do.Dm).bT("data-pack-view-menu-download-success");
      } else {
         kL.b(this.Do.Dm).setLabel(LC.b("Download Pack"));
         kL.b(this.Do.Dm).bT("data-pack-view-menu-download-error");
      }
   }
}
