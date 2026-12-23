package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collection;

public abstract class tU extends qH {
   protected Aa<?> Oq;
   protected String title;
   protected String Or;
   protected String Os;
   private boolean Ot;

   public tU(String var1, String var2, String var3) {
      this(var1, var2, var3, false);
   }

   public tU(String var1, String var2, String var3, boolean var4) {
      this.title = var1;
      this.Or = var2;
      this.Os = var3;
      this.Ot = var4;
      this.aM(true);
   }

   protected void setup() {
      zt var1 = new zt()
         .bT("replay-edit-popup-container" + (this.Ot ? "-corner" : ""))
         .d(
            new zu[]{
               new zt()
                  .bT("replay-edit-popup-main-container" + (this.Ot ? "-corner" : ""))
                  .d(
                     new zu[]{
                        this.Oq = new Aa<Aa<?>>(this.title).BU(),
                        ((Ab)new Ab().bT("replay-edit-popup-center-container")).l(this.wI()),
                        ((Ab)new Ab().bT("replay-edit-popup-bottom-container")).l(this.wJ())
                     }
                  )
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.minecraft.k(null);
   }

   public abstract Collection<zu<?>> wI();

   public Collection<zu<?>> wJ() {
      return Arrays.asList(
         ((AO)new AO(this.Or).f(new tV(this))).bT("replay-edit-popup-button"), ((AO)new AO(this.Os).f(new tW(this))).bT("replay-edit-popup-button")
      );
   }

   public void wK() {
      this.close();
   }

   public void wL() {
      this.close();
   }
}
