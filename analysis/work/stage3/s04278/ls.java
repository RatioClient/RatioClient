package net.badlion.a;
import mc.*;

public class ls extends yM implements lC {
   private final II DG;
   private final II DH;
   private final net.badlion.a.zq DI;
   private final zt DJ;
   private final zu<?> DK;
   private final zu<?> DL;
   private final zu<?> DM;
   private boolean sz;
   private final dF betterframesConfig = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();

   public ls() {
      this.DM = ((Ab)new Ab().bT("editing-tutorial"))
         .d(
            new zu[]{
               new Ah(LC.b("Gui Editing Explained")).bT("editing-tutorial-title"),
               new Ah(LC.b("Mouse 1 - Hold | drag mod(s) or select multiple mods")).bT("editing-tutorial-info"),
               new Ah(LC.b("Mouse 1 - Click | select mod")).bT("editing-tutorial-info"),
               new Ah(LC.b("CTRL + Mouse 1 - Click | select multiple mods")).bT("editing-tutorial-info"),
               new Ah(LC.b("Arrow keys to move selected mod(s) with precision")).bT("editing-tutorial-info"),
               new Ah(LC.b("Select multiple mods to lock them together")).bT("editing-tutorial-info"),
               new Ah(LC.b("Click anywhere to close")).bT("editing-tutorial-info-bottom")
            }
         );
      zu var1 = new zt()
         .bT("editing-full-screen-anchor")
         .y(
            new zt()
               .bT("editing-anchor")
               .d(
                  new zu[]{
                     this.DK = new zt().bT("editing-anchor-popup"),
                     new zt()
                        .bT("editing-anchor-button")
                        .d(
                           new zu[]{
                              ((AC)new AC(gP.vA).bT("editing-anchor-button-btn")).f(new lu(this)),
                              this.DJ = new zt()
                                 .bT("editing-align-anchor")
                                 .d(
                                    new zu[]{
                                       new Ah(LC.b("Alignment")).bT("editing-align-text"),
                                       this.DI = new net.badlion.a.zq(null, null).a(new net.badlion.a.lt(this))
                                    }
                                 )
                                 .bj(db.getInstance().fD().mV().mN().size() <= 0)
                           }
                        )
                  }
               )
         );
      this.DL = ((Ab)new Ab().bT("editing-anchor-popup-container"))
         .d(
            new zu[]{
               ((AC)new AC("editing-anchor-popup-button", gP.wP).f(new lv(this)))
                  .y(
                     this.DG = new II(this.betterframesConfig.getSnapFitting().isTrue() ? LC.b("Disable mod snapping") : LC.b("Enable mod snapping"))
                        .a(IJ.a.RIGHT)
                  ),
               ((AC)new AC("editing-anchor-popup-button", gP.wO).f(new lw(this)))
                  .y(
                     this.DH = new II(this.betterframesConfig.getEditAlignment().isTrue() ? LC.b("Hide alignment editor") : LC.b("Show alignment editor"))
                        .a(IJ.a.RIGHT)
                  ),
               ((AC)new AC("editing-anchor-popup-button", gP.vF).f(new net.badlion.a.lx(this))).y(new II(LC.b("Reset Defaults")).a(IJ.a.RIGHT)),
               ((AC)new AC("editing-anchor-popup-button", gP.vC).f(new lz(this))).y(new II(LC.b("Back")).a(IJ.a.RIGHT)),
               ((AC)new AC("editing-anchor-popup-button", gP.vD).f(new lA(this))).y(new II(LC.b("Help")).a(IJ.a.RIGHT))
            }
         );
      this.p(this.DM);
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public gG.a B(int var1, int var2) {
      gG.a var3 = super.B(var1, var2);
      return var3 == null ? db.getInstance().fD().mW().na() : var3;
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      if (this.DM.isRegistered()) {
         this.DM.rE();
         this.getElements().remove(this.DM);
      }

      return super.p(var1, var2, var3);
   }

   @Override
   public void tick() {
      super.tick();
      byte var1 = 0;
      byte var2 = 0;
      if (db.jG.k(Xv.a.KEY_LEFT)) {
         var1 = -1;
      } else if (db.jG.k(Xv.a.KEY_RIGHT)) {
         var1 = 1;
      } else if (db.jG.k(Xv.a.KEY_UP)) {
         var2 = -1;
      } else if (db.jG.k(Xv.a.KEY_DOWN)) {
         var2 = 1;
      }

      if (var1 != 0 || var2 != 0) {
         for (gq var4 : db.getInstance().fD().mV().mN()) {
            db.getInstance().fD().mV().a(var4.mz(), var4.mz().getX() + var1, var4.mz().getY() + var2);
         }
      }
   }

   @Override
   public net.badlion.a.zq qR() {
      return this.DI;
   }

   @Override
   public void af(boolean var1) {
      if (this.DJ != null) {
         this.DJ.bj(var1);
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fD().open();
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.minecraft.k(null);
      if (db.getInstance().fD().isOpen()) {
         db.getInstance().fD().close();
      }
   }
}
