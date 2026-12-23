package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Yc;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class f extends ait {
   private static final Vg bFZ = db.minecraft.UW().b(Vl.WATER_BUCKET);
   private transient long bGa = -1L;
   private final transient MutableInt stringRenderId = new MutableInt(-1);
   private transient Yc aVc;

   public f() {
      super("BirchParkRainmakerTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_CENTER, 0.05F, 0.07F, 168.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            Yc var2 = db.minecraft.kA();
            if (this.aVc != var2) {
               this.bGa = -1L;
               this.aVc = var2;
            }

            ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean var4 = db.getInstance().fD().isOpen();
            if ((asw.getCurrentLocation() != asw.BIRCH_PARK || this.bGa == -1L) && !var4) {
               return;
            }

            int var6 = (int)(this.bGa - System.currentTimeMillis()) / 1000;
            String var5;
            if (this.bGa != -1L && var6 > 0) {
               StringBuilder var7 = new StringBuilder();
               int var8 = var6 / 3600;
               int var9 = var6 / 60 % 60;
               int var10 = var6 % 60;
               if (var8 > 0) {
                  var7.append(var8).append(":");
               }

               if (var9 < 10 && var8 > 0) {
                  var7.append("0");
               }

               var7.append(var9).append(":");
               if (var10 < 10) {
                  var7.append("0");
               }

               var7.append(var10);
               var5 = var7.toString();
            } else {
               if (!var4) {
                  return;
               }

               var5 = "1:23";
            }

            this.aDY();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            this.a(bFZ, 0, -1);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            this.b(
               18,
               0,
               var3.fancyFont.isTrue(),
               new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var5, 1.0F, var3.birchParkRainmakerTimerColor)}
            );
            this.aDZ();
         }

         super.onEvent(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showBirchParkRainmakerTimer.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showBirchParkRainmakerTimer.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Birch Park Rainmaker Timer");
   }

   public void ac(long var1) {
      this.bGa = var1;
   }

   public long aSZ() {
      return this.bGa;
   }
}
