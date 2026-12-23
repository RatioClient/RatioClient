package net.badlion.a;
import mc.*;

import java.util.Set;

class yN implements Runnable {
   yN(yM var1, Set var2) {
      this.Up = var1;
      this.Uo = var2;
   }

   @Override
   public void run() {
      if (db.minecraft.kA() == null) {
         db.getInstance().fI().l(yc.class);
      } else {
         db.getInstance().fI().zW();
      }

      db.getInstance()
         .fI()
         .a(new qk(LC.b("Something is broken!"), LC.b("A developer made a mistake and this menu isn't openable!"), LC.b("Confirm"), null, null), true);

      for (zu var2 : this.Uo) {
         StringBuilder var3 = new StringBuilder();

         for (String var5 : var2.getClasses()) {
            var3.append(var5).append(" ");
         }

         yM.access$000().error("Element: " + var2.getClass().getSimpleName() + " is stuck in state: " + var2.ns().name() + " with classes: " + var3);
      }
   }
}
