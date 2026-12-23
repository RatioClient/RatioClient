package net.badlion.a;
import mc.*;

import net.badlion.client.Wrapper;

public class ci {
   public static void b(ek var0) {
      fH var1 = new fH(new aPo(var0));
      Wrapper.getInstance().getHypixelApiLoader().a(var1);
      Wrapper.getInstance().getActiveModProfile().passEvent(var1);
      var0.closeRunnable = azQ.f(var0x -> ave.A().a((Runnable)(() -> {
         fI var1x = new fI();
         Wrapper.getInstance().getHypixelApiLoader().a(var1x);
         Wrapper.getInstance().getActiveModProfile().passEvent(var1x);
         var0x.run();
         ave.reclaimMemory();
      })));
   }
}
