package net.badlion.a;
import mc.*;

public class arF extends aoX {
   public arF() {
      super("RevenantSlayerTracker", aoU.REVENANT, db.jd.n("skyblockaddons", "slayers/revenant.png"));
      this.h(new net.badlion.a.b(l.MIDDLE_CENTER, 0.5F, 0.5F, 251.0F, 200.0F, 1920, 1080));
      this.defaultBox.setPosition(l.MIDDLE_RIGHT, 0.4125F, 0.1723F);
      this.bC(185, 13);
   }

   @Override
   public String apv() {
      return "Revenant Slayer Tracker";
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled()
         && (
            this.hideWhenOOB.isFalse()
               || asw.getCurrentLocation() == asw.GRAVEYARD
               || asw.getCurrentLocation() == asw.COAL_MINE
               || ais.bhF.aGJ() == aoU.REVENANT
         );
   }

   @Override
   public void a(YO var1, float var2, boolean var3) {
      String var4 = LC.b("Show Only When in the Crypts/Doing Revenant Quest");
      var1.a(YJ.GENERAL)
         .b(
            var4,
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     (zu)((Ah)new Ah(var4).bT("mod-list-options-option-sub-option-label")).aa(var2 - 100.0F),
                     new Aw(this.hideWhenOOB).bT("mod-list-options-option-sub-option-toggle")
                  }
               )
         );
      super.a(var1, var2, var3);
   }
}
