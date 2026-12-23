package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class afc implements Function<Boolean, Boolean> {
   afc(afa var1) {
      this.baX = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && db.minecraft.US() == null && this.baX.isEnabled()) {
         afa.a(this.baX, !afa.a(this.baX));
         String var2 = afa.a(this.baX) ? LC.b("Name Tags are now hidden") : LC.b("Name Tags are no longer hidden");
         db.getInstance().fJ().a(new aHI().lO(this.baX.getIconTextureKey()).lM(LC.b("Name Tags")).lN(var2).byS());
         return true;
      } else {
         return false;
      }
   }
}
