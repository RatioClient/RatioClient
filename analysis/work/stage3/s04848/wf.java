package net.badlion.a;
import mc.*;

public class wf extends yM {
   @aBV
   public static final String QL = LC.translate("Move Schematic");
   @aBV
   public static final String QM = LC.b("Printer");
   private final EJ QN;
   private final EJ QO;
   private final EJ QP;
   private final AO<?> QQ;
   private final AO<?> QR;
   private wf.a QS;

   public wf() {
      this.aM(true);
      awP var1 = awE.ckW;
      boolean var2 = awE.ckT.getPrinter().dV();
      if (var2) {
         this.QS = wf.a.ON;
      } else {
         this.QS = wf.a.OFF;
      }

      HQ var3 = (HQ)new HQ(QL, LC.translate("Select the schematic to load"))
         .d(
            new zu[]{
               new zt()
                  .bT("schematica-menu-move-top")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("schematica-menu-move-top-section")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Materials")).bT("schematica-menu-move-top-section-label"),
                                 ((AO)new AO(LC.b("Materials")).f(new wg(this))).bT("schematica-menu-move-top-section-button")
                              }
                           ),
                        new zt()
                           .bT("schematica-menu-move-top-section")
                           .d(
                              new zu[]{
                                 new Ah(QM).bT("schematica-menu-move-top-section-label"),
                                 new AK("{0}", this.QS, wf.a.values(), new wp(this), new net.badlion.a.wq(this)).bT("schematica-menu-move-top-section-button")
                              }
                           ),
                        new zt()
                           .bT("schematica-menu-move-moving")
                           .d(
                              new zu[]{
                                 new Ah(QL).bT("schematica-menu-move-title"),
                                 new zt()
                                    .bT("schematica-menu-move-moving-controls")
                                    .d(
                                       new zu[]{
                                          this.QN = new EJ("X", new wr(this)).cl(String.valueOf(var1.em().getX())),
                                          this.QO = new EJ("Y", new ws(this)).cl(String.valueOf(var1.em().getY())),
                                          this.QP = new EJ("Z", new wt(this)).cl(String.valueOf(var1.em().getZ()))
                                       }
                                    ),
                                 new zt()
                                    .bT("schematica-menu-move-moving-controls")
                                    .d(
                                       new zu[]{
                                          ((AO)new AO(LC.b("Unload")).f(new ww(this))).bT("schematica-menu-move-moving-button"),
                                          this.QR = new AO<AO<AO<?>>>(LC.b("All")).f(new wu(this)).bT("schematica-menu-move-moving-button"),
                                          new EJ(null, new wv(this))
                                       }
                                    )
                              }
                           ),
                        new zt()
                           .bT("schematica-menu-move-operations")
                           .d(
                              new zu[]{
                                 new AO(LC.b("Operations")).bT("schematica-menu-move-title"),
                                 new zt()
                                    .bT("schematica-menu-move-operations-button-container")
                                    .d(
                                       new zu[]{
                                          this.QQ = new AO<AO<AO<?>>>(LC.b("Hide")).f(new wh(this)).bT("schematica-menu-move-operations-button"),
                                          ((AO)new AO(LC.b("Move Here")).f(new wi(this))).bT("schematica-menu-move-operations-button"),
                                          ((AO)new AO(LC.b("Flip")).f(new wj(this))).bT("schematica-menu-move-operations-button"),
                                          ((AO)new AO(LC.b("Rotate")).f(new wk(this))).bT("schematica-menu-move-operations-button"),
                                          new AK(LC.cW("Flip : {0}"), awE.clb, new Xe[]{Xe.UP, Xe.SOUTH, Xe.EAST}, new wl(this), new wm(this))
                                             .bT("schematica-menu-move-operations-button"),
                                          new AK(LC.cW("Rotate : {0}"), awE.clc, Xe.values(), new net.badlion.a.wn(this), new wo(this))
                                             .bT("schematica-menu-move-operations-button")
                                       }
                                    )
                              }
                           )
                     }
                  ),
               ((Ab)new Ab().bT("schematica-menu-move-footer-container"))
                  .d(
                     new zu[]{
                        new zt()
                           .bT("schematica-menu-move-footer-line")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Load Menu")).bT("schematica-menu-move-footer-label"),
                                 new Fe(db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jB(), LC.b("Schematica"))
                                    .bT("schematica-menu-move-footer-keybind")
                              }
                           ),
                        new zt()
                           .bT("schematica-menu-move-footer-line")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Export Menu")).bT("schematica-menu-move-footer-label"),
                                 new Fe(db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jD(), LC.b("Schematica"))
                                    .bT("schematica-menu-move-footer-keybind")
                              }
                           ),
                        new zt()
                           .bT("schematica-menu-move-footer-line")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Move Menu")).bT("schematica-menu-move-footer-label"),
                                 new Fe(db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jC(), LC.b("Schematica"))
                                    .bT("schematica-menu-move-footer-keybind")
                              }
                           )
                     }
                  )
            }
         );
      this.p(var3);
      this.zy().v(var3);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   static enum a {
      ON(LC.cW("On")),
      OFF(LC.cW("Off"));

      private final String value;

      private a(String var3) {
         this.value = var3;
      }

      public String getValue() {
         return LC.translate(this.value);
      }
   }
}
