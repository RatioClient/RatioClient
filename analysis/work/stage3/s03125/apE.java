package net.badlion.a;
import mc.*;

public class apE extends ajU {
   private transient String bMb = "";

   public apE() {
      super("SkyblockAddonsSkillTextBar", ajW.TEXT, 300, 16);
      this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.2951F, 0.6018F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showCollectionProgress.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showCollectionProgress.setValue(false);
      super.setDisabled();
   }

   @Override
   protected WY g(ais var1) {
      return var1.skillTextBarColor;
   }

   @Override
   protected String aHI() {
      if (db.getInstance().fD().isOpen()) {
         ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         StringBuilder var2 = new StringBuilder();
         if (var3.showSkillXPGained.isTrue()) {
            var2.append("+123 ");
         }

         if (var3.skillPercentageInsteadOfXP.isTrue()) {
            var2.append("40% ");
         } else {
            var2.append("(2000/5000) ");
         }

         if (var3.actionsUntilNextLevel.isTrue()) {
            var2.append(" - ").append(LC.b("{0} Left", 3000)).append(" ");
         }

         var2.setLength(var2.length() - 1);
         return var2.toString();
      } else {
         if (ais.bhf.bat().isPresent()) {
            ash.b var1 = ais.bhf.bat().get();
            if (System.currentTimeMillis() - var1.getTimestamp() < 3000L) {
               return this.bMb;
            }
         }

         return "";
      }
   }

   @Override
   protected void d(ais var1) {
      ajX var2 = null;
      if (db.getInstance().fD().isOpen()) {
         var2 = ajX.FARMING;
      } else if (ais.bhf.bat().isPresent() && !this.bMb.isEmpty()) {
         ash.b var3 = ais.bhf.bat().get();
         if (System.currentTimeMillis() - var3.getTimestamp() < 3000L) {
            var2 = var3.bau();
         }
      }

      if (var2 != null && !var2.getItem().isEmpty()) {
         this.a(var2.getItem(), 0, -1);
      }
   }

   @Override
   protected float e(ais var1) {
      return 20.0F;
   }

   public void iY(String var1) {
      this.bMb = var1;
   }

   @Override
   public String aDP() {
      return LC.b("Skill Bar");
   }
}
