package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fK extends Event {
   private final Vg rt;
   private final Vg itemStack;
   private final int slot;
   private final int ru;

   public fK(Vg var1, Vg var2, int var3, int var4) {
      super(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
      this.rt = var1;
      this.itemStack = var2;
      this.slot = var3;
      this.ru = var4;
   }

   public Vg lA() {
      return this.rt;
   }

   public Vg lB() {
      return this.itemStack;
   }

   public int slot() {
      return this.slot;
   }

   public int lC() {
      return this.ru;
   }

   public boolean lD() {
      return this.ru == -1 || this.ru == -2 || this.ru == 0;
   }
}
