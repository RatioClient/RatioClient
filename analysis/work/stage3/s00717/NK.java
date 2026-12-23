package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public abstract class NK extends NH {
   protected final List<PM> aCF = new ArrayList<>();
   protected final int animationSpeed;
   protected int aCG;

   public NK(int var1) {
      super(false);
      this.animationSpeed = var1;
   }

   @Override
   public void tick() {
      if (this.aCk > 0 && this.aCk % this.animationSpeed == 0) {
         this.aCG++;
         if (this.aCG >= this.aCF.size()) {
            this.aCG = 0;
         }
      }

      PM var1 = this.aCF.get(this.aCG);
      NH.a(var1, this.aCn);
      super.tick();
   }
}
