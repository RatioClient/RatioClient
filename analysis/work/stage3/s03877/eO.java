package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.function.Supplier;
import net.badlion.clientcommon.event.Event;

public class eO extends Event {
   private Xl qE;
   private List<Xl> qF;
   private Supplier<Xt> qG;

   public eO(Xl var1, List<Xl> var2, Supplier<Xt> var3) {
      super(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.qE = var1;
      this.qF = var2;
      this.qG = var3;
   }

   public Xl kE() {
      return this.qE;
   }

   public List<Xl> kF() {
      return this.qF;
   }

   public Xt kG() {
      return this.qG.get();
   }

   public void b(Xl var1) {
      this.qE = var1;
   }
}
