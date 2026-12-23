package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;
import mc.*;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class a extends ait {
   private static final Logger LOGGER = LogManager.getLogger(a.class);
   private final transient MutableInt[] bzG = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
   private transient String[] bzH = new String[]{"", "", ""};
   private transient double bzI = 0.0;
   private transient long bzJ = 0L;
   private transient long bzK = 0L;
   private transient long bzL = 0L;
   private transient boolean bzM = false;
   private transient HashMap<String, Integer> bzN = new HashMap<>();
   private transient HashMap<String, Double> bzO = new HashMap<>();
   private static Pattern bzP = Pattern.compile("^PRISTINE! You found .{0,5} Flawed (?<type>\\w+) Gemstone x(?<count>\\d+).+$");
   private static final String[] bzQ = new String[]{"JADE", "AMBER", "TOPAZ", "SAPPHIRE", "AMETHYST", "JASPER", "RUBY", "OPAL", "ONYX", "CITRINE", "PERIDOT"};
   private static final String[] bzR = new String[]{"ROUGH", "FLAWED", "FINE", "FLAWLESS", "PERFECT"};

   public a() {
      super("GemstoneMiningProfit", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.05F, 0.07F, 168.0F, 60.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean var3 = db.getInstance().fD().isOpen();
            String[] var4 = this.bzH;
            if (var3) {
               var4 = new String[]{
                  var2.gemstoneMiningProfitKeyColor + "$/h: " + var2.gemstoneMiningProfitValueColor + "$12,345,678",
                  var2.gemstoneMiningProfitKeyColor + "$ profit: " + var2.gemstoneMiningProfitValueColor + "$120,345,678",
                  var2.gemstoneMiningProfitKeyColor + "Time Tracked: " + var2.gemstoneMiningProfitValueColor + "30m 20s"
               };
            }

            this.aDY();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.b(0, -10, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bzG[0], var4[0], 1.0F)});
            this.b(0, 0, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bzG[1], var4[1], 1.0F)});
            this.b(0, 10, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bzG[2], var4[2], 1.0F)});
            this.aDZ();
         } else if (var1 instanceof fT) {
            UP var10 = db.minecraft.UP();
            if (var10 != null) {
               this.m(var10);
            }

            if (System.currentTimeMillis() - this.bzK > 300000L) {
               this.bzK = 0L;
               this.bzJ = 0L;
               this.bzI = 0.0;
               this.bzM = false;
               this.bzH[0] = "";
               this.bzH[1] = "";
               this.bzH[2] = "";
            }
         } else if (var1 instanceof eO && System.currentTimeMillis() - this.bzL > 5000L) {
            eO var11 = (eO)var1;
            String var12 = WY.getTextWithoutFormattingCodes(var11.kE().ajo());
            Matcher var13 = bzP.matcher(var12);
            if (var13.matches()) {
               int var5 = Integer.parseInt(var13.group("count"));
               if (this.aOZ()) {
                  this.R(240 * var5);
               } else {
                  this.aOY();
                  String var6 = var13.group("type").toUpperCase();
                  Double var7 = this.bzO.get(var6);
                  if (var7 != null) {
                     double var8 = var5 * var7 / 80.0;
                     this.R(var8);
                  }
               }
            }
         }
      }
   }

   private void R(double var1) {
      this.bzK = System.currentTimeMillis();
      if (this.bzI == 0.0) {
         this.bzJ = System.currentTimeMillis();
         this.bzI += var1;
      } else {
         this.bzI += var1;
         double var3 = Math.floor(this.bzI / ((System.currentTimeMillis() - this.bzJ) / 3600000.0));
         double var5 = this.bzI;
         String var7 = ct.formatTime(System.currentTimeMillis() - this.bzJ);
         ais var8 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         this.bzH[0] = String.format(var8.gemstoneMiningProfitKeyColor + "$/h: " + var8.gemstoneMiningProfitValueColor + "$%,.0f", var3);
         this.bzH[1] = String.format(var8.gemstoneMiningProfitKeyColor + "$ profit: " + var8.gemstoneMiningProfitValueColor + "$%,.0f", var5);
         this.bzH[2] = var8.gemstoneMiningProfitKeyColor + "Time Tracked: " + var8.gemstoneMiningProfitValueColor + var7;
      }
   }

   private void m(UP var1) {
      HashMap var2 = new HashMap();

      for (Vg var4 : var1.YF().getContents()) {
         String var5 = asA.ad(var4);
         if (var5 != null && var5.endsWith("_GEM")) {
            for (String var9 : bzQ) {
               byte var10 = 1;

               for (String var14 : bzR) {
                  String var15 = var14 + "_" + var9 + "_GEM";
                  if (var5.equals(var15)) {
                     Integer var16 = (Integer)var2.get(var9);
                     if (var16 == null) {
                        var16 = 0;
                     }

                     var2.put(var9, var16 + var10 * var4.getStackSize());
                  }

                  var10 *= 80;
               }
            }
         }
      }

      if (db.minecraft.Vi()) {
         for (Entry var18 : var2.entrySet()) {
            int var19 = 0;
            if (this.bzN.containsKey(var18.getKey())) {
               var19 = this.bzN.get(var18.getKey());
            }

            if ((Integer)var18.getValue() > var19) {
               this.bzL = System.currentTimeMillis();
               if (this.aOZ()) {
                  this.R(3 * ((Integer)var18.getValue() - var19));
               } else {
                  this.aOY();
                  String var20 = (String)var18.getKey();
                  Double var21 = this.bzO.get(var20);
                  if (var21 != null) {
                     double var22 = ((Integer)var18.getValue() - var19) * var21 / 80.0 / 80.0;
                     this.R(var22);
                  }
               }
            }
         }
      }

      this.bzN = var2;
   }

   private void aOY() {
      if (!this.bzM && !this.aOZ()) {
         this.bzM = true;
         this.aPa();
      }
   }

   private boolean aOZ() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.gemstoneMiningProfitUseNpcPrice.isTrue();
   }

   private void aPa() {
      db.jp.l(new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.b(this));
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.showGemstoneMiningProfit.isTrue()
         && asw.getCurrentLocation() != null
         && (asw.getCurrentLocation().isInCrystalHollows() || asw.getCurrentLocation().isInNether() || asw.getCurrentLocation().isGlaciteMineshaftsArea());
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showGemstoneMiningProfit.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show gemstone mining profit");
   }

   public void aPb() {
      this.R(0.0);
   }
}
