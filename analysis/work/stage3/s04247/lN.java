package net.badlion.a;
import mc.*;

public class lN extends yM {
   public lN() {
      zu var1 = new zt()
         .bT("lite-editing-popup")
         .d(
            new zu[]{
               new zt()
                  .bT("lite-editing-tutorial-anchor")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("lite-editing-tutorial"))
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Gui Editing Explained")).bT("lite-editing-tutorial-title"),
                                 new Ah(LC.b("Mouse 1 - Hold | drag mod(s) or select multiple mods")).bT("lite-editing-tutorial-info"),
                                 new Ah(LC.b("Mouse 1 - Click | select mod")).bT("lite-editing-tutorial-info"),
                                 new Ah(LC.b("CTRL + Mouse 1 - Click | select multiple mods")).bT("lite-editing-tutorial-info"),
                                 new Ah(LC.b("Arrow keys to move selected mod(s) with precision")).bT("lite-editing-tutorial-info"),
                                 new Ah(LC.b("Select multiple mods to lock them together")).bT("lite-editing-tutorial-info"),
                                 new Ah(LC.b("Click anywhere to close")).bT("lite-editing-tutorial-info-bottom")
                              }
                           )
                     }
                  )
            }
         );
      this.zy().be(true).bf(true);
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4) {
         this.close();
      }

      return var4;
   }
}
