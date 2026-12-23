package net.badlion.a;
import mc.*;

public class DL<T> extends AM<DL<T>> {
   public DL(String var1, String var2) {
      this.bT("tutorial-menu-step-3-menu-selector")
         .d(
            new zu[]{
               new zt()
                  .bT("tutorial-menu-step-content-column-container")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("tutorial-menu-step-image-text-container")).y(new Ah(var1).bT("tutorial-menu-step-image-text")),
                        new Ae(var2).bT("tutorial-menu-step-3-menu-selector-image")
                     }
                  )
            }
         );
   }
}
