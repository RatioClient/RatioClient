package net.badlion.a;
import mc.*;

class abx implements Iq.a {
   abx(abq var1) {
      this.aUT = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      abq.b(this.aUT).setValue(var2);
      if (this.aUT.isEnabled() && !var1.Gr()) {
         db.minecraft.Vg();
      }
   }
}
