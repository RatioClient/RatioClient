package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class aKW extends aMd {
   public static final List<String> cMB = Collections.unmodifiableList(
      Arrays.asList(
         "00_glass_white",
         "01_glass_orange",
         "02_glass_magenta",
         "03_glass_light_blue",
         "04_glass_yellow",
         "05_glass_lime",
         "06_glass_pink",
         "07_glass_gray",
         "08_glass_light_gray",
         "09_glass_cyan",
         "10_glass_purple",
         "11_glass_blue",
         "12_glass_brown",
         "13_glass_green",
         "14_glass_red",
         "15_glass_black",
         "20_glass",
         "21_tinted_glass",
         "30_bookshelf",
         "40_sandstone",
         "41_red_sandstone"
      )
   );
   private static final Set<Xe> cMC = new HashSet<>(Arrays.asList(Xe.VALUES));
   private static final aMo<Set<Xe>> cMD = (var0, var1) -> {
      HashSet var2 = new HashSet();

      for (String var4 : aMp.a(aMp.cQr).parse(var0, var1)) {
         if ("all".equals(var4)) {
            return cMC;
         }

         if ("sides".equals(var4)) {
            var2.add(Xe.NORTH);
            var2.add(Xe.SOUTH);
            var2.add(Xe.EAST);
            var2.add(Xe.WEST);
         } else {
            if ("top".equals(var4)) {
               var4 = "up";
            } else if ("bottom".equals(var4)) {
               var4 = "down";
            }

            for (Xe var8 : Xe.VALUES) {
               if (var8.getDisplayName().equalsIgnoreCase(var4)) {
                  var2.add(var8);
                  break;
               }
            }
         }
      }

      return (Set<Xe>)(var2.isEmpty() ? cMC : var2);
   };
   public final aMe<aLz> cME = new aMe<>();
   public final aMe<aLx> cMF = new aMe<>();
   public final aMe<aLv> cMG = new aMe<>();
   public final aMe<List<aMf>> cMH = new aMe<>();
   public final aMe<Integer> cLR = new aMe<>(0);
   public final aMe<aLr> cMI = new aMe<>();
   public final aMe<aLv> cMJ = new aMe<>();
   public final aMe<List<aMf>> cMK = new aMe<>();
   public final aMe<Set<Xe>> cML = new aMe<Set<Xe>>().Y(cMC);
   public final aMe<Set<String>> cMM = new aMe<>();
   public final aMe<aMj> cMN = new aMe<>();
   private final aMe<Integer> cMO = new aMe<>();
   private final aMe<Integer> cMP = new aMe<>();
   public final aMe<Map<Integer, Integer>> cMQ = new aMe<>(null);
   public final aMe<Integer> cMR = new aMe<>(-1);
   public final aMe<aMf> cMS = new aMe<>(null);
   public final aMe<aLs> cMT = new aMe<>(aLs.CUTOUT_MIPPED);
   public final aMe<Boolean> cMU = new aMe<>(false);
   public final aMe<Integer> cMV = new aMe<>(0);
   public final aMe<aMt> cMW = new aMe<>(null);
   public final aMe<aLt> cMX = new aMe<>(aLt.NONE);
   public final aMe<Boolean> cMY = new aMe<>(false);
   public final aMe<Integer> cMZ = new aMe<>(0);
   public final aMe<Integer> cNa = new aMe<>(0);

   @Override
   protected void bEC() {
      this.cME.w(() -> {
         aLx var1 = this.cMF.get();
         if (var1 != null) {
            int var2 = var1.bFa() == null ? 0 : var1.bFa().size();
            if (var2 == 47) {
               return aLz.CTM;
            }

            if (var2 == 5) {
               return aLz.CTM_COMPACT;
            }

            if (var2 == 4) {
               return aLz.HORIZONTAL;
            }

            if (var2 == 1) {
               return aLz.TOP;
            }
         }

         return aLz.UNDEFINED;
      });
      this.a("method", this.cME, aMp.q(aLz.values()));
      this.a("tiles", this.cMF, aLx.cNx);
      this.cMG.w(() -> {
         try {
            List var1 = this.cMH.bGs();
            if (var1 != null && !var1.isEmpty()) {
               return null;
            }

            aMb.a var2 = this.bGr();
            String var3 = var2.getFileName();
            if (!var3.startsWith("block_")) {
               return aLv.cNx.parse(var3, null);
            }
         } catch (Exception var4) {
            var4.printStackTrace();
         }

         return null;
      });
      this.a("matchTiles", this.cMG, aLv.cNx);
      this.cMH.w(() -> {
         aLv var1 = this.cMG.bGs();
         if (var1 != null && !var1.isEmpty()) {
            return null;
         } else {
            try {
               aMb.a var2 = this.bGr();
               String var3 = var2.getFileName();
               if (var3.startsWith("block_")) {
                  return Collections.singletonList(aMp.cQw.parse(var3.substring("block_".length()), var2));
               }
            } catch (Exception var4) {
               var4.printStackTrace();
            }

            return null;
         }
      });
      this.a("matchBlocks", this.cMH, aMp.a(aMp.cQw));
      this.a("weight", this.cLR, aMp.cQo);
      this.cMI.w(() -> {
         aLv var1 = this.cMG.get();
         if (var1 != null && !var1.isEmpty()) {
            return aLr.TILE;
         } else {
            List var2 = this.cMH.get();
            return var2 != null && !var2.isEmpty() ? aLr.BLOCK : aLr.STATE;
         }
      });
      this.a("connect", this.cMI, aMp.q(aLr.values()));
      this.a("connectTiles", this.cMJ, aLv.cNx);
      this.a("connectBlocks", this.cMK, aMp.a(aMp.cQw));
      this.a("faces", this.cML, cMD);
      this.a("biomes", this.cMM, aMp.b(aMp.cQr));
      this.cMN.w(() -> {
         Integer var1 = this.cMO.get();
         Integer var2 = this.cMP.get();
         return var1 != null && var2 != null ? new aMj(var1, var2) : null;
      });
      this.a("heights", this.cMN, aMp.cQu);
      this.a("minHeight", this.cMO, aMp.cQo);
      this.a("maxHeight", this.cMP, aMp.cQo);
      this.a("ctm.", this.cMQ, aMp.b(aMp.cQo, aMp.cQo));
      this.a("tintIndex", this.cMR, aMp.cQo);
      this.a("tintBlock", this.cMS, aMp.cQw);
      this.a("layer", this.cMT, aMp.q(aLs.values()));
      this.a("innerSeams", this.cMU, aMp.cQn);
      this.cMV.b(var0 -> var0 >= 0 && var0 <= 9);
      this.a("randomLoops", this.cMV, aMp.cQo);
      this.a("weights", this.cMW, aMp.cQD);
      this.a("symmetry", this.cMX, aMp.q(aLt.values()));
      this.a("linked", this.cMY, aMp.cQn);
      this.a("width", this.cMZ, aMp.cQo);
      this.a("height", this.cNa, aMp.cQo);
   }
}
