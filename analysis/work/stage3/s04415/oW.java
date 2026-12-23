package net.badlion.a;
import mc.*;

public class oW extends qZ {
   public oW() {
      this.aT(false);
   }

   @Override
   public Es<?> rJ() {
      return new oR(false);
   }

   @Override
   protected String sD() {
      return "skyblock-lite-profile-center-menu-center-main";
   }

   @Override
   protected void open() {
      if (db.getInstance().fu().hz().isTrue()) {
         db.getInstance().fI().a(oK.class, false);
      }

      super.open();
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fI().o(oK.class);
   }
}
