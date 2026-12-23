package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class Im extends Ab<Im> {
   private static final aCN WR = new aCN(1712262927);
   private boolean akE;
   @NotNull
   private final Vg itemStack;
   private zI WU;
   private boolean Hx;
   private AS akF;
   private net.badlion.clientcommon.util.co<String> akG;
   private At.a Yw;

   public Im(@NotNull Vg var1) {
      this(var1, "sba-profile-viewer-item-item");
   }

   public Im(@NotNull Vg var1, String var2) {
      this.itemStack = var1;
      this.akE = false;
      if (!var1.isEmpty()) {
         this.d(new zu[]{this.WU = new zI(var1).bT(var2).bs(true)});
      }

      this.a(new Kc[]{Kc.MOUSE_HOVER, Kc.MOUSE_SCROLL, Kc.KEY_PRESS, Kc.KEY_RELEASE, Kc.TICK});
   }

   @Override
   protected aCN d(gM<?> var1) {
      return this.akE ? WR : super.d(var1);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.Yw != null && this.H(var1, var2)) {
         this.Yw.onClick();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean aj(int var1) {
      if (this.akF != null && this.akF.Bj() != null) {
         this.akF.Bj().Bz().a(false, true, var1);
         return true;
      } else {
         return super.aj(var1);
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         return false;
      } else {
         this.Hx = this.H(var1, var2);
         return this.Hx;
      }
   }

   @Override
   public boolean d(char var1, int var2) {
      if (this.bs(var2)) {
         this.Gm();
      }

      return super.d(var1, var2);
   }

   @Override
   public boolean e(char var1, int var2) {
      if (this.bs(var2)) {
         this.Gm();
      }

      return super.e(var1, var2);
   }

   private void Gm() {
      if (this.akF != null) {
         this.akF.rE();
         this.x(this.akF);
         this.akF = null;
         this.Bl();
      }
   }

   private boolean bs(int var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return this.Hx
         && asw.isOnSkyblock()
         && !this.itemStack.isEmpty()
         && this.itemStack.getStackSize() > 1
         && var2.showItemPriceInfo.isTrue()
         && var2.itemStackPriceMode == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K.a.KEYBIND
         && var2.showItemStackPrice.aa(var1);
   }

   @Override
   public void tick() {
      if (!this.Hx || this.itemStack.isEmpty()) {
         this.Gm();
      } else if (this.akF == null) {
         dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         if (var1.getScrollableTooltip().isTrue()) {
            float var2 = db.minecraft.UI();
            if (var1.getScrollableSizeLimit().isTrue()) {
               var2 = var1.getScrollableMaxHeight().floatValue() * 25.0F;
            }

            this.akF = new AS(var2);
         } else {
            this.akF = new AS();
         }

         Object var6;
         if (this.akG == null) {
            var6 = this.itemStack.dB(false);
         } else {
            String var3 = this.akG.get();
            var6 = new ArrayList();
            if (var3 != null) {
               var6.addAll(Arrays.asList(var3.split("\n")));
            }
         }

         asF var7 = asF.fromLore((List<String>)var6);
         if (var7 != null) {
            this.akF.a(new Jg(new aCN(-2147483648 | var7.getColorCode().getColor())));
         } else {
            this.akF.a(new Jg(new aCN(Integer.MIN_VALUE)));
         }

         this.akF.op().cM(true);
         ais.bhm.a(this.itemStack, (List<String>)var6);

         for (String var5 : var6) {
            this.akF.y(((Ah)new Ah(var5).bT("sba-profile-viewer-item-lore")).c(this.itemStack));
         }

         ais.bhm.aHf();
         if (this.akF.getLayer() == 0) {
            this.akF.aH(5);
         }

         this.y(this.akF);
         this.akF.k(this.Hv);
         this.Bl();
      }
   }

   public void cy(boolean var1) {
      this.akE = var1;
   }

   public Im q(net.badlion.clientcommon.util.co<String> var1) {
      this.akG = var1;
      return this;
   }

   public Im m(At.a var1) {
      this.Yw = var1;
      if (!this.AW().contains(Kc.MOUSE_CLICK)) {
         this.a(new Kc[]{Kc.MOUSE_CLICK});
      }

      return this;
   }

   public zI BC() {
      return this.WU;
   }
}
