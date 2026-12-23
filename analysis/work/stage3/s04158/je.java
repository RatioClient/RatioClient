package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class je extends qH {
   protected final List<Bu> BB = new ArrayList<>();
   protected aDt BC;

   public je() {
      this.pO();
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   protected void pO() {
      this.BB.clear();
      Ab var1 = (Ab)((Ab)new Ab().bT("cosmetics-outfit-menu-container"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("cosmetics-outfit-menu-header-container"))
                  .d(new zu[]{new Ah(LC.b("Outfits")).bT("cosmetics-outfit-menu-title"), new AB("cosmetics-outfit-menu").f(new jf(this))}),
               new zt()
                  .bT("cosmetics-outfit-menu-outfits-anchor")
                  .d(new zu[]{((Ab)((Ab)new Ab().bT("cosmetics-outfit-menu-outfits-container")).l(this.pP())).y(this.pR())}),
               ((Ab)new Ab().bT("cosmetics-outfit-menu-footer-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).bT("cosmetics-outfit-menu-footer-cancel-btn")).f(new net.badlion.a.jg(this)),
                        ((AO)new AO(LC.b("Apply")).bT("cosmetics-outfit-menu-footer-apply-btn")).f(new jh(this))
                     }
                  )
            }
         );
      this.p(var1);
   }

   protected Collection<zu<?>> pP() {
      aDu var1 = db.getInstance().eY().bsF();
      ArrayList var2 = new ArrayList();

      for (aDt var4 : var1.buM()) {
         zu var5 = this.a(var4, new jj(this, var1, var4), new jk(this, var1, var4));
         var2.add(var5);
      }

      return var2;
   }

   protected zu<?> a(aDt var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<Boolean> var3) {
      Bu var4 = new Bu(var1, var2, var3);
      var4.k(new jl(this, var1, var4));
      this.BB.add(var4);
      return var4;
   }

   protected net.badlion.clientcommon.util.cx<Boolean> pQ() {
      return var1 -> {
         aCX var2 = db.getInstance().eY();
         String var3 = this.az(LC.b("Outfit {0}", var2.bsF().buM().size() + 1));
         aDt var4 = new aDt(var3);

         for (aCU var7 : var2.bsc().bwP().buE()) {
            switch (var7.brv()) {
               case INSIDER_NAMETAG_BORDER:
               case INSIDER_NAMETAG_ICON:
               case INSIDER_NAMETAG_MESSAGE:
               case BLC_NAMETAG_ICON:
               case HD_SKIN:
               case SUPPORTER_PASS_ICON:
                  break;
               default:
                  var4.buK().add(var7);
            }
         }

         var2.bsF().a(var4);
         var2.bsF().buM().add(var4);
         yM var8 = db.getInstance().fI().j((Class<? extends yM>)this.getClass());
         if (var8 != null) {
            var8.focus();
         }
      };
   }

   protected Ay<?> pR() {
      return new Bj().j(this.pQ());
   }

   protected String az(String var1) {
      for (aDt var3 : db.getInstance().eY().bsF().buM()) {
         if (var3.getName().equalsIgnoreCase(var1)) {
            var1 = var1 + " (1)";
            return this.az(var1);
         }
      }

      return var1;
   }
}
