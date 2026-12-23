package net.badlion.a;
import mc.*;

import java.util.Collection;

public class Lw extends Lk {
   private boolean arI = false;

   public Lw() {
      super(4.0F);
   }

   @Override
   public void LK() {
      if (this.isEnabled()) {
         this.r(db.minecraft.VG());
      } else {
         this.arI = false;
      }

      super.LK();
   }

   @Override
   public boolean isSupported() {
      return this.isEnabled() && this.arI;
   }

   public boolean a(UJ var1) {
      if (!this.isEnabled()) {
         return false;
      } else {
         net.badlion.clientcommon.mods.render.d var2 = db.getInstance().getWrapper().getActiveModProfile().getParticles();
         return var2.getGlowPotionParticles().isTrue() && var1.XT() ? true : var2.getGlowSharpnessParticles().isTrue() && var1.XU();
      }
   }

   private boolean isEnabled() {
      net.badlion.clientcommon.mods.render.d var1 = db.getInstance().getWrapper().getActiveModProfile().getParticles();
      return super.isSupported() && var1.hasParticleGlow();
   }

   private void r(Collection<UJ> var1) {
      if (this.isEnabled()) {
         for (UJ var3 : var1) {
            if (this.a(var3)) {
               this.arI = true;
               return;
            }
         }
      }

      this.arI = false;
   }
}
