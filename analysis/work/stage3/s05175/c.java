package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;
import mc.*;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Wz;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import net.badlion.clientcommon.util.t;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;

public class c extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(c.class);
   private static final String bzT = "https://assets.badlion.net/mods/mineshaftcorpse.json";
   private static final String bzU = "blc/skyblock/mineshaftcorpse.json";
   private static final aCN brp = new aCN(-16711936);
   private static final aCN bzV = new aCN(-1442775296);
   public static Map<String, List<Vector3i>> bzW = aPd();
   private final List<Vector3i> bzX = new ArrayList<>();
   private boolean bzY;

   @aiG
   private void e(fT var1) {
      if (this.bzY) {
         if (asw.isOnSkyblock() && asw.getCurrentIsland() == asw.b.GLACIAL_MINESHAFT) {
            UP var2 = db.minecraft.UP();
            if (var2 != null) {
               Wy var3 = var2.YV();
               if (var3 != null) {
                  Wx var4 = var3.dr(1);
                  if (var4 != null) {
                     List var5 = Lists.reverse(var3.a(var4));
                     boolean var6 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
                     String[] var7 = null;

                     for (Ww var9 : var5) {
                        String var10 = var9.getPlayerName();
                        if (var10 != null && !var10.startsWith("#")) {
                           Wz var11 = var3.eq(var10);
                           String var12 = WY.getTextWithoutFormattingCodes(var11 == null ? var10 : var11.bd(var6 ? "" : var9.agh()));
                           String var13 = asw.ALPHA_NUMERIC_PATTERN.matcher(var12).replaceAll("");
                           var7 = var13.split(" ");
                           break;
                        }
                     }

                     if (var7 != null && var7.length == 3) {
                        String var14 = var7[2];
                        if (var14.endsWith("2")) {
                           var14 = "ONYX2";
                        }

                        List var15 = bzW.get(var14);
                        if (var15 != null) {
                           this.bzX.addAll(var15);
                           this.bzY = false;
                        }
                     }
                  }
               }
            }
         } else {
            this.bzX.clear();
         }
      }
   }

   @aiG
   private void a(fX var1) {
      this.bzX.clear();
      this.bzY = true;
   }

   @aiG
   private void c(fY var1) {
      float var2 = var1.lY();
      UP var3 = db.minecraft.UP();
      if (var3 != null && !aiP.getSkyblockAddons().glacialMineshaftCorpseLocations.isFalse()) {
         ArrayList var4 = new ArrayList();

         for (Vector3i var6 : this.bzX) {
            ci.a(var6.x, var6.y, var6.z, 1.0, 1.0, 1.0, bzV, true, true, var2);
            ci.a(var6.x, var6.y, var6.z, 1.0, 1.0, 1.0, brp, false, false, var2);
            if (var3.a(var6) < 25.0) {
               var4.add(var6);
            }
         }

         this.bzX.removeAll(var4);
      }
   }

   private static Map<String, List<Vector3i>> aPd() {
      aPe();
      return new d();
   }

   public static void aPe() {
      t.c("https://assets.badlion.net/mods/mineshaftcorpse.json", var0 -> {
         if (!var0.isSuccess()) {
            aPf();
         } else {
            Map var1 = (Map)db.iQ.fromJson(var0.getContent(), new e().getType());
            bzW = x(var1);
         }
      });
   }

   private static Map<String, List<Vector3i>> x(Map<String, List<List<Integer>>> var0) {
      f var1 = new f();

      for (Entry var3 : var0.entrySet()) {
         ArrayList var4 = new ArrayList();

         for (List var6 : (List)var3.getValue()) {
            var4.add(new Vector3i((Integer)var6.get(0), (Integer)var6.get(1), (Integer)var6.get(2)));
         }

         var1.put(var3.getKey(), var4);
      }

      return var1;
   }

   public static void aPf() {
      InputStream var0 = x.getResourceAsStream("blc/skyblock/mineshaftcorpse.json");
      if (var0 != null) {
         try (BufferedReader var1 = x.j(var0)) {
            Map var3 = (Map)db.iQ.fromJson(var1, new g().getType());
            bzW = x(var3);
         } catch (Exception var14) {
            LOGGER.error("An error occurred while trying to load the mineshaft corpse file!", var14);
         }
      } else {
         LOGGER.error("Unable to load the mineshaft corpse file!");
      }
   }
}
