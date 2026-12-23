package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Va;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vm;
import net.badlion.a.Vt;
import net.badlion.a.WJ;
import net.badlion.a.WP;
import net.badlion.a.WY;
import net.badlion.a.Wd;
import net.badlion.a.aBS;
import net.badlion.a.aIR;
import net.badlion.a.aKz;
import net.badlion.a.ais;
import net.badlion.a.ajS;
import net.badlion.a.ajT;
import net.badlion.a.amB;
import net.badlion.a.amQ;
import net.badlion.a.aoH;
import net.badlion.a.aqF;
import net.badlion.a.aqc;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class d {
   private static final Logger LOGGER = LogManager.getLogger(d.class);
   private static final WJ aMD = db.jd.dY("textures/gui/container/generic_54.png");
   private static final Pattern bjE = Pattern.compile("([A-Z]+)_BACKPACK");
   private static final Pattern bjF = Pattern.compile("(§r)*§[0-9a-f]Ender Chest Page (?<pageNum>[0-9]+)(§r)?");
   private static final Vg bjG = db.minecraft.UW().a(db.getInstance().fr().is1_14AndUp() ? UX.BLACK_STAINED_GLASS_PANE : UX.STAINED_GLASS_PANE, 1, 15);
   private static final Vg bjH = db.minecraft.UW().a(db.getInstance().fr().is1_14AndUp() ? UX.GREEN_STAINED_GLASS_PANE : UX.STAINED_GLASS_PANE, 1, 5);
   private static final int bjI = 45;
   private ajS bjJ = null;
   private ajS bjK = null;

   public boolean b(Vg var1, int var2, int var3) {
      Ve var4 = var1.kC();
      if (var4 != null && (var4.aad() || var4.aas() || var4.aat() || var1.aaG() && bjF.matcher(var1.getDisplayName()).matches()) && asw.isOnSkyblock()) {
         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var5.isEnabled()) {
            if (var5.showBackpackPreview.isTrue()) {
               if (var5.showBackpackPreviewShift.isTrue() && !aP.bBF()) {
                  return false;
               }

               Va var6 = db.minecraft.UP().Zb();
               if (var6 instanceof UZ) {
                  String var7 = ((UZ)var6).ZQ();
                  if (var7 != null && (var7.equals("Auction") || var7.equals("Your Bids"))) {
                     return false;
                  }
               }

               ajS var10 = this.c(var1, var2 + 5, var3 - 10);
               if (var10 != null) {
                  if (A(var1)) {
                     return false;
                  }

                  this.bjJ = var10;
                  return true;
               }
            }

            if (var5.showPersonalCompactorPreview.isTrue()) {
               if (A(var1)) {
                  return false;
               }

               Vg[] var9 = this.y(var1);
               if (var9 != null) {
                  String var11 = WP.ey(var1.getDisplayName());
                  if (ais.bhj.G(var1) != null) {
                     int var8 = var11.indexOf(32);
                     if (var11.length() > var8 + 1) {
                        var11 = var11.substring(var8 + 1);
                     }
                  }

                  this.bjJ = new ajS(var9, var11, var2 + 5, var3 - 10, ajT.WHITE);
                  return true;
               }
            }
         }
      }

      return false;
   }

   private ajS c(@NotNull Vg var1, int var2, int var3) {
      if (!var1.isEmpty() && var1.aaM()) {
         Optional var4 = var1.aaO();
         if (var4.isPresent()) {
            if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().cakeBagPreview.isTrue()
               && ((VN)var4.get()).ej("new_year_cake_bag_data")
               && amB.getCurrentInventoryType() != amB.BAKER) {
               Vg[] var22 = this.a(54, ((VN)var4.get()).getByteArray("new_year_cake_bag_data"));
               if (var22 == null) {
                  return null;
               }

               return new ajS(var22, WY.getTextWithoutFormattingCodes(var1.getDisplayName()), var2, var3, ajT.WHITE);
            }

            ajT var21 = ajT.WHITE;
            if (((VN)var4.get()).ej("backpack_color")) {
               try {
                  var21 = ajT.valueOf(((VN)var4.get()).getString("backpack_color"));
               } catch (IllegalArgumentException var18) {
               }
            }

            amQ var23 = amQ.CANDY_BAG;
            int var24 = -1;
            byte var26 = -1;
            String var28 = asp.ad(var1);
            if (var28 == null || !var28.equals("TRICK_OR_TREAT_BAG")) {
               List var29 = var1.dB(false);
               if (var29.isEmpty()) {
                  return null;
               }

               if (!((String)var29.get(0)).contains("Backpack") && !((String)var29.get(0)).contains("Ender Chest Page")) {
                  return null;
               }

               String[] var30 = WY.getTextWithoutFormattingCodes((String)var29.get(0)).split(" ");

               try {
                  var24 = Integer.parseInt(var30[var30.length - 1]);
                  if (((String)var29.get(0)).contains("Backpack")) {
                     var24 += 7;
                  }

                  UP var31 = db.minecraft.UP();
                  if (var31 == null) {
                     return null;
                  }

                  List var32 = ais.bhq.aFe().storageGuiInventories.get(var31.WI() + " - " + aqc.bNj.blJ);
                  if (var32.size() < var24) {
                     return null;
                  }

                  aqF var15 = (aqF)var32.get(var24 + 1);
                  if (var15 != null && var15.aWQ()) {
                     Vg[] var16 = var15.aWH().toArray(new Vg[0]);
                     return new ajS(var16, WY.getTextWithoutFormattingCodes(var1.getDisplayName()), var2, var3, var21);
                  }

                  return null;
               } catch (Exception var17) {
                  return null;
               }
            }

            var26 = 27;

            try {
               Map var11 = ais.bhb.a(var23);
               if (var11 == null) {
                  return null;
               }

               aIR.t var12 = (aIR.t)var11.get(var23);
               if (var12 == null) {
                  return null;
               }

               aIR.l var13;
               if (var24 > 0) {
                  var13 = var12.inventories.get(var24 - 1);
               } else {
                  var13 = var12.inventories.get(0);
               }

               Vg[] var14 = this.a(var26, Base64.decodeBase64(var13.data));
               if (var14 == null) {
                  return null;
               }

               return new ajS(var14, WY.getTextWithoutFormattingCodes(var1.getDisplayName()), var2, var3, var21);
            } catch (Exception var20) {
               LOGGER.warn("Failed to parse bag: " + var20.getMessage(), var20);
            }
         } else {
            Matcher var5;
            if (var1.aaG() && (var5 = bjF.matcher(var1.getDisplayName())).matches()) {
               try {
                  int var6 = Integer.parseInt(var5.group("pageNum"));
                  UP var7 = db.minecraft.UP();
                  if (var7 == null) {
                     return null;
                  }

                  List var8 = ais.bhq.aFe().storageGuiInventories.get(var7.WI() + " - " + aqc.bNj.blJ);
                  if (var8.size() < var6) {
                     return null;
                  }

                  aqF var9 = (aqF)var8.get(var6 - 1);
                  if (var9 != null && var9.aWQ()) {
                     Vg[] var10 = var9.aWH().toArray(new Vg[0]);
                     return new ajS(var10, WY.getTextWithoutFormattingCodes(var1.getDisplayName()), var2, var3, ajT.WHITE);
                  }

                  return null;
               } catch (Exception var19) {
                  LOGGER.warn("Failed to parse bag: " + var19.getMessage(), var19);
               }
            }
         }
      }

      return null;
   }

   private Vg[] a(int var1, byte[] var2) {
      try {
         VN var3 = db.minecraft.Vp().f(new ByteArrayInputStream(var2));
         VO var4 = var3.n("i", 10);
         Vg[] var5 = Vm.cT(var1);

         for (int var6 = 0; var6 < var1; var6++) {
            VN var7 = var4.cY(var6);
            short var8 = var7.getShort("id");
            if (var8 == 142 && var7.ej("tag")) {
               var3 = var7.en("tag");
               if (var3.ej("ExtraAttributes")) {
                  String var9 = var3.en("ExtraAttributes").getString("id");
                  if (var9.equals("ENCHANTED_POTATO")) {
                     var7.setShort("id", (short)392);
                  }
               }
            }

            aKz.x(var7);
            Vg var12 = db.minecraft.UW().a(var7);
            if (db.getInstance().fr().is1_14AndUp() && "player_head".equals(var12.aaF())) {
               aKz.ay(var12);
            }

            if (!var12.isEmpty()) {
               var5[var6] = var12;
            }
         }

         return var5;
      } catch (IOException var10) {
         var10.printStackTrace();
         return null;
      }
   }

   private Vg[] y(Vg var1) {
      if (var1 != null && var1.aaM()) {
         Optional var2 = var1.aaO();
         if (var2.isPresent()) {
            VN var3 = (VN)var2.get();
            String var4 = var3.getString("id");
            if (var4 != null && (var4.startsWith("PERSONAL_COMPACTOR") || var4.startsWith("PERSONAL_DELETOR"))) {
               boolean var5 = false;
               Ve var6 = var1.kC();
               if (var6 != null && var6.aat()) {
                  var5 = true;
               }

               d.a var7 = d.a.getCompactorFromID(var4);
               if (var7 == null) {
                  return null;
               }

               int var8 = (var7.size / 9 + 1) * 9;
               Vg[] var9 = Vm.cT(var8);
               int var10 = var7.shift;

               for (int var11 = 0; var11 < var9.length; var11++) {
                  if (var11 > 0 && var11 % 7 == 0) {
                     var10 += 3;
                  }

                  if (!var7.slotNumbers.contains(var11)) {
                     var9[var11] = bjG;
                  }

                  if (!var3.ej("personal_compact_" + var11) && !var3.ej("personal_deletor_" + var11)) {
                     if (var11 + var10 < var9.length && var9[var11 + var10].isEmpty()) {
                        var9[var11 + var10] = bjH;
                     }
                  } else {
                     String var12 = var5 ? var3.getString("personal_deletor_" + var11) : var3.getString("personal_compact_" + var11);
                     if (var5) {
                        var12 = var12.replace(":", "-");
                     }

                     aoH var13 = ais.bhx.aFK().get(var12);
                     boolean var14 = var12.contains("ENCHANTED");
                     var12 = var12.replaceFirst("ENCHANTED_", "").replaceFirst("RAW_", "").toLowerCase(Locale.ROOT);
                     Vg var15 = Vm.aLl;
                     if (var12.contains("log")) {
                        if (db.getInstance().fr().is1_14AndUp()) {
                           switch (var12) {
                              case "oak_log":
                                 var15 = db.minecraft.UW().b(UX.OAK_LOG);
                                 break;
                              case "birch_log":
                                 var15 = db.minecraft.UW().b(UX.BIRCH_LOG);
                                 break;
                              case "spruce_log":
                                 var15 = db.minecraft.UW().b(UX.SPRUCE_LOG);
                                 break;
                              case "jungle_log":
                                 var15 = db.minecraft.UW().b(UX.JUNGLE_LOG);
                                 break;
                              case "acacia_log":
                                 var15 = db.minecraft.UW().b(UX.ACACIA_LOG);
                                 break;
                              case "dark_oak_log":
                                 var15 = db.minecraft.UW().b(UX.DARK_OAK_LOG);
                           }
                        } else {
                           switch (var12) {
                              case "oak_log":
                                 var15 = db.minecraft.UW().b(UX.LOG);
                                 break;
                              case "birch_log":
                                 var15 = db.minecraft.UW().a(UX.LOG, 1, 2);
                                 break;
                              case "spruce_log":
                                 var15 = db.minecraft.UW().a(UX.LOG, 1, 1);
                                 break;
                              case "jungle_log":
                                 var15 = db.minecraft.UW().a(UX.LOG, 1, 3);
                                 break;
                              case "acacia_log":
                                 var15 = db.minecraft.UW().b(UX.LOG2);
                                 break;
                              case "dark_oak_log":
                                 var15 = db.minecraft.UW().a(UX.LOG2, 1, 1);
                           }
                        }
                     }

                     if (var15.isEmpty()) {
                        switch (var12) {
                           case "pork":
                              var15 = db.minecraft.UW().b(Vl.PORKCHOP);
                              break;
                           case "seeds":
                              var15 = db.minecraft.UW().b(Vl.WHEAT_SEEDS);
                              break;
                           case "dandelion":
                              if (db.getInstance().fr().ordinal() <= aBS.v1_12.ordinal()) {
                                 var15 = db.minecraft.UW().b(UX.YELLOW_FLOWER);
                              }
                        }
                     }

                     if (var15.isEmpty() && var13 != null) {
                        var15 = var13.BB().aaL();
                     }

                     if (var15.isEmpty()) {
                        var15 = db.minecraft.UW().j(var12, false);
                        if (var15.isEmpty()) {
                           var15 = db.minecraft.UW().j(var12, true);
                        }
                     }

                     if (!var15.isEmpty() && var14) {
                        var15.k("protection", 1);
                     }

                     if (!var15.isEmpty()) {
                        var9[var11 + var10] = var15;
                     } else {
                        var9[var11 + var10] = Vm.aLl;
                     }
                  }
               }

               return var9;
            }

            return null;
         }
      }

      return null;
   }

   public void gE(String var1) {
      if (asw.isOnSkyblock() && var1.contains("Backpack")) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var2.showBackpackPreview.isTrue() && var2.makeBackpackInventoriesColored.isTrue()) {
            ajS var3 = this.c(db.minecraft.UP().YD(), 0, 0);
            if (var3 != null) {
               ajT var4 = var3.aHG();
               db.iW.adZ();
               db.iW.color(var4.getR(), var4.getG(), var4.getB(), db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arg());
               this.bjK = var3;
               return;
            }
         }
      }

      db.iW.adZ();
      db.iW.color(1.0F, 1.0F, 1.0F, db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arg());
      this.bjK = null;
   }

   public int ff(int var1) {
      ajS var2 = this.bjK;
      return var2 == null ? var1 : var2.aHG().getTextColor();
   }

   public void aEl() {
      ajS var1 = this.bjJ;
      if (var1 != null) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         int var3 = 0;
         int var4 = 0;
         if (var2.makeBackpackInventoriesColored.isTrue()) {
            var4 = var1.aHG().getHexColor();
            var3 = var1.aHG().getTextColor();
         }

         a(var1.aHF(), var1.aHE(), var1.getX(), var1.getY(), var4, var3);
         this.bjJ = null;
      }
   }

   public static void a(String var0, Vg[] var1, int var2, int var3, int var4, int var5) {
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.minecraft.UM().q(aMD);
      int var6 = var1.length;
      int var7 = var6 / 9;
      db.iW.aes();
      db.iW.s(0.0F, 0.0F, 500.0F);
      if (var4 != 0) {
         W.bindHexColorRGBA(var4);
      }

      if (var5 == 0) {
         var5 = 4210752;
      }

      short var8 = 290;
      if (var2 + var8 > cb.bCU()) {
         var2 -= var8 - 256 + 5;
      }

      int var9 = var7 * 18 + 17 + 7;
      if (var3 + var9 > cb.bCW()) {
         var3 = cb.bCW() - var9;
      }

      db.iY.b(var2, var3, 0.0F, 0.0F, 176, var7 * 18 + 17, 256.0F, 256.0F);
      db.minecraft.UM().q(aMD);
      db.iY.b(var2, var3 + var7 * 18 + 17, 0.0F, 215.0F, 176, 7, 256.0F, 256.0F);
      db.minecraft.UO().c(var0, var2 + 8, var3 + 6, var5, false);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      Wd var10 = db.minecraft.UV();
      Vt var11 = db.minecraft.UO();
      db.iW.s(0.0F, 0.0F, 30.0F);

      for (int var12 = 0; var12 < var6; var12++) {
         Vg var13 = var1[var12];
         if (var13.kC() != null && !var13.isEmpty()) {
            int var14 = var2 + 8 + var12 % 9 * 18;
            int var15 = var3 + 18 + var12 / 9 * 18;
            var10.a(var13, var14, var15);
            aF.glTranslatef(0.0F, 0.0F, 1.0F, false);
            var10.a(var11, var13, var14, var15, null);
            aF.glTranslatef(0.0F, 0.0F, -1.0F, false);
         }
      }

      db.iW.aet();
   }

   public static boolean z(@NotNull Vg var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         String var1 = asp.ad(var0);
         return var1 == null ? false : bjE.matcher(var1).matches();
      }
   }

   public static boolean A(@NotNull Vg var0) {
      if (!z(var0)) {
         return false;
      } else {
         Optional var1 = var0.aaO();
         return var1.filter(var0x -> !var0x.ej("uuid")).isPresent();
      }
   }

   public static enum a {
      COMPACTOR_4000("4000", 1, 4, Collections.singletonList(4)),
      COMPACTOR_5000("5000", 3, 3, Arrays.asList(3, 4, 5)),
      COMPACTOR_6000("6000", 7, 1, Arrays.asList(1, 2, 3, 4, 5, 6, 7)),
      COMPACTOR_7000("7000", 12, 1, Arrays.asList(1, 2, 3, 4, 5, 6, 7, 11, 12, 13, 14, 15));

      private final String type;
      private final int size;
      private final int shift;
      private final List<Integer> slotNumbers;

      private a(String var3, int var4, int var5, List<Integer> var6) {
         this.type = var3;
         this.size = var4;
         this.shift = var5;
         this.slotNumbers = var6;
      }

      public static d.a getCompactorFromID(String var0) {
         for (d.a var4 : values()) {
            if (var0.contains(var4.type)) {
               return var4;
            }
         }

         return null;
      }
   }
}
