package net.badlion.a;
import mc.*;

public class oX extends wD {
   public oX() {
      this.aT(false);
   }

   @Override
   protected Es<?> sM() {
      return new oR(false);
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
