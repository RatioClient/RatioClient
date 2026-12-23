package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import com.google.common.collect.ImmutableList;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class ad extends ait {
   private static final Vg bJl = asp.i("", UUID.randomUUID().toString(), "bc8b15e85ed225c21c32367da7be244779e36afe7f7563a6a570a717cb5be1b1");
   private final transient MutableInt bIW = new MutableInt(-1);
   private transient ais bGf;
   private transient int bJm;
   private transient int adj = 0;

   public ad() {
      super("Prehistoric Egg Display", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.6594F, 0.375F, 130.0F, 30.0F, 1920, 1080));
   }

   @Override
   public boolean isEnabled() {
      if (this.bGf == null) {
         this.bGf = this.getActiveModProfile().getSkyblockAddons();
      }

      return this.bGf.isEnabled() && asw.isOnSkyblock() && this.bGf.showPrehistoricEggSteps.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showPrehistoricEggSteps.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Prehistoric Egg Blocks Walked");
   }

   @Override
   public void init() {
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            boolean var2 = db.getInstance().fD().isOpen();
            int var3 = var2 ? 999999 : this.bJm;
            if (!var2 && var3 == -1) {
               return;
            }

            this.aDY();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            this.aUC();
            net.badlion.clientcommon.util.aF.glPopMatrix();
            aCN var4;
            if (this.bGf.prehistoricDynamicColor.isTrue()) {
               aCN var5 = this.gs(var3);
               var4 = var5 == null ? this.bGf.prehistoricTextColor : var5;
            } else {
               var4 = this.bGf.prehistoricTextColor;
            }

            this.b(
               20,
               0,
               this.bGf.fancyFont.booleanValue(),
               new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bIW, String.valueOf(var3), var4)}
            );
            this.aDZ();
         } else if (var1 instanceof fT) {
            if (this.adj == 0) {
               this.bJm = this.aUD();
            }

            this.adj = (this.adj + 1) % 10;
         }
      }
   }

   private aCN gs(int var1) {
      if (var1 <= 4000) {
         return WY.WHITE.getModColor();
      } else if (var1 <= 10000) {
         return WY.GREEN.getModColor();
      } else if (var1 <= 20000) {
         return WY.BLUE.getModColor();
      } else if (var1 <= 40000) {
         return WY.DARK_PURPLE.getModColor();
      } else {
         return var1 <= 100000 ? WY.GOLD.getModColor() : null;
      }
   }

   private void aUC() {
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.a(bJl, 0, -1);
   }

   private int aUD() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return -1;
      } else {
         for (Vg var4 : var1.YF() == null ? ImmutableList.of() : var1.YF().getContents()) {
            if (!var4.isEmpty()) {
               Optional var5 = var4.aaO();
               if (var4.getDisplayName() != null && WY.getTextWithoutFormattingCodes(var4.getDisplayName()).contains("Prehistoric Egg") && var5.isPresent()) {
                  VN var6 = (VN)var5.get();
                  if (var6.ej("blocks_walked")) {
                     return var6.ek("blocks_walked");
                  }
               }
            }
         }

         return -1;
      }
   }
}
