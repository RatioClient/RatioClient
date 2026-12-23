package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.aoH;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class ax extends ait {
   private final transient MutableInt renderStringId = new MutableInt(-1);

   public ax() {
      super("ToxicArrowPoisonCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.8594F, 0.375F, 201.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         boolean var2 = db.getInstance().fD().isOpen();
         int var3 = this.aUW();
         if (var3 == 0) {
            if (!var2) {
               return;
            }

            var3 = 13;
         }

         ais var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         this.aDY();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         this.aUV();
         net.badlion.clientcommon.util.aF.glPopMatrix();
         if (var4.toxicArrowPoisonMode == ax.a.FULL) {
            this.b(
               17,
               0,
               var4.fancyFont.isTrue(),
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.renderStringId, String.format("Arrow Poison: %,d", var3), 1.0F, new aCN(-1))
               }
            );
         } else {
            String var5 = String.format("%,d", var3);
            int var6 = db.minecraft.UO().cq(var5);
            this.b(
               16 - var6,
               3,
               var4.fancyFont.isTrue(),
               new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, String.format("%,d", var3), 1.0F, new aCN(-1))}
            );
         }

         this.aDZ();
      }

      super.onEvent(var1);
   }

   private void aUV() {
      aoH var1 = ais.bhx.aFK().get("TOXIC_ARROW_POISON");
      if (var1 != null) {
         this.a(var1.BB(), 0, -1);
      }
   }

   public int aUW() {
      if (db.minecraft.UP() == null) {
         return 0;
      } else {
         int var1 = 0;

         for (Vg var3 : db.minecraft.UP().YF().getContents()) {
            if (var3 != null && !var3.isEmpty()) {
               String var4 = asA.ad(var3);
               if ("TOXIC_ARROW_POISON".equals(var4)) {
                  var1 += var3.getStackSize();
               }
            }
         }

         return var1;
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.toxicArrowPoisonHud.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.toxicArrowPoisonHud.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Toxic Arrow Poison Hud Element");
   }

   public static enum a {
      FULL(LC.cW("Full")),
      COMPACT(LC.cW("Compact"));

      private final String prettyName;

      private a(String var3) {
         this.prettyName = var3;
      }

      public String getPrettyName() {
         return LC.translate(this.prettyName);
      }
   }
}
