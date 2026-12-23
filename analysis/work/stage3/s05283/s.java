package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import java.util.Locale;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class s extends ait {
   private static final Vg bRV = db.minecraft.UW().b(Vl.MINECART);
   private static final Pattern bRW = Pattern.compile("(?=.*?\\d{1,2}[hms])");
   private final transient MutableInt bIW = new MutableInt(-1);
   private transient ais bGf;
   private transient long bRX = 0L;
   private transient long bRY;
   private transient int adj;

   public s() {
      super("Mining Pass Display", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.6594F, 0.375F, 135.0F, 30.0F, 1920, 1080));
   }

   @Override
   public boolean isEnabled() {
      if (this.bGf == null) {
         this.bGf = this.getActiveModProfile().getSkyblockAddons();
      }

      return this.bGf.isEnabled() && asw.isOnSkyblock() && this.bGf.showMiningPass.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showMiningPass.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Mining Duration Pass");
   }

   @Override
   public void init() {
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof net.badlion.a.fn) {
            asw var2 = asw.getCurrentLocation();
            if (var2 == null || !asw.isOnSkyblock()) {
               return;
            }

            net.badlion.a.fn var3 = (net.badlion.a.fn)var1;
            UP var4 = db.minecraft.UP();
            if (var4 != null && var4.Zb() instanceof UZ) {
               UZ var5 = (UZ)var4.Zb();
               String var6 = WY.getTextWithoutFormattingCodes(var5.ZQ());
               if (var6 == null) {
                  return;
               }

               if (!var6.equalsIgnoreCase("Crystal Hollows") && !var6.equalsIgnoreCase("SkyBlock Menu")) {
                  return;
               }

               if (var5.ZR() < var3.kX()) {
                  return;
               }

               Vg var7 = var5.cJ(var3.kX());
               if (var7.isEmpty()) {
                  return;
               }

               if (var7.kC() != null && !var7.kC().a(bRV.kC())) {
                  return;
               }

               String var8 = WY.getTextWithoutFormattingCodes(var7.getDisplayName());
               boolean var9 = var8.contains("Join the Crystal Hollows");
               boolean var10 = var8.contains("Enter the Crystal Hollows");
               boolean var11 = var8.contains("Exit the Crystal Hollows");
               if ((var9 || var10 || var11) && this.bRY + 10000L < System.currentTimeMillis()) {
                  VN var12 = var7.aaN().en("display");
                  VO var13 = var12.n("Lore", 8);
                  if (var13 == null) {
                     return;
                  }

                  for (int var14 = 0; var14 < var13.adA(); var14++) {
                     String var15;
                     if (db.getInstance().fr().is1_14AndUp()) {
                        Xl var16 = db.jd.dW(var13.cZ(var14));
                        if (var16 == null) {
                           continue;
                        }

                        var15 = WY.getTextWithoutFormattingCodes(var16.ajq());
                     } else {
                        var15 = WY.getTextWithoutFormattingCodes(var13.cZ(var14));
                     }

                     if (bRW.matcher(var15).lookingAt()) {
                        try {
                           this.bRX = this.jM(var15.trim());
                           this.bRY = System.currentTimeMillis();
                           break;
                        } catch (Exception var17) {
                        }
                     }
                  }
               }
            }
         } else if (var1 instanceof eO) {
            eO var18 = (eO)var1;
            String var20 = WY.getTextWithoutFormattingCodes(var18.kE().ajo());
            if (var20.startsWith("You purchased a new pass for")) {
               this.bRX = 18000000L;
            } else if (var20.equalsIgnoreCase("[NPC] Gwendolyn: Great! Now hop on into the Minecart and I'll get you on your way!")) {
               this.bRX = 18000000L;
            }
         } else if (var1 instanceof fT) {
            if (this.bRX <= 0L) {
               return;
            }

            if (this.adj == 20) {
               this.bRX -= 1000L;
               this.adj = 0;
            }

            this.adj++;
         } else if (var1 instanceof fC) {
            boolean var19 = db.getInstance().fD().isOpen();
            if (!var19 && this.bRX <= 0L) {
               return;
            }

            this.aDY();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.a(bRV, 0, -1);
            aF.glPopMatrix();
            aCN var21;
            if (this.bGf.dynamicMiningPassColor.isTrue()) {
               var21 = this.bRX <= 300000L
                  ? WY.DARK_RED.getModColor()
                  : (
                     this.bRX <= 900000L
                        ? WY.RED.getModColor()
                        : (this.bRX <= 1800000L ? WY.GOLD.getModColor() : (this.bRX <= 3600000L ? WY.GREEN.getModColor() : WY.DARK_GREEN.getModColor()))
                  );
            } else {
               var21 = this.bGf.miningPassColor;
            }

            this.b(
               20,
               0,
               this.bGf.fancyFont.booleanValue(),
               new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bIW, this.aYl(), var21)}
            );
            this.aDZ();
         }
      }
   }

   private String aYl() {
      long var1 = this.bRX / 1000L % 60L;
      long var3 = this.bRX / 60000L % 60L;
      long var5 = this.bRX / 3600000L % 24L;
      String var7;
      if (this.bGf.digitalMiningPassFormat.isTrue()) {
         var7 = String.format(Locale.ROOT, "%02d:%02d:%02d", var5, var3, var1);
      } else {
         if (var5 == 0L && var3 == 0L && var1 == 0L) {
            return "0h0m0s";
         }

         StringBuilder var8 = new StringBuilder();
         if (var5 > 0L) {
            var8.append(var5).append("h");
         }

         if (var3 > 0L) {
            var8.append(var3).append("m");
         }

         if (var1 > 0L) {
            var8.append(var1).append("s");
         }

         var7 = var8.toString();
      }

      return var7;
   }

   private long jM(String var1) {
      String[] var2 = var1.split(" ");
      long var3 = 0L;

      for (String var8 : var2) {
         String var9 = var8.replaceAll("\\D", "");
         if (!var9.isEmpty()) {
            int var10 = Integer.parseInt(var9);
            if (var8.endsWith("h")) {
               var3 += 3600000L * var10;
            } else if (var8.endsWith("m")) {
               var3 += 60000L * var10;
            } else if (var8.endsWith("s.")) {
               var3 += 1000L * var10;
            }
         }
      }

      return var3;
   }
}
