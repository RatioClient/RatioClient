package net.badlion.a;
import mc.*;

import java.util.Objects;
import net.badlion.clientcommon.event.Event;

public class fo extends Event {
   private final Yc qA;
   private final UI qw;

   public fo(Yc var1, UI var2) {
      super(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.qA = var1;
      this.qw = var2;
      if (this.lb()) {
         db.getInstance().getActiveModProfile().passEvent(new fX());
      }
   }

   public Yc kA() {
      return this.qA;
   }

   public UI kw() {
      return this.qw;
   }

   public boolean lb() {
      return Objects.equals(this.qw, db.minecraft.UP());
   }
}
