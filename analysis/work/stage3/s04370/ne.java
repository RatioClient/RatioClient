package net.badlion.a;
import mc.*;

import java.util.Set;

public class ne extends nc {
   private final long GK = System.currentTimeMillis();
   private Yq GL;

   public ne() {
      zu var1 = ((Ab)new Ab().bT("popup-new-mods-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(
                     new zu[]{
                        new Ah(LC.b("Check out these new features in {0}!", "BLC 4.4.4")).bT("popup-menu-header-title-small"),
                        new AB("popup-new-mods-menu").f(() -> this.close())
                     }
                  ),
               new zt().bT("cmm-mods-container-anchor").y(this.so())
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private zt so() {
      zt var1 = new zt().bT("new-mods-container-main");
      Set var2 = db.getInstance().getWrapper().getModProfileManager().aol();

      for (net.badlion.clientcommon.util.bo var4 : db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCi()) {
         for (Yq var6 : var4.bCp()) {
            if (var2.contains(var6.getClass())) {
               var1.y(new FW(var6, var4, "cmm"));
            }
         }
      }

      return var1;
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().getWrapper().getModProfileManager().aoe();
      db.getInstance().fI().k(nc.rb());
      if (this.GL != null) {
         yM var2 = db.getInstance().fI().r(nc.rb());
         if (var2 instanceof nc) {
            ((nc)var2).d(this.GL);
         }
      }
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      if (var3 == 0 && this.GK + 100L < System.currentTimeMillis() && !this.H(var1, var2) && !db.getInstance().fI().Ah()) {
         this.close();
         return true;
      } else {
         return super.p(var1, var2, var3);
      }
   }

   @Override
   public void d(Yq var1) {
      this.GL = var1;
   }

   protected CY rN() {
      return null;
   }
}
