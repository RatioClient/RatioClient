package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import com.google.common.base.Predicate;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aIV;
import net.badlion.a.ais;
import net.badlion.a.aoE;
import net.badlion.a.apx;
import net.badlion.a.asf;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.bU;
import net.badlion.clientcommon.util.bv;
import net.badlion.clientcommon.util.x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(
   bpW = "3.5"
)
public class DwarvenMinesScoreboard extends bF {
   private static final Logger LOGGER = LogManager.getLogger(DwarvenMinesScoreboard.class);
   private static final aCN bIq = new aCN(-1);
   private static final String bRl = "https://assets.badlion.net/mods/mining_commissions.json";
   private static final String bRm = "blc/skyblock/mining_commissions.json";
   private static boolean bRn = false;
   private final transient bU bRo = new bU(50);
   private final transient auh bFM = new auh(this);
   private transient Map<String, Map<String, Integer>> bRp = new HashMap<>();
   private transient int bGG;
   private transient int bGH;
   private transient double bRq = 0.0;
   private transient double bRr = 0.0;
   private transient double bRs = 0.0;
   private transient List<String> bRt = new ArrayList<>();
   private transient List<String> bRu = new ArrayList<>();
   private transient String bNd;
   private transient String bRv;
   private transient String bRw;
   private transient long bRx = -1L;
   private transient List<Pair<String, String>> dH = new ArrayList<>();
   @aBP
   @aBX(
      bpW = "3.5"
   )
   private final MutableBoolean showDwarvenMinesScoreboard = new MutableBoolean(false);
   @aBP
   private DwarvenMinesScoreboard.DrillDisplayMode drillDisplayMode = DwarvenMinesScoreboard.DrillDisplayMode.PROGRESS_BAR;
   @aBP
   private DwarvenMinesScoreboard.ProgressDisplayType progressDisplayType = DwarvenMinesScoreboard.ProgressDisplayType.PROGRESS_AND_TOTAL;
   @aBP
   public final MutableBoolean showCommissions = new MutableBoolean(true);
   @aBP
   public final MutableBoolean showDrill = new MutableBoolean(true);
   @aBP
   public final MutableBoolean showEvent = new MutableBoolean(true);
   @aBP
   public final MutableBoolean showForges = new MutableBoolean(true);
   @aBP
   public final MutableBoolean showPowders = new MutableBoolean(true);
   private transient double bRy = 0.0;
   private transient double bRz = 0.0;
   private transient double bRA = 0.0;

   public DwarvenMinesScoreboard() {
      super("Dwarven Mines Scoreboard", LC.cW("Mining Islands Scoreboard"), true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.d(net.badlion.a.l.TOP_RIGHT, 0.1F, 0.1F, 0.75F));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.aXT();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public boolean isEnabled() {
      asw.b var1 = asw.getCurrentIsland();
      return this.getActiveModProfile().getSkyblockAddons().isEnabled()
         && this.showDwarvenMinesScoreboard.isTrue()
         && (var1 == asw.b.DWARVEN_MINES || var1 == asw.b.GLACIAL_MINESHAFT || var1 == asw.b.CRYSTAL_HOLLOWS);
   }

   @Override
   public void setDisabled() {
      this.showDwarvenMinesScoreboard.setValue(false);
      super.setDisabled();
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   public void reset() {
      super.reset();
      this.showDwarvenMinesScoreboard.setValue(false);
      this.drillDisplayMode = DwarvenMinesScoreboard.DrillDisplayMode.PROGRESS_BAR;
      this.progressDisplayType = DwarvenMinesScoreboard.ProgressDisplayType.PROGRESS_AND_TOTAL;
      this.showCommissions.setValue(true);
      this.showDrill.setValue(true);
      this.showForges.setValue(true);
      this.showEvent.setValue(true);
      this.showPowders.setValue(true);
   }

   public void hB(String var1) {
      if (this.bNd != null) {
         var1 = WY.getTextWithoutFormattingCodes(var1).trim().toLowerCase(Locale.ROOT);
         if (var1.startsWith(WY.getTextWithoutFormattingCodes(this.bNd.toLowerCase(Locale.ROOT)) + " ended")) {
            this.aXY();
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         if (!this.isEnabled()) {
            return;
         }

         this.aTj();
         if (!bRn) {
            bRn = true;
            db.jp.l(() -> {
               aIV var0 = O.i(db.minecraft.UP().WI(), db.minecraft.UP().getName());
               if (var0.success) {
                  aoE.aRT().aRR().fE(var0.data.currentLevel == 0);
               }
            });
         }
      } else if (var1 instanceof fC) {
         if (!this.isEnabled()) {
            return;
         }

         List var2 = this.dH;
         this.bn(this.bGG, this.bGH);
         byte var3 = 3;
         byte var4 = 3;
         double var5 = 0.0;
         double var7 = 0.0;
         int var9 = 0;
         ais var10 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         boolean var11 = this.graphicModeSettings.jp().booleanValue();
         boolean var12 = var10.fancyFont.isTrue();
         int var13 = 0;

         for (Pair var15 : var2) {
            int var16 = 0;
            String var17 = (String)var15.getA();
            String var18 = (String)var15.getB();
            double var19 = 0.0;
            if (!var17.isEmpty()) {
               this.a(this.bRo.iC(var13++), var4, var3, var17, var12, var11, bIq);
               double var25;
               var16 = (int)(var16 + (var25 = var19 + this.iJ(var17)));
               if (!var18.isEmpty() && var25 > var5) {
                  var5 = var25;
               }
            }

            if (!var18.isEmpty()) {
               float var21 = (float)(var4 + var5 + 5.0);
               int var24 = (int)(var16 + (var21 - var16));
               this.a(this.bRo.iC(var13++), var21, var3, var18, var12, var11, bIq);
               double var22 = var16 = (int)(var24 + this.iJ(var18));
               if (var22 > var7) {
                  var7 = var22;
               }
            }

            if (var16 > var9) {
               var9 = var16;
            }

            var3 += 10;
         }

         this.bFM.c(0.0F, 0.0F, this.bGG, this.bGH, this.graphicModeSettings.jg());
         this.aDZ();
      }
   }

   public void aQk() {
      ais.bhA.iA("Powders").ifPresent(var1 -> {
         var1.iF("Mithril").ifPresent(var1x -> {
            try {
               double var2 = Double.parseDouble(var1x.replace(",", ""));
               this.bRq = var2;
               if (var2 == this.bRy) {
                  return;
               }

               if (var2 > this.bRy) {
                  double var4 = var2 - this.bRy;
                  if (var4 < 0.0) {
                     return;
                  }

                  DwarvenMinesData var6 = asf.aRT().aRR();
                  var6.fR((int)(var6.aOT() + var4));
                  if (asf.bas()) {
                     DwarvenMinesData var7 = asf.aRT().fM(true);
                     var7.fR((int)(var7.aOT() + var4));
                  }
               }

               this.bRy = var2;
            } catch (NumberFormatException var8) {
            }
         });
         var1.iF("Gemstone").ifPresent(var1x -> {
            try {
               double var2 = Double.parseDouble(var1x.replace(",", ""));
               this.bRr = var2;
               if (var2 == this.bRz) {
                  return;
               }

               if (var2 > this.bRz) {
                  double var4 = var2 - this.bRz;
                  if (var4 < 0.0) {
                     return;
                  }

                  DwarvenMinesData var6 = asf.aRT().aRR();
                  var6.fQ((int)(var6.aOS() + var4));
                  if (asf.bas()) {
                     DwarvenMinesData var7 = asf.aRT().fM(true);
                     var7.fQ((int)(var7.aOS() + var4));
                  }
               }

               this.bRz = var2;
            } catch (NumberFormatException var8) {
            }
         });
         var1.iF("Glacite").ifPresent(var1x -> {
            try {
               double var2 = Double.parseDouble(var1x.replace(",", ""));
               this.bRs = var2;
               if (var2 == this.bRA) {
                  return;
               }

               if (var2 > this.bRA) {
                  double var4 = var2 - this.bRA;
                  if (var4 < 0.0) {
                     return;
                  }

                  DwarvenMinesData var6 = asf.aRT().aRR();
                  var6.fP((int)(var6.aOR() + var4));
                  if (asf.bas()) {
                     DwarvenMinesData var7 = asf.aRT().fM(true);
                     var7.fP((int)(var7.aOR() + var4));
                  }
               }

               this.bRA = var2;
            } catch (NumberFormatException var8) {
            }
         });
      });
      ais.bhA.iA("Commissions").ifPresent(var1 -> this.bRt = new ArrayList<>(var1.aSL()));
      ais.bhA.iA("Forges").ifPresent(var1 -> {
         ArrayList var2 = new ArrayList();

         for (String var4 : var1.aSL()) {
            String[] var5 = var4.split("\\) ");
            if (var5.length >= 2) {
               var2.add(var5[1]);
            }
         }

         this.bRu = var2;
      });
   }

   private void aTj() {
      boolean var1 = db.getInstance().fD().isOpen();
      List var2 = this.gc(var1);
      byte var3 = 3;
      byte var4 = 3;
      double var5 = 0.0;
      double var7 = 0.0;
      int var9 = 0;

      for (Pair var11 : var2) {
         int var12 = 0;
         String var13 = (String)var11.getA();
         String var14 = (String)var11.getB();
         double var15 = 0.0;
         if (!var13.isEmpty()) {
            double var21;
            var12 = (int)(var12 + (var21 = var15 + this.iJ(var13)));
            if (!var14.isEmpty() && var21 > var5) {
               var5 = var21;
            }
         }

         if (!var14.isEmpty()) {
            float var17 = (float)(var4 + var5 + 5.0);
            int var20 = (int)(var12 + (var17 - var12));
            double var18 = var12 = (int)(var20 + this.iJ(var14));
            if (var18 > var7) {
               var7 = var18;
            }
         }

         if (var12 > var9) {
            var9 = var12;
         }

         var3 += 10;
      }

      this.bGG = var9 * 2 + 6;
      this.bGH = var3 * 2 + 10;
      this.dH = var2;
   }

   public double iJ(String var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var2.fancyFont.isTrue()) {
         float var3 = this.getGraphicModeSettings().js().getValue() * 11.0F;
         return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var3, var1);
      } else {
         return db.minecraft.UO().cq(var1);
      }
   }

   public List<Pair<String, String>> gc(boolean var1) {
      if (this.bNd != null && !db.minecraft.UT().afw() && this.bRx + 5000L <= System.currentTimeMillis()) {
         this.aXY();
      }

      ArrayList var2 = new ArrayList();
      List var3 = this.gd(var1);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         DwarvenMinesScoreboard.a var5 = (DwarvenMinesScoreboard.a)var3.get(var4);
         this.a(var2, var5, var1);
         if (var4 < var3.size() - 1) {
            this.ax(var2);
         }
      }

      return var2;
   }

   private List<DwarvenMinesScoreboard.a> gd(boolean var1) {
      ArrayList var2 = new ArrayList();

      for (DwarvenMinesScoreboard.a var6 : DwarvenMinesScoreboard.a.values()) {
         if (var6 == DwarvenMinesScoreboard.a.DRILL) {
            if (var6.canDisplay(this) && (var1 || this.aXS() != null)) {
               var2.add(var6);
            }
         } else if (var6.canDisplay(this)) {
            var2.add(var6);
         }
      }

      return var2;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(List<Pair<String, String>> var1, DwarvenMinesScoreboard.a var2, boolean var3) {
      switch (var2) {
         case COMMISSIONS:
            this.d(var1, var3);
            break;
         case DRILL:
            this.e(var1, var3);
            break;
         case POWDERS:
            this.f(var1, var3);
            break;
         case FORGES:
            this.g(var1, var3);
            break;
         case EVENT:
            this.h(var1, var3);
      }
   }

   private void d(List<Pair<String, String>> var1, boolean var2) {
      this.a(var1, WY.LIGHT_PURPLE + WY.BOLD.toString() + "Commissions", "");
      if (var2) {
         this.b(var1, "Example Commission", WY.RED + "0/99");
         this.b(var1, "Example Commission", WY.RED + "0/99");
         this.b(var1, "Example Commission", WY.RED + "0/99");
      } else {
         for (String var4 : this.bRt) {
            String[] var5 = var4.trim().split(": ");
            String var6 = var5[1];
            if (var6.contains("DONE")) {
               var6 = WY.GREEN + WY.BOLD.toString() + LC.b("Done!");
            }

            String var7 = var5[0].trim().replaceAll("§r", "");
            if (var7.startsWith(" ")) {
               var7 = var7.substring(1);
            }

            this.b(var1, var7, var6);
         }
      }
   }

   private void e(List<Pair<String, String>> var1, boolean var2) {
      if (var2) {
         this.a(var1, WY.BLUE + WY.BOLD.toString() + "Example Drill", "");
         this.a(var1, WY.GRAY + "- " + WY.GREEN + LC.b("Fuel Remaining") + ":", this.ak(1500, 1500, 15));
         this.a(var1, WY.GRAY + "- " + WY.GOLD + LC.b("Compact {0}", 1) + ": ", WY.GOLD + "" + bv.aJ(9999L) + "/" + bv.aJ(9999L));
      } else {
         Pair var3 = this.aXS();
         if (var3 != null) {
            String var4 = (String)var3.getA();
            Vg var5 = (Vg)var3.getB();
            String var6 = var4.split(": ")[1];
            if (var6.contains("/")) {
               String[] var7 = var6.split("/");
               if (var7.length == 2) {
                  String var8 = var7[1];
                  int var9 = Integer.parseInt(var7[0].replace(",", ""));
                  String var10 = var8.replaceAll(",", "");
                  String var11 = var10.substring(var10.length() - 1).toLowerCase(Locale.ROOT);
                  boolean var12 = false;
                  if (var10.contains(".")) {
                     var12 = true;
                     var10 = var10.replace(".", "");
                  }

                  switch (var11) {
                     case "k":
                        var10 = var10.replace(var11, "00" + (var12 ? "" : "0"));
                        break;
                     case "m":
                        var10 = var10.replace(var11, "00000" + (var12 ? "" : "0"));
                  }

                  int var13 = Integer.parseInt(var10);
                  String var21 = null;
                  if (this.drillDisplayMode == DwarvenMinesScoreboard.DrillDisplayMode.PROGRESS_BAR) {
                     var21 = this.ak(var9, var13, 20);
                  } else if (this.drillDisplayMode == DwarvenMinesScoreboard.DrillDisplayMode.NUMBERS) {
                     var21 = var4.split(": ")[1];
                  } else {
                     apx var15 = this.getActiveModProfile().getSkyblockAddons().aDc();
                     var15.gx(var9);
                     var15.gy(var13);
                  }

                  if (var21 != null && var5.getDisplayName().contains("Drill ")) {
                     String var22 = var5.getDisplayName().replaceAll("§r", "");
                     var22 = new StringBuffer(var22).insert(2, "§l").toString();
                     var22 = WY.getLastColors(var22) + var22.split("Drill ")[1];
                     this.a(var1, var22, "");
                     this.a(var1, WY.GRAY + "- " + WY.GREEN + LC.b("Fuel Remaining") + ":", var21);
                     Optional var16 = var5.aaO();
                     if (var16.isPresent()) {
                        VN var17 = (VN)var16.get();
                        if (var17.m("compact_blocks", 3)) {
                           int var18 = var17.ek("compact_blocks");
                           Integer var19 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h.bAc.higher(var18);
                           if (var19 != null) {
                              String var20 = var19 == 0
                                 ? "1"
                                 : (
                                    var19 == 100
                                       ? "2"
                                       : (
                                          var19 == 500
                                             ? "3"
                                             : (
                                                var19 == 1500
                                                   ? "4"
                                                   : (
                                                      var19 == 5000
                                                         ? "5"
                                                         : (
                                                            var19 == 15000
                                                               ? "6"
                                                               : (
                                                                  var19 == 50000
                                                                     ? "7"
                                                                     : (var19 == 150000 ? "8" : (var19 == 500000 ? "9" : (var19 == 1000000 ? "10" : "0")))
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 );
                              this.a(
                                 var1,
                                 WY.GRAY + "- " + WY.GOLD + LC.b("Compact {0}", var20) + ": ",
                                 WY.GOLD + "" + bv.aJ(var18) + "/" + bv.aJ(var19.intValue())
                              );
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private String ak(int var1, int var2, int var3) {
      ais var4 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      boolean var5 = var4.fancyFont.isTrue();
      StringBuilder var6 = new StringBuilder();
      if (var1 <= 0) {
         var6.append(WY.RED).append(WY.BOLD).append(LC.b("EMPTY!"));
      } else {
         var6.append(WY.DARK_GRAY).append("[");
         double var7 = (double)var1 / var2;
         int var9 = (int)(var7 * var3);
         boolean var10 = false;
         int var11 = var5 ? 108 : 124;

         for (int var12 = 0; var12 < var3; var12++) {
            if (var12 != var9 && !var10) {
               var6.append("§a");
            } else {
               var10 = true;
               var6.append("§c");
            }

            var6.append((char)var11);
         }

         var6.append("§8]");
      }

      return var6.toString();
   }

   private void f(List<Pair<String, String>> var1, boolean var2) {
      this.a(var1, WY.WHITE + "❖" + WY.BOLD + " Powders", "");
      this.a(var1, "§7- " + WY.DARK_GREEN + LC.b("Mithril") + ":", WY.DARK_GREEN + (var2 ? "99999999" : String.valueOf((int)this.bRq)));
      this.a(var1, "§7- " + WY.LIGHT_PURPLE + LC.b("Gemstone") + ":", WY.LIGHT_PURPLE + (var2 ? "99999999" : String.valueOf((int)this.bRr)));
      this.a(var1, "§7- " + WY.AQUA + LC.b("Glacite") + ":", WY.AQUA + (var2 ? "99999999" : String.valueOf((int)this.bRs)));
   }

   private void g(List<Pair<String, String>> var1, boolean var2) {
      this.a(var1, WY.RED + WY.BOLD.toString() + "Forges", "");
      if (var2) {
         this.a(var1, "§7- §dExample Forge:", WY.GREEN + WY.BOLD.toString() + LC.b("Ready!"));
         this.a(var1, "§7- §dExample Forge:", WY.GREEN + WY.BOLD.toString() + LC.b("Ready!"));
         this.a(var1, "§7- Usable Forges:", WY.GREEN + "2");
      } else {
         int var3 = 0;

         for (String var5 : this.bRu) {
            if (var5.contains("EMPTY")) {
               var3++;
            } else if (var5.contains(": ")) {
               String[] var6 = var5.split(": ");
               String var7 = var6[1];
               if (var7.contains("Ready")) {
                  var7 = WY.GREEN + WY.BOLD.toString() + LC.b("Ready!");
               } else {
                  var7 = var7.replace(" ", "");
               }

               this.a(var1, "§7- " + var6[0] + ":", var7);
            }
         }

         this.a(var1, WY.GRAY + "- " + LC.b("Usable Forges") + ":", var3 == 0 ? WY.RED + LC.b("None") : WY.GREEN + String.valueOf(var3));
      }
   }

   private void h(List<Pair<String, String>> var1, boolean var2) {
      this.a(var1, WY.GOLD + LC.b("Active Event") + ":", var2 ? "Example" : this.bNd);
      StringBuilder var3 = new StringBuilder();
      if (var2 || this.bRv != null) {
         var3.append(var2 ? "Example Location" : WY.getTextWithoutFormattingCodes(this.bRv));
      }

      if (var2 || this.bRw != null) {
         if (var2 || this.bRv != null) {
            var3.append(", ");
         }

         Object var4 = var2 ? "04:59" : WY.getTextWithoutFormattingCodes(this.bRw);
         if (var4.startsWith("00:")) {
            var4 = WY.RED + var4;
            if (var4.equals("00:00")) {
               this.aXY();
            }
         }

         var3.append((String)var4);
      }

      this.a(var1, WY.YELLOW + var3.toString(), "");
   }

   private void a(List<Pair<String, String>> var1, String var2, String var3) {
      var1.add(Pair.of(var2, var3));
   }

   private void ax(List<Pair<String, String>> var1) {
      var1.add(Pair.of("", ""));
   }

   private void b(List<Pair<String, String>> var1, String var2, String var3) {
      if (var3.contains(LC.b("Done!"))) {
         this.a(var1, "§7- §r" + var2 + ":", var3);
      } else if (this.progressDisplayType != DwarvenMinesScoreboard.ProgressDisplayType.PERCENTAGE && this.bRp != null && !this.bRp.isEmpty()) {
         String var4 = null;
         asw var5 = asw.getCurrentLocation();
         if (var5 != null) {
            if (aoE.aRT().aRR().aOX()) {
               var4 = "TUTORIAL";
            } else if (var5.isCrystalHollows()) {
               var4 = "CRYSTAL_HOLLOWS";
            } else if (var5.isGlaciteMineshaftsArea()) {
               var4 = "GLACITE";
            } else if (var5.isDwarvenMines()) {
               var4 = "DWARVEN_MINES";
            }

            if (var4 != null && this.bRp.containsKey(var4)) {
               var2 = WY.getTextWithoutFormattingCodes(var2.trim());
               Entry var6 = null;
               byte var7 = 0;

               for (Entry var9 : this.bRp.get(var4).entrySet()) {
                  String var10 = (String)var9.getKey();
                  if (var7 == 1 && var10.startsWith("Tutorial 1 Mithril") && var2.endsWith("Mithril Miner")) {
                     var6 = var9;
                     break;
                  }

                  if (var7 == 2 && var10.startsWith("Tutorial Titanium") && var2.endsWith("Titanium Miner")) {
                     var6 = var9;
                     break;
                  }

                  if (var7 == 4 && var10.startsWith("Tutorial 2 Mithril") && var2.endsWith("Mithril Miner")) {
                     var6 = var9;
                     break;
                  }

                  if (!var10.startsWith("{area}")
                     || !net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h.hT(var2)
                     || (!var10.endsWith("Mithril") || !var2.endsWith("Mithril")) && (!var10.endsWith("Titanium") || !var2.endsWith("Titanium"))) {
                     if (!var10.startsWith("{type}")
                        || !net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h.hU(var2)
                        || (!var10.endsWith("Gemstone Collector") || !var2.endsWith("Gemstone Collector"))
                           && (!var10.endsWith("Crystal Hunter") || !var2.endsWith("Crystal Hunter"))
                           && (!var10.endsWith("Collector") || !var2.endsWith("Collector"))) {
                        if (!var10.equalsIgnoreCase(var2)) {
                           continue;
                        }

                        var6 = var9;
                        break;
                     }

                     var6 = var9;
                     break;
                  }

                  var6 = var9;
                  break;
               }

               if (var6 == null) {
                  this.a(var1, "§7- §r" + var2 + ":", var3);
               } else {
                  double var12 = Double.parseDouble(WY.getTextWithoutFormattingCodes(var3).replace("%", "")) / 100.0;
                  var12 = XG.E(var12, 0.0, 1.0);
                  WY var14;
                  if (var12 >= 0.9) {
                     var14 = WY.DARK_GREEN;
                  } else if (var12 >= 0.75) {
                     var14 = WY.GREEN;
                  } else if (var12 >= 0.5) {
                     var14 = WY.GOLD;
                  } else if (var12 > 0.0) {
                     var14 = WY.YELLOW;
                  } else {
                     var14 = WY.RED;
                  }

                  this.a(var1, "§7- §r" + var2 + ":", var14 + "" + Math.round(var12 * ((Integer)var6.getValue()).intValue()) + "/" + var6.getValue());
               }
            } else {
               this.a(var1, "§7- §r" + var2 + ":", var3);
            }
         }
      } else {
         this.a(var1, "§7- §r" + var2 + ":", var3);
      }
   }

   private Pair<String, Vg> aXS() {
      if (this.showDrill.isFalse()) {
         return null;
      } else {
         UP var1 = db.minecraft.UP();
         if (var1 == null) {
            return null;
         } else {
            Vi var2 = var1.YF();
            Vg var3 = var2.abm();
            if (!var3.isEmpty()) {
               VN var4 = var3.aaN();
               if (var4 == null) {
                  return null;
               }

               VN var5 = var4.en("display");
               if (var5 == null) {
                  return null;
               }

               VO var6 = var5.n("Lore", 8);
               if (var6 == null) {
                  return null;
               }

               for (int var7 = 0; var7 < var6.adA(); var7++) {
                  String var8;
                  if (db.getInstance().fr().is1_14AndUp()) {
                     Xl var9 = db.jd.dW(var6.cZ(var7));
                     if (var9 == null) {
                        continue;
                     }

                     var8 = WY.getTextWithoutFormattingCodes(var9.ajq());
                  } else {
                     var8 = WY.getTextWithoutFormattingCodes(var6.cZ(var7));
                  }

                  if (var8.contains("Fuel: ")) {
                     return Pair.of(var8, var3);
                  }
               }
            }

            return null;
         }
      }
   }

   public void jI(String var1) {
      Matcher var2 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h.bAa.matcher(var1);
      Matcher var3 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h.bAb.matcher(var1);
      if (var2.matches()) {
         String var4 = var2.group("name").toLowerCase(Locale.ROOT);
         var4 = WY.getLastColors(var4) + jJ(WY.getTextWithoutFormattingCodes(var4));
         this.bNd = var4;
         this.bRw = WY.getTextWithoutFormattingCodes(var2.group("time"));
         this.bRx = System.currentTimeMillis();
      } else if (var3.matches()) {
         String var7 = var3.group("name").toLowerCase(Locale.ROOT);
         var7 = WY.getLastColors(var7) + jJ(WY.getTextWithoutFormattingCodes(var7));
         this.bNd = var7;
         String var5 = var3.group("location").toLowerCase(Locale.ROOT);
         var5 = WY.getLastColors(var5) + jJ(WY.getTextWithoutFormattingCodes(var5));
         this.bRv = var5;
         this.bRw = WY.getTextWithoutFormattingCodes(var3.group("time"));
         this.bRx = System.currentTimeMillis();
      } else if (this.bRx + 5000L <= System.currentTimeMillis()) {
         this.aXY();
      }
   }

   public void aXT() {
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/mining_commissions.json", var1 -> {
         if (!var1.isSuccess()) {
            this.aXU();
         } else {
            this.bRp = (Map<String, Map<String, Integer>>)db.iQ.fromJson(var1.getContent(), new i(this).getType());
         }
      });
   }

   private void aXU() {
      InputStream var1 = x.getResourceAsStream("blc/skyblock/mining_commissions.json");
      if (var1 != null) {
         try (BufferedReader var2 = x.j(var1)) {
            this.bRp = (Map<String, Map<String, Integer>>)db.iQ.fromJson(var2, new j(this).getType());
         } catch (Exception var15) {
            LOGGER.error("An error occurred while trying to load the mining commissions data file!", var15);
         }
      } else {
         LOGGER.error("Unable to load the mining commissions data file!");
      }
   }

   public MutableBoolean aXV() {
      return this.showDwarvenMinesScoreboard;
   }

   public DwarvenMinesScoreboard.DrillDisplayMode aXW() {
      return this.drillDisplayMode;
   }

   public void b(DwarvenMinesScoreboard.DrillDisplayMode var1) {
      this.drillDisplayMode = var1;
   }

   public DwarvenMinesScoreboard.ProgressDisplayType aXX() {
      return this.progressDisplayType;
   }

   public void b(DwarvenMinesScoreboard.ProgressDisplayType var1) {
      this.progressDisplayType = var1;
   }

   public void ay(List<String> var1) {
      this.bRt = var1;
   }

   public void aXY() {
      this.bNd = null;
      this.bRv = null;
      this.bRw = null;
   }

   public static String jJ(String var0) {
      char[] var1 = new char[var0.length()];
      char var2 = ' ';
      boolean var3 = false;
      int var4 = 0;

      for (char var8 : var0.toCharArray()) {
         if (var8 == ' ' || var8 == '_' || var8 == '-') {
            var3 = var8 == '-';
            var8 = ' ';
         } else if (Character.isLetter(var8)) {
            if (var2 == ' ') {
               var8 = Character.toUpperCase(var8);
            } else if (!var3) {
               var8 = Character.toLowerCase(var8);
            }
         }

         var2 = var8;
         var1[var4] = var8;
         var4++;
      }

      return new String(var1);
   }

   @aBP
   public static enum DrillDisplayMode {
      PROGRESS_BAR(LC.cW("Progress Bar")),
      NUMBERS(LC.cW("Numbers")),
      MOVEABLE_BAR(LC.cW("Moveable Bar"));

      private final String name;

      private DrillDisplayMode(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }

   @aBP
   public static enum ProgressDisplayType {
      PROGRESS_AND_TOTAL(LC.cW("Number")),
      PERCENTAGE(LC.cW("Percentage"));

      private final String name;

      private ProgressDisplayType(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }

   public static enum a {
      COMMISSIONS(LC.cW("Commissions"), var0 -> var0.showCommissions.isTrue() && !var0.bRt.isEmpty()),
      DRILL(LC.cW("Drill"), var0 -> var0.showDrill.isTrue() && var0.drillDisplayMode != DwarvenMinesScoreboard.DrillDisplayMode.MOVEABLE_BAR),
      POWDERS(LC.cW("Powders"), var0 -> var0.showPowders.isTrue()),
      FORGES(LC.cW("Forges"), var0 -> var0.showForges.isTrue()),
      EVENT(LC.cW("Active Event"), var0 -> var0.showEvent.isTrue() && (var0.bNd != null || db.getInstance().fD().isOpen()));

      private final String name;
      private final Predicate<DwarvenMinesScoreboard> displayPredicate;

      private a(String var3, Predicate<DwarvenMinesScoreboard> var4) {
         this.name = var3;
         this.displayPredicate = var4;
      }

      public String getName() {
         return LC.translate(this.name);
      }

      public boolean canDisplay(DwarvenMinesScoreboard var1) {
         return this.displayPredicate.apply(var1);
      }
   }
}
