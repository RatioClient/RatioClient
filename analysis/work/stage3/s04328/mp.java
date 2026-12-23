package net.badlion.a;
import mc.*;

import org.joml.Vector2i;

public class mp extends yM {
   private static final aCN Fz = new aCN(1.0F, 1.0F, 1.0F, 0.2F);
   private static final aCN FA = new aCN(1.0F, 1.0F, 1.0F, 1.0F);
   private final awk Fw;
   private final Ah<?> FB;
   private final zt FC;
   private final mo FD;

   public mp(awk var1) {
      this.Fw = var1;
      zu var2 = new zt()
         .bT("full-map-menu-root")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("full-map-full-screen-menu-container"))
                  .d(
                     new zu[]{
                        this.FD = new mo(var1)
                           .bT("full-map-menu-map")
                           .a(new mq(this, var1))
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("full-map-menu-header-anchor")
                                    .d(new zu[]{((Ab)new Ab().bT("full-map-menu-header")).d(new zu[]{this.a(XT.OVERWORLD), this.a(XT.NETHER), this.a(XT.END)})}),
                                 new zt()
                                    .bT("full-map-menu-sidebar-anchor")
                                    .d(
                                       new zu[]{
                                          ((Ab)new Ab().bT("full-map-menu-sidebar"))
                                             .d(
                                                new zu[]{
                                                   ((AC)((AC)new AC(gP.zB).bT("full-map-menu-icon-button")).f(new mr(this)))
                                                      .d(new zu[]{new II(LC.b("Open Waypoints")).a(IJ.a.MOUSE_BOTTOM)}),
                                                   ((AC)((AC)new AC(gP.zz).bT("full-map-menu-icon-button")).f(new ms(this, var1)))
                                                      .d(new zu[]{new II(LC.b("Center to Player")).a(IJ.a.MOUSE_BOTTOM)})
                                                }
                                             )
                                       }
                                    ),
                                 this.FC = new zt()
                                    .bT("full-map-menu-footer-anchor")
                                    .d(new zu[]{((Ab)new Ab().bT("full-map-menu-footer")).d(new zu[]{this.FB = new Ah<Ah<?>>("").bT("full-map-header-info")})})
                              }
                           )
                     }
                  )
            }
         );
      this.aO(false);
      this.p(var2);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      var1.a(new Vector2i((int)db.minecraft.UP().lO(), (int)db.minecraft.UP().lQ()));
   }

   private AC<?> a(XT var1) {
      gN var2;
      switch (var1) {
         case OVERWORLD:
            var2 = gP.zC;
            break;
         case NETHER:
            var2 = gP.zD;
            break;
         case END:
            var2 = gP.zE;
            break;
         default:
            throw new IllegalStateException("Unhandled dimension type " + var1);
      }

      return new AC<AC<AC<AC<AC<?>>>>>(var2)
         .f(new mu(this, var1))
         .h(new mt(this, var1))
         .bT("full-map-menu-icon-button")
         .d(new zu[]{new II(var1.getDisplay()).a(IJ.a.MOUSE_BOTTOM)});
   }
}
