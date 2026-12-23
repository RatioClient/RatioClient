package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;

public class qK extends qk {
   public qK() {
      super(
         LC.b("Upgrade Today!"),
         LC.b("Come check out the store and see what being a member of Badlion's Premium is all about!"),
         LC.b("Purchase"),
         LC.b("Cancel"),
         new qL()
      );
   }

   @Override
   protected List<zu<?>> h(String var1, String var2) {
      return Arrays.asList(((Ae)new Ae(gP.zK).bT("premium-popup-banner")).bx(true), ((Ah)new Ah(var2).bT("popup-menu-label")).bT(var1 + "-popup-menu-label"));
   }
}
