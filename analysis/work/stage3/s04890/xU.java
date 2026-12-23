package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class xU extends yM {
   public static boolean Sp = false;
   protected final Dm Sq;
   protected Fa Sr;
   protected Ay<?> Ss;

   public xU() {
      this.g(yQ.Aj());
      this.aN(true);
      IS var1 = db.getInstance().fI().zX();
      this.Sq = new Dm(this, var1, new xV(this, var1)).bT("theme-manager-style-dropdown");
      Ab var2 = (Ab)((Ab)new Ab().bT("theme-manager-main-container")).d(new zu[]{new Ac(LC.b("Theme Manager")).e(new xW(this)), this.yj()});
      if (Sp) {
         this.yk();
      } else if (db.getInstance().getWrapper().getPermissions().contains("insider")) {
         this.yk();
      }

      this.p(var2);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   protected zu<?> bA(String var1) {
      return ((Ab)new Ab().bT("theme-manager-left-container-header")).d(new zu[]{new Ah(var1).bT("theme-manager-left-container-header-text")});
   }

   private zu<?> a(IR var1, String var2, aCN var3, aCN var4) {
      IS var5 = db.getInstance().fI().zX();
      return new zt()
         .bT("theme-manager-left-container-line")
         .d(
            new zu[]{
               new Ah(var2).bT("theme-manager-left-container-line-text"),
               new zt()
                  .bT("theme-manager-left-container-line-anchor")
                  .d(
                     new zu[]{
                        this.TW.Hx() && var3.isEnabled()
                           ? ((AC)new AC(gP.vL).f(new xX(this, var4, var3, var5, var1))).bT("theme-manager-left-container-line-reset")
                           : null,
                        (zu)(this.TW.Hx()
                           ? new AY(var3).g(new xZ(this, var3)).i(new xY(this, var5, var1)).bT("theme-manager-left-container-line-color")
                           : (zu)((Ab)((Ab)new Ab().bT("theme-manager-left-container-line-color")).Bc()).a(var3))
                     }
                  )
            }
         );
   }

   protected zt yj() {
      IR var1 = this.TW.Hy() != null ? this.TW.Hy() : this.TW;
      return new zt()
         .bT("theme-manager-content-container")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("theme-manager-left-container"))
                  .d(
                     new zu[]{
                        new Ah(LC.b("Themes")).bT("theme-manager-left-header"),
                        new Ah(LC.b("Customize and make your own theme")).bT("theme-manager-left-sub-header"),
                        this.bA(LC.b("Pick a Theme"))
                           .y(
                              this.Ss = (Ay<?>)((AC)((AC)new AC(gP.vt).f(new ya(this))).bT("theme-manager-left-container-header-button"))
                                 .b(Ae.a.HORIZONTAL)
                                 .bj(true)
                           ),
                        this.Sq,
                        this.Sr = new Fa(!Sp)
                           .bT("theme-manager-insider-container")
                           .e(
                              this.bA(LC.b("Colors")),
                              this.a(this.TW, LC.b("Toggle Switch Color"), this.TW.HQ(), var1.HQ()),
                              this.a(this.TW, LC.b("Special Button Color"), this.TW.HM(), var1.HM()),
                              this.a(this.TW, LC.b("Special Button Hover Color"), this.TW.HN(), var1.HN()),
                              this.a(this.TW, LC.b("Scrollbar Color"), this.TW.HO(), var1.HO()),
                              this.a(this.TW, LC.b("Selected Outline Color"), this.TW.HP(), var1.HP())
                           )
                     }
                  ),
               new zt()
                  .bT("theme-manager-center-container")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("theme-manager-example-container"))
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Example Elements")).bT("theme-manager-example-header"),
                                 new zt()
                                    .bT("theme-manager-example-row")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Toggle Switch: ")).bT("theme-manager-example-label"),
                                          new Aw(new MutableBoolean(true)).bT("theme-manager-example-switch"),
                                          new AO(LC.b("Example Button")).bT("theme-manager-example-button tab-active")
                                       }
                                    ),
                                 new zt()
                                    .bT("theme-manager-example-row")
                                    .d(
                                       new zu[]{
                                          ((Ab)new Ab().bT("theme-manager-example-scroll"))
                                             .d(
                                                new zu[]{
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text"),
                                                   new Ah(LC.b("Example Scroll")).bT("theme-manager-example-scroll-text")
                                                }
                                             ),
                                          ((Ab)new Ab().bT("theme-manager-example-outline"))
                                             .d(new zu[]{new Ah(LC.b("Example Selected Outline")).bT("theme-manager-example-scroll-text")})
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
   }

   protected void yk() {
      Sp = true;
      this.Ss.bj(false);
      this.Sr.cj(false);
   }

   public void yl() {
      zu var1 = this.Sr.Et();
      float var2 = var1.Bj().Bz().nC();
      xU var3 = (xU)db.getInstance().fI().j((Class<? extends yM>)this.getClass());
      var3.Sr.Et().Bj().Bz().y(var2);
   }
}
