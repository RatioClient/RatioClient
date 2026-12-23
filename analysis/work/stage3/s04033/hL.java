package net.badlion.a;
import mc.*;

import java.util.List;

public class hL extends yM {
   private AC<?> Al;
   private II Am;
   private Ec<?> Ar;

   public hL() {
      this.aM(false);
      this.p(
         new zt()
            .bT("escape-overlay-main")
            .d(
               new zu[]{
                  new zt()
                     .bT("escape-overlay-top")
                     .L(db.getInstance().fr().is1_21AndUp() ? 0.25F : 0.3F)
                     .d(
                        new zu[]{
                           this.Al = new AC<AC<AC<AC<AC<?>>>>>("escape-overlay", gP.vA)
                              .bT("escape-overlay-top-left")
                              .f(new hM(this))
                              .b(Ae.a.BOTH)
                              .d(new zu[]{this.Am = new II(LC.b("Extra Settings")).a(IJ.a.MOUSE_BOTTOM)}),
                           new zt().bT("escape-overlay-header").d(new zu[]{new zt().bT("escape-overlay-header-logo").d(new zu[]{new Fl("escape-overlay")})}),
                           new zt().bT("escape-overlay-spacer")
                        }
                     ),
                  new zt()
                     .bT("escape-overlay-bottom")
                     .d(
                        new zu[]{
                           new zt().bT("escape-overlay-bottom-left-half"),
                           new zt()
                              .bT("escape-overlay-bottom-right-half")
                              .d(
                                 new zu[]{
                                    new zt()
                                       .bT("escape-menu-search-container-mc")
                                       .y(
                                          this.Ar = !net.badlion.clientcommon.util.bf.hP
                                             ? null
                                             : new Ec<Ec<?>>(true).bT("escape-menu-search-field-container-mc")
                                       )
                                 }
                              )
                        }
                     )
               }
            )
      );
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public void X(boolean var1) {
      this.Al.f(var1, true);
      if (!var1) {
         this.Am.cD(true);
      }
   }

   @Override
   protected void oT() {
      List var1 = db.getInstance().getWrapper().getPermissions();
      if (!var1.contains("insider") && !var1.contains("premiumplus")) {
         db.getInstance().fI().a(hP.class, false);
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fI().o(hP.class);
   }

   @Override
   public void oZ() {
      Wr var1 = db.jd.abP().acL();
      Wr var2 = db.minecraft.US();
      if (!var1.getClass().isInstance(var2)) {
         db.minecraft.k(var1);
      }
   }

   @Override
   public void Y(boolean var1) {
      db.minecraft.k(null);
   }

   public Ec<?> pa() {
      return this.Ar;
   }
}
