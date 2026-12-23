package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.amR;
import net.badlion.a.apo;
import net.badlion.a.app;
import net.badlion.a.asf;
import net.badlion.a.ast;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.t;
import org.apache.commons.lang3.ArrayUtils;

public class h {
   private static final String bzZ = "https://assets.badlion.net/mods/gemstone_stats.json";
   public static final Pattern bAa = Pattern.compile(".*EVENT (?<name>.*) (§r)?§e§lRUNNING FOR (?<time>.*)?§r");
   public static final Pattern bAb = Pattern.compile(".*EVENT (?<name>.*) (§r)?§e§lACTIVE IN (?<location>.*) (§r)?§e§lfor (?<time>.*)§r");
   public static final TreeSet<Integer> bAc = new TreeSet<>(Arrays.asList(0, 100, 500, 1500, 5000, 15000, 50000, 150000, 500000, 1000000));
   private static final asw[] bAd = new asw[]{
      asw.DWARVEN_MINES,
      asw.THE_LIFT,
      asw.THE_FORGE,
      asw.FORGE_BASIN,
      asw.PALACE_BRIDGE,
      asw.ROYAL_PALACE,
      asw.ARISTOCRAT_PASSAGE,
      asw.HANGING_COURT,
      asw.DIVANS_GATEWAY,
      asw.FAR_RESERVE,
      asw.GOBLIN_BURROWS,
      asw.MINERS_GUILD,
      asw.GREAT_ICE_WALL,
      asw.THE_MIST,
      asw.C_AND_C_MINECARTS_CO,
      asw.GRAND_LIBRARY,
      asw.BARRACKS_OF_HEROES,
      asw.DWARVEN_VILLAGE,
      asw.ROYAL_QUARTERS,
      asw.LAVA_SPRINGS,
      asw.CLIFFSIDE_VEINS,
      asw.RAMPARTS_QUARRY,
      asw.UPPER_MINES,
      asw.ROYAL_MINES,
      asw.GATES_TO_MINES
   };
   private static final asw[] bAe = new asw[]{
      asw.JUNGLE,
      asw.JUNGLE_TEMPLE,
      asw.MITHRIL_DEPOSITS,
      asw.MINES_OF_DIVAN,
      asw.GOBLIN_HOLDOUT,
      asw.GOBLIN_QUEEN_DEN,
      asw.PRECURSOR_REMNANTS,
      asw.LOST_PRECURSOR_CITY,
      asw.CRYSTAL_NUCLEUS,
      asw.MAGMA_FIELDS,
      asw.KHAZAD_DUM,
      asw.FAIRY_GROTTO,
      asw.DRAGONS_LAIR,
      asw.CRYSTAL_HOLLOWS
   };
   private static final String[] bAf = new String[]{
      "RUBY",
      "AMBER",
      "SAPPHIRE",
      "JADE",
      "AMETHYST",
      "TOPAZ",
      "JASPER",
      "AQUAMARINE",
      "CITRINE",
      "ONYX",
      "PERIDOT",
      "AQUAMARINE",
      "GLACITE",
      "TUNGSTEN",
      "UMBER"
   };
   private final List<amR> bnY = new ArrayList<>();
   private Map<apo, Map<app, List<String>>> bAg = new HashMap<>();

   public h() {
      t.c("https://assets.badlion.net/mods/gemstone_stats.json", var1 -> {
         if (var1.isSuccess()) {
            this.bAg = (Map<apo, Map<app, List<String>>>)db.iQ.fromJson(var1.getContent(), new i(this).getType());
         }
      });
   }

   public void W(List<amR> var1) {
      if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isCrystalHollows()) {
         this.bnY.removeIf(var0 -> var0.aOz() > 1000L);
         this.bnY.addAll(var1);

         for (amR var3 : this.bnY) {
            if (var3.aOy() >= 1 && var3.aOx() != null) {
               String var4 = var3.aOx().getString("id");

               for (ast var6 : DwarvenMinesData.CRYSTAL_HOLLOW_GEMSTONES) {
                  if (var6.getSkyblockID().equals(var4)) {
                     if (var6.getExtraId() != null) {
                        switch (var4) {
                           case "RUNE":
                              VN var14 = var3.aOx().en("runes");
                              Set var16 = var14.ady();
                              if (var16.isEmpty() || !var6.getExtraId().equals(var16.iterator().next())) {
                                 continue;
                              }
                              break;
                           case "ENCHANTED_BOOK":
                              VN var13 = var3.aOx().en("enchantments");
                              if (var13 != null) {
                                 Set var15 = var13.ady();
                                 if (var15.size() == 1) {
                                    String var17 = (String)var15.iterator().next();
                                    var17 = var17 + ";" + var13.ek(var17);
                                    if (!var17.equals(var6.getExtraId())) {
                                       continue;
                                    }
                                 }
                              }
                              break;
                           case "POTION":
                              VO var9 = var3.aOx().n("effects", 10);
                              if (var9 != null && var9.adA() == 1) {
                                 VN var10 = var9.cY(0);
                                 String var11 = var10.getString("effect") + ";" + var10.ek("level");
                                 if (!var11.equals(var6.getExtraId())) {
                                    continue;
                                 }
                              }
                        }
                     }

                     DwarvenMinesData var7 = asf.aRT().aRR();
                     var7.c(var6);
                     if (asf.bas()) {
                        DwarvenMinesData var12 = asf.aRT().fM(true);
                        var12.c(var6);
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean hT(String var0) {
      asw[] var1 = (asw[])ArrayUtils.addAll(bAd, bAe);
      return Arrays.stream(var1).anyMatch(var1x -> var0.startsWith(var1x.getScoreboardName()));
   }

   public static boolean hU(String var0) {
      return Arrays.stream(bAf).anyMatch(var1 -> var0.toLowerCase(Locale.ROOT).startsWith(var1.toLowerCase(Locale.ROOT)));
   }

   public Map<apo, Map<app, List<String>>> aPg() {
      return this.bAg;
   }
}
