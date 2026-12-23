package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.awt.Color;
import net.badlion.a.LC;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class A extends ait {
   private static final Vg bHx = db.minecraft.UW().b(UX.CHEST);
   private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

   public A() {
      super("DungeonSecrets", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 140.0F, 40.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         boolean var2 = db.getInstance().fD().isOpen();
         if (!var2 && !asw.isInDungeon()) {
            return;
         }

         this.aDY();
         int var3 = ais.bhD.aIR();
         int var4 = ais.bhD.aIS();
         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         aCN var6 = var5.dungeonSecretsColor;
         String var7 = "Secrets";
         this.a(var7, 18, 0, var6, 0);
         if (var3 == -1 && var2) {
            var3 = 5;
            var4 = 10;
         }

         if (var3 == -1) {
            String var8 = LC.b("None");
            this.a(var8, 18 + db.minecraft.UO().cq(var7) / 2 - db.minecraft.UO().cq(var8) / 2, 9, var6, 1);
         } else {
            float var17 = (float)var3 / var4;
            if (var17 < 0.0F) {
               var17 = 0.0F;
            } else if (var17 > 1.0F) {
               var17 = 1.0F;
            }

            float var9;
            float var10;
            if (var17 <= 0.5) {
               var9 = 1.0F;
               var10 = var17 * 2.0F * 0.66F + 0.33F;
            } else {
               var9 = (1.0F - var17) * 0.66F + 0.33F;
               var10 = 1.0F;
            }

            aCN var11 = new aCN(new Color(Math.min(1.0F, var9), var10, 0.33F).getRGB());
            int var12 = db.minecraft.UO().cq(String.valueOf(var3));
            int var13 = db.minecraft.UO().cq(" / ");
            int var14 = db.minecraft.UO().cq(String.valueOf(var4));
            int var15 = var12 + var13 + var14;
            int var16 = db.minecraft.UO().cq(var7);
            this.a(" /", 18 + var16 / 2 - var15 / 2 + var12, 9, var6, 1);
            this.a(String.valueOf(var3), 18 + var16 / 2 - var15 / 2, 9, var11, 2);
            this.a(String.valueOf(var4), 18 + var16 / 2 - var15 / 2 + var12 + var13, 9, var11, 3);
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         this.e(bHx, 0, -1);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showDungeonSecretDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDungeonSecretDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Secret Display");
   }

   private void a(String var1, int var2, int var3, aCN var4, int var5) {
      ais var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      this.a(this.bFY[var5], var2, var3, var1, var6.fancyFont.isTrue(), true, var4);
   }
}
