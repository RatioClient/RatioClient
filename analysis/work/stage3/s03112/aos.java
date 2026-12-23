package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aos extends aoq {
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Steak Stake Alert"), this.enabled);
   }

   @aiK(
      aDT = 5
   )
   private void update() {
      this.aRr().forEach(var0 -> {
         String var1 = WY.getTextWithoutFormattingCodes(var0);
         if (var1.contains("Bloodfiend") && var1.contains("҉")) {
            ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.STEAK_STAKE, System.currentTimeMillis());
            ais.bha.E(WY.DARK_BLUE.getModColor());
         }
      });
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue();
   }
}
