package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vm;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class a extends ait {
   private static final Vg bFI = db.minecraft.UW().b(Vl.DIAMOND_SWORD);
   private static final Pattern bFJ = Pattern.compile(".*This ability is on cooldown for (.*?)s.*");
   private static final Pattern bFK = Pattern.compile(".*Ability: ([A-Za-z -]+).*");
   private static final Pattern bFL = Pattern.compile("No more charges, next one in (\\d+)(\\.\\d+)?s!");
   private final transient auh bFM = new auh(this);
   private final transient MutableInt bFN = new MutableInt(-1);
   private final transient MutableInt bFO = new MutableInt(-1);
   @NotNull
   private transient Vg bFP = Vm.aLl;
   private transient String bFQ;
   private transient long bFR;
   private transient int adj;
   private transient ais skyblockAddons;

   public a() {
      super("Ability Cooldown Timer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.6594F, 0.375F, 195.0F, 50.0F, 1920, 1080));
   }

   @Override
   public void init() {
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public boolean isEnabled() {
      if (this.skyblockAddons == null) {
         this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
      }

      return this.skyblockAddons.isEnabled() && this.skyblockAddons.showAbilityCooldownTimer.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showAbilityCooldownTimer.setValue(false);
      super.setDisabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT) {
            if (this.bFQ == null || this.bFR <= 0L) {
               return;
            }

            if (this.adj == 20) {
               this.bFR -= 1000L;
               this.adj = 0;
            }

            this.adj++;
         } else if (var1 instanceof fC) {
            boolean var2 = db.getInstance().fD().isOpen();
            if (!var2) {
               if (this.bFQ == null) {
                  return;
               }

               if (this.bFR <= 0L) {
                  this.bFQ = null;
                  this.bFR = 0L;
                  return;
               }
            }

            String var3 = this.bFQ;
            long var4 = this.bFR;
            Vg var6 = this.bFP;
            if (var2) {
               var3 = "Ability Preview  ";
               var4 = 120000L;
               var6 = bFI;
            }

            int var7 = (var6 != null ? 18 : 0) + db.minecraft.UO().cq(var3) * 2 + 20;
            this.bn(var7, this.ayf());
            aCN var8;
            if (this.skyblockAddons.abilityCooldownDynamicColor.isTrue()) {
               var8 = var4 <= 10000L
                  ? WY.DARK_GREEN.getModColor()
                  : (var4 <= 30000L ? WY.GREEN.getModColor() : (var4 <= 60000L ? WY.YELLOW.getModColor() : WY.RED.getModColor()));
            } else {
               var8 = this.skyblockAddons.abilityCooldownColor;
            }

            boolean var9 = this.skyblockAddons.abilityCooldownItem.isTrue() && var6 != null;
            if (!var9) {
               int var10 = db.minecraft.UO().cq(var3);
               int var11 = var7 / 2 / 2 - var10 / 2;
               this.a(this.bFN, var11, 3.0F, var3, WY.GOLD.getModColor());
            } else {
               this.a(this.bFN, 18.0F, 3.0F, var3, WY.GOLD.getModColor());
            }

            String var13 = ct.formatTime(var4);
            int var14 = db.minecraft.UO().cq(var13);
            int var12 = var7 / 2 / 2 - var14 / 2;
            this.a(this.bFO, var12, 14.0F, ct.formatTime(var4), var8);
            if (var9) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
               net.badlion.clientcommon.util.aF.glTranslatef(1.0F, 5.0F, 0.0F);
               this.a(var6, 0, -1);
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }

            this.bFM.c(0.0F, 0.0F, var7, this.ayf(), this.graphicModeSettings.jg());
            this.aDZ();
         }
      }
   }

   public void e(eO var1) {
      if (this.isEnabled()) {
         String var2 = WY.getTextWithoutFormattingCodes(var1.kE().ajo());
         boolean var3 = var2.startsWith("This ability is on cooldown");
         boolean var4 = var2.startsWith("No more charges,");
         if (var3 || var4) {
            Matcher var5 = var3 ? bFJ.matcher(var2) : bFL.matcher(var2);
            if (!var5.matches()) {
               return;
            }

            if (this.skyblockAddons.hideCooldownMessages.isTrue()) {
               var1.setCancelled(true);
            }

            Vg var6 = db.minecraft.UP().YD();
            String var7 = null;

            for (String var9 : var6.dB(false)) {
               Matcher var10 = bFK.matcher(var9);
               if (var10.matches()) {
                  var7 = var10.group(1);
                  break;
               }

               var10 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.i.bkl.matcher(var9);
               if (var10.find()) {
                  var7 = var10.group(1);
                  break;
               }
            }

            if (var7 == null) {
               return;
            }

            int var11 = (int)(this.bFR / 1000L);
            int var12 = Integer.parseInt(var5.group(1));
            boolean var14 = var12 >= var11 - 2 && var12 <= var11 + 2;
            if (this.bFQ != null && !var7.equals(this.bFQ) && var14) {
               return;
            }

            this.bFR = var12 * 1000L;
            this.bFQ = var7;
            this.bFP = var6;
         }
      }
   }

   @Override
   public String aDP() {
      return LC.b("Ability Cooldown Timer");
   }
}
