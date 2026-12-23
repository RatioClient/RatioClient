package net.badlion.a;
import mc.*;

public class xO extends yM {
   public xO() {
      this.g(yQ.Aj());
      this.aN(true);
      this.aM(true);
      zu var1 = new zt()
         .bT("simple-theme-main-container")
         .d(
            new zu[]{
               new Ac(LC.b("Theme Selector")).e(new xP(this)),
               new Ah(LC.b("Select your menu theme")).bT("simple-theme-title-text"),
               new zt()
                  .bT("simple-theme-content-container")
                  .d(
                     new zu[]{
                        new DO(new aCN(-855051), LC.b("Transparent Theme"), hX.Ay).bT("simple-theme-selector").f(new xR(this)).j(new xQ(this)),
                        new DO(new aCN(-14737633), LC.b("Dark Theme"), hX.Az).bT("simple-theme-selector").f(new xT(this)).j(new xS(this))
                     }
                  ),
               new Ah(LC.b("Full Theme Customization will return in Badlion Client 3.5 for Insiders. Thanks for your patience and understanding."))
                  .bT("simple-theme-description-text")
            }
         );
      this.c(new zu[]{var1});
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fB();
   }
}
