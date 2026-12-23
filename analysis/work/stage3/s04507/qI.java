package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public class qI extends yM {
   public qI(aCU var1, String var2, String var3, String var4, String var5, @NotNull Runnable var6, @NotNull Runnable var7) {
      this.aM(true);
      this.aO(false);
      this.aW(true);
      this.p(
         ((Ab)new Ab().bT("confirm-modal-container"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("confirm-modal-header")).d(new zu[]{new Ah(var2).bT("confirm-modal-header-title"), new AB("confirm-modal").f(this.d(var6))}),
                  new Fk().bT("confirm-modal-stripe"),
                  new zt()
                     .bT("confirm-modal-middle")
                     .d(new zu[]{new Bx(var1).bM(true).bT("confirm-modal-middle-cosmetic"), new Ah(var3).bT("confirm-modal-middle-description")}),
                  new zt()
                     .bT("confirm-modal-bottom")
                     .d(
                        new zu[]{
                           ((AO)new AO(var4).f(this.d(var6))).bT("confirm-modal-button"),
                           ((AO)new AO(var5).f(this.d(var7))).bT("confirm-modal-button confirm-modal-accept-button")
                        }
                     )
               }
            )
      );
      this.a(new yX(zc.CENTER, 200L));
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @NotNull
   private At.a d(@NotNull Runnable var1) {
      return () -> {
         this.close(false);
         var1.run();
      };
   }
}
