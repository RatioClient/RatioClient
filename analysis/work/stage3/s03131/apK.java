package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class apK extends apI {
   public apK() {
      super("SkyblockRiftTimeTextBar", ajW.TEXT);
   }

   @Override
   public MutableBoolean aVg() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableRiftTimerText;
   }

   @Override
   protected String aHI() {
      return asA.an(this.aVe() * 1000L);
   }

   @Override
   protected WY g(ais var1) {
      return db.getInstance().getActiveModProfile().getSkyblockAddons().riftTimerTextColor;
   }

   @Override
   public String aDP() {
      return LC.b("Rift Timer Tex");
   }
}
