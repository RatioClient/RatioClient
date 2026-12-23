package net.badlion.a;
import mc.*;

public class DM extends AM<DM> {
   private final hX acX;
   private final YB acY;

   public DM(hX var1, YB var2) {
      this.acX = var1;
      this.acY = var2;
      this.bT("tutorial-menu-step-4-profile-selector")
         .j(new DN(this, var1, var2))
         .d(
            new zu[]{
               new zD(this.acY.kr()).bT("tutorial-menu-step-4-profile-selector-image"),
               new Ah(this.acY.getName()).bT("tutorial-menu-step-4-profile-selector-text"),
               new Ah(this.acY.getDescription()).bT("tutorial-menu-step-4-profile-selector-subtext")
            }
         );
   }

   @Override
   public void onClick() {
      super.onClick();
      this.acX.a(this.acY);
   }
}
