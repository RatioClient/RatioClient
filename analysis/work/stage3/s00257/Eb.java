package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.emotes.emotes.Emote;

class Eb implements At.a {
   Eb(Ea var1, Emote var2) {
      this.adr = var1;
      this.adq = var2;
   }

   @Override
   public void onClick() {
      db.ji.r(this.adq.id);
      db.getInstance().fI().zW();
   }
}
