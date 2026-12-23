package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fk extends Event {
   private final Yj qQ;
   private final Vk qR;
   private final Vk qS;

   public fk(Yj var1, Vk var2, Vk var3) {
      super(net.badlion.clientcommon.event.a.INVENTORY_SLOT_CLICK);
      this.qQ = var1;
      this.qR = var2;
      this.qS = var3;
   }

   public Yj kR() {
      return this.qQ;
   }

   public Vk kS() {
      return this.qR;
   }

   public Vk kT() {
      return this.qS;
   }

   public int kU() {
      return this.qR != null ? this.qR.kX() : -1;
   }

   public int kV() {
      return this.qS != null ? this.qS.kX() : -1;
   }

   @Override
   public String toString() {
      return "InventorySlotClickEvent(clickType=" + this.qQ + ", slot=" + this.qR + ", toSlot=" + this.qS + ")";
   }

   public static int a(Va var0, boolean var1) {
      return var1 ? 36 : var0.ZV() - 9;
   }
}
