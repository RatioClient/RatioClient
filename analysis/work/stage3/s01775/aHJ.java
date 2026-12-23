package net.badlion.a;
import mc.*;

import java.net.URI;
import java.net.URISyntaxException;

class aHJ implements At.a {
   aHJ(aHI var1, String var2) {
      this.cBk = var1;
      this.cBj = var2;
   }

   @Override
   public void onClick() {
      if (db.minecraft.getGameSettings().agy()) {
         try {
            URI var1 = new URI(this.cBj);
            if (db.minecraft.getGameSettings().agz()) {
               db.minecraft.k(db.jd.abP().a(new aHK(this, var1), this.cBj, 0, false));
            } else {
               db.minecraft.b(var1);
            }
         } catch (URISyntaxException var2) {
         }
      }
   }
}
