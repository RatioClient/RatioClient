package net.badlion.clientcommon.type.cosmetics.load;
import mc.*;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.aCU;
import net.badlion.a.aCW;
import net.badlion.a.aCX;
import net.badlion.a.aFB;
import net.badlion.a.aFC;
import net.badlion.a.aNH;
import net.badlion.a.aNM;
import net.badlion.a.aNT;
import net.badlion.a.aNZ;
import net.badlion.a.db;
import net.badlion.clientcommon.util.j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class a extends c {
   private static final Logger LOGGER = LogManager.getLogger(a.class);
   private final aCX kd;

   public a(aCX var1) {
      this.kd = var1;
   }

   @Override
   public boolean a(aCU var1, aNM var2, int var3) {
      if (var2 == null) {
         return false;
      } else {
         String var4 = this.b(var2).getAsString();
         net.badlion.a.dx var5 = db.jl.ma(var4);
         if (var5 == null) {
            this.a(var2, var1);
            return false;
         } else {
            aCW var6 = var1.brK();
            int var7 = var6.bru();
            if (!var1.brq() || var1.brw() == null || !var1.brw().has("color") || var1.brv() == aNH.HAT && var7 == 159) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               this.kd.V(var1);
            }

            return this.a(var5, var3, var1, var2);
         }
      }
   }

   @Override
   public void a(aNM var1, aCU var2) {
      if (this.cuT.add(var2.brK())) {
         aNH var3 = var1.buI();
         String var4 = var3.getDirName();
         int var5 = var1.bru();
         boolean var6 = var1.bHE() == aNT.LINEAR;
         aNZ var7 = null;
         Map var8 = this.kd.bsB().btS().get(var3);
         if (var8 != null) {
            var7 = (aNZ)var8.get(var1.bHI());
         }

         Object var9 = this.kd.brZ().get(var2.brK());
         if (var9 == null) {
            var9 = new HashSet();
         }

         if (var4 != null && !var4.isEmpty() && var3 != aNH.INSIDER_NAMETAG_ICON) {
            if (var1.bHH() != null) {
               e var19 = this.b(var1);
               String var22 = var19.getAsString();
               if (!db.jl.md(var22)) {
                  String var30 = "blc/textures/cosmetics/" + var4 + "/" + var5 + "/" + var4 + "_" + var5;
                  String var33 = var30 + ".avif";
                  var9.add(db.jl.a(var22, var33, var6, var6, false));
                  if (var1.bHO()) {
                     String var36 = var30 + "-1";
                     var33 = var36 + ".avif";
                     var9.add(db.jl.a(var22 + "-1", var33, var6, var6, false));
                  }
               }

               if (var7 != null && var7.bIC()) {
                  for (aNZ var35 : var7.buq()) {
                     var19 = this.b(var1, var35.bHI());
                     var22 = var19.getAsString();
                     if (!db.jl.isRegistered(var22)) {
                        String var37 = "blc/textures/cosmetics/" + var4 + "/" + var5 + "/" + var4 + "_" + var5 + "_" + var35.bHI();
                        String var15 = var37 + ".avif";
                        var9.add(db.jl.a(var22, var15, var6, var6, false));
                        if (var1.bHO()) {
                           String var16 = var37 + "-1";
                           var15 = var16 + ".avif";
                           var9.add(db.jl.a(var22 + "-1", var15, var6, var6, false));
                        }
                     }
                  }
               }

               this.kd.a(var2.brK(), (Set<String>)var9);
               return;
            }

            e var17 = this.b(var1);
            String var21 = var17.getAsString();
            if (var3 == aNH.WINGS && var5 == 1 && !db.jl.isRegistered(var21)) {
               String var25 = "blc/textures/cosmetics/wing/dragon.avif";
               var9.add(db.jl.a(var21, var25, false, false, false));
            }

            if (!db.jl.isRegistered(var21)) {
               String var26 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + ".avif";
               var9.add(db.jl.a(var21, var26, var6, var6, false));
               if ((var2.brs() || var1.bHO()) && !db.jl.isRegistered(var21 + "-1")) {
                  var26 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + "-1.avif";
                  var9.add(db.jl.a(var21 + "-1", var26, var6, var6, false));
               }

               if (var7 != null && var7.buq() != null) {
                  for (aNZ var14 : var7.buq()) {
                     if (var14.bIC()) {
                        var17 = this.b(var1, var14.bHI());
                        var21 = var17.getAsString();
                        if (!db.jl.isRegistered(var21)) {
                           var26 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + "_" + var14.bHI() + ".avif";
                           var9.add(db.jl.a(var21, var26, var6, var6, false));
                        }
                     }
                  }
               }

               if (var3 == aNH.WINGS && var7 != null && var7.buq() != null && var7.buq().size() > 0) {
                  var26 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + "_2.avif";
                  var9.add(db.jl.a(var21 + "-overlay", var26, var6, var6, false));
               }
            }
         } else {
            String var10 = null;
            boolean var11 = false;
            switch (var3) {
               case BOW:
                  var10 = "blc/textures/cosmetics/cupidbow/cupidbow_" + var5 + ".avif";
                  break;
               case INSIDER_NAMETAG_ICON:
                  var10 = "blc/textures/cosmetics/insider_nametag/" + (var1.bHH() != null ? var5 + "/" : "") + var5 + ".avif";
                  var11 = true;
                  var6 = var1.bHE() == aNT.LINEAR;
                  break;
               case BLC_NAMETAG_ICON:
                  if (var5 == 1) {
                     var10 = "blc/textures/cosmetics/insider_nametag/badlion_logo.avif";
                  }

                  var11 = true;
                  var6 = false;
                  break;
               case SUPPORTER_PASS_ICON:
                  String var12 = "pass_icons";
                  var10 = "blc/textures/cosmetics/" + var12 + "/" + var5 + "/" + var12 + "_" + var5 + "-" + var2.brF().buH() + ".avif";
                  var11 = true;
                  var6 = false;
                  break;
               case WINGS:
                  if (var5 == 1) {
                     return;
                  }
            }

            e var24 = this.b(var1);
            String var13 = var24.getAsString();
            LOGGER.debug("Trying to load nametag texture {}/{} {}", var3, var5, var13);
            if (var10 != null && !db.jl.isRegistered(var13)) {
               LOGGER.debug("Load nametag texture {}/{} {}", var3, var5, var13);
               var9.add(db.jl.a(var13, var10, var6, var6, var11));
            }
         }

         this.kd.a(var2.brK(), (Set<String>)var9);
      }
   }

   @Override
   public boolean b(aCU var1, aNM var2, int var3) {
      int var4 = var1.bru();
      String var5 = "blc/textures/cosmetics/elytra/elytra_" + var4 + ".avif";
      String var6 = "elytra_" + var4;
      net.badlion.a.dx var7 = db.jl.ma(var6);
      if (var7 == null && !this.cuU.contains(var6)) {
         this.cuU.add(var6);
         boolean var8 = var2.bHE() == aNT.LINEAR;
         db.jl.a(var6, var5, var8, var8, false);
         return false;
      } else {
         return this.a(var7, var3, var1, var2);
      }
   }

   private boolean a(net.badlion.a.dx var1, int var2, aCU var3, aNM var4) {
      if (var1 == null) {
         return false;
      } else {
         int var5;
         if (var2 <= 0 && var3 != null && var4 != null && var4.bHH() != null) {
            int var6 = this.kd.a(var4, var3.brv(), var3.bru());
            var5 = var1.P(var6);
         } else {
            var5 = var1.P(var2);
            if (var5 == -1) {
               var5 = var1.P(0);
            }
         }

         if (var3 != null) {
            aFC var10 = this.kd.bsr();
            if (var3.brr()) {
               float var7 = var3.Cv();
               if (var7 != 1.0F) {
                  j.a var8 = var1.eK();
                  aFB var9 = var10.b(var5, var8.getWidth(), var8.getHeight(), var7);
                  if (var9.isComplete()) {
                     var5 = var9.Da();
                  }
               }
            }
         }

         if (var5 != -1) {
            db.iW.cw(var5);
            return true;
         } else {
            return false;
         }
      }
   }
}
