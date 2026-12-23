package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aot extends aoq {
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   private transient long blY;

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Twinclaws Alert"), this.enabled);
   }

   @aiK(
      aDT = 5
   )
   private void update() {
      if (System.currentTimeMillis() - this.blY >= 5000L) {
         this.aRr().forEach(var1 -> {
            String var2 = WY.getTextWithoutFormattingCodes(var1);
            if (var2.contains("TWINCLAWS")) {
               ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.b.TWINCLAWS, System.currentTimeMillis());
               ais.bha.gV("Use Holy Ice!");
               ais.bha.F(WY.AQUA.getModColor());
               this.blY = System.currentTimeMillis();
            }
         });
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue();
   }
}
