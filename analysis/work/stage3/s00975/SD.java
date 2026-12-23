package net.badlion.a;
import mc.*;

final class SD extends Up {
   private final Up aJu = Up.dF(PP.aGA.translate("options.graphics.fast.tooltip"));
   private final Up aJv = Up.dF(PP.aGA.translate("options.graphics.fancy.tooltip"));
   private final Up aJw = Up.dF(PP.aGA.translate("options.graphics.fabulous.tooltip", PP.aGA.translate("options.graphics.fabulous")));

   SD(boolean var1) {
      super(var1);
   }

   @Override
   public String[] Tx() {
      switch (db.minecraft.getGameSettings().ahG()) {
         case 0:
            return this.aJu.Tx();
         case 1:
            return this.aJv.Tx();
         case 2:
            return this.aJw.Tx();
         default:
            return null;
      }
   }
}
