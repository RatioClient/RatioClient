package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class apL extends ait {
   private static final int bMg = 3000;
   private static final Logger LOGGER = LogManager.getLogger(apL.class);
   private static final WY bMh = WY.GREEN;
   private static final WY bMi = WY.RED;
   private static final WY bMj = WY.AQUA;
   private static final WY bMk = WY.GOLD;
   public static final int bMl = 31;
   private final transient ArrayList<apL.a> bMm = new ArrayList<>();
   private final transient ArrayList<apL.a> bMn = new ArrayList<>();
   private final transient boolean bMo;
   private final transient List<Integer> bMp = new LinkedList<>(Arrays.asList(0, 526, 480, 360, 160, 262, 399, 410, 575));
   private final transient List<MutableInt> XI = new ArrayList<>();
   private transient Map<String, String> bMq;
   private final transient int bMr = 0;
   private transient long bMs = 0L;

   public apL() {
      super("Bazaar Helper", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 1.0F, 0.5F, 547.0F, 235.0F, 1920, 1080));
      this.bMo = db.getInstance().fr().is1_14AndUp();

      for (int var1 = 0; var1 < 10; var1++) {
         this.XI.add(new MutableInt(-1));
      }
   }

   private void aVh() {
      this.bMn.add(new apL.a("Enchanted Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
      this.bMn.add(new apL.a("Superior Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
      this.bMn.add(new apL.a("Small Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
      this.bMn.add(new apL.a("Aspect of the Bad Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
      this.bMn.add(new apL.a("Enchanted Lion", "ENCHANTED_LION", 999, 7000.5, 2247160.5, 70, true));
      this.bMn.add(new apL.a("Enchanted Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
      this.bMn.add(new apL.a("Aspect of the Bad Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
      this.bMn.add(new apL.a("Enchanted Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
      this.bMn.add(new apL.a("Enchanted Lion", "ENCHANTED_LION", 12336, 7000.5, 2247160.5, 70, true));
      this.bMn.add(new apL.a("Aspect of the Bad Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
      this.bMn.get(1).fR(true);
      this.bMn.get(4).fR(true);
      this.bMn.get(7).fR(true);
   }

   private void o(boolean var1, boolean var2) {
      net.badlion.clientcommon.util.bk.b var3 = null;
      if (!var2) {
         long var4 = System.currentTimeMillis();
         if (var4 <= this.bMs + 3000L) {
            return;
         }

         this.bMs = var4;
      } else {
         this.aDY();
         var3 = var1 ? net.badlion.clientcommon.util.bk.b.GUI_INGAME : net.badlion.clientcommon.util.bk.b.CONTAINER;
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
      }

      boolean var10 = var1 || this.bMm.size() > 0;
      if (var10) {
         boolean var5 = false;

         for (int var6 = 0; var6 < Math.min(var1 ? this.bMn.size() : this.bMm.size(), 10 + 0); var6++) {
            apL.a var7 = var1 ? this.bMn.get(var6) : this.bMm.get(var6);
            if (!var1) {
               apO var8 = ais.bhE.aFI();
               if (var8 != null) {
                  apN var9 = var8.products.get(var7.apiName);
                  if (var9 != null && var9.sellSummary != null && var9.sellSummary.size() > 0) {
                     if (var7.aVo() && var7.aVl() < var9.sellSummary.get(0).pricePerUnit) {
                        this.b(var7);
                     } else if (!var7.aVo() && var9.buySummary != null && !var9.buySummary.isEmpty() && var7.aVl() > var9.buySummary.get(0).pricePerUnit) {
                        this.b(var7);
                     }
                  }
               }
            }

            if (var2) {
               this.a(var3, var7, var6, var1);
            }
         }
      }

      if (var2) {
         if (!var10) {
            this.a(var3);
         }

         this.aDZ();
      }
   }

   private void a(net.badlion.clientcommon.util.bk.b var1) {
      Xl var2 = net.badlion.clientcommon.util.ab.a(LC.b("No current orders set"), WY.RED);
      this.a(var2, var1, this.XI.get(0), 0, 1);
   }

   private void a(net.badlion.clientcommon.util.bk.b var1, apL.a var2, int var3, boolean var4) {
      Xl var5;
      if (var2.aVj()) {
         var5 = net.badlion.clientcommon.util.ab.a("OUTDATED", bMi);
      } else {
         var5 = net.badlion.clientcommon.util.ab.a("OK", bMh);
      }

      Xl var6 = net.badlion.clientcommon.util.ab.a(
         net.badlion.clientcommon.util.ab.a(var2.aVo() ? "Buy - " : "Sell - ", bMj),
         var5,
         net.badlion.clientcommon.util.ab.a(" (" + var2.aVk() + "x " + var2.getProduct() + ", " + String.format(Locale.ROOT, "%(,.2f", var2.aVl()) + ")", bMj)
      );
      this.a(var6, var1, this.XI.get(var3), 0, (int)(3 * var3 / 0.25));
   }

   private void a(Xl var1, net.badlion.clientcommon.util.bk.b var2, MutableInt var3, int var4, int var5) {
      if (aiP.getSkyblockAddons().fancyFont.isTrue()) {
         db.badlionFontRenderer.a(var4, var5, var1, 9.0F, net.badlion.clientcommon.util.h.a.TEXT, false, aCN.afV);
      } else {
         if (db.jn.Mm()) {
            db.jn.a(var2, var3, var1, var4, var5, -1, false);
         } else {
            db.minecraft.UO().a(var1, var4, var5, -1);
         }
      }
   }

   private void b(apL.a var1) {
      if (!var1.aVj()) {
         var1.fR(true);
         Xl var2 = net.badlion.clientcommon.util.ab.a(
            net.badlion.clientcommon.util.ab.a("[BazaarHelper] Your " + (var1.bMw ? "buy" : "sell") + " order for ", bMk),
            net.badlion.clientcommon.util.ab.a(var1.aVk() + "x " + var1.getProduct(), bMj),
            net.badlion.clientcommon.util.ab.a(" got ", bMk),
            net.badlion.clientcommon.util.ab.a("OUTDATED", bMi)
         );
         db.minecraft.UP().f(var2);
      }
   }

   private void a(UZ var1) {
      Vg var2 = var1.cJ(13);
      if (!var2.isEmpty()) {
         VO var3 = var2.aaN().en("display").n("Lore", 8);
         double var4 = 0.0;
         String var6 = "";
         if (this.bMo && var3.adA() > 1 && var3.cZ(2) != null) {
            Xl var7 = db.jd.dW(var3.cZ(2));
            if (var7 != null) {
               var6 = WY.getTextWithoutFormattingCodes(var7.ajo()).replace("Price per unit: ", "").replace(" coins", "").replace(",", "");
            }
         } else {
            var6 = WY.getTextWithoutFormattingCodes(var3.cZ(2)).replace("Price per unit: ", "").replace(" coins", "").replace(",", "");
         }

         try {
            if (!var6.isEmpty()) {
               var4 = Double.parseDouble(var6);
            }
         } catch (NumberFormatException var10) {
            var4 = -1.0;
         }

         if (!this.bMo && var3.cZ(4).split("x ").length < 2) {
            LOGGER.warn("The following string tag does not contain the splittable character:");
            LOGGER.warn(var3.cZ(4));
            return;
         }

         String var11 = "";
         if (this.bMo) {
            String var8 = var3.cZ(4);
            if (var8 != null && !var8.isEmpty()) {
               var11 = WY.getTextWithoutFormattingCodes(db.jd.dW(var8).ajo());
            }
         } else {
            var11 = WY.getTextWithoutFormattingCodes(var3.cZ(4));
         }

         if (!var11.isEmpty()) {
            String[] var12 = var11.split("x ");
            if (var12.length > 1) {
               var11 = var12[1];
            }
         }

         String var13 = null;
         if (this.bMq != null && this.bMq.containsKey(var11)) {
            var13 = this.bMq.get(var11);
         } else {
            aoH var9 = ais.bhx.hc(var11);
            if (var9 != null) {
               var13 = var9.getInternalName();
            }
         }

         if (var13 != null) {
            int var14 = Integer.parseInt(
               WY.getTextWithoutFormattingCodes(this.bMo ? db.jd.dW(var3.cZ(4)).ajo() : var3.cZ(4)).split(": ")[1].split("x ")[0].replace(",", "")
            );
            ais.bhE
               .a(
                  new apL.a(var11, var13, var14, var4, var14 * var4, var14, !WY.getTextWithoutFormattingCodes(var1.ZQ()).equalsIgnoreCase("Confirm Sell Offer"))
               );
         }
      }
   }

   public void b(UZ var1) {
      for (int var2 = 0; var2 < var1.ZR(); var2++) {
         Vg var3 = var1.getContents().get(var2);
         if (!var3.isEmpty() && var3.kC() != null && var3.aaN() != null && !this.bMp.contains(var3.kC().aap()) && var2 != 31) {
            VO var4 = var3.aaN().en("display").n("Lore", 8);
            ArrayList var5 = new ArrayList();

            for (int var6 = 0; var6 < var4.adA(); var6++) {
               var5.add(this.bMo ? db.jd.dW(var4.cZ(var6)).ajo() : WY.getTextWithoutFormattingCodes(var4.cZ(var6)));
            }

            String var21 = WY.getTextWithoutFormattingCodes(var3.getDisplayName());
            String[] var7 = var21.split(" ");
            if (var7.length < 2) {
               this.bMp.add(var3.kC().aap());
            } else {
               var21 = var21.replace(var7[0], "").trim();
               String var8 = WY.getTextWithoutFormattingCodes(var3.getDisplayName().split(" ")[0].toLowerCase(Locale.ROOT));
               String var9 = null;
               if (this.bMq.containsKey(var21)) {
                  var9 = this.bMq.get(var21);
               } else {
                  aoH var10 = ais.bhx.hc(var21);
                  if (var10 != null) {
                     var9 = var10.getInternalName();
                  }
               }

               if (var9 == null) {
                  LOGGER.info("Some orders weren't found " + var21);
                  return;
               }

               int var23 = -1;
               double var11 = 0.0;
               if (var5.size() > 5) {
                  if (((String)var5.get(4)).toLowerCase(Locale.ROOT).contains("expire")) {
                     if (var5.size() <= 6) {
                        continue;
                     }

                     String[] var13 = ((String)var5.get(6)).replaceAll(",", "").split(" ");
                     if (var13.length <= 3) {
                        continue;
                     }

                     String var14 = var13[3];
                     if (!var14.isEmpty()) {
                        try {
                           var11 = Double.parseDouble(var14);
                        } catch (NumberFormatException var20) {
                           continue;
                        }
                     }
                  } else if (((String)var5.get(5)).toLowerCase(Locale.ROOT).contains("expire")) {
                     if (var5.size() <= 7) {
                        continue;
                     }

                     String[] var24 = ((String)var5.get(7)).replaceAll(",", "").split(" ");
                     if (var24.length <= 3) {
                        continue;
                     }

                     String var27 = var24[3];
                     if (!var27.isEmpty()) {
                        try {
                           var11 = Double.parseDouble(var27);
                        } catch (NumberFormatException var19) {
                           continue;
                        }
                     }
                  } else {
                     String[] var25 = ((String)var5.get(WY.getTextWithoutFormattingCodes((String)var5.get(3)).startsWith("Filled:") ? 5 : 4))
                        .replaceAll(",", "")
                        .split(" ");
                     if (var25.length <= 3) {
                        continue;
                     }

                     String var28 = var25[3];
                     if (!var28.isEmpty()) {
                        try {
                           var11 = Double.parseDouble(var28);
                        } catch (NumberFormatException var18) {
                           continue;
                        }
                     }
                  }

                  int var26 = -1;

                  for (int var29 = 0; var29 < this.bMm.size(); var29++) {
                     apL.a var15 = this.bMm.get(var29);
                     if (Double.compare(var15.aVl(), var11) == 0
                        && (var8.equalsIgnoreCase("buy") && var15.aVo() || var8.equalsIgnoreCase("sell") && !var15.aVo())) {
                        var26 = var29;
                        break;
                     }
                  }

                  if (var26 != -1) {
                     boolean var30 = false;
                     int var31 = this.bMm.get(var26).aVk();
                     if (((String)var5.get(3)).startsWith("Filled:")) {
                        if (((String)var5.get(3)).split(" ")[2].equals("100%!")) {
                           var23 = 0;
                        } else {
                           int var16 = 0;

                           for (int var17 = 8; var17 < var5.size() && !((String)var5.get(var17)).isEmpty(); var17++) {
                              if (((String)var5.get(var17)).startsWith(" + ") && ((String)var5.get(var17)).endsWith("others")) {
                                 var30 = true;
                                 break;
                              }

                              var16 += Integer.parseInt(((String)var5.get(var17)).replaceAll(",", "").split("x ")[0].substring(2));
                           }

                           var23 = var31 - var16;
                        }
                     }

                     if (var30) {
                        this.bMm.remove(var26);
                     } else if (var23 > 0) {
                        this.bMm.get(var26).gA(var23);
                        this.bMm.get(var26).ah(var11 * var23);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
      if (this.isEnabled()) {
         this.bMq = ais.bhE.aFL();
      }

      this.aVh();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fd) {
         if (asw.isOnSkyblock() && this.isEnabled() && db.minecraft.US().afN()) {
            Va var2 = db.minecraft.UP().Zb();
            if (var2 instanceof UZ) {
               UZ var3 = (UZ)var2;
               String var4 = WY.getTextWithoutFormattingCodes(var3.ZQ());
               if (var4 == null) {
                  return;
               }

               if (var4.startsWith("Bazaar") || var4.contains("Bazaar Orders") || var4.contains("Confirm Buy Order") || var4.contains("Confirm Sell Order")) {
                  net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt = true;
               }
            }
         }
      } else if (var1 instanceof fC || var1 instanceof fe) {
         if (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt) {
            Wr var7 = db.minecraft.US();
            if (db.minecraft.UP().Zb() == null || var7 == null || var7.afJ() != Wk.CONTAINER && var7.afJ() != Wk.CHEST && var7.afJ() != Wk.EDIT_SIGN) {
               net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt = false;
            }
         }

         if (asw.isOnSkyblock() && this.isEnabled()) {
            this.bfC();
            boolean var8 = db.getInstance().fD().isOpen();
            if (var8) {
               this.o(true, true);
            } else {
               boolean var9 = asw.isOnSkyblock() && net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt;
               this.o(false, var9);
               if (var9) {
                  Va var10 = db.minecraft.UP().Zb();
                  if (var10 instanceof UZ && ((UZ)var10).ZQ() != null) {
                     UZ var5 = (UZ)var10;
                     String var6 = WY.getTextWithoutFormattingCodes(var5.ZQ());
                     if (var6.contains("Bazaar Orders")) {
                        this.b(var5);
                     } else if (var6.equalsIgnoreCase("confirm buy order") || var6.equalsIgnoreCase("confirm sell offer")) {
                        this.a(var5);
                     }
                  } else if (db.minecraft.US() != null && !db.minecraft.US().afJ().equals(Wk.EDIT_SIGN)) {
                     net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt = false;
                  }
               }
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableBazaarHelper.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableBazaarHelper.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Bazaar Helper");
   }

   @Override
   public void setEnabled(boolean var1) {
      if (var1) {
         this.bMq = ais.bhE.aFL();
      }

      super.setEnabled(var1);
   }

   public ArrayList<apL.a> aVi() {
      return this.bMm;
   }

   public static class a {
      private final String product;
      private final String apiName;
      private final int bMt;
      private final double pricePerUnit;
      private double bMu;
      private int bMv;
      private final boolean bMw;
      private boolean bMx = false;

      public a(String var1, String var2, int var3, double var4, double var6, int var8, boolean var9) {
         this.product = var1;
         this.apiName = var2;
         this.bMt = var3;
         this.pricePerUnit = var4;
         this.bMu = var6;
         this.bMv = var8;
         this.bMw = var9;
      }

      public boolean aVj() {
         return this.bMx;
      }

      public void fR(boolean var1) {
         this.bMx = var1;
      }

      public String getProduct() {
         return this.product;
      }

      public String getApiName() {
         return this.apiName;
      }

      public int aVk() {
         return this.bMt;
      }

      public double aVl() {
         return this.pricePerUnit;
      }

      public double aVm() {
         return this.bMu;
      }

      public void ah(double var1) {
         this.bMu = var1;
      }

      public int aVn() {
         return this.bMv;
      }

      public void gA(int var1) {
         this.bMv = var1;
      }

      public boolean aVo() {
         return this.bMw;
      }
   }
}
