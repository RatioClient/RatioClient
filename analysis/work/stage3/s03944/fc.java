package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fc extends Event {
   private int qO;
   private char character;

   public fc(char var1, int var2) {
      super(net.badlion.clientcommon.event.a.GUI_KEY_PRESS);
      this.qO = var2;
      this.character = var1;
   }

   public char kN() {
      return this.character;
   }

   public int kO() {
      return this.qO;
   }
}
