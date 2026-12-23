package net.badlion.a;
import mc.*;

public class arE extends aoX {
   public arE() {
      super("DemonlordSlayerTracker", aoU.INFERNO_DEMONLORD, db.jd.n("skyblockaddons", "slayers/demonlord.png"));
      this.h(new net.badlion.a.b(l.MIDDLE_CENTER, 0.5F, 0.5F, 251.0F, 236.0F, 1920, 1080));
      this.defaultBox.setPosition(l.MIDDLE_RIGHT, 0.4125F, 0.8278F);
      this.bC(240, 20);
   }

   @Override
   public String apv() {
      return "Demonlord Slayer Tracker";
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled()
         && (!this.hideWhenOOB.isTrue() || asw.getCurrentLocation() != null && asw.getCurrentLocation().isInNether() || ais.bhF.aGJ() == aoU.INFERNO_DEMONLORD);
   }

   @Override
   public void a(YO var1, float var2, boolean var3) {
      String var4 = LC.b("Show Only When in The Nether/Doing Demonlord Quest");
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
