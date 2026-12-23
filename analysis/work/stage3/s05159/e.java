package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.aIR;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.amQ;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class e extends aiP {
   public Map<e.a, Integer> bjL = new HashMap<>();
   public static final Map<e.a, Integer> bjM = new HashMap<>();
   private static final Logger LOGGER = LogManager.getLogger(e.class);
   private static aIR.l bjN;
   private final transient List<Pair<e.a, Integer>> bjO = new ArrayList<>();
   private transient boolean bjP = false;
   public transient boolean bjQ = false;

   public boolean aEm() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Vg var2 = var1.YD();
         if (!var2.isEmpty() && var2.kC().aac()) {
            String var3 = asA.ad(var2);
            if (var3 == null) {
               return false;
            } else {
               switch (var3) {
                  case "GRAPPLING_HOOK":
                  case "SOUL_WHIP":
                     return false;
                  default:
                     return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @aiK(
      aDT = 5
   )
   private void aEn() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!this.bjP && bjN != null) {
         this.aEq();
         this.bjP = true;
      }

      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         if (!this.bjQ) {
            Va var3 = var2.Zb();
            if (var3 instanceof UZ && ((UZ)var3).ZQ() != null && WY.getTextWithoutFormattingCodes(((UZ)var3).ZQ()).equals("Fishing Bag")) {
               this.bjO.clear();

               for (int var4 = 0; var4 < ((UZ)var3).ZR(); var4++) {
                  Vg var5 = var3.getContents().get(var4);
                  if (!var5.isEmpty() && var5.aaG() && !var5.getDisplayName().equals(" ")) {
                     e.a var6 = e.a.getByDisplayName(var5.getDisplayName());
                     if (var6 != null) {
                        this.bjO.add(Pair.of(var6, var5.getStackSize()));
                        this.bjQ = true;
                     }
                  }
               }
            }
         }

         if (!var1.enableBaitList.isFalse() && this.aEm()) {
            this.bjL.clear();

            for (Vg var9 : var2.YF().getContents()) {
               if (!var9.isEmpty() && var9.aaG()) {
                  e.a var11 = e.a.getByDisplayName(var9.getDisplayName());
                  if (var11 != null) {
                     int var13 = 0;
                     if (this.bjL.containsKey(var11)) {
                        var13 = this.bjL.get(var11);
                     }

                     this.bjL.put(var11, var13 + var9.getStackSize());
                  }
               }
            }

            for (Pair var10 : this.bjO) {
               int var12 = 0;
               Integer var14 = this.bjL.get(var10.getA());
               if (var14 != null) {
                  var12 += var14;
               }

               this.bjL.put((e.a)var10.getA(), var12 + (Integer)var10.getB());
               this.bjQ = false;
            }
         }
      }
   }

   public void aEo() {
      this.bjP = false;
      this.aEp();
   }

   private void aEp() {
      ais.bhb.a(var0 -> {
         if (var0 != null && var0.containsKey(amQ.FISHING_BAG)) {
            aIR.t var1 = var0.get(amQ.FISHING_BAG);
            if (var1 != null && !var1.inventories.isEmpty()) {
               bjN = var1.inventories.get(0);
            } else {
               LOGGER.warn("Found no fishing bag inventory from player!");
            }
         }
      }, amQ.FISHING_BAG);
   }

   private void aEq() {
      if (!this.bjP) {
         aIR.l var1 = bjN;
         if (var1 != null) {
            this.bjP = true;
            if (var1.bzC() != null && var1.bzC().ej("i")) {
               VO var2 = var1.bzC().n("i", 10);
               int var3 = 0;

               for (int var4 = var2.adA(); var3 < var4; var3++) {
                  VN var5 = var2.cY(var3);
                  if (var5.ej("tag") && var5.en("tag").ej("display")) {
                     String var6 = var5.en("tag").en("display").getString("Name");
                     if (var5.en("tag").ej("display") && var5.en("tag").en("display").ej("Name")) {
                        e.a var7 = e.a.getByDisplayName(var6);
                        if (var7 != null) {
                           this.bjO.add(Pair.of(var7, var5.ek("Count")));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public Map<e.a, Integer> aEr() {
      return this.bjL;
   }

   public void aEs() {
      if (!this.bjO.isEmpty()) {
         if (this.bjO.get(0).getB() == 1) {
            this.bjO.remove(0);
         } else {
            this.bjO.get(0).setB(this.bjO.get(0).getB() - 1);
         }
      }
   }

   static {
      bjM.put(e.a.CARROT, 1);
      bjM.put(e.a.MINNOW, 2);
      bjM.put(e.a.WHALE, 3);
   }

   public static enum a {
      MINNOW("§fMinnow Bait"),
      FISH("§fFish Bait"),
      LIGHT("§fLight Bait"),
      DARK("§fDark Bait"),
      SPIKED("§fSpiked Bait"),
      SPOOKY("§fSpooky Bait"),
      CARROT("§fCarrot Bait"),
      BLESSED("§aBlessed Bait"),
      WHALE("§9Whale Bait"),
      ICE("§aIce Bait"),
      SHARK("§aShark Bait"),
      HOT("§aHot Bait"),
      CORRUPTED("§fCorrupted Bait"),
      GLOWY_CHUM("§aGlowy Chum Bait"),
      OBFUSCATED_ONE("§fObfuscated 1 Bait"),
      OBFUSCATED_TWO("§fObfuscated 2 Bait"),
      FROZEN("§9Frozen Bait"),
      WORM("§aWorm Bait");

      private final String displayName;
      private final WJ resourceLocation;

      private a(String var3) {
         this.displayName = var3;
         this.resourceLocation = db.jd.n("skyblockaddons", "baits/" + this.name().toLowerCase(Locale.US) + ".png");
      }

      public static e.a getByDisplayName(String var0) {
         var0 = var0.replace("§r", "");

         for (e.a var4 : values()) {
            if (var0.startsWith(var4.displayName)) {
               return var4;
            }
         }

         return null;
      }

      public WJ getResourceLocation() {
         return this.resourceLocation;
      }
   }
}
