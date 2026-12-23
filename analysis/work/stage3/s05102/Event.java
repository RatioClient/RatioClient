package net.badlion.clientcommon.event;
import mc.*;

import net.badlion.a.aBP;

@aBP
public class Event {
   private final a eventType;
   private boolean cancelled;

   public Event(a var1) {
      this.eventType = var1;
   }

   public a getEventType() {
      return this.eventType;
   }

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
   }
}
