package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class arC extends ait {
   private final transient MutableInt[] bHL = new MutableInt[6];
   private final transient auh aUF = new auh(this);
   private transient ajX bTR = null;
   private transient double bTS = 0.0;

   public arC() {
      super("SkyblockSkillTracker", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.5F, 0.7F, 340.0F, 145.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.SKYBLOCK_EXPERIENCE_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME) {
         boolean var2 = db.getInstance().fD().isOpen();
         this.eF(var2);
      }

      if (var1.getEventType() == net.badlion.clientcommon.event.a.TICK_EVENT) {
         ash.a var3 = ais.bhf.g(this.bTR);
         if (XG.F(var3.baA(), 0.0, 0.01)) {
            this.axI();
         }
      }

      if (var1 instanceof fO) {
         fO var4 = (fO)var1;
         if (var4.lH()) {
            if (this.bTR != var4.lI().bau()) {
               return;
            }

            this.bTS = this.bTS + var4.lJ();
         }
      }

      if (var1 instanceof fo) {
         fo var5 = (fo)var1;
         if (var5.kw().lb()) {
            this.axI();
         }
      }
   }

   private void axI() {
      this.bTR = null;
      this.bTS = 0.0;
   }

   @Override
   protected void eF(boolean var1) {
      if (ais.bhf.bat().isPresent()) {
         ash.b var2 = ais.bhf.bat().get();
         if (this.bTR != var2.bau()) {
            this.axI();
            this.bTR = var2.bau();
         }

         ash.a var3 = ais.bhf.g(this.bTR);
         if (this.bTR != null && !XG.F(this.bTS, 0.0, 0.01)) {
            this.aDY();
            boolean var4 = aiP.getSkyblockAddons().fancyFont.isTrue();
            boolean var5 = this.graphicModeSettings.jp().booleanValue();
            double var6 = var3.baz() - var3.bay();
            int var8 = (int)Math.ceil(var6 / var2.baC());
            byte var9 = 2;
            int var10 = var9 - (var4 ? 2 : 0);
            byte var11 = 11;
            int var12 = this.ayg();
            int var13 = this.ayf();
            this.aUF.c(0.0F, 0.0F, var12, var13, this.graphicModeSettings.jg());
            net.badlion.clientcommon.util.aF.glScaled(1.5, 1.5, 1.0);
            this.a(var3.bau().getItem(), var9, var10 + 1);
            net.badlion.clientcommon.util.aF.glScaled(0.6666666666666666, 0.6666666666666666, 1.0);
            int var14 = 0;
            String var15 = WY.GOLD.toString() + WY.BOLD + var3.bau().getSkillName() + " " + var3.getLevel();
            this.a(this.bHL[var14++], var9 + 13, var10 + 2, var15, var4, var5, aCN.afV);
            var10 += var11 + 3;
            String var16 = LC.b("{0}Exp:{1} {2} {3}/{4} {5}", WY.GRAY, WY.YELLOW, (int)var3.bay(), WY.GRAY, WY.YELLOW, (int)var3.baz());
            if (var3.baz() == 0.0) {
               var16 = LC.b("{0}Overflow:{1} {2}", WY.GRAY, WY.YELLOW, (int)var3.bay());
            }

            this.a(this.bHL[var14++], var9, var10, var16, var4, var5, aCN.afV);
            var10 += var11;
            String var17 = LC.b("{0}Exp/hr:{1} {2}", WY.GRAY, WY.YELLOW, (int)(var3.baA() * 60.0 * 60.0));
            this.a(this.bHL[var14++], var9, var10, var17, var4, var5, aCN.afV);
            var10 += var11;
            double var18 = (var3.baz() - var3.bay()) / var3.baA();
            if (var18 >= 0.0) {
               String var20 = LC.b("{0}In:{1} {2}", WY.GRAY, WY.AQUA, asA.an((long)(var18 * 1000.0)));
               this.a(this.bHL[var14++], var9, var10, var20, var4, var5, aCN.afV);
               var10 += var11;
            }

            if (var8 >= 0) {
               String var28 = LC.b("{0}Actions left:{1} {2}", WY.GRAY, WY.YELLOW, var8);
               this.a(this.bHL[var14++], var9, var10, var28, var4, var5, aCN.afV);
               var10 += var11;
            }

            String var29 = LC.b("{0}Session Exp:{1} {2}", WY.GRAY, WY.YELLOW, (int)this.bTS);
            this.a(this.bHL[var14++], var9, var10, var29, var4, var5, aCN.afV);
            this.aDZ();
         }
      }
   }

   private ais getSkyblockAddons() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = this.getSkyblockAddons();
      return var1.isEnabled() && var1.enableExpTracker.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public Ys getParentMod() {
      return this.getSkyblockAddons();
   }

   @Override
   public void setDisabled() {
      this.getSkyblockAddons().enableExpTracker.setFalse();
   }

   @Override
   public String aDP() {
      return LC.b("Skill XP Tracker");
   }
}
