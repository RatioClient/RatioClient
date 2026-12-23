package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class Bk extends AM<Bk> {
   private static final Logger LOGGER = LogManager.getLogger(Bk.class);
   protected Aw ZE;
   protected final jn ZF;
   protected final boolean ZG;
   protected MutableBoolean enabled;
   protected aCU Cf;
   protected boolean ZH;

   public Bk(jn var1, aCU var2, boolean var3, Ch var4) {
      this.ZF = var1;
      this.Cf = var2;
      this.ZG = var3;
      if (var2.brv() == aNH.BLC_NAMETAG_ICON) {
         net.badlion.clientcommon.util.az var5 = new net.badlion.clientcommon.util.az(this.Cf.isActive());
         var5.a(true, LC.b("The BLC Icon will always be active if you have no other icon enabled!"));
         this.enabled = var5;
      } else if (this.Cf.isLocked()) {
         net.badlion.clientcommon.util.az var6 = new net.badlion.clientcommon.util.az(this.Cf.isActive());
         var6.a(false, LC.b("Re-subscribe to Premium to regain access to these cosmetics"));
         this.enabled = var6;
      } else {
         this.enabled = new MutableBoolean(this.Cf.isActive());
      }

      this.ZH = db.getInstance().fu().hj().contains(this.Cf.brJ());
      this.a(var4);
   }

   protected zu<?> CA() {
      if (this.ZG) {
         return new AI("cosmetics-menu-cosmetic-buy", gP.wC, "$" + String.format(Locale.ROOT, "%.2f", this.Cf.brB() / 100.0)).f(() -> {
            String var1x = "https://store.badlion.net/product/" + this.Cf.brA();

            try {
               db.minecraft.dI(XR.a(var1x, "store", "minecraft", "cosmetics"));
            } catch (URISyntaxException var3) {
               LOGGER.error(var3);
               db.minecraft.dI(var1x);
            }
         });
      } else {
         this.ZE = new Aw(this.enabled, new Bl(this)).bT("cosmetics-menu-cosmetic-toggle");
         if (this.enabled instanceof net.badlion.clientcommon.util.az) {
            net.badlion.clientcommon.util.az var1 = (net.badlion.clientcommon.util.az)this.enabled;
            if (var1.bBu() && var1.getForceReason() != null) {
               this.ZE.y(new II(var1.getForceReason()).a(IJ.a.DOWN));
            }
         }

         return this.ZE;
      }
   }

   public boolean isFavorite() {
      return this.ZH;
   }

   public void CB() {
      this.enabled.setValue(this.Cf.isActive());
      this.ZE.L(this.enabled);
   }

   protected void a(Ch var1) {
      this.bT("cosmetics-menu-cosmetic-container")
         .j(new Bo(this))
         .f(new Bn(this))
         .d(
            new zu[]{
               new zt()
                  .bT("cosmetics-menu-cosmetic-title-container")
                  .d(
                     new zu[]{
                        ((Ah)new Ah(this.Cf.getName() != null ? this.Cf.getName() : LC.b("Unknown")).bT("cosmetics-menu-cosmetic-title")).e(new Bp(this)),
                        !this.ZG ? ((AJ)new AJ(gP.vy, gP.vx, this.ZH, new Bq(this)).bT("cosmetics-menu-cosmetic-favorite-icon")).bx(true) : null
                     }
                  ),
               this.CC(),
               this.b(var1)
            }
         );
   }

   protected zu<?> CC() {
      return new zt().bT("cosmetics-menu-cosmetic-image-container").d(new zu[]{new Bx(this.Cf).bT("cosmetics-menu-cosmetic-image")});
   }

   protected zu<?> b(Ch var1) {
      return new zt()
         .bT("cosmetics-menu-cosmetic-bottom-row")
         .d(
            new zu[]{
               new zt()
                  .bT("cosmetics-menu-cosmetic-bottom-left")
                  .d(
                     new zu[]{
                        this.Cf.brq()
                           ? new AY(this.Cf.getModColor()).g(new Bs(this)).bT("cosmetics-menu-cosmetic-color-picker").bJ(true).i(new Br(this))
                           : null,
                        this.CD()
                     }
                  ),
               new zt().bT("cosmetics-menu-cosmetic-bottom-middle").d(new zu[]{this.CA()}),
               new zt()
                  .bT("cosmetics-menu-cosmetic-bottom-right")
                  .d(
                     new zu[]{
                        ((AC)new AC("cosmetics-menu-cosmetic-settings", var1 != null ? var1.getTexture() : gP.vv).f(new Bt(this, var1)))
                           .b(Ae.a.BOTH)
                           .bj(var1 == null)
                     }
                  )
            }
         );
   }

   @Nullable
   protected zu<?> CD() {
      boolean var1 = db.getInstance().getWrapper().hasPerm("insider");
      boolean var2 = db.getInstance().getWrapper().hasPerm("premiumplus");
      return this.Cf.brM() && (var1 || var2) && !this.ZG
         ? ((Ae)new Ae(var2 ? gP.zG : gP.zF).bT("cosmetics-menu-cosmetic-bottom-premium-icon"))
            .d(
               new zu[]{
                  new II(
                        var2
                           ? LC.b(
                              "This cosmetic is only available to players that are currently subscribed to Premium+ but will still be there if you renew your subscription"
                           )
                           : LC.b("This cosmetic is only available to players that are currently subscribed to Premium"),
                        "cosmetics-menu-cosmetic-bottom-premium"
                     )
                     .a(IJ.a.MOUSE_BOTTOM)
               }
            )
         : null;
   }

   protected void C(aCU var1) {
      this.ZF.b(var1);
      this.Cf = var1;
   }
}
