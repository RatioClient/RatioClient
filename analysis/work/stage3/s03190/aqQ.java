package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;

public class aqQ extends aiP {
   private static final long bQq = 5000L;
   private static final Pattern bQr = Pattern.compile("Corrupted (?<relic>\\w+) Relic");
   private final transient Set<aqQ.a> bQs = new HashSet<>();
   private final transient Map<aqQ.a, Long> bQt = new HashMap<>();
   private final transient Cache<UUID, aqQ.a> bQu;
   private final transient Set<aqQ.a> bQv = new HashSet<>();
   private final transient Set<akA> bQw = new HashSet<>();
   private final transient List<aqQ.a> bQx = new ArrayList<>();
   private transient boolean bQy = false;
   private transient boolean bQz = false;
   private transient aqQ.a bQA = null;
   @aBP
   @aiM
   private MutableBoolean customDragPrioEnabled = new MutableBoolean(false);
   @aBP
   @aiM
   private String customDragPrioList = "PBRGO";
   @aBP
   @aiM
   private String customDragPrioClasses = "AT";
   private transient String bQB = null;
   @aiG
   private final transient ajZ.a bQC = new ajZ.a().aHW().a(ake.STARTS_WITH, "[BOSS] Necron: All this, for nothing").a((var1, var2) -> this.bQy = true);
   @aiG
   private final transient ajZ.a bQD = new ajZ.a().aHW().a(ake.ENDS_WITH, "I no longer wish to fight, but I know that will not stop you.").a((var1, var2) -> {
      if (var1.bqz.startsWith("[BOSS] ")) {
         this.bQz = true;
      }
   });
   @aiG
   private final transient ajZ.a bQE = new ajZ.a().aHW().b(Pattern.compile("(?<name>\\w+) picked the Corrupted (?<relic>\\w+) Relic!")).a((var1, var2) -> {
      aqQ.a var3 = aqQ.a.from(var2.group("relic"));
      this.bQs.add(var3);
   });

   public aqQ() {
      this.bQu = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.MINUTES).build();
   }

   public alo<?> G(Runnable var1) {
      ais var2 = aiP.getSkyblockAddons();
      return new alo(LC.b("M7"), this.aDV(), var1)
         .b(
            new Zh(LC.b("Dragon HP"), var2.showM7DragonHp),
            new Zh(LC.b("Dragon Boxes"), var2.m7p5DragonBoxes),
            new Zh(LC.b("Dragon Near Alert"), var2.m7ptDragonNearAlert),
            new Zh(LC.b("Dragon Spawn Countdown"), LC.b("Detection logic from Odtheking"), var2.m7p5DragonCountdown),
            new alo(new Zh(LC.b("Dragon Spawn Alert"), LC.b("Detection logic from Odtheking"), var2.m7p5DragonAlert), this.gv("spawnalert"), var1)
               .b(
                  var2.m7p5DragonAlert.isTrue(),
                  new Zr(
                     LC.b("Dragon Priorities For Main Group"),
                     LC.b("Use initials of the colors, default: PBRGO"),
                     this.customDragPrioList,
                     var1x -> this.customDragPrioList = var1x
                  ),
                  new Zr(
                     LC.b("Dragon Priorities Main Group Classes"),
                     LC.b("Use initials of the classes, default: AT"),
                     this.customDragPrioClasses,
                     var1x -> this.customDragPrioClasses = var1x
                  )
               ),
            new Zh(LC.b("Relic Waypoints"), var2.m7p5RelicWaypoints),
            new Zh(LC.b("Dimensional Slash Warning"), var2.m7p5DimensionalSlash).ff("m7p5DimensionalSlash")
         );
   }

   private void zc() {
      this.bQB = this.customDragPrioList + "|" + this.customDragPrioClasses;
      this.bQx.clear();
      this.bQw.clear();

      for (char var4 : this.customDragPrioList.toCharArray()) {
         aqQ.a var5 = aqQ.a.fromColorChar(Character.toLowerCase(var4));
         if (var5 != null) {
            this.bQx.add(var5);
         }
      }

      for (char var9 : this.customDragPrioClasses.toCharArray()) {
         akA var10 = akA.fromFirstLetter(Character.toUpperCase(var9));
         if (var10 != null) {
            this.bQw.add(var10);
         }
      }
   }

   @aiG
   private void e(fT var1) {
      if (!(this.customDragPrioList + "|" + this.customDragPrioClasses).equals(this.bQB)) {
         this.zc();
      }

      if (this.bQy) {
         UP var2 = db.minecraft.UP();
         Yc var3 = db.minecraft.kA();
         if (var2 != null && var3 != null) {
            this.bQA = null;
            Vg var4 = var2.YF().cJ(8);
            if (!var4.isEmpty()) {
               String var5 = WY.getTextWithoutFormattingCodes(var4.getDisplayName());
               Matcher var6 = bQr.matcher(var5);
               if (var6.matches()) {
                  this.bQA = aqQ.a.from(var6.group("relic"));
               }
            }

            ais var11 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (var11.m7ptDragonNearAlert.isTrue()) {
               for (UI var7 : db.minecraft.kA().getEntities()) {
                  if (var7.XA()) {
                     aqQ.a var8 = (aqQ.a)this.bQu.getIfPresent(var7.WI());
                     if (var8 != null && !var3.k(db.minecraft.Vr().T(var8.boxCenter.x(), var8.boxCenter.y(), var8.boxCenter.z())).alW().akK()) {
                        boolean var9 = this.bQv.contains(var8);
                        boolean var10 = var7.lO() > var8.boxCenter.x() - 15
                           && var7.lO() < var8.boxCenter.x() + 15
                           && var7.lP() > var8.boxCenter.y() - 12
                           && var7.lP() < var8.boxCenter.y() + 8
                           && var7.lQ() > var8.boxCenter.z() - 15
                           && var7.lQ() < var8.boxCenter.z() + 15;
                        if (!var9 && var10) {
                           ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.b.DRAGON_NEAR, System.currentTimeMillis());
                           ais.bha.gV(var8 + " dragon near!");
                           ais.bha.E(var8.chatColor.getModColor());
                           ais.bha.F(var8.chatColor.getModColor());
                        }

                        if (var9 != var10) {
                           if (var9) {
                              this.bQv.remove(var8);
                           } else {
                              this.bQv.add(var8);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @aiK(
      aDT = 20
   )
   private void aJa() {
      if (this.bQy && asw.isInDungeon()) {
         UP var1 = db.minecraft.UP();
         if (var1 != null) {
            for (UI var3 : db.minecraft.kA().getEntities()) {
               if (var3.XA() && this.bQu.getIfPresent(var3.WI()) == null) {
                  aqQ.a var4 = null;
                  boolean var5 = false;

                  for (UI var7 : db.minecraft.kA().e(var3.lO() - 5.0, var3.lP() - 5.0, var3.lQ() - 5.0, var3.lO() + 5.0, var3.lP() + 5.0, var3.lQ() + 5.0)) {
                     if (var7.WL() && var7.XB() != null && var7.XB().getStackSize() != 0 && !var7.XB().isEmpty() && var7.XB().aaG()) {
                        String var8 = WY.getTextWithoutFormattingCodes(var7.XB().getDisplayName());
                        Matcher var9 = bQr.matcher(var8);
                        if (var9.matches()) {
                           aqQ.a var10 = aqQ.a.from(var9.group("relic"));
                           if (var4 != null && var4 != var10) {
                              var5 = true;
                           }

                           var4 = var10;
                        }
                     }
                  }

                  if (var4 != null && !var5) {
                     this.bQu.put(var3.WI(), var4);
                     this.bQv.add(var4);
                  }
               }
            }
         }
      }
   }

   @aiG
   private void c(fY var1) {
      if (this.bQy) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         float var3 = db.minecraft.UR().ake();
         if (this.bQz) {
            if (var2.m7p5DragonBoxes.isTrue()) {
               Yc var4 = db.minecraft.kA();

               for (aqQ.a var8 : aqQ.a.values()) {
                  if (!var4.k(db.minecraft.Vr().T(var8.boxCenter.x(), var8.boxCenter.y(), var8.boxCenter.z())).alW().akK()) {
                     net.badlion.clientcommon.util.ci.a(
                        var8.boxCenter.x() - 15, var8.boxCenter.y() - 12, var8.boxCenter.z() - 15, 30.0, 20.0, 30.0, var8.color, false, 3.0F, true, var3
                     );
                  }
               }
            }

            if (var2.m7p5DragonCountdown.isTrue()) {
               long var13 = System.currentTimeMillis();

               for (aqQ.a var19 : this.bQt.keySet()) {
                  long var21 = this.bQt.get(var19);
                  if (var13 <= var21) {
                     double var10 = (var21 - var13) / 1000.0;
                     Vector3i var12 = var19.countdownRenderLocation;
                     net.badlion.clientcommon.util.ci.a(
                        var12.x(), var12.y(), var12.z(), String.format(Locale.ROOT, "%.2f", var10) + "s", false, true, false, true, 3.0F
                     );
                  }
               }
            }
         } else if (var2.m7p5RelicWaypoints.isTrue()) {
            for (aqQ.a var20 : aqQ.a.values()) {
               if (!this.bQs.contains(var20)) {
                  net.badlion.clientcommon.util.ci.a(
                     var20.relicUncollectedLocation.x(), var20.relicUncollectedLocation.y(), var20.relicUncollectedLocation.z(), var20.color, true, var3
                  );
               }
            }

            if (this.bQA != null) {
               Vector3i var15 = this.bQA.relicHomeLocation;
               net.badlion.clientcommon.util.ci.a(var15.x(), var15.y(), var15.z(), this.bQA.color, true, var3);
            }
         }
      }
   }

   @aiG
   private void b(fo var1) {
      if (var1.lb()) {
         this.bQy = false;
         this.bQz = false;
         this.bQA = null;
         this.bQs.clear();
         this.bQt.clear();
      }
   }

   public void a(double var1, double var3, double var5, int var7, float var8, boolean var9, float var10, float var11, float var12) {
      if (this.bQy && this.bQz) {
         if (var7 == 20 && var3 == 19.0 && var10 == 2.0 && var11 == 3.0 && var12 == 2.0 && var8 == 0.0 && var9 && var1 % 1.0 == 0.0 && var5 % 1.0 == 0.0) {
            ais var13 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            long var14 = System.currentTimeMillis();

            for (aqQ.a var19 : aqQ.a.values()) {
               if (this.a(var19.particleSpawnBoundingBox, var1, var3, var5) && (this.bQt.get(var19) == null || this.bQt.get(var19) < var14 - 1000L)) {
                  this.bQt.put(var19, var14 + 5000L);
                  if (var13.m7p5DragonAlert.isTrue()) {
                     Set var20 = this.bQt.entrySet().stream().filter(var2 -> var14 < var2.getValue()).map(Entry::getKey).collect(Collectors.toSet());
                     aqQ.a var21 = this.h(var20);
                     ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.b.DRAGON_SPAWNING, System.currentTimeMillis());
                     ais.bha.gV(var21 + " dragon is spawning!");
                     ais.bha.F(var21.chatColor.getModColor());
                  }
               }
            }
         }
      }
   }

   private aqQ.a h(Set<aqQ.a> var1) {
      for (aqQ.a var3 : this.aXF()) {
         if (var1.contains(var3)) {
            return var3;
         }
      }

      return null;
   }

   private List<aqQ.a> aXF() {
      akA var1 = ais.bhD.aJA().map(var0 -> var0.aKV().aJD()).orElse(null);
      return var1 != null && !this.bQw.contains(var1) ? Lists.reverse(this.bQx) : this.bQx;
   }

   @aiG
   private void a(eL var1) {
      if (this.bQy && this.bQz) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (!var2.m7p5DimensionalSlash.isFalse()) {
            Yc var3 = db.minecraft.kA();
            if (var3 != null) {
               XX var4 = var3.k(var1.kx());
               if (var4 != null && !var4.akK() && var4.alW() != null) {
                  if (var4.alW().alJ()) {
                     ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.DIMENSIONAL_SLASH, System.currentTimeMillis());
                  }
               }
            }
         }
      }
   }

   private boolean a(int[] var1, double var2, double var4, double var6) {
      return var2 >= var1[0] && var2 <= var1[1] && var4 >= var1[2] && var4 <= var1[3] && var6 >= var1[4] && var6 <= var1[5];
   }

   private static enum a {
      ORANGE(
         new aCN(-1409483),
         new Vector3i(90, 21, 56),
         new Vector3i(92, 0, 56),
         new Vector3i(57, 6, 42),
         new int[]{82, 88, 15, 22, 53, 59},
         new Vector3i(84, 18, 56),
         'o',
         WY.GOLD
      ),
      BLUE(
         new aCN(-10254382),
         new Vector3i(89, 21, 94),
         new Vector3i(91, 0, 94),
         new Vector3i(59, 6, 44),
         new int[]{82, 88, 15, 22, 91, 97},
         new Vector3i(84, 18, 95),
         'b',
         WY.BLUE
      ),
      PURPLE(
         new aCN(-8506177),
         new Vector3i(56, 21, 130),
         new Vector3i(56, 0, 132),
         new Vector3i(54, 6, 41),
         new int[]{53, 59, 15, 22, 122, 128},
         new Vector3i(57, 18, 125),
         'p',
         WY.LIGHT_PURPLE
      ),
      GREEN(
         new aCN(-13219048),
         new Vector3i(22, 21, 94),
         new Vector3i(20, 0, 94),
         new Vector3i(49, 6, 44),
         new int[]{23, 29, 15, 22, 91, 97},
         new Vector3i(26, 18, 95),
         'g',
         WY.GREEN
      ),
      RED(
         new aCN(-6411481),
         new Vector3i(22, 21, 59),
         new Vector3i(20, 0, 59),
         new Vector3i(51, 6, 42),
         new int[]{24, 30, 15, 22, 56, 62},
         new Vector3i(27, 18, 60),
         'r',
         WY.RED
      );

      public final Vector3i boxCenter;
      public final Vector3i relicUncollectedLocation;
      public final Vector3i relicHomeLocation;
      public final int[] particleSpawnBoundingBox;
      public final Vector3i countdownRenderLocation;
      public final aCN color;
      public final char colorChar;
      public final WY chatColor;

      private a(aCN var3, Vector3i var4, Vector3i var5, Vector3i var6, int[] var7, Vector3i var8, char var9, WY var10) {
         this.color = var3;
         this.boxCenter = var4;
         this.relicUncollectedLocation = var5;
         this.relicHomeLocation = var6;
         this.particleSpawnBoundingBox = var7;
         this.countdownRenderLocation = var8;
         this.colorChar = var9;
         this.chatColor = var10;
      }

      public static aqQ.a from(String var0) {
         var0 = var0.toLowerCase(Locale.ROOT).trim();
         if (var0.equals("orange")) {
            return ORANGE;
         } else if (var0.equals("blue")) {
            return BLUE;
         } else if (var0.equals("purple")) {
            return PURPLE;
         } else {
            return var0.equals("green") ? GREEN : RED;
         }
      }

      public static aqQ.a fromColorChar(char var0) {
         for (aqQ.a var4 : values()) {
            if (var4.colorChar == var0) {
               return var4;
            }
         }

         return null;
      }
   }
}
