package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aKY {
   private static final Logger LOGGER = LogManager.getLogger(aKY.class);
   private final Map<WJ, aKW[]> cNj = new ConcurrentHashMap<>();
   private final Map<String, aKW[]> cNk = new ConcurrentHashMap<>();
   private final Map<Pair<Object, aKW>, Object[]> cNl = new ConcurrentHashMap<>();
   private volatile boolean enabled;
   private volatile boolean cLV;

   public void update(int var1) {
      this.enabled = aKC.bEy() && (var1 == 1 || var1 == 2);
      this.cLV = var1 == 2;
   }

   @Nullable
   public aKX b(@NotNull aKU var1) {
      var1.cMk.bFt();
      WH var2 = var1.cLY;
      aKW[] var3 = this.cNj.get(var2);
      if (var3 != null) {
         for (int var4 = 0; var4 < var3.length; var4++) {
            aKW var5 = var3[var4];
            aLx var6 = var5.cMF.get();
            if (var6 != null && !var6.bFx() && var6.b(var5) && var5.cMG.get().B(var2) && var5.cML.get().contains(var1.cLZ)) {
               aMj var7 = var5.cMN.get();
               if (var7 == null || var7.aa(var1.qx.getY())) {
                  Set var8 = var5.cMM.get();
                  if (var8 == null || var8.contains(var1.bEY())) {
                     aLa var9 = var5.cME.get().strategyInstance;
                     if (var9 != null) {
                        if (var6.bFy()) {
                           return this.c(var1);
                        }

                        var1.a(var5);
                        var1.bEP();
                        if (this.a(var1, var9)) {
                           return var1.cMk;
                        }
                     }
                  }
               }
            }
         }
      }

      if (var1.bVJ != null) {
         XX var14 = var1.bVJ;
         aKW[] var15 = this.cNk.get(var14.amC());
         if (var15 != null) {
            for (int var17 = 0; var17 < var15.length; var17++) {
               aKW var18 = var15[var17];
               boolean var16 = false;
               List var19 = var18.cMH.get();

               for (int var10 = 0; var10 < var19.size(); var10++) {
                  aMf var11 = (aMf)var19.get(var10);
                  if (var11.l(var14)) {
                     var16 = true;
                     break;
                  }
               }

               if (var16) {
                  aLx var20 = var18.cMF.get();
                  if (var20 != null && !var20.bFx() && var20.b(var18) && var18.cML.get().contains(var1.cLZ)) {
                     aMj var21 = var18.cMN.get();
                     if (var21 == null || var21.aa(var1.qx.getY())) {
                        Set var12 = var18.cMM.get();
                        if (var12 == null || var12.contains(var1.bEY())) {
                           aLa var13 = var18.cME.get().strategyInstance;
                           if (var13 != null) {
                              if (var20.bFy()) {
                                 return this.c(var1);
                              }

                              var1.a(var18);
                              var1.bEP();
                              if (this.a(var1, var13)) {
                                 return var1.cMk;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return this.c(var1);
   }

   private boolean a(aKU var1, aLa var2) {
      aKX var3 = var1.cMk;
      var3.reset();
      var2.d(var1);
      var1.cMl = var2.isOverlay();
      return var3.bFq() == -1 ? false : !var3.bFu();
   }

   private aKX c(aKU var1) {
      aKX var2 = var1.cMk;
      return var2.bFp() ? var2 : null;
   }

   public Object[] a(Object var1, aKW var2, aKU var3, int var4) {
      Pair var5 = Pair.of(var1, var2);
      Object[] var6 = this.cNl.get(var5);
      if (var6 == null || var4 >= var6.length) {
         return null;
      } else if (var4 == -1) {
         LOGGER.error("ctmIndex is -1 when fetching cache for " + var3.toString());
         return null;
      } else {
         return (Object[])var6[var4];
      }
   }

   public synchronized void a(Object var1, aKW var2, aKU var3, int var4, Object[] var5) {
      if (var4 == -1) {
         LOGGER.error("ctmIndex is -1 when updating cache for " + var3.toString());
      } else {
         Pair var6 = Pair.of(var1, var2);
         Object[] var7 = this.cNl.get(var6);
         if (var7 == null || var4 >= var7.length) {
            Object[] var8 = var7;
            aLz var9 = var2.cME.get();
            int var10 = var9 == aLz.CTM_COMPACT ? 47 : (var9 == aLz.OVERLAY ? 76 : var2.cMF.get().bFa().size());
            var7 = new Object[Math.min(var10, (int)Math.ceil(Math.max(1.0, (double)var4) * 1.6))];
            if (var8 != null) {
               System.arraycopy(var8, 0, var7, 0, var8.length);
            }

            this.cNl.put(var6, var7);
         }

         var7[var4] = var5;
      }
   }

   public void clearCache() {
      this.cNl.clear();
   }

   public void KN() {
      this.cNj.clear();
      this.cNk.clear();
      HashMap var1 = new HashMap();
      HashMap var2 = new HashMap();
      List var3 = aMb.a("ctm", true, null);
      String[] var4 = var3.stream().map(aMb.a::toString).toArray(String[]::new);
      Set var5 = Arrays.stream(aaR.filterFileNames(var4)).collect(Collectors.toSet());

      for (aMb.a var7 : var3) {
         if (var5.contains(var7.toString())) {
            aKW var8 = aMb.a(var7, aKW.class);
            if (var8 != null) {
               aLv var9 = var8.cMG.get();
               if (var9 != null) {
                  for (WJ var22 : var9.getEntries()) {
                     Object var23 = (List)var1.get(var22);
                     if (var23 == null) {
                        var1.put(var22, var23 = new ArrayList());
                     }

                     var23.add(var8);
                  }
               } else {
                  List var10 = var8.cMH.get();
                  if (var10 != null) {
                     for (aMf var12 : var10) {
                        Object var13 = (List)var2.get(var12.cQj);
                        if (var13 == null) {
                           var2.put(var12.cQj, var13 = new ArrayList());
                        }

                        var13.add(var8);
                     }
                  }
               }
            }
         }
      }

      Comparator var14 = (var0, var1x) -> {
         Integer var2x = var0.cLR.get();
         Integer var3x = var1x.cLR.get();
         return var2x == var3x ? var0.bGr().getFileName().compareTo(var1x.bGr().getFileName()) : var3x - var2x;
      };

      for (WJ var17 : var1.keySet()) {
         List var19 = (List)var1.get(var17);
         var19.sort(var14);
         this.cNj.put(var17, var19.toArray(new aKW[0]));
      }

      for (String var18 : var2.keySet()) {
         List var20 = (List)var2.get(var18);
         var20.sort(var14);
         this.cNk.put(var18, var20.toArray(new aKW[0]));
      }

      this.bFv();
      db.minecraft.q(this::clearCache);
      this.update(db.getInstance().fK().C("ofConnectedTextures", 3));
   }

   public void bFv() {
      if (aKC.bEy()) {
         ArrayList var1 = new ArrayList();

         for (aKW[] var3 : this.cNj.values()) {
            var1.addAll(Arrays.asList(var3));
         }

         for (aKW[] var9 : this.cNk.values()) {
            var1.addAll(Arrays.asList(var9));
         }

         HashSet var8 = new HashSet();

         for (aKW var4 : var1) {
            aLx var5 = var4.cMF.get();
            if (var5 != null) {
               List var6 = var5.bFa();
               if (var6 != null) {
                  var8.addAll(var6);
               }
            }
         }

         for (WJ var13 : var8) {
            aKB.z(var13);
         }

         if (db.jW.isActive()) {
            String var12 = aLY.bGl().cPX.get();

            for (WJ var15 : var8) {
               WJ var16 = db.jd.dY(var15.toString().replace(".png", var12 + ".png"));
               if (db.minecraft.UN().o(var16) != null) {
                  db.jW.d(var15.getResourceLocation(), var16.getResourceLocation());
                  aKB.z(var16);
                  LOGGER.info("Registering emissive CTM {}", var16.toString());
               }
            }
         }
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean bEE() {
      return this.cLV;
   }
}
