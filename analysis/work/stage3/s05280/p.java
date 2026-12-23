package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Ye;
import net.badlion.a.Ys;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bO;
import net.badlion.clientcommon.util.cB;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class p extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(p.class);
   private static final int bRO = 300000;
   private static final int bRP = 3;
   private static final String bRQ = "blc/skyblock/gemstones.json";
   private static final UX bRR = UX.RED_STAINED_GLASS;
   private static final UX bRS = UX.RED_STAINED_GLASS_PANE;
   private static boolean initialized = false;
   private final transient p.a[] bRT = new p.a[23];
   private transient ais skyblockAddons;
   private transient int adj = 0;

   public p() {
      super("Gemstone Waypoints", "", true);
      this.setShowInModslist(false);
   }

   public void aYh() {
      InputStream var1 = x.getResourceAsStream("blc/skyblock/gemstones.json");
      if (var1 != null) {
         try (BufferedReader var2 = x.j(var1)) {
            List var4 = (List)db.iQ.fromJson(var2, bO.a(List.class, p.a.class));

            for (int var5 = 0; var5 < var4.size(); var5++) {
               this.bRT[var5] = (p.a)var4.get(var5);
            }

            initialized = true;
         } catch (Exception var16) {
            LOGGER.debug("An error occurred while trying to load the gemstones file!", var16);
         }
      } else {
         LOGGER.debug("Unable to load the gemstones file!");
      }
   }

   private void aYi() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Yc var2 = var1.kA();
         if (var2 != null) {
            Ye var3 = db.minecraft.Vr();
            Xk var4 = var3.T((int)var1.lO() - 3, (int)var1.lP() - 3, (int)var1.lQ() - 3);
            Xk var5 = var3.T((int)var1.lO() + 3, (int)var1.lP() + 3, (int)var1.lQ() + 3);
            List var6 = var3.c(var4, var5);
            int var7 = 0;

            for (Xk var9 : var6) {
               String var10 = var2.k(var9).a(var2, var9).alW().e(var9);
               var10 = var10.toUpperCase(Locale.ROOT).replace(" ", "_");
               if (bRR.name().equals(var10) || bRS.name().equals(var10)) {
                  var7++;
               }
            }

            for (int var11 = 0; var11 < this.bRT.length; var11++) {
               p.a var12 = this.bRT[var11];
               if (var12 != null) {
                  Xk var14 = var3.T(var12.x, var12.y, var12.z);
                  if (var1.b(var14) < 10.0) {
                     if (var12.aYj() != 0 && var12.aYj() > var7 || var7 == 0) {
                        var12.ai(System.currentTimeMillis());
                     }

                     this.bRT[var11].gG(var7);
                  }
               }
            }
         }
      }
   }

   public void KO() {
      if (this.adj++ > 20) {
         this.aYi();
         this.adj = 0;

         for (p.a var4 : this.bRT) {
            long var5 = System.currentTimeMillis();
            if (var4.aYk() != 0L && var4.aYk() + 300000L < var5) {
               var4.ai(0L);
               var4.gG(0);
            }
         }
      }
   }

   public void render() {
      if (this.isEnabled() && initialized) {
         Vw var1 = db.minecraft.getRenderManager();
         aCN var2 = this.skyblockAddons.gemstonesWaypointText;
         aCN var3 = this.skyblockAddons.gemstonesWaypointBackground;

         for (int var4 = 0; var4 < this.bRT.length; var4++) {
            long var5 = System.currentTimeMillis();
            p.a var7 = this.bRT[var4];
            ArrayList var8 = new ArrayList();
            ArrayList var9 = new ArrayList();
            if (var7.aYk() == 0L || var7.aYk() + 300000L <= var5) {
               String var10 = "Gemstone " + var4;
               var8.add(new cB.a(var10, var2));
               var10 = "READY";
               var9.add(new cB.a(var10, WY.GREEN.getModColor()));
               double var11 = var7.x - var1.acs();
               double var13 = var7.y - var1.act();
               double var15 = var7.z - var1.acu();
               double var17 = Math.sqrt(var11 * var11 + var13 * var13 + var15 * var15);
               double var19 = db.minecraft.getGameSettings().agq() * 12.0;
               if (var17 > var19) {
                  var11 = var11 / var17 * var19;
                  var13 = var13 / var17 * var19;
                  var15 = var15 / var17 * var19;
                  var17 = var19;
               }

               float var21 = ((float)var17 * 0.1F + 1.0F) * 0.0166F;
               cB.a(
                  var8,
                  this.skyblockAddons.dwarvenMinesWaypointsBadlionFont.booleanValue(),
                  this.skyblockAddons.dwarvenMinesWaypointsTextShadow.booleanValue(),
                  var11,
                  var13 + 1.5,
                  var15,
                  var21,
                  var3
               );
               cB.a(
                  var9,
                  this.skyblockAddons.dwarvenMinesWaypointsBadlionFont.booleanValue(),
                  this.skyblockAddons.dwarvenMinesWaypointsTextShadow.booleanValue(),
                  var11,
                  var13 + 2.0,
                  var15,
                  var21 / 2.0F,
                  var3
               );
            }
         }
      }
   }

   @Override
   public void init() {
      this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
      initialized = false;
      db.jp.l(new q(this));
   }

   @Override
   public boolean isEnabled() {
      asw var1 = asw.getCurrentLocation();
      return this.skyblockAddons.isEnabled() && this.skyblockAddons.enableGemstoneWaypoints.isTrue() && var1 != null && var1.isCrystalHollows();
   }

   @aBN
   public static class a {
      private final int x;
      private final int y;
      private final int z;
      private int veinSize = 0;
      private long depletedTime = 0L;

      public a(int var1, int var2, int var3) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
      }

      public void gG(int var1) {
         this.veinSize = var1;
      }

      public int aYj() {
         return this.veinSize;
      }

      public void ai(long var1) {
         this.depletedTime = var1;
      }

      public long aYk() {
         return this.depletedTime;
      }

      public int getX() {
         return this.x;
      }

      public int getY() {
         return this.y;
      }

      public int getZ() {
         return this.z;
      }
   }
}
