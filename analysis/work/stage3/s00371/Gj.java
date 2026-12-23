package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

public class Gj extends Ay<Gj> {
   protected final pJ ahy;
   protected aBM ahz;
   protected final VJ Kl;
   protected final Gl ahA;
   protected Ae<?> ahB;
   protected Gn ahC;
   protected Ah<?> ahD;
   protected AJ ahE;
   private pG ahF;
   private boolean selected;
   protected BufferedImage ahG;
   protected boolean ahH = false;
   protected boolean ahI = false;
   protected zt ahJ;

   public Gj(pJ var1, aBM var2, VJ var3) {
      this.ahy = var1;
      this.Kl = var3;
      this.ahz = var2;
      this.bT("multiplayer-menu-server-listing-bac-server-container")
         .d(
            new zu[]{
               new zt()
                  .bT("multiplayer-menu-server-listing-bac-server-header")
                  .d(
                     new zu[]{
                        this.ahE = (AJ)((AJ)new AJ(gP.vy, gP.vx, this.isFavorite(), this.ES()).bT("multiplayer-menu-server-listing-bac-server-favicon"))
                           .bx(true),
                        new Ah(this.ahz.getName()).bT("multiplayer-menu-server-listing-bac-server-name"),
                        this.ahA = new Gl(var3.adi() ? -2L : var3.adj()).bT("multiplayer-menu-server-listing-bac-server-ping").aH(2),
                        ((AO)new AO(LC.b("Connect")).bT("multiplayer-menu-server-listing-bac-server-connect tab-active")).f(new Gk(this))
                     }
                  ),
               new CX().bT("multiplayer-menu-server-listing-bac-server-divider")
            }
         );
      this.a(new Kc[]{Kc.TICK, Kc.MOUSE_DOUBLE_CLICK, Kc.MOUSE_CLICK});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2)) {
         if (var3 == 0) {
            this.ahy.a(this);
            return true;
         }

         if (this.ahF != null && var3 == 1) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      if (this.H(var1, var2) && var3 == 0) {
         if (!db.minecraft.VC()) {
            this.ahy.close();
            this.Kl.connect();
         }

         return true;
      } else {
         return false;
      }
   }

   public void EU() {
      this.ahA.a(-2L, db.minecraft.getProtocolVersion());
      this.ahC.ca("");
      this.ahD.ca("");
      this.ahH = false;
   }

   public boolean isSelected() {
      return this.selected;
   }

   public Gj a(pG var1) {
      this.ahF = var1;
      return this;
   }

   public Gj cl(boolean var1) {
      this.selected = var1;
      return this;
   }

   protected boolean isFavorite() {
      return false;
   }

   protected At.a ES() {
      return () -> {};
   }

   public boolean EV() {
      this.tick();
      return this.ahI;
   }

   public void cm(boolean var1) {
      this.ahI = var1;
   }

   public aBM EW() {
      return this.ahz;
   }
}
