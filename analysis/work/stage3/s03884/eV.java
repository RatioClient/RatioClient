package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eV extends Event {
   private final UI qw;
   private final int qJ;
   private final int qK;

   public eV(UI var1, int var2, int var3) {
      super(net.badlion.clientcommon.event.a.ENTITY_ADDED);
      this.qw = var1;
      this.qJ = var2;
      this.qK = var3;
      if (aKC.bEy() && var1 != null) {
         db.jp.b(new eW(this, var1), 0L);
      }
   }

   public UI kw() {
      return this.qw;
   }

   public int kK() {
      return this.qJ;
   }

   public int kL() {
      return this.qK;
   }
}
