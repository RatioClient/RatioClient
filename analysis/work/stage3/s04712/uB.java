package net.badlion.a;
import mc.*;

import java.io.File;
import org.apache.commons.lang3.mutable.MutableInt;

public class uB extends uT {
   @Override
   protected void k(zu<?> var1) {
      zt var2 = new zt().bT("lite-resource-pack-menu-anchor").d(new zu[]{var1.bT("lite-resource-pack-menu-container")});
      super.k(var2);
   }

   @Override
   protected zu<?> wQ() {
      return ((Ab)((Ab)new Ab().bT("resource-pack-menu-footer-container")).bT("lite-resource-pack-menu-footer-container"))
         .d(
            new zu[]{
               new AO("lite-resource-pack-menu-footer", uT.PD).f(new uC(this)),
               new AO("lite-resource-pack-menu-footer", uT.PE).f(new uD(this)),
               new AO("lite-resource-pack-menu-footer", LC.b("Apply")).f(new uE(this)),
               new AO("lite-resource-pack-menu-footer", LC.b("Done")).f(new uF(this))
            }
         );
   }

   @Override
   protected HE a(File var1, String var2) {
      return new Hu(this, var1, this.PF, var2);
   }

   @Override
   protected zu<?> wR() {
      return ((AM)((AM)new AM().bT("lite-resource-pack-menu-background-toggle")).j(new uH(this)).f(new uG(this)))
         .d(new zu[]{new Ae(gP.vS).bT("lite-resource-pack-menu-background-toggle-icon"), new II(LC.b("Toggle Panorama Background"))});
   }

   @Override
   protected HB a(WK var1, int var2, MutableInt var3) {
      return new HB("lite-resource-pack-menu-column-resource-pack-title", this, var1, var2, var3);
   }

   @Override
   protected zu<?> wS() {
      return new Dg<>(this.PL, uT.a.values(), new uI(this), new uJ(this)).bT("resource-pack-menu-column-header-sort-dropdown");
   }
}
