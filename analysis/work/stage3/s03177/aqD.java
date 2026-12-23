package net.badlion.a;
import mc.*;

public class aqD extends aqb {
   private aqC bOR = null;
   private String bOP = null;

   @Override
   public boolean p(Wr var1) {
      if (var1.afN() && asw.isOnSkyblock() && asw.isInDungeon()) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var2.aCJ().enableSpiritLeapOverlay.isFalse()) {
            return false;
         } else {
            UZ var3 = (UZ)db.minecraft.UP().Zb();
            if (var3.ZQ() != null) {
               String var4 = WY.getTextWithoutFormattingCodes(var3.ZQ());
               if (var4.equals("Spirit Leap")) {
                  return true;
               }

               if (var4.equals("Teleport to Player")) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public void KO() {
      if (this.bOR != null) {
         this.bOR.KO();
      }

      super.KO();
   }

   @Override
   public void a(Wr var1, int var2, int var3, float var4) {
      this.aVS();
   }

   @Override
   public boolean C(Class<?> var1) {
      return false;
   }

   @Override
   public void uY() {
      db.getInstance().fI().o(aqC.class);
      this.bOR = null;
   }

   @Override
   public void aVO() {
      db.getInstance().fI().d(this.bOR = new aqC(this.bOP));
   }

   public void js(String var1) {
      this.bOP = var1;
      if (this.bOR != null) {
         this.bOR.js(var1);
      }
   }
}
