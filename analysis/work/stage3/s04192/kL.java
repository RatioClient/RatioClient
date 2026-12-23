package net.badlion.a;
import mc.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class kL extends yM {
   private final AO<?> Dg;
   private final Ah<?> Dh;
   private final Ah<?> Di;
   private final AO<?> Dj;
   private AO<?> Dk;

   public kL(aFS var1, kB var2) {
      this.aN(true);
      this.aM(true);
      this.b(var2);
      AI var3 = null;
      AO var4 = null;
      boolean var5 = db.getInstance().fT().d(var1);
      boolean var6 = db.getInstance().fT().e(var1);
      if (var1.bxa() != null && !var1.bxa().isEmpty()) {
         var3 = (AI)((AI)new AI("data-pack-view-menu-preview", gP.yX, LC.b("View Preview")).bT("data-pack-view-menu-download data-pack-youtube"))
            .f(new kM(this, var1));
      }

      if (var1.bxc() != null && !var1.bxc().isEmpty()) {
         this.Dk = var4 = (AO)((AO)new AO(LC.b("Download Resource Pack")).bT("data-pack-view-menu-download")).f(new kN(this, var1));
      }

      ArrayList var7 = new ArrayList();
      int var8 = 0;

      for (String var10 : var1.Fe()) {
         String var11 = var1.bxj().get(var10);
         if (var11 == null && !var10.isEmpty()) {
            var11 = "datapack-" + var1.getId() + "-image-" + var8;
            db.jl.d(var11, var10, true);
            var1.bxj().put(var10, var11);
         }

         var7.add(var11);
         var8++;
      }

      Gs var12 = new Gs().bT("data-pack-view-menu-images");
      var12.p(var7);
      zu var13 = ((Ab)new Ab().bT("data-pack-view-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("data-pack-view-menu-title-container"))
                  .d(new zu[]{new Ah(var1.getName()).bT("data-pack-view-menu-title"), new AB("data-pack-view-menu").f(new kQ(this))}),
               new zt()
                  .bT("data-pack-view-menu-content")
                  .d(
                     new zu[]{
                        var12,
                        new zt()
                           .bT("data-pack-view-menu-stats")
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("data-pack-view-menu-stats-side")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Published By {0}", var1.amY())).bT("data-pack-view-menu-stat"),
                                          new Ah(LC.b("Created On {0}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(var1.bxg()))))
                                             .bT("data-pack-view-menu-stat"),
                                          new Ah(LC.b("Updated On {0}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(var1.bxh()))))
                                             .bT("data-pack-view-menu-stat"),
                                          new zt()
                                             .bT("data-pack-view-menu-stat-anchor")
                                             .d(
                                                new zu[]{
                                                   ((Ae)new Ae(gP.yU).bT("data-pack-view-menu-stat-icon")).bx(true).a(Ae.a.BOTH),
                                                   new Ah(LC.b("{0} views", var1.bxf() + (var5 ? 1 : 0))).bT("data-pack-view-menu-stat")
                                                }
                                             ),
                                          new zt()
                                             .bT("data-pack-view-menu-stat-anchor")
                                             .d(
                                                new zu[]{
                                                   ((Ae)new Ae(gP.yV).bT("data-pack-view-menu-stat-icon")).bx(true).a(Ae.a.BOTH),
                                                   this.Dh = new Ah<Ah<?>>(LC.b("{0} downloads", var1.anN() + (var6 ? 1 : 0))).bT("data-pack-view-menu-stat")
                                                }
                                             ),
                                          new zt()
                                             .bT("data-pack-view-menu-stat-anchor")
                                             .d(
                                                new zu[]{
                                                   ((Ae)new Ae(gP.yW).bT("data-pack-view-menu-stat-icon")).bx(true).a(Ae.a.BOTH),
                                                   this.Di = new Ah<Ah<?>>(LC.b("{0} likes", var1.bxe())).bT("data-pack-view-menu-stat")
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("data-pack-view-menu-stats-side")
                                    .d(
                                       new zu[]{
                                          var3,
                                          this.Dj = new AO<AO<AO<?>>>(LC.b("Download Pack")).bT("data-pack-view-menu-download").f(new kR(this, var1)),
                                          var4,
                                          this.Dg = new AO<AO<AO<?>>>(var1.bxi() ? LC.b("Unlike Pack") : LC.b("Like Pack"))
                                             .bT("data-pack-view-menu-download")
                                             .f(new kU(this, var1))
                                       }
                                    )
                              }
                           ),
                        new CX().bT("data-pack-view-menu-divider"),
                        new Ah(LC.b("Description")).bT("data-pack-view-menu-description-title"),
                        new Ah(var1.getDescription()).bT("data-pack-view-menu-description")
                     }
                  )
            }
         );
      this.p(var13);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
