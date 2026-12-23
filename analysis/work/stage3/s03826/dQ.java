package net.badlion.a;
import mc.*;

@aBN
public class dQ implements gl {
   private gm openKeybind = new gm(Xv.a.KEY_P, true, false, false);
   private final net.badlion.clientcommon.util.az joinLeaveNotifications = new net.badlion.clientcommon.util.az(true);

   @Override
   public void registerKeybinds(Yr var1) {
      this.openKeybind.a(Xv.a.KEY_P, true, false, false);
      var1.a(new gn(LC.b("Party"), LC.b("Open Party Menu"), this.openKeybind, new dR(this)));
   }

   public gm jv() {
      return this.openKeybind;
   }

   public net.badlion.clientcommon.util.az jw() {
      return this.joinLeaveNotifications;
   }
}
