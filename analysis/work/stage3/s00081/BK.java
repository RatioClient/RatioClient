package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class BK extends AM<BK> {
   protected MutableBoolean enabled;

   public BK(aCU var1) {
      if (var1.brv() == aNH.BLC_NAMETAG_ICON) {
         net.badlion.clientcommon.util.az var2 = new net.badlion.clientcommon.util.az(var1.isActive());
         var2.a(true, LC.b("The BLC Icon will always be active if you have no other icon enabled!"));
         this.enabled = var2;
      } else if (var1.isLocked()) {
         net.badlion.clientcommon.util.az var5 = new net.badlion.clientcommon.util.az(var1.isActive());
         var5.a(false, LC.b("Re-subscribe to Premium to regain access to these cosmetics"));
         this.enabled = var5;
      } else {
         this.enabled = new MutableBoolean(var1.isActive());
      }

      aCX var6 = db.getInstance().eY();
      Aw var3 = new Aw(this.enabled, var2x -> {
         var1.setActive(var2x.booleanValue());
         if (var2x.booleanValue()) {
            var6.b(var1, null);
         } else {
            var6.a(var1, null);
         }
      });
      if (this.enabled instanceof net.badlion.clientcommon.util.az) {
         net.badlion.clientcommon.util.az var4 = (net.badlion.clientcommon.util.az)this.enabled;
         if (var4.bBu() && var4.getForceReason() != null) {
            var3.y(new II(var4.getForceReason()).a(IJ.a.DOWN));
         }
      }

      Ch var7 = D(var1);
      this.bT("new-cosmetics-element")
         .d(
            new zu[]{
               new zt()
                  .bT("new-cosmetic-element-row")
                  .d(
                     new zu[]{
                        new AY(var1.getModColor()).bJ(true).i(var1x -> {
                           var1.awq();
                           db.getInstance().eY().P(var1);
                        }).bj(!var1.brq()).bT("cosmetics-store-menu-element-header-color"),
                        ((Ah)new Ah(var1.getName()).N(true)).bT("new-cosmetics-menu-element-header-title"),
                        ((AC)((AC)new AC("cosmetics-menu-cosmetic-settings", var7 != null ? var7.getTexture() : gP.vv).f(() -> var7.accept(var1)))
                              .b(Ae.a.BOTH)
                              .bj(var7 == null))
                           .bT("cosmetics-store-menu-element-header-btn")
                     }
                  ),
               new Bx(var1).bN(var1.brv() == aNH.AURA).bT("new-cosmetics-store-menu-element-preview"),
               new zt().bT("new-cosmetic-element-row").d(new zu[]{var3.g(var1::isActive).bT("new-cosmetic-element-toggle")})
            }
         );
   }

   private static Ch D(aCU var0) {
      aNM var1 = db.getInstance().eY().a(var0.brK());
      Object var2 = null;
      switch (var0.brv()) {
         case CAPE:
            var2 = new BL(var0);
            break;
         case BANDANA:
            var2 = new BO(var0);
            break;
         case MASK:
         case NOSE:
         case EYES:
            var2 = new BP(var0);
            break;
         case SHIELD:
            var2 = new BQ(var0);
            break;
         case BOW:
            var2 = new BR(var0);
            break;
         case PLAYER_PET:
         case PET:
            var2 = new BS(var0);
            break;
         case BOOTS:
            if (var1.bHD()) {
               var2 = new BT(var1);
            } else if (var0.brr()) {
               var2 = new BU(var0);
            }
            break;
         case ARM_BAND:
            var2 = new BV(var0);
            break;
         default:
            if (var0.brr()) {
               var2 = new BM(var0);
            }
      }

      return (Ch)var2;
   }
}
