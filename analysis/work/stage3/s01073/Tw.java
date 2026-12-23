package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Tw implements Ui<Ql> {
   Tw(Tr var1, Qd var2) {
      this.aKk = var1;
      this.aKm = var2;
   }

   public void d(@Nullable Ql var1) {
      if (!var1.getDisplayName().equals(db.jV.bGz().cRw)) {
         db.jV.bGz().bGG();
         db.jV.nb(var1.getDisplayName());
         Tr.a(this.aKk, this.aKm);

         try {
            db.jV.bGz().bGF();
         } catch (Exception var3) {
            Tr.LC().error("Error while reloading {}", db.jV.bGz().cRw, var3);
         }
      }
   }
}
