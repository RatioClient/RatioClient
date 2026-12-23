package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.Optional;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class ard extends ait {
   private static DecimalFormat bJk = new DecimalFormat();
   private final transient MutableInt[] bHL = new MutableInt[6];
   private final transient auh aUF = new auh(this);

   public ard() {
      super("SkyblockCropMilestoneTracker", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.5F, 0.5F, 340.0F, 145.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME) {
         boolean var2 = db.getInstance().fD().isOpen();
         this.eF(var2);
      }
   }

   @Override
   protected void eF(boolean var1) {
      this.aDY();
      boolean var2 = db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
      boolean var3 = this.graphicModeSettings.jp().booleanValue();
      int var4 = var2 ? 1 : 2;
      int var5 = var4;
      int var6 = var2 ? 12 : 11;
      int var7 = this.ayg();
      int var8 = this.ayf();
      this.aUF.c(0.0F, 0.0F, var7, var8, this.graphicModeSettings.jg());
      String var9 = LC.b("{0}Crop Milestones", WY.GOLD + "" + WY.BOLD);
      this.a(this.bHL[0], var4, var4, var9, var2, var3, aCN.afV);
      String var10 = "";
      if (amC.P(db.minecraft.UP().YD()) == -1) {
         var10 = LC.b("{0}Use a tool with Cultivating!", WY.RED);
      }

      if (var10.isEmpty() && !ais.biv.aNq().isPresent()) {
         var10 = LC.b("{0}Harvest crops to start tracking!", WY.RED);
      }

      Optional var11 = ais.biv.aNm();
      if (var10.isEmpty() && var11.isPresent() && ((amC.b)var11.get()).aNx() == 0L) {
         var10 = LC.b("{0}Initialising...", WY.RED);
      }

      if (!var10.isEmpty()) {
         var5 = var4 + var6 + (var2 ? 4 : 3);
         this.a(this.bHL[1], var4, var5, var10, var2, var3, aCN.afV);
      }

      if (var11.isPresent() && var10.isEmpty()) {
         amC.b var12 = (amC.b)var11.get();
         XS var13 = ais.biv.aNq().get();
         long var14 = var12.aNy();
         var5 += var6 + (var2 ? 4 : 3);
         net.badlion.clientcommon.util.aF.glScaled(1.5, 1.5, 1.0);
         this.a(var13.getCropItem(), var4, var5 + 1);
         net.badlion.clientcommon.util.aF.glScaled(0.6666666666666666, 0.6666666666666666, 1.0);
         int var16 = amC.a(var13, var14);
         boolean var17 = var16 == -1;
         Object var18 = WY.GRAY + var13.getName() + " ";
         if (var17) {
            var18 = LC.b("{0}MAXED", var18 + WY.GOLD);
         } else {
            var18 = var18 + var16 + " ➜ " + (var16 + 1);
         }

         this.a(this.bHL[1], var4 + 12, var5, (String)var18, var2, var3, aCN.afV);
         if (!var17) {
            var5 += var6;
            int var19 = amC.a(var13, var16 + 1);
            String var20 = WY.YELLOW + bJk.format(var14) + WY.DARK_GRAY + " / " + WY.YELLOW + bJk.format(var19);
            this.a(this.bHL[2], var4, var5, var20, var2, var3, aCN.afV);
         }

         var5 += var6;
         if (!var17) {
            String var26 = LC.b("{0}In {1}", WY.GRAY, WY.AQUA + this.a(var12, asA.an(var12.aNz() * 1000L)));
            this.a(this.bHL[3], var4, var5, var26, var2, var3, aCN.afV);
         }

         var5 += var6;
         String var27 = LC.b("{0}Crops/Min: {1}", WY.GRAY, WY.YELLOW + this.a(var12, bJk.format((int)var12.aNA())));
         this.a(this.bHL[4], var4, var5, var27, var2, var3, aCN.afV);
         var5 += var6;
         String var28 = LC.b("{0}Blocks/Sec: {1}", WY.GRAY, WY.YELLOW + this.a(var12, String.format("%.2f", var12.aNv())));
         this.a(this.bHL[5], var4, var5, var28, var2, var3, aCN.afV);
      }

      this.aDZ();
   }

   private String a(amC.b var1, String var2) {
      return !var1.aNw() ? "..." : var2;
   }

   private ais getSkyblockAddons() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.enableCropMilestoneTracker.isTrue()
         && asw.isOnSkyblock()
         && asw.getCurrentLocation() == asw.THE_GARDEN
         && !asw.isGuesting();
   }

   @Override
   public Ys getParentMod() {
      return this.getSkyblockAddons();
   }

   @Override
   public void setDisabled() {
      this.getSkyblockAddons().enableCropMilestoneTracker.setFalse();
   }

   @Override
   public String aDP() {
      return LC.b("Crop Milestone Tracker");
   }

   static {
      bJk.setGroupingUsed(true);
      bJk.setGroupingSize(3);
   }
}
