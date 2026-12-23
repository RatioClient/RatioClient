package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.joml.Vector2i;
import org.joml.Vector3i;

public class akO {
   private alw btG;

   public boolean a(alw var1, alL var2) {
      if (var1 == null) {
         return false;
      } else {
         this.btG = var1;
         UP var3 = db.minecraft.UP();
         Yc var4 = db.minecraft.kA();
         if (var3 != null && var4 != null) {
            int var5 = (int)(200.0 + var3.lO()) / 32;
            int var6 = (int)(200.0 + var3.lQ()) / 32;
            Vector2i var7 = akS.a(var1, var5, var6);
            alH var8 = var1.br(var5, var6);
            int var9 = 0;
            if (var8 == null) {
               var8 = new alH(var1, var2);
               var8.b(alE.ADJACENT);
            } else {
               if (var8.aLP() != null || var8.aLA() == alL.FAIRY) {
                  ais.bhD.bsW.aKh().a(var1.aKV(), var8, false);
                  return true;
               }

               var9 = var8.getComponents().size();
               var8.aLN();
            }

            int var10 = akS.a(var4, var7);
            ArrayList var11 = new ArrayList();
            Vector2i var12 = new Vector2i(var5, var6);
            var11.add(var12);
            var11.addAll(this.u(new XH(var7.x, var10, var7.y)));
            var11.sort((var0, var1x) -> var0.x != var1x.x ? Integer.compare(var0.x, var1x.x) : Integer.compare(var0.y, var1x.y));

            for (Vector2i var14 : var11) {
               Vector2i var15 = akS.c(var1, var14);
               if (akS.a(var4, var15) == var10) {
                  var8.c(new net.badlion.a.ama(var15.x, var15.y, var1));
               }
            }

            if (!var8.getComponents().isEmpty()) {
               this.a(var1, var8, var10);
               this.c(var8);
            }

            if (var8.aLA() == null) {
               var8.a(alL.NORMAL);
            }

            if (var9 != var8.getComponents().size()) {
               this.btG
                  .aLe()
                  .i(
                     "EARLYIN_ROOM",
                     new alV(var8.getComponents().stream().map(var0 -> new int[]{var0.aMc(), var0.aMd()}).collect(Collectors.toList()), var8.aLA())
                  );
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private void a(alw var1, alH var2, int var3) {
      Yc var4 = db.minecraft.kA();
      if (var4 != null) {
         Vector2i var5 = akS.a(var1, var2.getComponents().get(0).aMc(), var2.getComponents().get(0).aMd());
         XH var6 = new XH(var5.x, var3, var5.y);
         List var7 = akS.e(var2);
         Map var8 = akS.a(var7, var2);
         alJ var9 = null;

         for (Entry var11 : var8.entrySet()) {
            Vector2i var12 = (Vector2i)var11.getValue();
            XH var13 = new XH(var12.x, var3, var12.y);
            if (var4.k(var13).alW().alP()) {
               var9 = (alJ)var11.getKey();
               var2.a(var9);
            }
         }

         if (var9 != null) {
            switch (var2.aLH()) {
               case ONE_BY_ONE:
                  XX var17 = null;
                  XX var18 = null;
                  int var19 = 15 * var9.x - 6 * var9.x;
                  int var20 = 15 * var9.z - 3 * var9.z;
                  switch (var9) {
                     case NORTH_EAST:
                     case SOUTH_WEST:
                        var17 = var4.k(var6.P(var19, 0, var20));
                        var18 = var4.k(var6.P(var19, 1, var20));
                        break;
                     case NORTH_WEST:
                     case SOUTH_EAST:
                        var17 = var4.k(var6.P(var20, 0, var19));
                        var18 = var4.k(var6.P(var20, 1, var19));
                  }

                  if (var17.alW().akY().equals("minecraft:lapis_block") || var17.alW().alP()) {
                     var2.a(alL.SPAWN);
                     var2.hF("Entrance Room");
                     akM.bty = false;
                  }

                  if (var18.alW().akY().contains("wool")) {
                     var2.a(alL.FAIRY);
                     var2.hF("Fairy");
                     akM.bty = false;
                  }
                  break;
               case ONE_BY_TWO:
                  byte var14 = 1;
                  byte var15 = 1;
                  switch (var9) {
                     case NORTH_EAST:
                     case SOUTH_WEST:
                        var14 = -1;
                        break;
                     case NORTH_WEST:
                     case SOUTH_EAST:
                        var15 = -1;
                  }

                  XX var16 = var4.k(var6.P(var14 * var9.x * 7, 0, var15 * var9.z * 7));
                  if (var16.alW().alP()) {
                     var2.a(alL.SPAWN);
                     var2.hF("Entrance Room");
                     var2.d(var2.getComponents().get(1));
                     akM.bty = false;
                  }
            }
         }
      }
   }

   private XH a(Xk var1, int var2, int var3, int var4) {
      Vector2i var5 = akS.w(var1);
      Vector2i var6 = akS.a(this.btG, var5.x + var2 * var4, var5.y + var3 * var4);
      return new XH(var6.x + var2 * 15 + var2, var1.getY(), var6.y + var3 * 15 + var3);
   }

   private Vector2i a(Xk var1, int var2, int var3) {
      XX var4 = db.minecraft.kA().k(var1);
      return !var4.akK() ? akS.w(var1.M(var2, 0, var3)) : null;
   }

   private Vector2i e(Xe var1) {
      Vector3i var2 = var1.getVector();
      return new Vector2i(var2.x(), var2.z());
   }

   private boolean a(Xk var1, Xe var2, Vector2i var3) {
      Vector2i var4 = this.e(var2);
      return db.minecraft.kA().k(var1.M(15 * var4.x * var3.x, 0, 15 * var4.x * var3.x)).alW().alP();
   }

   private void a(List<Vector2i> var1, Xe var2, Xk var3) {
      Vector2i var4 = this.e(var2);
      XH var5 = this.a(var3, var4.x, var4.y, 1);
      Vector2i var6 = this.a(var5, var4.x, var4.y);
      if (var6 != null) {
         var1.add(var6);
      }

      for (Xe var10 : Xe.values()) {
         if (var10 != var2.getOpposite() && var10 != Xe.DOWN && var10 != Xe.UP) {
            Vector2i var11 = this.e(var10);
            XH var12 = this.a(var5, var11.x, var11.y, 0);
            var6 = this.a(var12, var11.x, var11.y);
            if (var6 != null) {
               if (var10 != var2 && this.a(var12, var2, var4)) {
                  var1.add(var6);
                  break;
               }

               var1.add(var6);
               XH var13 = this.a(var12, var4.x, var4.y, 1);
               var6 = this.a(var13, var4.x, var4.y);
               if (var6 != null) {
                  var1.add(var6);
               }
            }
         }
      }
   }

   private void a(List<Vector2i> var1, Vector2i var2, Xk var3) {
      XH var4 = this.a(var3, var2.x, var2.y, 1);
      Vector2i var5 = this.a(var4, var2.x, var2.y);
      if (var5 != null) {
         var1.add(var5);
      } else {
         var4 = this.a(var3, -var2.x, -var2.y, 1);
         var5 = this.a(var4, -var2.x, -var2.y);
         if (var5 != null) {
            var1.add(var5);
         }
      }
   }

   private List<Vector2i> u(Xk var1) {
      ArrayList var2 = new ArrayList();
      UP var3 = db.minecraft.UP();
      Yc var4 = db.minecraft.kA();
      if (var3 != null && var4 != null) {
         Xe var5 = null;
         boolean var6 = false;

         for (int var7 = -1; var7 <= 1; var7++) {
            for (int var8 = -1; var8 <= 1; var8++) {
               if (var7 != 0 || var8 != 0) {
                  XH var9 = this.a(var1, var7, var8, 0);
                  Vector2i var10 = this.a(var9, var7, var8);
                  if (var10 != null) {
                     if (var7 != 0 && var8 != 0) {
                        var6 = true;
                     } else if (!var6) {
                        Xe var11 = null;
                        if (var8 == 0) {
                           var11 = var7 < 0 ? Xe.WEST : Xe.EAST;
                        } else if (var7 == 0) {
                           var11 = var8 < 0 ? Xe.NORTH : Xe.SOUTH;
                        }

                        if (var5 == null) {
                           var5 = var11;
                        } else if (var11 != null && var5 != var11 && var5 != var11.getOpposite()) {
                           var6 = true;
                        }
                     }

                     if (akS.a(var4, akS.c(this.btG, var10)) == var1.getY()) {
                        var2.add(var10);
                     }
                  }
               }
            }
         }

         if (var5 != null && !var6) {
            Vector2i var12 = this.e(var5);
            if (var2.size() == 2) {
               this.a(var2, var12, var1);
            }

            if (var2.size() == 1) {
               this.a(var2, var5, var1);
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   private void c(alH var1) {
      Yc var3 = db.minecraft.kA();

      for (net.badlion.a.ama var5 : var1.getComponents()) {
         for (Xe var9 : Xe.values()) {
            if (var9 != Xe.UP && var9 != Xe.DOWN) {
               int var10 = var9.getVector().x();
               int var11 = var9.getVector().z();
               int var12 = var5.aMc();
               int var13 = var5.aMd();
               if (this.btG.br(var12 + var10, var13 + var11) == null) {
                  int var14 = var12 * 32 + (var10 == 0 ? 15 : var10 * akS.bo(-var10, 32)) - 200;
                  int var15 = var13 * 32 + (var11 == 0 ? 15 : var11 * akS.bo(-var11, 32)) - 200;
                  if (!var3.k(new XH(var14, 68, var15)).akK() && !var3.k(new XH(var14, 69, var15)).alW().alL()) {
                     alH var2 = new alH(this.btG, alL.UNKNOWN);
                     alL var16 = alL.NORMAL;
                     if (!var3.k(new XH(var14, 69, var15)).akK()) {
                        var16 = alL.WITHER;
                     }

                     var2.b(alE.ADJACENT);
                     net.badlion.a.ama var17 = net.badlion.a.ama.a(var5.aMc() + var10, var5.aMd() + var11, this.btG);
                     var2.c(var17);
                     alG var18;
                     if (var10 != -1 && var11 != -1) {
                        var18 = new alG(this.btG, var16, var5, var17);
                     } else {
                        var18 = new alG(this.btG, var16, var17, var5);
                     }

                     this.btG.c(var18);
                     var2.c(var18);
                     var1.c(var18);
                     this.btG.aLe().i("EARLYIN_DOOR", new alU(var16, var18.aLB().aMc(), var18.aLB().aMd(), var18.aLC().aMc(), var18.aLC().aMd()));
                     this.btG.aLe().i("EARLYIN_UNKNOWN", new alW(var17.aMc(), var17.aMd()));
                  }
               }
            }
         }
      }
   }
}
