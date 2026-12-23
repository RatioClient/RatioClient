package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Vw;
import net.badlion.a.WY;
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

public class l extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(l.class);
   private static final String bRD = "blc/skyblock/dwarven_mines_locations.json";
   private transient ais bGf;
   private transient List<l.a> bRE = new ArrayList<>();

   public l() {
      super("Dwarven Mines Waypoints", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.bGf = this.getActiveModProfile().getSkyblockAddons();
      this.aPf();
   }

   @Override
   public boolean isEnabled() {
      asw var1 = asw.getCurrentLocation();
      return this.bGf.isEnabled() && this.bGf.showDwarvenMinesWaypoints.isTrue() && var1 != null && var1.isDwarvenMines() && !var1.isCrystalHollows();
   }

   public void render() {
      if (this.isEnabled()) {
         if (this.bRE != null && !this.bRE.isEmpty()) {
            Vw var1 = db.minecraft.getRenderManager();

            for (l.a var3 : this.bRE) {
               double var4 = var3.getX() - var1.acs();
               double var6 = var3.getY() - var1.act();
               double var8 = var3.getZ() - var1.acu();
               double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
               WY var12 = var10 > 100.0 ? WY.RED : (var10 > 50.0 ? WY.YELLOW : WY.GREEN);
               String var13 = (this.bGf.dwarvenMinesWaypointsDynamicColor.isTrue() ? var12.toString() : "") + (int)var10 + "m§r";
               double var14 = db.minecraft.getGameSettings().agq() * 12.0;
               if (var10 > var14) {
                  var4 = var4 / var10 * var14;
                  var6 = var6 / var10 * var14;
                  var8 = var8 / var10 * var14;
                  var10 = var14;
               }

               float var16 = ((float)var10 * 0.1F + 1.0F) * 0.0266F;
               String var17;
               if (var3.aYb().startsWith("NPC: ")) {
                  var17 = var3.aYb().split("NPC: ")[1];
               } else {
                  var17 = var3.aYa().getScoreboardName();
               }

               boolean var18 = this.bGf.dwarvenMinesWaypointsFocusOnAim.isFalse()
                  || this.bGf.dwarvenMinesWaypointsFocusOnAim.isTrue() && cB.j(var3.getX(), var3.getY(), var3.getZ(), 10.0);
               String var19 = (var18 ? var17 + " " : "") + "[" + var13 + "]";
               aCN var20 = this.bGf.dwarvenMinesWaypointText;
               aCN var21 = this.bGf.dwarvenMinesWaypointBackground;
               ArrayList var22 = new ArrayList();
               if (this.bGf.dwarvenMinesWaypointsDynamicColor.isTrue()) {
                  var22.add(new cB.a(var19, var20));
               } else {
                  String var23 = (var18 ? var17 + " " : "") + "[";
                  var22.add(new cB.a(var23, var20));
                  var23 = WY.getTextWithoutFormattingCodes(var13);
                  var22.add(new cB.a(var23, this.bGf.dwarvenMinesWaypointsDistanceColor));
                  var23 = "]";
                  var22.add(new cB.a(var23, var20));
               }

               cB.a(
                  var22,
                  this.bGf.dwarvenMinesWaypointsBadlionFont.booleanValue(),
                  this.bGf.dwarvenMinesWaypointsTextShadow.booleanValue(),
                  var4,
                  var6 + 1.5,
                  var8,
                  var16,
                  var21
               );
            }
         }
      }
   }

   public void aPf() {
      InputStream var1 = x.getResourceAsStream("blc/skyblock/dwarven_mines_locations.json");
      if (var1 != null) {
         try (BufferedReader var2 = x.j(var1)) {
            this.bRE = (List<l.a>)db.iQ.fromJson(var2, bO.a(List.class, l.a.class));
         } catch (Exception var15) {
            LOGGER.error("An error occurred while trying to load the dwarven locations file!", var15);
         }
      } else {
         LOGGER.error("Unable to load the dwarven locations file!");
      }
   }

   @aBN
   public static class a {
      private final int x;
      private final int y;
      private final int z;
      private final String location;

      public a(int var1, int var2, int var3, String var4) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.location = var4;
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

      public asw aYa() {
         return asw.valueOf(this.location);
      }

      public String aYb() {
         return this.location;
      }
   }
}
