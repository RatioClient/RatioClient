package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class xG extends xU {
   private zu<?> a(IR var1, String var2, aCN var3, aCN var4) {
      IS var5 = db.getInstance().fI().zX();
      aCN var6 = this.TW.Hx() ? null : aCN.afV.brk();
      if (var6 != null) {
         var6.dL(0.45F);
      }

      return new zt()
         .bT("theme-manager-left-container-line")
         .d(
            new zu[]{
               new zt()
                  .bT("theme-manager-lite-left-container-line-anchor")
                  .d(
                     new zu[]{
                        new AY(var3)
                           .g(new xJ(this, var3))
                           .i(new xI(this, var5, var1))
                           .bT("theme-manager-lite-left-container-line-color")
                           .bK(!this.TW.Hx())
                           .k(new xH(this)),
                        ((Ah)new Ah(var2).bT("theme-manager-left-container-line-text")).e(var6 == null ? null : new xK(this, var6)),
                        this.TW.Hx() && var3.isEnabled()
                           ? ((AC)((AC)new AC(gP.vL).bT("theme-manager-left-container-color-reset")).d(new zu[]{new II(LC.b("Reset this color to default"))}))
                              .f(new xL(this, var4, var3, var5, var1))
                           : null,
                        this.TW.Hx() ? null : new II(LC.b("Built-in themes cannot be customized!")).a(IJ.a.MOUSE_BOTTOM)
                     }
                  )
            }
         );
   }

   @Override
   protected zt yj() {
      return new zt()
         .bT("theme-manager-content-container")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("theme-manager-lite-left-container"))
                  .d(
                     new zu[]{
                        new zt().bT("theme-manager-lite-header-container").d(new zu[]{new Ah(LC.b("Themes")).bT("theme-manager-lite-left-header")}),
                        new zt()
                           .bT("theme-manager-lite-header-container")
                           .d(new zu[]{new Ah(LC.b("Customize and make your own theme")).bT("theme-manager-lite-left-sub-header")}),
                        new CX().bT("theme-manager-lite-divider"),
                        this.Sq,
                        this.Ss = ((AO)new AO(LC.b("Create New Theme")).bj(true)).f(new xM(this)),
                        this.bA(LC.b("Colors")),
                        this.Sr = new Fa(!Sp)
                           .bT("theme-manager-insider-container")
                           .e(
                              this.a(this.TW, LC.b("Toggle Button"), this.TW.HR(), this.TW.Hy().HR()),
                              this.a(this.TW, LC.b("Toggle Button Hover"), this.TW.HS(), this.TW.Hy().HS()),
                              this.a(this.TW, LC.b("Slider"), this.TW.HT(), this.TW.Hy().HT()),
                              this.a(this.TW, LC.b("Toggle Switch"), this.TW.HQ(), this.TW.Hy().HQ()),
                              this.a(this.TW, LC.b("Buttons & Tabs"), this.TW.HM(), this.TW.Hy().HM()),
                              this.a(this.TW, LC.b("Buttons & Tabs Hover"), this.TW.HN(), this.TW.Hy().HN()),
                              this.a(this.TW, LC.b("Scrollbar"), this.TW.HO(), this.TW.Hy().HO()),
                              this.a(this.TW, LC.b("Selected Outline"), this.TW.HP(), this.TW.Hy().HP())
                           )
                     }
                  ),
               new zt()
                  .bT("theme-manager-center-container")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("theme-manager-lite-example-container"))
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Example Elements")).bT("theme-manager-example-header"),
                                 new zt()
                                    .bT("theme-manager-lite-example-row")
                                    .d(
                                       new zu[]{
                                          new zt()
                                             .bT("theme-manager-lite-example-element")
                                             .d(
                                                new zu[]{
                                                   new Ah(LC.b("Toggle Switch: ")).bT("theme-manager-example-label"),
                                                   new Aw(new MutableBoolean(true)).bT("theme-manager-example-switch")
                                                }
                                             ),
                                          new zt()
                                             .bT("theme-manager-lite-example-element")
                                             .d(
                                                new zu[]{
                                                   new Ah(LC.b("Toggle Button: ")).bT("theme-manager-example-label"),
                                                   new Au(new MutableBoolean(true)).bT("theme-manager-example-toggle")
                                                }
                                             ),
                                          new AO(LC.b("Example Button")).bT("theme-manager-lite-example-button tab-active")
                                       }
                                    ),
                                 new zt()
                                    .bT("theme-manager-lite-example-row")
                                    .d(
                                       new zu[]{
                                          new zt()
                                             .bT("theme-manager-lite-example-double-row")
                                             .d(
                                                new zu[]{
                                                   new Ah(LC.b("Example Slider")).bT("theme-manager-example-label"),
                                                   new Ir(new MutableDouble(10.0)).bT("theme-manager-example-slider").D(0.0F, 20.0F).aR(1.0F).aQ(10.0F),
                                                   new IB(LC.b("Example Tabs"), new String[]{LC.b("Example Tabs"), LC.b("Example Tabs"), LC.b("Example Tabs")})
                                                      .bT("theme-manager-example-tabs")
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("theme-manager-lite-example-row")
                                    .bT("theme-manager-lite-example-row-container")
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

   @Override
   protected void yk() {
      super.yk();
      this.Ss.bT("theme-manager-lite-left-container-header-button");
   }
}
