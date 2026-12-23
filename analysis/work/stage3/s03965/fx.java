package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fx extends Event {
   private UI rl;
   private boolean rm;
   private boolean critical;

   public fx(UI var1, boolean var2, boolean var3) {
      super(net.badlion.clientcommon.event.a.PLAYER_HIT_ENTITY);
      this.rl = var1;
      this.rm = var2;
      this.critical = var3;
   }

   public UI lu() {
      return this.rl;
   }

   public boolean isCritical() {
      return this.critical;
   }

   public boolean lv() {
      return this.rm;
   }
}
