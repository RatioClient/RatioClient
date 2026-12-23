package net.badlion.a;
import mc.*;

public class arJ extends aoX {
   public arJ() {
      super("TarantulaSlayerTracker", aoU.TARANTULA, db.jd.n("skyblockaddons", "slayers/tarantula.png"));
      this.defaultBox.setPosition(l.MIDDLE_RIGHT, 0.4125F, 0.5F);
      this.bC(210, 9);
   }

   @Override
   public String apv() {
      return "Tarantula Slayer Tracker";
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled()
         && (!this.hideWhenOOB.isTrue() || asw.getCurrentLocation() != null && asw.getCurrentLocation().isInSpidersDen() || ais.bhF.aGJ() == aoU.TARANTULA);
   }

   @Override
   public void a(YO var1, float var2, boolean var3) {
      String var4 = LC.b("Show Only When in the Spider's Den/Doing Tarantula Quest");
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
