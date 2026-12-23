package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;
import mc.*;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableInt;

public class j extends ait {
   private static final Pattern bAi = Pattern.compile("    Gemstone Powder x(?<count>[\\d,]+)");
   private final transient MutableInt[] bzG = new MutableInt[]{
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1)
   };
   private final transient Pair<String, String>[] bAj = new Pair[]{Pair.of("", ""), Pair.of("", ""), Pair.of("", ""), Pair.of("", ""), Pair.of("", "")};
   private transient long bAk = -1L;
   private transient long bAl = -1L;
   private transient int bAm = 0;
   private transient int gemstonePowder = 0;
   private transient long bAn = 0L;
   private transient int adj = 0;

   public j() {
      super("PowderMiningTracker", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.05F, 0.07F, 220.0F, 140.0F, 1920, 1080));
      this.Cd();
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
            boolean var2 = db.getInstance().fD().isOpen();
            if (!var2 && !this.aPk()) {
               return;
            }

            this.aDY();
            int var3 = 0;

            for (Pair var7 : this.bAj) {
               this.b(
                  0,
                  (-this.bAj.length / 2 + var3) * 10,
                  false,
                  new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bzG[var3 * 2], (String)var7.getA(), 1.0F)}
               );
               int var8 = db.minecraft.UO().cq((String)var7.getB());
               this.b(
                  110 - var8,
                  (-this.bAj.length / 2 + var3) * 10,
                  false,
                  new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bzG[var3 * 2 + 1], (String)var7.getB(), 1.0F)}
               );
               var3++;
            }

            this.aDZ();
         } else if (var1 instanceof fT) {
            this.adj++;
            if (this.adj > 20) {
               this.aPh();
               this.adj = 0;
            }

            if (System.currentTimeMillis() - this.bAl > 300000L) {
               this.aPi();
            }

            this.Cd();
         } else if (var1 instanceof eO) {
            eO var10 = (eO)var1;
            String var11 = WY.getTextWithoutFormattingCodes(var10.kE().ajo());
            if (var11.equals("You uncovered a treasure chest!")) {
               this.bAm++;
               this.aPj();
            }

            Matcher var12;
            if ((var12 = bAi.matcher(var11)).matches()) {
               try {
                  int var13 = Integer.parseInt(var12.group("count").replace(",", ""));
                  this.gemstonePowder += var13;
                  if (System.currentTimeMillis() < this.bAn) {
                     this.gemstonePowder += var13;
                  }
               } catch (NumberFormatException var9) {
               }
            }
         }
      }
   }

   private void aPh() {
      Yc var1 = db.minecraft.kA();
      if (var1 != null) {
         for (Pair var5 : db.getInstance().fF().dr()) {
            Xl var3 = (Xl)var5.getA();
            String var6 = var3.ajp();
            if (var6.startsWith("PASSIVE EVENT 2X POWDER RUNNING FOR ")) {
               this.bAn = System.currentTimeMillis();

               try {
                  String[] var7 = var6.split("RUNNING FOR ")[1].split(":");
                  this.bAn = this.bAn + 1000L * Integer.parseInt(var7[1]);
                  this.bAn = this.bAn + 60000L * Integer.parseInt(var7[0]);
               } catch (Exception var8) {
               }

               return;
            }
         }

         this.bAn = -1L;
      }
   }

   private void aPi() {
      this.bAl = -1L;
      this.bAk = -1L;
      this.bAm = 0;
      this.gemstonePowder = 0;
   }

   private void aPj() {
      this.bAl = System.currentTimeMillis();
      if (this.bAk == -1L) {
         this.bAk = this.bAl;
      }
   }

   private void Cd() {
      long var1 = System.currentTimeMillis();
      double var3 = 1.0;
      if (this.bAk > 0L) {
         var3 = (var1 - this.bAk) / 3600000.0;
         if (var3 < 0.016666666666666666) {
            var3 = 0.016666666666666666;
         }
      }

      this.bAj[0].setA(WY.AQUA + "2x Powder:");
      if (var1 > this.bAn) {
         this.bAj[0].setB(WY.RED + "INACTIVE");
      } else {
         this.bAj[0].setB(WY.GREEN + ct.formatTime(this.bAn - var1));
      }

      this.bAj[1].setA(WY.GREEN + "Chests:");
      this.bAj[1].setB(WY.AQUA + String.format("%,d", this.bAm));
      this.bAj[2].setA(WY.GREEN + "Chests/h:");
      this.bAj[2].setB(WY.AQUA + String.format("%,.0f", this.bAm / var3));
      this.bAj[3].setA(WY.AQUA + "Gems:");
      this.bAj[3].setB(WY.LIGHT_PURPLE + String.format("%,d", this.gemstonePowder));
      this.bAj[4].setA(WY.AQUA + "Gems/h:");
      this.bAj[4].setB(WY.LIGHT_PURPLE + String.format("%,.0f", this.gemstonePowder / var3));
   }

   private boolean aPk() {
      return System.currentTimeMillis() - this.bAl > 300000L ? false : asw.getCurrentLocation() != null && asw.getCurrentLocation().isInCrystalHollows();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showPowderMiningTracker.isTrue() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInCrystalHollows();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showPowderMiningTracker.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Powder Mining Tracker");
   }
}
