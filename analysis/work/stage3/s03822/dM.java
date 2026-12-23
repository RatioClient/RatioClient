package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;

@aBN
public class dM implements gl {
   private Xv.a openKey = Xv.a.KEY_G;
   private boolean migratedKeys = false;
   private gm openKeybind = new gm(Xv.a.KEY_G, false, false, false);
   private MutableDouble backgroundOpacity = new MutableDouble(0.6);
   private MutableDouble settingsBackgroundOpacity = new MutableDouble(0.6);
   private dS notificationPosition = dS.BOTTOM_RIGHT;
   private net.badlion.clientcommon.util.az showServerToFriends = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az notifyFriendStatus = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az notifyFavOnly = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az showLastOnline = new net.badlion.clientcommon.util.az(true);

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.openKeybind.b(this.openKey);
         this.migratedKeys = true;
      }

      this.openKeybind.c(Xv.a.KEY_G);
      var1.a(new gn(LC.b("Friends"), LC.b("Toggle Friends Menu"), this.openKeybind, new dN(this)));
   }

   public gm iZ() {
      return this.openKeybind;
   }

   @Deprecated
   public MutableDouble ja() {
      return this.backgroundOpacity;
   }

   @Deprecated
   public MutableDouble jb() {
      return this.settingsBackgroundOpacity;
   }

   public dS hF() {
      return this.notificationPosition;
   }

   public net.badlion.clientcommon.util.az jc() {
      return this.showServerToFriends;
   }

   public net.badlion.clientcommon.util.az jd() {
      return this.notifyFriendStatus;
   }

   public net.badlion.clientcommon.util.az je() {
      return this.notifyFavOnly;
   }

   public void a(dS var1) {
      this.notificationPosition = var1;
   }

   public net.badlion.clientcommon.util.az jf() {
      return this.showLastOnline;
   }
}
