package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class afd implements Function<Boolean, Boolean> {
   afd(afa var1) {
      this.baX = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && db.minecraft.US() == null && this.baX.isEnabled()) {
         afa.b(this.baX, !afa.b(this.baX));
         String var2 = afa.b(this.baX) ? LC.b("Player Name Tags are now hidden") : LC.b("Player Name Tags are no longer hidden");
         db.getInstance().fJ().a(new aHI().lO(this.baX.getIconTextureKey()).lM(LC.b("Name Tags")).lN(var2).byS());
         return true;
      } else {
         return false;
      }
   }
}
