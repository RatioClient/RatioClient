package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.Optional;

public class Id extends AM<Id> {
   protected final aAn akf;
   protected final BW BO;
   protected final BW akg;
   protected final xa akh;
   protected final At.a aki = () -> {
      boolean var1x = this.akf.isFavorite();
      this.akf.bpb().setValue(!var1x);
      if (var1x) {
         this.akh.a(this.akf, false);
      }
   };
   protected final At.a akj = () -> {
      qk var1x = new qk(xa.RK, LC.b("Are you sure you want to remove this Skin"), LC.b("Yes"), LC.b("No"), new Ie(this));
      db.getInstance().fI().a(var1x, true);
   };
   protected final At.a akk = () -> {
      aAo var1x = db.getInstance().fb();
      Runnable var2x = () -> {
         aAn var2xx = this.akf;
         if (var1x.c(var2xx)) {
            BufferedImage var3xx = var2xx.getImage();
            WJ var4x = var2xx.blv();
            this.akg.ce(var2xx.bpa().name());
            this.akg.h(var4x);
            var1x.a(var3xx, var4x, var2xx.bpa());
            VL var5 = db.minecraft.lT();
            db.getInstance().fo().a(var5.getPlayerUUID(), var4x, var2xx.bpa() == aAn.a.classic ? "default" : "slim");
            var1x.a(LC.b("Successfully updated skin to {0}", var2xx.getName()), aHH.a.SUCCESS);
            db.jp.b(() -> {
               xa var2xxx = this.akh;
               var2xxx.a(var2xx);
               var2xxx.yg().BN();
               var2xxx.ya();
            }, 0L);
         } else {
            var1x.a(LC.b("Failed to update skin to {0}", var2xx.getName()), aHH.a.ERROR);
         }
      };
      Optional var3x = db.getInstance().eY().bsd().stream().filter(var0 -> var0.brv() == aNH.HD_SKIN).findFirst();
      if (var3x.isPresent()) {
         db.getInstance()
            .fI()
            .a(
               new qk(
                  LC.b("HD Skin"),
                  LC.b("You currently have an HD skin active.{0}It needs to be disabled before you can use another skin.{0}Disable it?", "\n"),
                  LC.b("Yes, disable"),
                  LC.b("No, cancel"),
                  var2xx -> {
                     if (var2xx) {
                        db.getInstance().eY().N((aCU)var3x.get());
                        db.jp.l(var2x);
                     }
                  }
               ),
               true
            );
      } else {
         db.jp.l(var2x);
      }
   };
   protected final At.a akl;
   protected zt akm;

   public Id(BW var1, aAn var2, xa var3) {
      this.akg = var1;
      this.akf = var2;
      this.akh = var3;
      this.akl = this.akh::ye;
      WJ var4 = var2.blv();
      this.BO = this.a(var2.bpa()).bT("cosmetics-menu-cosmetic-image");
      if (var4 != null) {
         this.BO.h(var4);
      }

      this.Gf();
      this.f(() -> {
         if (var3 != null) {
            var3.yc().ca(var2.getName());
            Id var4x = var3.yd();
            if (var4x != null) {
               var4x.bU("skin-element-active-outline");
            }

            var3.a(this);
         }

         this.akg.ce(var2.bpa().name());
         this.akg.h(var4);
      });
   }

   protected void Gf() {
      this.bT("skin-element-skin-container").od();
      this.d(
         new zu[]{
            new zt()
               .bT("skin-element-title-container")
               .d(
                  new zu[]{
                     new Ah(this.akf.getName()).bT("skin-element-title"), ((AJ)new AJ(gP.vG, gP.vG, true, this.akj).bx(true)).bT("skin-element-cross-icon")
                  }
               ),
            new zt().bT("skin-element-skin-preview-container").d(new zu[]{this.BO}),
            this.akm = new zt()
               .bT("skin-element-bottom-row")
               .d(new zu[]{new zt().bT("cosmetics-menu-cosmetic-color-picker-fake"), ((AO)new AO(LC.b("Use")).f(() -> {
                  db.getInstance().fn().a(No.CLIENT_SKIN_MENU_USE_CLICKED, new Np().Qr());
                  this.akk.onClick();
               })).bT("skin-element-skin-btn"), ((AJ)new AJ(gP.vy, gP.vx, this.akf.isFavorite(), this.aki).bT("skin-element-favorite-icon")).bx(true)})
         }
      );
   }

   protected BW a(aAn.a var1) {
      Kb var2 = db.getInstance().fu().hy();
      float var3 = 1.0F;
      switch (var2) {
         case SMALL:
            var3 = -0.1F;
            break;
         case NORMAL:
            var3 = 25.0F;
            break;
         case LARGE:
            var3 = 1.5F;
            break;
         case EXTRA_LARGE:
            var3 = 0.5F;
      }

      boolean var4 = db.eX();
      return (var4 ? new BW(var3, true, var2 == Kb.SMALL) : new BW(var3, false, var2 == Kb.SMALL))
         .ce(var1.name())
         .bQ(false)
         .bP(true)
         .ay(315.0F)
         .bT("cosmetics-menu-player-preview");
   }

   public void Gi() {
      if (this.akm != null) {
         this.akm.bj(true);
      }
   }
}
