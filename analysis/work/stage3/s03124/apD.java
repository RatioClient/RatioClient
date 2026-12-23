package net.badlion.a;
import mc.*;

public class apD extends ajU {
   public apD() {
      super("SkyblockAddonsSkillBar", ajW.BAR);
      this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.4087F, 0.9735F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showSkillBar.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showSkillBar.setValue(false);
      super.setDisabled();
   }

   @Override
   protected float getValue() {
      if (!ais.bhf.bat().isPresent()) {
         return 0.0F;
      } else {
         ash.a var1 = ais.bhf.g(ais.bhf.bat().get().bau());
         return (float)(var1.bay() / var1.baz());
      }
   }

   @Override
   protected WY g(ais var1) {
      return var1.skillBarColor;
   }

   @Override
   public String aDP() {
      return LC.b("Skill Bar");
   }
}
