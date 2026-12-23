package net.badlion.a;
import mc.*;

public class DO extends AM<DO> {
   public DO(aCN var1, String var2, String var3) {
      this.bT("tutorial-menu-step-2-selector")
         .d(
            new zu[]{
               new zt()
                  .bT("tutorial-menu-step-2-selector-line")
                  .d(
                     new zu[]{
                        ((Ab)((Ab)new Ab().bT("tutorial-menu-step-2-selector-icon")).a(var1)).bj(true),
                        new Ah(var2).bT("tutorial-menu-step-2-selector-text"),
                        new zt().bT("tutorial-menu-step-2-selector-icon")
                     }
                  ),
               new Ae(var3).bT("tutorial-menu-step-2-selector-image")
            }
         );
      this.c(Kc.MOUSE_CLICK);
   }
}
