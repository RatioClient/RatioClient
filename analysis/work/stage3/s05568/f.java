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

public final class f extends c {
   private final aCX kd;

   public f(aCX var1) {
      this.kd = var1;
   }

   @Override
   public boolean a(aCU var1, aNM var2, int var3) {
      if (var2 == null) {
         return false;
      } else {
         aCW var4 = var1.brK();
         int var5 = var4.bru();
         aNH var6 = var4.brv();
         this.a(var2, var1);
         if (var2.buI() != aNH.WINGS || var2.bru() != 1) {
            if (var2.bHH() != null) {
               boolean var7 = true;
               int var8 = var2.bHH().btO();

               for (int var9 = 0; var9 < var8; var9++) {
                  String var10 = this.b(var2, var9).getAsString();
                  if (!db.jl.md(var10)) {
                     var7 = false;
                     break;
                  }
               }

               if (!var7) {
                  return false;
               }
            } else {
               String var13 = this.b(var2).getAsString();
               if (!db.jl.md(var13)) {
                  return false;
               }

               if (var1.brv() == aNH.WINGS) {
                  aNZ var15 = null;
                  Map var17 = this.kd.bsB().btS().get(var1.brv());
                  if (var17 != null) {
                     var15 = (aNZ)var17.get(var2.bHI());
                  }

                  if (var15 != null && var15.buq() != null && var15.buq().size() > 0 && !db.jl.md(var13 + "-overlay")) {
                     return false;
                  }
               }
            }
         }

         if (!var1.brq() || var1.brw() == null || !var1.brw().has("color") || var1.brv() == aNH.HAT && var5 == 159) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         } else {
            this.kd.V(var1);
         }

         String var14 = "";
         if (var2.bHH() != null) {
            if (var3 == -1) {
               var3 = this.kd.a(var2, var6, var5);
            }

            if (var3 != -1) {
               var14 = this.b(var2, var3).getAsString();
            }
         } else {
            if (var6.equals(aNH.WINGS) && var5 == 1) {
               db.minecraft.UM().q(aCX.csC);
               return true;
            }

            var14 = this.b(var2).getAsString();
         }

         int var16 = db.jl.mc(var14);
         aFC var18 = this.kd.bsr();
         if (var1.brr()) {
            float var19 = var1.Cv();
            if (var19 != 1.0F) {
               j.a var11 = db.jl.mh(var14);
               aFB var12 = var18.b(var16, var11.getWidth(), var11.getHeight(), var19);
               if (var12.isComplete()) {
                  var16 = var12.Da();
               }
            }
         }

         if (var16 == -1) {
            return false;
         } else {
            db.iW.cw(var16);
            return true;
         }
      }
   }

   @Override
   public void a(aNM var1, aCU var2) {
      if (this.cuT.add(var2.brK())) {
         aNH var3 = var2.brv();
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
               for (int var20 = 0; var20 < var1.bHH().btO(); var20++) {
                  e var22 = this.b(var1, var20);
                  String var29 = var22.getAsString();
                  if (!db.jl.isRegistered(var29)) {
                     String var32 = "blc/textures/cosmetics/" + var4 + "/" + var5 + "/" + var4 + "_" + var5 + "-" + var20;
                     String var34 = var32 + ".png";
                     var9.add(db.jl.a(var29, var34, var6, var6, false));
                     if (var1.bHO()) {
                        String var15 = var32 + "-1";
                        var34 = var15 + ".png";
                        var9.add(db.jl.a(var29 + "-1", var34, var6, var6, false));
                     }
                  }

                  if (var7 != null && var7.bIC()) {
                     for (aNZ var36 : var7.buq()) {
                        var22 = this.a(var1, var20, var36.bHI());
                        var29 = var22.getAsString();
                        if (!db.jl.isRegistered(var29)) {
                           String var37 = "blc/textures/cosmetics/" + var4 + "/" + var5 + "/" + var4 + "_" + var5 + "_" + var36.bHI() + "-" + var20;
                           String var16 = var37 + ".png";
                           var9.add(db.jl.a(var29, var16, var6, var6, false));
                           if (var1.bHO()) {
                              String var17 = var37 + "-1";
                              var16 = var17 + ".png";
                              var9.add(db.jl.a(var29 + "-1", var16, var6, var6, false));
                           }
                        }
                     }
                  }
               }

               this.kd.a(var2.brK(), (Set<String>)var9);
               return;
            }

            e var18 = this.b(var1);
            String var21 = var18.getAsString();
            if (!db.jl.isRegistered(var21)) {
               String var25 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + ".png";
               var9.add(db.jl.a(var21, var25, var6, var6, false));
               if (var2.brs() && !db.jl.isRegistered(var21 + "-1")) {
                  var25 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + "-1.png";
                  var9.add(db.jl.a(var21 + "-1", var25, var6, var6, false));
               }

               if (var7 != null && var7.buq() != null) {
                  for (aNZ var14 : var7.buq()) {
                     if (var14.bIC()) {
                        var18 = this.b(var1, var14.bHI());
                        var21 = var18.getAsString();
                        if (!db.jl.isRegistered(var21)) {
                           var25 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + "_" + var14.bHI() + ".png";
                           var9.add(db.jl.a(var21, var25, var6, var6, false));
                        }
                     }
                  }
               }

               if (var2.brv() == aNH.WINGS && var7 != null && var7.buq() != null && var7.buq().size() > 0) {
                  var25 = "blc/textures/cosmetics/" + var4 + "/" + var4 + "_" + var5 + "_2.png";
                  var9.add(db.jl.a(var21 + "-overlay", var25, var6, var6, false));
               }
            }
         } else {
            String var10 = null;
            boolean var11 = false;
            switch (var3) {
               case BOW:
                  var10 = "blc/textures/cosmetics/cupidbow/cupidbow_" + var5 + ".png";
                  break;
               case INSIDER_NAMETAG_ICON:
                  var10 = "blc/textures/cosmetics/insider_nametag/" + (var1.bHH() != null ? var5 + "/" : "") + var5 + ".avif";
                  var11 = true;
                  var6 = var1.bHE() == aNT.LINEAR;
                  break;
               case BLC_NAMETAG_ICON:
                  if (var5 == 1) {
                     var10 = "blc/textures/cosmetics/insider_nametag/badlion_logo.png";
                  }

                  var11 = true;
                  var6 = false;
                  break;
               case SUPPORTER_PASS_ICON:
                  String var12 = "pass_icons";
                  var10 = "blc/textures/cosmetics/" + var12 + "/" + var5 + "/" + var12 + "_" + var5 + "-" + var2.brF().buH() + ".png";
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
            if (var10 != null && !db.jl.isRegistered(var13)) {
               var9.add(db.jl.a(var13, var10, var6, var6, var11));
               switch (var2.brv()) {
                  case INSIDER_NAMETAG_ICON:
                  case BLC_NAMETAG_ICON:
                     if (!db.jl.isRegistered(var13)) {
                        var9.add(db.jl.a(var13, var10, var6, var6, false));
                     }
               }
            }
         }

         this.kd.a(var2.brK(), (Set<String>)var9);
      }
   }

   @Override
   public boolean b(aCU var1, aNM var2, int var3) {
      int var4 = var1.bru();
      String var5 = "blc/textures/cosmetics/elytra/elytra_" + var4 + ".png";
      String var6 = "elytra_" + var4;
      if (!this.cuU.contains(var6)) {
         this.cuU.add(var6);
         boolean var8 = var2.bHE() == aNT.LINEAR;
         db.jl.a(var6, var5, var8, var8, false);
         return false;
      } else {
         int var7 = db.jl.mc(var6);
         return var7 == -1 ? false : db.jl.lZ(var6);
      }
   }
}
