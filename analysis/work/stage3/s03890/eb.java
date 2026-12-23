package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;

@aBN
public class eb implements gl {
   private Xv.a openKey = Xv.a.KEY_RSHIFT;
   private boolean migratedKeys = false;
   private gm openKeybind = new gm(Xv.a.KEY_RSHIFT, false, false, false);
   private net.badlion.clientcommon.util.az quickSlideout = new net.badlion.clientcommon.util.az(false);
   private MutableDouble slideoutOpacity = new MutableDouble(0.6);

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.openKeybind.b(this.openKey);
         this.migratedKeys = true;
      }

      this.openKeybind.c(Xv.a.KEY_RSHIFT);
      var1.a(new gn(LC.b("Slideout"), LC.b("Toggle Slideout"), this.openKeybind, new ec(this)));
   }

   public gm jv() {
      return this.openKeybind;
   }

   public net.badlion.clientcommon.util.az jE() {
      return this.quickSlideout;
   }

   public MutableDouble jF() {
      return this.slideoutOpacity;
   }

   public static enum a {
      MODS,
      SETTINGS,
      PROFILES;
   }
}
