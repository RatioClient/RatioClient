package net.badlion.a;
import mc.*;

import java.util.Iterator;

public class nr extends wD {
   public nr() {
      this.aT(false);
      this.DP.setEnabled(false);
   }

   @Override
   protected Es<?> sM() {
      return new nh();
   }

   @Override
   protected Es<?> sN() {
      String var1 = "center-blcs-menu-container";
      Es var2 = this.sM();
      return (Es<?>)var2.d(new zu[]{new zt().bT(var1).d(new zu[]{this.Ew = new zV().bT("lite-settings-center-blcs-menu-container-search").n(this.c(this.Rk))})});
   }

   @Override
   protected wF sO() {
      return wF.GENERAL;
   }

   public void rL() {
      if (this.FJ.st().isRegistered()) {
         Iterator var1 = this.FJ.st().getChildren().iterator();

         while (var1.hasNext()) {
            zu var2 = (zu)var1.next();
            var2.rE();
            var1.remove();
         }
      }
   }

   @Override
   protected void sP() {
      this.rL();
      ((nh)this.FJ).a(this);
      ((nh)this.FJ).am(false);
      if (this.FJ.st().isRegistered()) {
         this.FJ.st().Bl();
      }
   }
}
