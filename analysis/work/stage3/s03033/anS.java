package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class anS {
   private static final Pattern bCC = Pattern.compile("(?:From:|To:) (?:\\[.*?] )?(?<name>\\w{1,16})");
   private static final Set<String> bCD = ImmutableSet.of(
      "7732c5e4-1800-3b90-a70f-727d2969254b", "d5eb6a2a-3f10-3d6b-ba6a-4d46bb58a5cb", "bc74cb05-2758-3395-93ec-70452a983604"
   );
   private static final Cache<UUID, anS> bCE = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
   private static final Object bCF = new Object();
   private static Cache<UUID, Object> bCG = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();
   private final UUID bCH;
   private final UUID from;
   private final UUID bCI;
   private final boolean bCJ;
   private final boolean bCK;

   private anS(UUID var1, UUID var2, UUID var3, boolean var4, boolean var5) {
      this.bCH = var1;
      this.from = var2;
      this.bCI = var3;
      this.bCJ = var5;
      this.bCK = !var4 && !var5;
   }

   public UUID aQK() {
      return this.bCH;
   }

   public UUID aQL() {
      return this.from;
   }

   public UUID aQM() {
      return this.bCI;
   }

   public boolean aQN() {
      return this.bCJ;
   }

   public boolean aQO() {
      return this.bCK;
   }

   public static void aQP() {
      bCG = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();
   }

   public static void aQQ() {
      Yc var0 = db.minecraft.kA();
      if (var0 != null) {
         for (UI var3 : var0.getEntities()) {
            if (var3.WL() && var3.zM() && !((UO)var3).cI(4).isEmpty()) {
               List var4 = db.minecraft.kA().e(var3.lO() - 0.1, var3.lP() - 2.0, var3.lQ() - 0.1, var3.lO() + 0.1, var3.lP() + 2.0, var3.lQ() + 0.1);
               UI var5 = null;
               UI var6 = null;
               UI var7 = null;
               String var8 = null;
               String var9 = null;

               for (UI var11 : var4) {
                  if (var11.WL() && var11.zM()) {
                     if (var11.WM()) {
                        String var12 = WP.ey(var11.WN());
                        if (var12.startsWith("From: ")) {
                           var6 = var11;
                           var8 = var12;
                        } else if (var12.equals("CLICK TO OPEN") || var12.startsWith("To: ")) {
                           var7 = var11;
                           var9 = var12;
                        }
                     } else {
                        Vg var17 = ((UO)var11).cI(4);
                        if (!var17.isEmpty()) {
                           VN var13 = var17.aaN();
                           if (var13 != null) {
                              String var14 = var13.en("SkullOwner").getString("Id");
                              if (var14 != null && bCD.contains(var14)) {
                                 var5 = var11;
                              }
                           }
                        }
                     }
                  }
               }

               if (var5 != null && var6 != null && var7 != null && !(var5.lP() > var6.lP()) && !(var6.lP() > var7.lP())) {
                  Matcher var15 = bCC.matcher(var8);
                  if (var15.matches()) {
                     anS var16 = new anS(var5.WI(), var6.WI(), var7.WI(), var15.group("name").equals(db.minecraft.UP().getName()), var9.equals("CLICK TO OPEN"));
                     bCE.put(var5.WI(), var16);
                     bCE.put(var6.WI(), var16);
                     bCE.put(var7.WI(), var16);
                  }
               } else {
                  bCG.put(var3.WI(), bCF);
               }
            }
         }
      }
   }

   public static anS H(UI var0) {
      if (var0.WL() && var0.zM()) {
         return bCG.getIfPresent(var0.WI()) != null ? null : (anS)bCE.getIfPresent(var0.WI());
      } else {
         return null;
      }
   }

   public static boolean I(UI var0) {
      if (var0.WL() && var0.zM()) {
         if (bCG.getIfPresent(var0.WI()) != null) {
            return false;
         } else {
            anS var1 = (anS)bCE.getIfPresent(var0.WI());
            return var1 != null && !var1.aQN();
         }
      } else {
         return false;
      }
   }
}
