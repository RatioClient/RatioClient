package net.badlion.a;
import mc.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class apQ extends ait {
   private static final Logger LOGGER = LogManager.getLogger(apQ.class);
   private static final AtomicReference<aiw> bMF = new AtomicReference<>(null);
   private static final AtomicReference<aiw> bMG = new AtomicReference<>(null);
   public static final Vg bMH = db.minecraft.UW().b(Vl.PAPER);
   public static final Vg bMI = db.minecraft.UW().b(UX.IRON_BLOCK);
   public static final Vg bMJ = db.minecraft.UW().b(UX.EMERALD_BLOCK);
   public static final Vg bMK = db.getInstance().fr().is1_14AndUp() ? db.minecraft.UW().b(Vl.LIME_DYE) : db.minecraft.UW().a(Vl.DYE, 1, 10);
   private static final aCN afV = new aCN(-1);
   private static int axv = 0;
   private static long bxE = 0L;
   private static volatile boolean Nd = false;
   private static volatile Boolean bML = null;
   private transient boolean bMM = false;

   public apQ() {
      super("BingoMod", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 191.0F, 191.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT && this.isEnabled()) {
         if (!Nd && bMF.get() == null) {
            long var2 = System.currentTimeMillis();
            if (var2 - bxE > 30000L) {
               bxE = var2;
               aVy();
            }
         }

         axv = (axv + 1) % 20;
         if (axv == 0) {
            this.aVA();
         }
      }

      if (var1 instanceof fo) {
         fo var29 = (fo)var1;
         if (var29.kw().lb() && this.bMM) {
            this.bMM = false;
            aVy();
         }
      }

      if (var1 instanceof eO) {
         aiw var30 = this.fT(false);
         if (var30 != null) {
            String var3 = ((eO)var1).kE().ajp();
            String var4 = null;
            if (var3.startsWith("BINGO GOAL COMPLETE! ")) {
               var4 = var3.substring("BINGO GOAL COMPLETE! ".length());
            }

            if (var3.startsWith("COMMUNITY GOAL COMPLETE! ")) {
               var4 = var3.substring("COMMUNITY GOAL COMPLETE! ".length());
            }

            if (var4 != null) {
               for (aiw.c var6 : var30.data.goals) {
                  if (var4.equals(var6.name)) {
                     var6.unlocked = true;
                     var6.cached.lore = null;
                     var6.cached.width = 0.0F;
                  }
               }

               this.bMM = true;
            }
         }
      }

      if (var1 instanceof fC && this.isEnabled()) {
         if (bML == null) {
            this.aVA();
         }

         ais var31 = this.getActiveModProfile().getSkyblockAddons();
         if (!var31.bingoHelperShowOnlyInBingo.isTrue() || bML != null && bML) {
            if (this.box.getHeight() != this.box.getWidth()) {
               this.bfz();
            }

            boolean var32 = db.getInstance().fD().isOpen();
            aiw var33 = this.fT(var32);
            if (var33 != null && var33.data.isBingoActive && var33.data.goals.size() == 25) {
               short var34 = 128;
               float var35 = 0.5F;
               int var7 = (int)(128.0F * var35);
               byte var8 = 3;
               this.aDY();
               db.iW.r(var8, var8, 1.0F);
               net.badlion.clientcommon.util.aP.c(0.0, 0.0, var7, var7, 1426063360);
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iY.b(0, 0, var7, var7, afV);
               db.iW.y(var35 * 1.2, var35 * 1.2, 1.0);
               db.iW.s(0.0F, 0.0F, 5.0F);
               int var9 = 0;

               for (int var10 = 0; var10 < 5; var10++) {
                  for (int var11 = 0; var11 < 5; var11++) {
                     aiw.c var12 = var33.data.goals.get(var9);
                     Vg var13;
                     if (var12.tiers != null && !var12.tiers.isEmpty()) {
                        if (var12.unlocked) {
                           var13 = bMJ;
                        } else {
                           var13 = bMI;
                        }
                     } else if (var12.unlocked) {
                        var13 = bMK;
                     } else {
                        var13 = bMH;
                     }

                     this.a(var13, var11 * 20 + 5, var10 * 20 + 5);
                     var9++;
                  }
               }

               boolean var37 = false;
               Wr var38 = db.minecraft.US();
               if (var38 != null) {
                  if (var38.afU()) {
                     var37 = true;
                  } else {
                     for (yM var14 : db.getInstance().fI().zZ()) {
                        if (!(var14 instanceof iq)) {
                           break;
                        }
                     }
                  }
               }

               if (var37) {
                  int var40 = db.minecraft.kY();
                  int var42 = db.minecraft.UI() - db.minecraft.kZ();
                  int var43 = (int)this.du((int)Math.round(this.ayg() * this.getScaleX()));
                  int var15 = (int)this.dv((int)Math.round(this.ayf() * this.getScaleY()));
                  int var16 = var40 - var43;
                  int var17 = var42 - var15;
                  var16 = (int)(var16 / this.getScaleX());
                  var17 = (int)(var17 / this.getScaleY());
                  if (var16 >= 0 && var16 <= 191 && var17 >= 0 && var17 <= 191) {
                     int var18 = var16 / 38;
                     int var19 = var17 / 38;
                     var9 = var19 * 5 + var18;
                     if (var9 < var33.data.goals.size()) {
                        aiw.c var20 = var33.data.goals.get(var9);
                        if (var20.cached.lore == null) {
                           List var21 = a(var20);
                           var20.cached.lore = net.badlion.clientcommon.util.ab.aP(var21);
                        }

                        float var46 = var40 + 10;
                        float var22 = var42 + 20;
                        int var23 = Math.max(50, (int)(var20.cached.width + 8.0F));
                        int var24 = var20.cached.lore.size() * 9 + 2;
                        int var25 = (int)(var23 * this.getScaleX() * 1.8F);
                        int var26 = (int)(var24 * this.getScaleY() * 1.8F);
                        int var27 = db.minecraft.UH();
                        int var28 = db.minecraft.UI();
                        if (var46 + var25 > var27) {
                           var46 = var27 - var25;
                        }

                        if (var22 + var26 > var28) {
                           var22 = var28 - var26;
                        }

                        if (var46 < 0.0F) {
                           var46 = 0.0F;
                        }

                        if (var22 < 0.0F) {
                           var22 = 0.0F;
                        }

                        var46 -= var43;
                        var22 -= var15;
                        var46 = (float)(var46 / this.getScaleX());
                        var22 = (float)(var22 / this.getScaleY());
                        var46 /= 1.8F;
                        var22 /= 1.8F;
                        this.a((int)var46, (int)var22, var23, var24, var20.cached.lore);
                     }
                  }
               }

               this.aDZ();
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.bingoHelper.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.bingoHelper.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Bingo Helper");
   }

   @Override
   public int ayf() {
      return (int)this.defaultBox.getHeight();
   }

   @Override
   public int ayg() {
      return (int)this.defaultBox.getWidth();
   }

   public static List<String> a(aiw.c var0) {
      ArrayList var1 = new ArrayList();
      boolean var2 = var0.tiers != null && !var0.tiers.isEmpty();
      var1.add((var2 && !var0.unlocked ? WY.YELLOW : WY.GREEN) + var0.name);
      if (var2) {
         var1.add(WY.DARK_GRAY + "Community Goal");
      } else {
         var1.add(WY.DARK_GRAY + "Personal Goal");
      }

      if (var0.lore != null && !var0.lore.isEmpty()) {
         var1.add("");
         String var3 = var0.lore;
         if (var2) {
            double var4 = 0.0;

            for (double var7 : var0.tiers) {
               var4 = var0.progress;
               if (var0.progress < var7) {
                  break;
               }
            }

            var3 = var3.replace("%count%", am(var4));
         }

         var1.addAll(ja(var3));
      }

      if (var2) {
         int var9 = 0;
         int var11 = 100;

         for (double var13 : var0.tiers) {
            if (!(var0.progress >= var13)) {
               var11 = (int)(var0.progress / Math.max(1.0, var13) * 100.0);
               break;
            }

            var9++;
         }

         if (var9 != 0) {
            var1.set(0, (String)var1.get(0) + " " + gB(var9));
         }

         var1.add("");
         var1.add(WY.GRAY + "Progress: " + WY.YELLOW + var11 + WY.GOLD + "%");
      }

      var1.add("");
      if (var0.unlocked) {
         var1.add(WY.GREEN + "GOAL REACHED");
      } else {
         var1.add(WY.RED + "You have not reached this");
         var1.add(WY.RED + "goal!");
      }

      for (String var12 : var1) {
         if (!var12.isEmpty()) {
            var0.cached.width = Math.max(var0.cached.width, db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 8.0F, var12));
         }
      }

      return var1;
   }

   private static String am(double var0) {
      long var2 = (long)var0;
      if (var2 < 5000L) {
         return String.valueOf(var0);
      } else if (var2 < 1000000L) {
         return var2 / 1000L + "k";
      } else {
         return var2 < 1000000000L ? var2 / 1000000L + "M" : var2 / 1000000000L + "B";
      }
   }

   private aiw fT(boolean var1) {
      if (!var1) {
         return bMF.get();
      } else {
         aiw var2 = bMG.get();
         if (var2 == null) {
            try (InputStream var3 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/default-bingo-data.json")) {
               if (var3 == null) {
                  throw new IllegalStateException("Default bingo file not found");
               }

               var2 = (aiw)db.iR.fromJson(net.badlion.clientcommon.util.x.j(var3), aiw.class);
            } catch (Exception var16) {
               LOGGER.warn("Failed to load default bingo file: " + var16.getMessage());
               var2 = new aiw();
            }

            bMG.set(var2);
         }

         return var2;
      }
   }

   private void a(int var1, int var2, int var3, int var4, List<Xl> var5) {
      db.iW.s(0.0F, 0.0F, 10.0F);
      db.iY.f(var1, var2, var1 + var3, var2 + var4 + 1, net.badlion.clientcommon.util.W.S(255, 50, 0, 50));
      db.iY.f(var1 + 1, var2 + 1, var1 + var3 - 1, var2 + var4, net.badlion.clientcommon.util.W.S(255, 0, 0, 0));
      db.iW.s(var1 + 3, var2 - 6, 0.0F);
      db.iW.y(0.5, 0.5, 1.0);

      for (Xl var7 : var5) {
         db.iW.s(0.0F, 17.0F, 0.0F);
         db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 16.0F, var7);
      }
   }

   private static List<String> ja(String var0) {
      ArrayList var1 = new ArrayList();
      String[] var2 = var0.split(" ");
      StringBuilder var3 = new StringBuilder();

      for (String var7 : var2) {
         if (var3.length() == 0) {
            var3.append(var7);
         } else {
            int var8 = var3.length();
            var3.append(" ").append(var7);
            if (db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 8.0F, var3.toString()) > 106.111115F) {
               String var9 = var3.substring(0, var8);
               var1.add(var9);
               String var10 = WY.getLastColors(var9);
               var3 = new StringBuilder(var10 + var7);
            }
         }
      }

      if (var3.length() != 0) {
         var1.add(var3.toString());
      }

      return var1;
   }

   private static void aVy() {
      Nd = true;
      db.jp.l(new apR());
   }

   private static String gB(int var0) {
      switch (var0) {
         case 1:
            return "I";
         case 2:
            return "II";
         case 3:
            return "III";
         case 4:
            return "IV";
         case 5:
            return "V";
         default:
            return String.valueOf(var0);
      }
   }

   public void aVz() {
      bML = null;
   }

   private void aVA() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Wy var2 = var1.YV();
         Wx var3 = var2.dr(1);
         if (var3 != null) {
            boolean var4 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();

            for (Ww var7 : var2.a(var3)) {
               String var8 = var7.getPlayerName();
               if (var8 != null && !var8.startsWith("#")) {
                  Wz var9 = var2.eq(var8);
                  String var10 = WY.getTextWithoutFormattingCodes(var9 == null ? var8 : var9.bd(var4 ? "" : var7.agh()));
                  if (var10.contains("Ⓑ Bingo")) {
                     bML = true;
                     return;
                  }
               }
            }

            bML = false;
         }
      }
   }
}
