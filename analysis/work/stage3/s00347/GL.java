package net.badlion.a;
import mc.*;

public class GL extends GK {
   public GL(aHU var1, boolean var2) {
      super(var2 ? var1.bzd() : var1.bzf(), var2 ? var1.bze() : var1.bzg(), new aCN(-592138));
      if (var2) {
         this.adb
            .d(
               new zu[]{
                  ((AC)new AC(gP.wt).f(new GM(this, var1))).bT("party-menu-invite-accept"),
                  ((AC)new AC(gP.wu).f(new GO(this, var1))).bT("party-menu-invite-deny")
               }
            );
      }
   }
}
