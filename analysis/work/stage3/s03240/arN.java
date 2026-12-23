package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class arN {
   private static final Logger LOGGER = LogManager.getLogger(arN.class);
   private static final String bUo = "blc/skyblock/BoulderPatterns.json";
   private static final Ve bKz = db.minecraft.UW().b(UX.STONE_BUTTON).kC();
   private static final int bLm = 66;
   private final transient Ye bKL;
   private final transient Wf ja;
   private final transient HashSet<String> bUp = new HashSet<>();
   private transient Xe facing;
   private transient Xk bUq;
   private transient int bUr = 10;
   private transient int currentIndex = 0;
   private transient List<arN.c> bUs = new ArrayList<>();
   private transient Character[][] bUt = new Character[7][7];
   private transient int axv = 0;
   private transient boolean initialized = false;
   private transient boolean bUu = false;
   private transient List<arN.b> bUv = new ArrayList<>();
   private transient boolean bUw = false;

   public arN() {
      this.bKL = db.minecraft.Vr();
      this.ja = db.ja;
   }

   private void aZz() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/BoulderPatterns.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            this.bUv = (List<arN.b>)db.iQ.fromJson(var2, net.badlion.clientcommon.util.bO.a(List.class, arN.b.class));
            this.initialized = true;
         } catch (Exception var15) {
            LOGGER.debug("An error occurred while trying to load the boulder patterns file!", var15);
         }
      } else {
         LOGGER.debug("Unable to load the boulder patterns file!");
      }
   }

   private boolean aZA() {
      if (!this.initialized) {
         this.aZz();
      }

      for (arN.b var2 : this.bUv) {
         boolean var3 = false;
         int[][] var4 = var2.pattern;

         for (int var5 = 0; var5 < var4.length; var5++) {
            if (var4[var5][0] != -1) {
               for (int var6 = 0; var6 < var4[var5].length; var6++) {
                  int var7 = var2.pattern[var5][var6];
                  if (this.bUt[var5][var7] == null || !this.bUt[var5][var7].equals('X')) {
                     var3 = true;
                     break;
                  }
               }

               if (var3) {
                  break;
               }
            }
         }

         if (!var3) {
            this.bUs = new ArrayList<>(Arrays.asList(var2.pathElements));
            return true;
         }
      }

      return false;
   }

   public void j(alH var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 != null) {
         Xk var3 = db.minecraft.Vr().T(29, 66, 15);
         Xk var4 = db.minecraft.Vr().T(9, 68, 26);
         Xk var5 = db.minecraft.Vr().T(27, 68, 4);
         Vector2i var6 = akS.a(var1.aLP(), var1.getComponents());
         var3 = akS.a(var3, var1.aLP(), var6);
         var4 = akS.a(var4, var1.aLP(), var6);
         var5 = akS.a(var5, var1.aLP(), var6);
         XX var7 = var2.k(var3);
         Xe var8;
         switch (var1.aLP()) {
            case NORTH_WEST:
               var8 = Xe.EAST;
               break;
            case NORTH_EAST:
               var8 = Xe.SOUTH;
               break;
            case SOUTH_WEST:
               var8 = Xe.NORTH;
               break;
            case SOUTH_EAST:
               var8 = Xe.WEST;
               break;
            default:
               var8 = Xe.NORTH;
         }

         if (var7.alW().afN()) {
            db.jp.l(() -> this.a(var2, var3, var4, var5, var8));
         } else {
            this.bUw = true;
         }
      }
   }

   public void a(Yc var1, Xk var2, Xk var3, Xk var4, Xe var5) {
      this.bUt = new Character[7][7];
      this.facing = var5;
      this.bUq = var2;
      this.b(var1, var3, var4);
      this.aZD();
      ArrayList var6 = new ArrayList<>(Arrays.asList(this.bUt));
      var6.remove(0);
      this.bUt = var6.toArray(new Character[0][]);
      if (this.bUu || this.aZA()) {
         this.bUu = true;
      } else if (!this.b(this.bUt)) {
         this.a(this.bUt, 0, this.bUs);
      }
   }

   public void aZB() {
      if (++this.axv % 20 == 0) {
         this.axv = 0;
         UP var1 = db.minecraft.UP();
         if (var1 != null) {
            if (this.bUw) {
               db.jp.l(() -> {
                  if (ais.bhD.aJA().isPresent()) {
                     alw var1x = ais.bhD.aJA().get();
                     if (var1x.aKV() != null) {
                        alH var2 = var1x.aKV().aLk();
                        if (var2 != null && (Objects.equals(var2.aLL(), "Boulder") || Objects.equals(var2.aLL(), "Boxes-Room"))) {
                           this.j(var2);
                        }
                     }
                  }
               });
               this.bUw = false;
            }
         }
      }
   }

   public void aZC() {
      if (this.facing != null && !this.bUs.isEmpty()) {
         if (this.currentIndex < this.bUs.size()) {
            arN.c var1 = this.bUs.get(this.currentIndex);
            boolean var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().boulderSolverButtons.getValue();
            int var4 = var3 ? -2 : 0;
            Xk var2;
            switch (this.facing) {
               case NORTH:
                  var2 = this.bUq.M(3 * var1.column - 10, var4, 3 * var1.row + 4);
                  break;
               case SOUTH:
                  var2 = this.bUq.M(-3 * var1.column + 8, var4, -3 * var1.row - 6);
                  break;
               case EAST:
                  var2 = this.bUq.M(-3 * var1.row - 6, var4, 3 * var1.column - 10);
                  break;
               case WEST:
                  var2 = this.bUq.M(3 * var1.row + 4, var4, -3 * var1.column + 8);
                  break;
               default:
                  return;
            }

            Vector3d var5 = new Vector3d(var2.getX(), var2.getY(), var2.getZ());
            if (var3) {
               this.a(var1.direction, var5);
            } else {
               this.a(var1, var5);
            }
         }
      }
   }

   private void a(arN.c var1, Vector3dc var2) {
      byte var3 = 5;
      double var4 = (var2.x() + var2.x() + 3.0) / 2.0;
      double var6 = (var2.z() + 3.0 + var2.z()) / 2.0;
      Vector3d var8;
      Vector3d var9;
      if ((this.facing != Xe.NORTH || var1.direction != arN.a.UP)
         && (this.facing != Xe.SOUTH || var1.direction != arN.a.DOWN)
         && (this.facing != Xe.EAST || var1.direction != arN.a.LEFT)
         && (this.facing != Xe.WEST || var1.direction != arN.a.RIGHT)) {
         if ((this.facing != Xe.NORTH || var1.direction != arN.a.DOWN)
            && (this.facing != Xe.SOUTH || var1.direction != arN.a.UP)
            && (this.facing != Xe.EAST || var1.direction != arN.a.RIGHT)
            && (this.facing != Xe.WEST || var1.direction != arN.a.LEFT)) {
            if ((this.facing != Xe.NORTH || var1.direction != arN.a.LEFT)
               && (this.facing != Xe.SOUTH || var1.direction != arN.a.RIGHT)
               && (this.facing != Xe.EAST || var1.direction != arN.a.DOWN)
               && (this.facing != Xe.WEST || var1.direction != arN.a.UP)) {
               var8 = new Vector3d(var2.x(), var2.y() - 0.5, var6);
               var9 = new Vector3d(var2.x() - 1.5, var2.y() - 0.5, var6);
               this.a(new Vector3d(var2.x(), var2.y() - 0.5, var6), new Vector3d(var2.x() - 0.5, var2.y() - 0.5, var2.z() + 1.25), var3, false);
               this.a(new Vector3d(var2.x(), var2.y() - 0.5, var6), new Vector3d(var2.x() - 0.5, var2.y() - 0.5, var2.z() + 1.75), var3, false);
            } else {
               var8 = new Vector3d(var2.x() + 3.0, var2.y() - 0.5, var6);
               var9 = new Vector3d(var2.x() + 4.5, var2.y() - 0.5, var6);
               this.a(new Vector3d(var2.x() + 3.0, var2.y() - 0.5, var6), new Vector3d(var2.x() + 3.5, var2.y() - 0.5, var2.z() + 1.25), var3, false);
               this.a(new Vector3d(var2.x() + 3.0, var2.y() - 0.5, var6), new Vector3d(var2.x() + 3.5, var2.y() - 0.5, var2.z() + 1.75), var3, false);
            }
         } else {
            var8 = new Vector3d(var4, var2.y() - 0.5, var2.z());
            var9 = new Vector3d(var4, var2.y() - 0.5, var2.z() - 1.5);
            this.a(new Vector3d(var4, var2.y() - 0.5, var2.z()), new Vector3d(var2.x() + 1.25, var2.y() - 0.5, var2.z() - 0.5), var3, false);
            this.a(new Vector3d(var4, var2.y() - 0.5, var2.z()), new Vector3d(var2.x() + 1.75, var2.y() - 0.5, var2.z() - 0.5), var3, false);
         }
      } else {
         var8 = new Vector3d(var4, var2.y() - 0.5, var2.z() + 3.0);
         var9 = new Vector3d(var4, var2.y() - 0.5, var2.z() + 4.5);
         this.a(new Vector3d(var4, var2.y() - 0.5, var2.z() + 3.0), new Vector3d(var2.x() + 1.25, var2.y() - 0.5, var2.z() + 3.5), var3, false);
         this.a(new Vector3d(var4, var2.y() - 0.5, var2.z() + 3.0), new Vector3d(var2.x() + 1.75, var2.y() - 0.5, var2.z() + 3.5), var3, false);
      }

      this.a(var8, var9, var3, false);
   }

   private void a(arN.a var1, Vector3dc var2) {
      if ((this.facing != Xe.NORTH || var1 != arN.a.UP)
         && (this.facing != Xe.SOUTH || var1 != arN.a.DOWN)
         && (this.facing != Xe.EAST || var1 != arN.a.LEFT)
         && (this.facing != Xe.WEST || var1 != arN.a.RIGHT)) {
         if ((this.facing != Xe.NORTH || var1 != arN.a.DOWN)
            && (this.facing != Xe.SOUTH || var1 != arN.a.UP)
            && (this.facing != Xe.EAST || var1 != arN.a.RIGHT)
            && (this.facing != Xe.WEST || var1 != arN.a.LEFT)) {
            if ((this.facing != Xe.NORTH || var1 != arN.a.LEFT)
               && (this.facing != Xe.SOUTH || var1 != arN.a.RIGHT)
               && (this.facing != Xe.EAST || var1 != arN.a.DOWN)
               && (this.facing != Xe.WEST || var1 != arN.a.UP)) {
               this.c(new Vector3d(var2.x() - 0.25, var2.y() + 1.25, var2.z() + 1.25), new Vector3d(var2.x(), var2.y() + 1.75, var2.z() + 1.75));
            } else {
               this.c(new Vector3d(var2.x() + 3.0, var2.y() + 1.25, var2.z() + 1.25), new Vector3d(var2.x() + 3.25, var2.y() + 1.75, var2.z() + 1.75));
            }
         } else {
            this.c(new Vector3d(var2.x() + 1.25, var2.y() + 1.25, var2.z() - 0.25), new Vector3d(var2.x() + 1.75, var2.y() + 1.75, var2.z()));
         }
      } else {
         this.c(new Vector3d(var2.x() + 1.25, var2.y() + 1.25, var2.z() + 3.0), new Vector3d(var2.x() + 1.75, var2.y() + 1.75, var2.z() + 3.25));
      }
   }

   private void c(Vector3dc var1, Vector3dc var2) {
      net.badlion.clientcommon.util.W.a(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().boulderSolverIndicatorColor.Ay());
      Vector3d var3 = net.badlion.clientcommon.util.bi.l(db.ja.afe());
      db.iW.aes();
      db.iW.b(var3.negate());
      db.iW.aen();
      db.iW.adZ();
      db.iW.adS();
      db.iW.adX();
      db.iW.n(770, 771, 1, 0);
      GL11.glLineWidth(2.0F);
      this.ja.a(7, Wf.a.POSITION);
      this.ja.A(var2.x(), var1.y(), var2.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var2.z()).endVertex();
      this.ja.A(var1.x(), var2.y(), var2.z()).endVertex();
      this.ja.A(var1.x(), var1.y(), var2.z()).endVertex();
      this.ja.RH();
      this.ja.a(7, Wf.a.POSITION);
      this.ja.A(var1.x(), var1.y(), var1.z()).endVertex();
      this.ja.A(var1.x(), var2.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var1.y(), var1.z()).endVertex();
      this.ja.RH();
      this.ja.a(7, Wf.a.POSITION);
      this.ja.A(var1.x(), var2.y(), var1.z()).endVertex();
      this.ja.A(var1.x(), var2.y(), var2.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var2.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var1.z()).endVertex();
      this.ja.RH();
      this.ja.a(7, Wf.a.POSITION);
      this.ja.A(var1.x(), var1.y(), var2.z()).endVertex();
      this.ja.A(var1.x(), var1.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var1.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var1.y(), var2.z()).endVertex();
      this.ja.RH();
      this.ja.a(7, Wf.a.POSITION);
      this.ja.A(var2.x(), var1.y(), var2.z()).endVertex();
      this.ja.A(var2.x(), var1.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var2.z()).endVertex();
      this.ja.RH();
      this.ja.a(7, Wf.a.POSITION);
      this.ja.A(var1.x(), var1.y(), var1.z()).endVertex();
      this.ja.A(var1.x(), var1.y(), var2.z()).endVertex();
      this.ja.A(var1.x(), var2.y(), var2.z()).endVertex();
      this.ja.A(var1.x(), var2.y(), var1.z()).endVertex();
      this.ja.RH();
      db.iW.aem();
      db.iW.aea();
      db.iW.adT();
      db.iW.adY();
      db.iW.aet();
   }

   private void a(Vector3dc var1, Vector3dc var2, int var3, boolean var4) {
      Vector3d var5 = net.badlion.clientcommon.util.bi.l(db.ja.afe());
      db.iW.aes();
      db.iW.b(var5.negate());
      db.iW.aen();
      db.iW.adS();
      db.iW.aea();
      db.iW.n(770, 771, 1, 0);
      GL11.glLineWidth(var3);
      if (!var4) {
         GL11.glDisable(2929);
         db.iW.dM(false);
      }

      net.badlion.clientcommon.util.W.a(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().boulderSolverIndicatorColor.Ay());
      this.ja.a(3, Wf.a.POSITION);
      this.ja.A(var1.x(), var1.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var2.z()).endVertex();
      this.ja.RH();
      if (!var4) {
         GL11.glEnable(2929);
         db.iW.dM(true);
      }

      db.iW.adZ();
      db.iW.adT();
      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aet();
   }

   private void aZD() {
      switch (this.facing) {
         case NORTH:
            this.bUt = net.badlion.clientcommon.util.bj.b(Character.class, net.badlion.clientcommon.util.bj.c(Character.class, this.bUt, 7), 7);
            break;
         case SOUTH:
            this.bUt = net.badlion.clientcommon.util.bj.a(Character.class, net.badlion.clientcommon.util.bj.c(Character.class, this.bUt, 7), 7);
            break;
         case EAST:
            this.bUt = net.badlion.clientcommon.util.bj.a(Character.class, this.bUt, 7);
            break;
         case WEST:
            this.bUt = net.badlion.clientcommon.util.bj.b(Character.class, this.bUt, 7);
      }
   }

   private Xe a(Yc var1, Xk var2, Xk var3) {
      if (var1.k(var2.M(11, -2, -2)).alW().afN()) {
         return Xe.NORTH;
      } else if (var1.k(var3.M(-11, -2, 2)).alW().afN()) {
         return Xe.SOUTH;
      } else if (var1.k(var2.M(-2, -2, 11)).alW().afN()) {
         return Xe.WEST;
      } else {
         return var1.k(var3.M(2, -2, -11)).alW().afN() ? Xe.EAST : null;
      }
   }

   private void b(Yc var1, Xk var2, Xk var3) {
      int var4 = var3.getX();
      int var5 = var3.getZ();
      switch (this.facing) {
         case NORTH:
            var4 = var2.getX();
            var5 = var2.getZ();
            break;
         case SOUTH:
            var4 = var3.getX();
            var5 = var3.getZ();
            break;
         case EAST:
            var4 = var3.getX();
            var5 = var2.getZ();
            break;
         case WEST:
            var4 = var2.getX();
            var5 = var3.getZ();
      }

      int var6 = var4 - 1;

      for (int var7 = 0; var7 < 7; var7++) {
         int var8 = var5 - 1;

         for (int var9 = 0; var9 < 7; var9++) {
            Xk var10 = this.bKL.T(var6, 66, var8);
            if (var1.k(var10).alW().akq()) {
               this.bUt[var7][var9] = 'X';
            }

            var8 -= 3;
         }

         var6 -= 3;
      }
   }

   public void reset() {
      this.bUt = new Character[7][7];
      this.bUp.clear();
      this.bUs.clear();
      this.bUr = 10;
      this.facing = null;
      this.currentIndex = 0;
      this.bUu = false;
   }

   private int a(Character[][] var1, int var2, List<arN.c> var3) {
      if (var2 > 9) {
         return 10;
      } else {
         String var4 = net.badlion.clientcommon.util.bj.a(var1);
         if (this.bUp.contains(var4)) {
            return 10;
         } else {
            this.bUp.add(var4);
            if (this.b(var1)) {
               return var2;
            } else {
               Character[][] var5 = this.a(var1);
               ArrayList var6 = new ArrayList(var3);
               int var7 = 10;
               int var8 = -1;
               int var9 = -1;
               arN.a var10 = arN.a.UP;

               for (int var11 = 0; var11 < 6; var11++) {
                  for (int var12 = 0; var12 < 7; var12++) {
                     if (var5[var11][var12] != null && var5[var11][var12] == 'X' && this.a(var5, var11, var12)) {
                        for (arN.a var16 : arN.a.values()) {
                           if (this.a(var5, var11, var12, var16)) {
                              int var17 = this.a(this.b(var1, var11, var12, var16), var2 + 1, this.a(var6, new arN.c(var11, var12, var16)));
                              if (var17 < var7) {
                                 var7 = var17;
                                 var8 = var11;
                                 var9 = var12;
                                 var10 = var16;
                              }
                           }
                        }
                     }
                  }
               }

               if (var8 != -1) {
                  var6.add(0, new arN.c(var8, var9, var10));
               }

               if (var7 < this.bUr) {
                  this.bUr = var7;
                  var6.add(var6.remove(0));
                  this.bUs = new ArrayList<>(var6);
               }

               return var7;
            }
         }
      }
   }

   private List<arN.c> a(List<arN.c> var1, arN.c var2) {
      ArrayList var3 = new ArrayList(var1);
      var3.add(var2);
      return var3;
   }

   private boolean a(Character[][] var1, int var2, int var3, arN.a var4) {
      switch (var4) {
         case UP:
            if (var2 > 0
               && var2 < 5
               && (var1[var2 - 1][var3] == null || var1[var2 - 1][var3] != 'X')
               && var1[var2 + 1][var3] != null
               && var1[var2 + 1][var3] == 'O') {
               return true;
            }
            break;
         case DOWN:
            if (var2 > 0
               && var2 < 5
               && var1[var2 - 1][var3] != null
               && var1[var2 - 1][var3] == 'O'
               && (var1[var2 + 1][var3] == null || var1[var2 + 1][var3] != 'X')) {
               return true;
            }
            break;
         case LEFT:
            if (var3 > 0
               && var3 < 6
               && (var1[var2][var3 - 1] == null || var1[var2][var3 - 1] != 'X')
               && var1[var2][var3 + 1] != null
               && var1[var2][var3 + 1] == 'O') {
               return true;
            }
            break;
         case RIGHT:
            if (var3 > 0
               && var3 < 6
               && var1[var2][var3 - 1] != null
               && var1[var2][var3 - 1] == 'O'
               && (var1[var2][var3 + 1] == null || var1[var2][var3 + 1] != 'X')) {
               return true;
            }
      }

      return false;
   }

   private Character[][] b(Character[][] var1, int var2, int var3, arN.a var4) {
      Character[][] var5 = net.badlion.clientcommon.util.bj.a(Character.class, var1, var1.length, var1[0].length);
      switch (var4) {
         case UP:
            var5[var2 - 1][var3] = 'X';
            break;
         case DOWN:
            var5[var2 + 1][var3] = 'X';
            break;
         case LEFT:
            var5[var2][var3 - 1] = 'X';
            break;
         case RIGHT:
            var5[var2][var3 + 1] = 'X';
      }

      var5[var2][var3] = null;
      return var5;
   }

   private boolean a(Character[][] var1, int var2, int var3) {
      return var2 > 0 && var1[var2 - 1][var3] != null && var1[var2 - 1][var3] == 'O'
         || var2 < 5 && var1[var2 + 1][var3] != null && var1[var2 + 1][var3] == 'O'
         || var3 > 0 && var1[var2][var3 - 1] != null && var1[var2][var3 - 1] == 'O'
         || var3 < 6 && var1[var2][var3 + 1] != null && var1[var2][var3 + 1] == 'O';
   }

   private Character[][] b(Character[][] var1, int var2, int var3) {
      if (var2 >= 0 && var2 <= 5 && var3 >= 0 && var3 <= 6) {
         if (var1[var2][var3] == null) {
            var1[var2][var3] = 'O';
            this.b(var1, var2 - 1, var3);
            this.b(var1, var2 + 1, var3);
            this.b(var1, var2, var3 - 1);
            this.b(var1, var2, var3 + 1);
            return var1;
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   private Character[][] a(Character[][] var1) {
      Character[][] var2 = net.badlion.clientcommon.util.bj.a(Character.class, var1, var1.length, var1[0].length);

      for (int var3 = 0; var3 < var1[0].length; var3++) {
         if (var2[5][var3] == null) {
            var2 = this.b(var2, 5, var3);
         }
      }

      return var2;
   }

   private boolean b(Character[][] var1) {
      Character[][] var2 = this.a(net.badlion.clientcommon.util.bj.a(Character.class, var1, var1.length, var1[0].length));

      for (int var3 = 0; var3 < var1[0].length; var3++) {
         if (var2[0][var3] != null && var2[0][var3] == 'O') {
            return true;
         }
      }

      return false;
   }

   public void C(Xk var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 != null) {
         boolean var3 = false;
         if (ais.bhD.aJA().isPresent()) {
            alw var4 = ais.bhD.aJA().get();
            if (var4.aKV() != null) {
               alH var5 = var4.aKV().aLk();
               if (var5 != null && (Objects.equals(var5.aLL(), "Boulder") || Objects.equals(var5.aLL(), "Boxes-Room"))) {
                  var3 = true;
               }
            }
         }

         if (var3 && var1 != null && var2.k(var1) != null && (this.bUu || var2.k(var1).alW().akD().a(bKz))) {
            this.currentIndex++;
         }
      }
   }

   private static enum a {
      UP,
      DOWN,
      LEFT,
      RIGHT;
   }

   @aBN
   private class b {
      public arN.c[] pathElements;
      public int[][] pattern = (int[][])null;

      public b(arN.c[] var2, int[][] var3) {
         this.pathElements = var2;
         this.pattern = var3;
      }
   }

   @aBN
   private class c {
      public final int row;
      public final int column;
      public final arN.a direction;

      public c(int var2, int var3, arN.a var4) {
         this.row = var2;
         this.column = var3;
         this.direction = var4;
      }
   }
}
