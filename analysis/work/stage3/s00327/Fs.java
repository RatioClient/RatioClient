package net.badlion.a;
import mc.*;

public class Fs extends Ay<Fs> {
   public Fs(net.badlion.clientcommon.mods.render.bF var1) {
      this.bT("mod-options-custom-text");
      this.d(
         new zu[]{
            new zt()
               .bT("mod-options-custom-text-anchor")
               .d(new zu[]{new Ae(gP.vN).bT("mod-options-custom-text-icon"), new Ah(LC.b("Customize Text")).bT("mod-options-custom-text-text")}),
            new Ae(gP.wo).bT("mod-options-custom-text-icon")
         }
      );
      this.f(new Ft(this, var1));
   }
}
