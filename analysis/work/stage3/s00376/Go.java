package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.Objects;

public class Go<T extends Go<?>> extends AM<T> {
   private final Ae<?> CF;
   private final Ah<?> ahP;
   private final Gn ahQ;
   private final Ah<?> ahR;
   private final Ae<?> ahS;
   private final Ah<?> ahD;
   private final Gl ahA;
   private pG ahF;
   private boolean selected;
   private VJ Kl;
   private BufferedImage ahG;

   public Go(VJ var1) {
      this.Kl = var1;
      String var2 = "";
      String var3 = "";
      String var4 = "";
      Xl var5 = null;
      BufferedImage var6 = null;
      int var7 = 0;
      long var8 = -2L;
      if (this.Kl != null) {
         if (this.Kl.getServerName() != null) {
            var2 = this.Kl.getServerName();
         }

         if (this.Kl.adg() != null) {
            var3 = this.Kl.adg();
         }

         if (this.Kl.adc() != null) {
            var4 = this.Kl.adc();
            var5 = this.Kl.add();
         }

         var6 = this.Kl.adf();
         var7 = this.Kl.adl();
         var8 = this.Kl.adi() ? -2L : this.Kl.adj();
         this.ahG = var6;
      }

      this.bT("multiplayer-menu-server-listing-server-container")
         .d(
            new zu[]{
               this.CF = new Ae<Ae<Ae<?>>>(var6).bT("multiplayer-menu-server-listing-server-icon").aH(1),
               new zt()
                  .bT("multiplayer-menu-server-listing-server-lines")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("multiplayer-menu-server-listing-server-line-1")
                           .d(
                              new zu[]{
                                 this.ahP = new Ah<Ah<?>>(var2).bT("multiplayer-menu-server-listing-server-title"),
                                 this.ahQ = new Gn(var3, this.Kl == null ? null : this.Kl.adh()).bT("multiplayer-menu-server-listing-server-player-count"),
                                 this.ahA = new Gl(var8).bT("multiplayer-menu-server-listing-server-ping").aH(1)
                              }
                           ),
                        new zt()
                           .bT("multiplayer-menu-server-listing-server-line-2")
                           .d(
                              new zu[]{
                                 this.ahD = new Ah<Ah<?>>(var4, var5).bT("multiplayer-menu-server-listing-server-description"),
                                 new zt()
                                    .bT("multiplayer-menu-server-listing-server-bac-info")
                                    .d(
                                       new zu[]{
                                          this.ahR = new Ah<Ah<Ah<?>>>(String.valueOf(var7))
                                             .bT("multiplayer-menu-server-listing-server-bac-count")
                                             .bj(var1 == null || !var1.adk()),
                                          this.ahS = new Ae<Ae<Ae<Ae<?>>>>(gP.wQ)
                                             .bT("multiplayer-menu-server-listing-server-bac-icon")
                                             .bj(var1 == null || !var1.adk())
                                             .d(new zu[]{new II("Badlion Anti-Cheat").a(IJ.a.DOWN)})
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
      if (var6 == null) {
         this.CF.a(gP.ze);
      }

      this.a(new Kc[]{Kc.MOUSE_DOUBLE_CLICK, Kc.MOUSE_CLICK});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2)) {
         if (var3 == 0 && this.Hv instanceof pJ) {
            ((pJ)this.Hv).a(this);
            return true;
         }

         if (this.ahF != null && var3 == 1) {
            this.ahF.a(this, false, var1, var2);
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      if (this.H(var1, var2) && var3 == 0) {
         if (!db.minecraft.VC()) {
            this.Hv.close();
            this.Kl.connect();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean isSelected() {
      return this.selected;
   }

   public Go<?> b(pG var1) {
      this.ahF = var1;
      return this;
   }

   public VJ EX() {
      return this.Kl;
   }

   public Go<?> b(VJ var1) {
      this.Kl = var1;
      return this;
   }

   public Go<?> cn(boolean var1) {
      this.selected = var1;
      return this;
   }

   public Go<?> e(BufferedImage var1) {
      if (!Objects.equals(this.ahG, var1)) {
         this.CF.d(var1);
         this.ahG = var1;
      }

      return this;
   }

   public Go<?> co(boolean var1) {
      this.CF.bz(var1);
      return this;
   }

   public Go<?> b(gN var1) {
      this.CF.a(var1);
      return this;
   }

   public Go<?> cs(String var1) {
      this.CF.cb(var1);
      return this;
   }

   public Go<?> ct(String var1) {
      this.ahP.ca(var1);
      return this;
   }

   public Go<?> cu(String var1) {
      var1 = var1 != null ? var1 : "";
      if (!this.ahQ.BL().startsWith(var1)) {
         this.ahQ.bw(var1.length() > this.ahQ.BM());
         this.ahQ.bX(var1);
         this.ahQ.BK();
      }

      return this;
   }

   public Go<?> cv(String var1) {
      var1 = var1 != null ? var1 : "";
      this.ahQ.cr(var1);
      return this;
   }

   public Go<?> b(long var1, int var3) {
      this.ahA.a(var1, var3);
      return this;
   }

   public Go<?> a(String var1, Xl var2) {
      var1 = var1 != null ? var1 : "";
      if (!this.ahD.getText().equals(var1)) {
         this.ahD.ca(var1);
         this.ahD.d(var2);
      }

      return this;
   }

   public Go<?> d(boolean var1, int var2) {
      this.ahS.f(!var1, false);
      this.ahR.bj(!var1);
      this.ahR.ca(String.valueOf(var2));
      return this;
   }
}
