package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vt;
import net.badlion.a.WY;
import net.badlion.a.Wo;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.ais;
import net.badlion.a.anN;
import net.badlion.a.anO;
import net.badlion.a.apm;
import net.badlion.a.arA;
import net.badlion.a.asF;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fe;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(D.class);
   private static final String bHH = "blc/skyblock/skyblockMinions.json";
   private final transient AtomicReference<arA> bHI;
   private transient ais skyblockAddons;
   private transient boolean bHJ = false;
   private transient int axv = 0;
   private final transient String[] bHK = new String[7];
   private final transient MutableInt[] bHL = new MutableInt[]{
      new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)
   };

   public D() {
      super("EnhancedMinionMenu", "", true);
      this.setShowInModslist(false);
      this.bHI = new AtomicReference<>(null);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.aTL();
   }

   @Override
   public boolean isEnabled() {
      return this.skyblockAddons.isEnabled() && this.skyblockAddons.enhancedMinionMenu.isTrue() && asw.isOnSkyblock() && asw.getCurrentLocation() == asw.ISLAND;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         this.axv = (this.axv + 1) % 10;
         if (this.axv == 0) {
            this.bHJ = false;
            UP var2 = db.minecraft.UP();
            if (var2 == null) {
               return;
            }

            Va var3 = var2.Zb();
            if (!(var3 instanceof UZ)) {
               return;
            }

            String var4 = ((UZ)var3).ZQ();
            if (var4 == null || !var4.contains(" Minion ")) {
               return;
            }

            arA var5 = this.bHI.get();
            if (var5 == null) {
               return;
            }

            List var6 = var3.getContents();
            if (var6.size() != 90) {
               return;
            }

            Vg var7 = (Vg)var6.get(4);
            if (var7.isEmpty()) {
               return;
            }

            String var8 = asp.ad(var7);
            if (var8 != null && var8.contains("_GENERATOR_")) {
               this.a(var8, var6, var5);
            }
         }
      } else if ((var1 instanceof fe || var1 instanceof fC) && this.bHJ) {
         Vt var10 = db.minecraft.UO();
         int var11 = cb.bCT();
         int var12 = db.minecraft.UH() / 2 / var11 + 93;
         int var13 = db.minecraft.UI() / 2 / var11 - 105;
         boolean var14 = db.jn.Mm();
         int var15 = 0;

         for (int var16 = this.bHK.length; var15 < var16; var15++) {
            String var9 = this.bHK[var15];
            if (var14) {
               db.jn.a(bk.b.CONTAINER, this.bHL[var15], var9, var12, var13, -1, true);
            } else {
               var10.c(var9, var12, var13, -1, true);
            }

            var13 += 20;
         }
      }
   }

   private void a(String var1, List<Vg> var2, arA var3) {
      String[] var4 = var1.split("_");
      if (var4.length >= 3) {
         String var5 = var4[0];
         if (var4.length > 3) {
            var5 = var5 + "_" + var4[1];
         }

         String var6 = var3.minionCategories.get(var5);
         if (var6 != null) {
            double var7 = this.iM(var6);
            int var9 = this.iN(var6);
            int var10 = this.aTK();
            double var11 = this.a(var2, var3);
            double var13 = this.a(var11, var7, var9, var10);
            double var15 = this.at(var2);
            this.bHK[0] = LC.b("Cookie Booster: {0}", this.aTJ() ? WY.GREEN + "✓" : WY.RED + "✖");
            this.bHK[1] = LC.b("Pet Skill Boost: {0}", var7 != 0.0 ? WY.GREEN.toString() + var7 + "%" : WY.RED + "✖");
            this.bHK[2] = LC.b("Potion Skill Boost: {0}", var9 != 0 ? WY.GREEN.toString() + var9 + "%" : WY.RED + "✖");
            this.bHK[3] = LC.b("Extra Skill Boost: {0}", var10 != 0 ? WY.GREEN.toString() + var10 + "%" : WY.RED + "✖");
            this.bHK[4] = LC.b("Items Exp: {0}", (var11 != 0.0 ? WY.GREEN : WY.RED) + net.badlion.clientcommon.util.cm.format(var11));
            this.bHK[5] = LC.b("Total Exp: {0}", (var13 != 0.0 ? WY.GREEN : WY.RED) + net.badlion.clientcommon.util.cm.format(var13));
            this.bHK[6] = LC.b(
               "Profit: {0}", var15 == -1.0 ? WY.RED + LC.b("Unknown") : (var15 != 0.0 ? WY.GREEN : WY.RED) + net.badlion.clientcommon.util.cm.format(var15)
            );
            this.bHJ = true;
         }
      }
   }

   private boolean aTJ() {
      Wo var1 = db.minecraft.UT().afv();
      Xl var2 = var1.afB();
      String var3 = var2 == null ? "" : WY.getTextWithFormattingCodesFromAmpersand(var2.ajo());
      if (var3.isEmpty()) {
         return false;
      } else {
         String[] var4 = var3.split("Cookie Buff");
         return var4.length > 1 ? !var4[1].toLowerCase(Locale.ROOT).contains("not active! ") : false;
      }
   }

   private double iM(String var1) {
      anO var2 = ais.bhJ.aQf().orElse(null);
      if (var2 == null) {
         return 0.0;
      } else {
         String var3 = null;
         anN var4 = var2.aQB();
         String var5 = var4.getId();
         switch (var5) {
            case "RABBIT":
               var3 = "FARMING";
               break;
            case "SILVERFISH":
               var3 = "MINING";
               break;
            case "WOLF":
               var3 = "COMBAT";
               break;
            case "OCELOT":
               var3 = "FORAGING";
               break;
            case "SQUID":
               var3 = "FISHING";
               break;
            case "GUARDIAN":
               var3 = "ENCHANTING";
         }

         if (var3 != null && var3.equals(var1)) {
            asF var8 = var2.aQy();
            String var9 = var4.getId();
            switch (var9) {
               case "WOLF":
               case "SQUID":
                  if (var8 == asF.LEGENDARY) {
                     return 0.3 * var2.aQz();
                  }
                  break;
               case "OCELOT":
                  if (var8.ordinal() < asF.EPIC.ordinal()) {
                     return 0.2 * var2.aQz();
                  }

                  return 0.3 * var2.aQz();
               default:
                  if (var8 == asF.RARE) {
                     return 0.2 * var2.aQz();
                  }

                  if (var8.ordinal() >= asF.EPIC.ordinal()) {
                     return 0.3 * var2.aQz();
                  }
            }
         }

         return 0.0;
      }
   }

   private int iN(String var1) {
      Xl var2 = db.minecraft.UT().afv().afB();
      StringBuilder var3 = new StringBuilder();
      if (var2 != null) {
         for (Xl var5 : var2.ajr()) {
            var3.append(var5.ajq());
         }
      }

      String var11 = WY.getTextWithoutFormattingCodes(var3.toString());
      if (var11.contains("God Potion")) {
         return 20;
      } else {
         for (apm var6 : ais.bhs.aSQ()) {
            if (var6.aSM().toUpperCase(Locale.ROOT).contains(var1)) {
               String[] var7 = var6.aSM().split(" ");
               String var8 = var7[var7.length - 1];
               switch (var8) {
                  case "I":
                     return 5;
                  case "II":
                     return 10;
                  case "III":
                     return 20;
               }
            }
         }

         return 0;
      }
   }

   private int aTK() {
      String var1 = ais.bhL.aNg();
      if ("derp".equals(var1)) {
         return 50;
      } else {
         String var2 = ais.bhL.aNh();
         return "Technoblade".equals(var2) ? 50 : 0;
      }
   }

   private double a(List<Vg> var1, arA var2) {
      double var3 = 0.0;

      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 5; var6++) {
            int var7 = 21 + var5 * 9 + var6;
            Vg var8 = (Vg)var1.get(var7);
            if (var8 != null && !var8.isEmpty()) {
               String var9 = asp.ad(var8);
               if (var9 != null) {
                  Double var10 = var2.items.get(var9);
                  if (var10 != null) {
                     var3 += var10 * var8.getStackSize();
                  }
               }
            }
         }
      }

      return var3;
   }

   private double a(double var1, double... var3) {
      for (double var7 : var3) {
         var1 *= 1.0 + var7 / 100.0;
      }

      return var1;
   }

   private double at(List<Vg> var1) {
      Map var2 = ais.bhx.aGk();
      if (var2.isEmpty()) {
         return -1.0;
      } else {
         double var3 = 0.0;

         for (int var5 = 0; var5 < 3; var5++) {
            for (int var6 = 0; var6 < 5; var6++) {
               int var7 = 21 + var5 * 9 + var6;
               Vg var8 = (Vg)var1.get(var7);
               if (var8 != null && !var8.isEmpty()) {
                  String var9 = asp.ad(var8);
                  if (var9 != null) {
                     net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var10 = (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a)var2.get(
                        var9
                     );
                     if (var10 != null) {
                        var3 += var10.lowestBin * var8.getStackSize();
                     }
                  }
               }
            }
         }

         for (Vg var17 : var1) {
            Optional var18 = var17.aaO();
            if (!var17.isEmpty()
               && var17.aaN() != null
               && var18.isPresent()
               && ((VN)var18.get()).ej("shipping_item")
               && ((VN)var18.get()).getByte("shipping_item") == 1) {
               for (String var21 : var17.dB(false)) {
                  String var11 = WY.getTextWithoutFormattingCodes(var21);
                  if (var11.startsWith("Held Coins: ")) {
                     String var12 = var11.split(": ")[1].replace(",", "");

                     try {
                        double var13 = Double.parseDouble(var12);
                        var3 += var13;
                     } catch (NumberFormatException var15) {
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   private void aTL() {
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/skyblockMinions.json", new E(this));
   }

   private void axu() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/skyblockMinions.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            this.bHI.set((arA)db.iR.fromJson(var2, arA.class));
         } catch (Exception var15) {
            LOGGER.error("An error occured while trying to load the skyblock minions default file: " + var15.getMessage(), var15);
         }
      } else {
         LOGGER.error("Unable to load load the skyblock minions default file!");
      }
   }
}
