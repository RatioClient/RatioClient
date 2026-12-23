package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Vo implements Vr {
   private static final Logger LOGGER = LogManager.getLogger(Vo.class);

   @Override
   public void abv() {
      this.t(kw.class);
   }

   @Override
   public void abw() {
      this.t(pJ.class);
   }

   @Override
   public void abx() {
      this.t(wx.rb());
   }

   @Override
   public void aby() {
      jn.a var1 = jn.a.YOUR_COSMETICS;
      if (MG.dh("cosmetics_landing_page_store")) {
         var1 = jn.a.STORE;
      }

      yM var2 = yQ.a(yQ.Am(), var1);
      db.minecraft.k(db.jd.abP().acM());
      db.getInstance().fI().d(var2, true);
      db.getInstance().eY().hh(false);
      yc.a(var1);
   }

   @Override
   public void abz() {
      db.minecraft.k(db.jd.abP().acM());
      yM var1 = db.getInstance().fI().l(lV.rb());
      var1.g(yQ.Am());
   }

   @Override
   public void abA() {
      this.t(nc.rb());
   }

   @Override
   public void abB() {
      this.t(im.class);
   }

   @Override
   public void abC() {
      this.t(pL.class);
   }

   @Override
   public void abD() {
      db.jF.b(aBZ.BLC_DM);
      this.t(iE.class);
   }

   @Override
   public void abE() {
      this.t(kW.class);
   }

   @Override
   public void abF() {
      this.t(wZ.class);
   }

   @Override
   public void abG() {
      this.t(ky.class);
   }

   @Override
   public void abH() {
      this.cT();
   }

   private void t(Class<? extends yM> var1) {
      db.minecraft.k(db.jd.abP().acM());
      yM var2 = db.getInstance().fI().l(var1);
      if (var2 != null) {
         var2.g(yQ.Am());
      } else {
         LOGGER.error("Attempted to open new menu from escape menu which is null. Class used: {}", var1);
      }
   }
}
