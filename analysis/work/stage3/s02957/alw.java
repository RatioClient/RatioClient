package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;
import org.joml.Vector4i;

public class alw {
   public static final int buU = 32;
   private final aly buV = new aly(this);
   private final List<alB> players = new ArrayList<>();
   private final Map<String, alH> buW = new HashMap<>();
   private final Map<String, alG> buX = new HashMap<>();
   private final Set<alG> buY = new HashSet<>();
   private final Set<alH> buZ = new HashSet<>();
   private final List<alH> bva = new ArrayList<>();
   private final List<alG> bvb = new ArrayList<>();
   private final Map<String, alB> bvc = new HashMap<>();
   private final akB bvd;
   private final boolean bve;
   private final long bvf;
   public int bvg = 15;
   public int bvh = 20;
   public Vector2i bvi = null;
   public Vector2i bvj = new Vector2i(-200, -200);
   private boolean bvk = false;
   @Nullable
   private String bvl = null;
   private int adj = 0;
   private Yk bvm;

   public alw(akB var1, boolean var2) {
      this.bvf = System.currentTimeMillis();
      this.bvd = var1;
      this.bve = var2;
      akM.bty = true;
   }

   public void aKK() {
      if (this.bve) {
         if (System.currentTimeMillis() - this.bvf >= 2000L) {
            this.aKL();
            this.aKM();
         }
      }
   }

   public void KO() {
      if (this.bve) {
         if (System.currentTimeMillis() - this.bvf >= 2000L) {
            alB var1 = this.aKV();
            alH var2 = null;
            if (var1 != null) {
               var2 = var1.aLk();
               ais.bhD.bsW.a(this.bvi != null, var2, var1);
               if (var2 != null && var2.aLS()) {
                  if (!Objects.equals(this.bvl, var2.aLL())) {
                     ais.bhD.bsW.a(var2);
                  }

                  this.bvl = var2.aLL();
               } else {
                  this.bvl = null;
               }
            }

            for (alB var4 : this.players) {
               var4.tick();
            }

            if (var2 != null && !var1.aLs()) {
               int var7 = ais.bhD.aIR();
               int var9 = ais.bhD.aIS();
               if (var7 != -1 && (var2.aLI() != var7 || var2.aLK() != var9)) {
                  var2.fz(var7);
                  var2.fA(var9);
                  if (!var2.getComponents().isEmpty()) {
                     net.badlion.a.ama var5 = var2.getComponents().get(0);
                     this.aLe().i("ROOM_SECRETS", new alZ(var5.aMc(), var5.aMd(), var7, var9));
                  }
               }
            }

            this.adj++;
            if (this.adj > 10) {
               this.adj = 0;
               if (this.bvi == null || this.aKq()) {
                  for (alB var10 : this.players) {
                     Optional var11 = var10.aLy();
                     if (!var11.isPresent()) {
                        return;
                     }

                     UP var6 = (UP)var11.get();
                  }
               }
            }
         }
      }
   }

   private boolean aKq() {
      return ais.bhD.aJC().aKq();
   }

   private void aKL() {
      VF var1 = db.minecraft.UY();
      if (var1 != null) {
         this.players.clear();
         boolean var2 = true;

         for (VH var4 : var1.acU()) {
            if (var4.YU() != null) {
               String var5 = var4.YU().ajp();
               aph.a var6 = aph.iB(var5);
               if (var6 != null && var6.getPlayerName().equals(db.minecraft.UP().getName())) {
                  var2 = false;
               }
            }
         }

         aph.a var16 = null;
         VH var17 = null;
         int var18 = 0;
         alB var19 = null;
         boolean var7 = false;
         boolean var8 = false;

         for (VH var10 : var1.acU()) {
            if (var10.YU() != null) {
               String var11 = var10.YU().ajp();
               aph.a var12 = aph.iB(var11);
               if (var12 == null) {
                  if (var7) {
                     var8 = true;
                     var7 = false;
                  } else if (var8) {
                     if (var11.trim().startsWith("Revive Stones: ")) {
                        String[] var21 = var11.split(": ");
                        if (var21.length >= 2) {
                           try {
                              int var14 = Integer.parseInt(var21[1]);
                              if (var19 == null) {
                                 var18 = var14;
                              } else {
                                 var19.fy(var14);
                              }
                           } catch (NumberFormatException var15) {
                           }
                        }
                     }

                     var8 = false;
                  }
               } else {
                  var7 = true;
                  if ((!var2 || !var10.acZ().equals(db.minecraft.UP().Zu())) && (var2 || !var12.getPlayerName().equals(db.minecraft.UP().getName()))) {
                     alB var13 = this.b(var10);
                     this.players.add(var13);
                     var13.h(var12.getPlayerName(), var12.aSH(), var12.aSI());
                     var13.c(var10);
                     var19 = var13;
                  } else {
                     var16 = var12;
                     var17 = var10;
                     var19 = null;
                  }
               }
            }
         }

         if (var16 != null) {
            alB var20 = this.b(var17);
            this.players.add(var20);
            var20.h(var16.getPlayerName(), var16.aSH(), var16.aSI());
            var20.c(var17);
            var20.fy(var18);
         }
      }
   }

   private alB b(VH var1) {
      return this.bvc.computeIfAbsent(var1.getName(), var2 -> new alB(var1, this));
   }

   private Yk aba() {
      if (db.minecraft.UP() == null) {
         return null;
      } else {
         Vg var1 = db.minecraft.UP().YF().cJ(8);
         if (!var1.isEmpty() && var1.kC().aau() && var1.aaG()) {
            if (!var1.getDisplayName().contains("Magical Map")) {
               return null;
            } else if (this.aKX()) {
               return null;
            } else {
               Yk var2 = var1.aba();
               if (var2 == null) {
                  return null;
               } else {
                  this.bvm = var2;
                  return var2;
               }
            }
         } else {
            return this.bvm;
         }
      }
   }

   private void aKM() {
      Yk var1 = this.aba();
      if (var1 != null) {
         this.u(var1.any());
         this.a(var1);
         if (this.bvi != null) {
            this.b(var1);
         }
      }
   }

   private void u(Map<String, Vector4i> var1) {
      if (this.bvi != null && this.bvj != null) {
         long var2 = System.currentTimeMillis();
         int var4 = 0;

         for (int var5 = 0; var5 < var1.keySet().size(); var5++) {
            Vector4i var6 = (Vector4i)var1.get("icon-" + var5);
            if (var6 != null) {
               if (var4 >= this.players.size()) {
                  return;
               }

               alB var7;
               for (var7 = this.players.get(var4); var7.isDead(); var7 = this.players.get(var4)) {
                  if (++var4 >= this.players.size()) {
                     return;
                  }
               }

               if (var2 - var7.aLq() < 1500L) {
                  var4++;
               } else {
                  double var8 = (var6.y() - this.bvi.x() * 2 + 128) / 256.0 * 6.0 * 32.0 + this.bvj.x();
                  double var10 = (var6.z() - this.bvi.y() * 2 + 128) / 256.0 * 6.0 * 32.0 + this.bvj.y();
                  double var12 = var6.w() * 360 / 16.0 + 180.0;
                  var7.a(var12, 500L);
                  var7.aLl().b(var8, 500L);
                  var7.aLl().c(var10, 500L);
                  var4++;
               }
            }
         }
      }
   }

   private void a(Yk var1) {
      if (this.bvi == null) {
         for (byte var2 = 0; var2 < 128; var2 += 5) {
            for (byte var3 = 0; var3 < 128; var3 += 5) {
               if (var1.eb(var2 + var3 * 128) == 30) {
                  int var4 = var2;
                  int var5 = var3;

                  while (var1.eb(var4 - 1 + var5 * 128) == 30) {
                     var4--;
                  }

                  while (var1.eb(var4 + (var5 - 1) * 128) == 30) {
                     var5--;
                  }

                  int var6 = 0;

                  while (var1.eb(var4 + var6 + 1 + var5 * 128) == 30) {
                     var6++;
                  }

                  if (var6 != 0 && var1.eb(var4 + var5 + var6 + 128) != 30) {
                     this.bvg = var6;
                     this.bvh = var6 * 4 / 3;
                     int var7 = var4 % this.bvh;
                     int var8 = var5 % this.bvh;
                     if (this.bvd == akB.FLOOR_0 || this.bvd == akB.FLOOR_I) {
                        var7 += this.bvh;
                     }

                     if (this.bvd == akB.FLOOR_0) {
                        var8 += this.bvh;
                     }

                     this.bvi = new Vector2i(var7, var8);
                     return;
                  }
               }
            }
         }
      }
   }

   private void b(Yk var1) {
      if (this.bvi.x() > 0 && this.bvi.y() > 0) {
         for (int var2 = 0; var2 < 6; var2++) {
            for (int var3 = 0; var3 < 6; var3++) {
               int var4 = this.bvi.x() + var2 * this.bvh;
               int var5 = this.bvi.y() + var3 * this.bvh;
               if (var4 + this.bvg < 128 && var5 + this.bvg / 2 + 3 < 128) {
                  int var6 = var1.eb(var4 + var5 * 128);
                  alL var7 = alz.bvH.get(var6);
                  if (var7 != null) {
                     alH var8 = this.br(var2, var3);
                     boolean var9 = var8 == null;
                     alH var10 = null;
                     int var11 = var1.eb(var4 + var5 * 128 - 128);
                     if (var11 != 0) {
                        var10 = this.br(var2, var3 - 1);
                     }

                     int var12 = var1.eb(var4 + this.bvg + var5 * 128 + 1);
                     int var13 = var1.eb(var4 + this.bvh + var5 * 128 - 128);
                     if (var12 != 0 && var13 != 0 && var10 == null) {
                        var10 = this.br(var2 + 1, var3 - 1);
                     }

                     int var14 = var1.eb(var4 - 1 + var5 * 128);
                     if (var14 != 0 && var10 == null) {
                        var10 = this.br(var2 - 1, var3);
                     }

                     if (var8 == null && var10 == null) {
                        var8 = new alH(this, var7);
                     }

                     if (var8 != null) {
                        if (var8.aLA() != var7 && (var8.aLA() == alL.UNKNOWN || var7 != alL.UNKNOWN)) {
                           var8.a(var7);
                        }

                        int var15 = var1.eb(var4 + this.bvg / 2 + (var5 + this.bvg / 2 + 3) * 128);
                        if (var15 != var6) {
                           alE var16 = alz.bvI.get(var15);
                           if (var16 != null) {
                              var8.b(var16);
                           }
                        }

                        if (var8.aLG() == alE.ADJACENT && var15 == var6) {
                           var8.b(alE.OPENED);
                        }
                     }

                     if (var10 != var8) {
                        if (var10 != null && var8 != null) {
                           this.buZ.remove(var10);

                           for (net.badlion.a.ama var32 : var10.getComponents()) {
                              var8.c(var32);
                           }
                        }

                        if (var8 == null) {
                           var8 = var10;
                        }

                        if (var9) {
                           var8.c(net.badlion.a.ama.a(var2, var3, this));
                        }
                     }
                  }
               }
            }
         }

         for (int var17 = 0; var17 < 6; var17++) {
            for (int var18 = 0; var18 < 6; var18++) {
               int var19 = this.bvi.x() + var17 * this.bvh;
               int var20 = this.bvi.y() + var18 * this.bvh;
               if (var19 < 128 - this.bvh && var20 < 128 - this.bvh) {
                  int var21 = var1.eb(var19 + 1 + this.bvg + (var20 + this.bvg / 2) * 128);
                  alL var22 = alz.bvH.get(var21);
                  if (var22 != null) {
                     alH var23 = this.br(var17, var18);
                     alH var25 = this.br(var17 + 1, var18);
                     if (var23 != null && var25 != null && var23 != var25) {
                        alG var27 = this.v(var17, var18, var17 + 1, var18);
                        if (var27 == null) {
                           var27 = new alG(this, var22, net.badlion.a.ama.a(var17, var18, this), net.badlion.a.ama.a(var17 + 1, var18, this));
                           this.c(var27);
                           var23.c(var27);
                           var25.c(var27);
                        }

                        if (var27.aLA() != var22) {
                           var27.a(var22);
                        }
                     }
                  }

                  int var24 = var1.eb(var19 + this.bvg / 2 + (var20 + this.bvg + 1) * 128);
                  alL var26 = alz.bvH.get(var24);
                  if (var26 != null) {
                     alH var28 = this.br(var17, var18);
                     alH var29 = this.br(var17, var18 + 1);
                     if (var28 != null && var29 != null && var28 != var29) {
                        alG var30 = this.v(var17, var18, var17, var18 + 1);
                        if (var30 == null) {
                           var30 = new alG(this, var26, net.badlion.a.ama.a(var17, var18, this), net.badlion.a.ama.a(var17, var18 + 1, this));
                           this.c(var30);
                           var28.c(var30);
                           var29.c(var30);
                        }

                        if (var30.aLA() != var26) {
                           var30.a(var26);
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.bvi = null;
      }
   }

   public alH br(int var1, int var2) {
      String var3 = var1 + "," + var2;
      return this.buW.get(var3);
   }

   public alG v(int var1, int var2, int var3, int var4) {
      String var5 = var1 + "," + var2 + "," + var3 + "," + var4;
      return this.buX.get(var5);
   }

   public void a(alG var1) {
      this.buY.add(var1);
   }

   public void b(alG var1) {
      this.buY.remove(var1);
   }

   public Collection<alG> aKN() {
      return this.buY;
   }

   public Collection<alB> aKO() {
      return this.players;
   }

   public void destroy() {
   }

   public void a(alH var1, net.badlion.a.ama var2) {
      String var3 = var2.aMc() + "," + var2.aMd();
      this.buW.put(var3, var1);
      this.buZ.add(var1);
   }

   public void b(net.badlion.a.ama var1) {
      String var2 = var1.aMc() + "," + var1.aMd();
      this.buW.remove(var2);
   }

   public void c(alG var1) {
      String var2 = var1.aLB().aMc() + "," + var1.aLB().aMd() + "," + var1.aLC().aMc() + "," + var1.aLC().aMd();
      this.buX.put(var2, var1);
   }

   public Collection<alH> aKP() {
      return this.buZ;
   }

   public Collection<alG> aKQ() {
      return this.buX.values();
   }

   public Collection<alH> aKR() {
      return (Collection<alH>)(this.bva.isEmpty() ? this.aKP() : this.bva);
   }

   public Collection<alG> aKS() {
      return (Collection<alG>)(this.bvb.isEmpty() ? this.aKQ() : this.bvb);
   }

   public int aKT() {
      if (this.bvi == null) {
         switch (this.bvd) {
            case FLOOR_0:
            case FLOOR_I:
            case FLOOR_II:
            case FLOOR_III:
               return 5;
            default:
               return 6;
         }
      } else {
         return (128 - this.bvi.x) / this.bvh;
      }
   }

   public int aKU() {
      if (this.bvi == null) {
         switch (this.bvd) {
            case FLOOR_0:
            case FLOOR_I:
            case FLOOR_II:
            case FLOOR_III:
            case FLOOR_IV:
               return 5;
            default:
               return 6;
         }
      } else {
         return (128 - this.bvi.y) / this.bvh;
      }
   }

   public alB aKV() {
      return this.players.isEmpty() ? null : this.players.get(this.players.size() - 1);
   }

   public Optional<alB> hE(String var1) {
      return this.players.stream().filter(var1x -> var1x.fs(false).equals(var1)).findAny();
   }

   public Optional<alB> B(UUID var1) {
      return this.aKO().stream().filter(var1x -> var1.equals(var1x.aLx())).findFirst();
   }

   public void aKW() {
      for (alH var2 : this.aKP()) {
         if (var2.aLA() == alL.BLOOD) {
            var2.b(alE.CLEARED);
         }
      }

      if (db.getInstance().getActiveModProfile().getSkyblockAddons().showWatcherDoneAlert.isTrue()) {
         ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.WATCHER_FINISHED, System.currentTimeMillis());
      }
   }

   public boolean aKX() {
      return this.bvk;
   }

   public void aKY() {
      if (!this.bvk) {
         ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var1.aCJ().clearedRoomInfo.isTrue()) {
            this.aLc();
         }
      }

      this.bvk = true;
   }

   public int aKZ() {
      return this.bvd.ordinal();
   }

   public boolean a(alA var1) {
      for (alH var3 : this.aKP()) {
         if (var3.aLA() == alL.PUZZLE && var3.aLG() != alE.ADJACENT && !var3.aLO()) {
            var3.b(var1);
            return true;
         }
      }

      return false;
   }

   public void aLa() {
      for (alH var2 : this.aKP()) {
         if (var2.aLA() == alL.PUZZLE && "Higher or Lower".equals(var2.aLL())) {
            var2.b(alE.CLEARED);
            return;
         }
      }
   }

   public double aLb() {
      return this.bvf;
   }

   public void M(long var1) {
      for (alB var4 : this.aKO()) {
         var4.M(var1);
      }

      if (var1 == 0L) {
         this.bva.clear();
         this.bvb.clear();
      } else {
         if (this.bva.size() < this.buZ.size()) {
            this.bva.clear();

            for (alH var10 : this.aKP()) {
               alH var5 = new alH(this, alL.UNKNOWN);
               var5.af(var10.aLD());
               this.bva.add(var5);
            }
         }

         if (this.bvb.size() < this.buX.size()) {
            this.bvb.clear();

            for (alG var11 : this.aKQ()) {
               alG var14 = new alG(this, null, var11.aLB(), var11.aLC());
               var14.af(var11.aLD());
               this.bvb.add(var14);
            }
         }

         for (alH var12 : this.bva) {
            var12.v(var1);
         }

         for (alG var13 : this.bvb) {
            var13.v(var1);
         }
      }
   }

   public void aLc() {
      for (alB var2 : this.aKO()) {
         var2.fr(false);
      }

      db.jp.b(() -> {
         Xl var1 = net.badlion.clientcommon.util.ab.a(LC.b(WY.AQUA + "[BLC] " + WY.GRAY + "Cleared Room Counts:"), WY.GRAY);
         db.minecraft.UP().f(var1);

         for (alB var3 : this.aKO()) {
            db.minecraft.UP().f(var3.aLv());
         }
      }, 5000L);
   }

   public void aLd() {
      for (alB var2 : this.aKO()) {
         var2.fr(true);
      }
   }

   public boolean lw() {
      return false;
   }

   public aly aLe() {
      return this.buV;
   }

   public void aLf() {
      this.buW.clear();
      this.buZ.clear();
      this.buX.clear();
      this.buY.clear();
   }
}
