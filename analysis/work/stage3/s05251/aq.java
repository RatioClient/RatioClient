package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.UZ;
import net.badlion.a.Va;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vt;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XH;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Ye;
import net.badlion.a.Ys;
import net.badlion.a.aCN;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fd;
import net.badlion.a.fo;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class aq extends Ys {
   private static final Ve bKy = db.minecraft.UW().b(UX.SEA_LANTERN).kC();
   private static final Ve bKz = db.minecraft.UW().b(UX.STONE_BUTTON).kC();
   private static final Ve bKA = db.minecraft.UW().b(Vl.ARROW).kC();
   private static final int bKB = 111;
   private static final int bKC = 120;
   private static final int bKD = 92;
   private static final int bKE = 4;
   private static final int bKF = 4;
   private static final int bKG = 64;
   private static final int bKH = 126;
   private static final int bKI = 50;
   private static final int bKJ = 6;
   private static final int bKK = 6;
   private static final aCN bro = new aCN(-1711341568);
   private final transient Object lock = new Object();
   private final transient Ye bKL;
   private final transient Map<Vector2i, aq.a> bKM = new HashMap<>();
   private transient int[][] bKN = new int[5][5];
   private final transient List<Xk> bKO = new ArrayList<>();
   private transient short bKP = 0;
   private transient aq.c bKQ = aq.c.NONE;
   private final transient HashSet<Xk> bKR = new HashSet<>();
   private transient int[] bKS;
   private transient int currentIndex = 1;
   private transient aq.d bKT = aq.d.NONE;
   private transient aq.d bKU = aq.d.NONE;
   private transient String bKV;
   private transient long tick = 0L;
   private transient boolean bKW = false;
   private transient Yc qA;
   private transient Xk bKX;
   private transient Xk bKY;

   public aq() {
      super("Terminal Solvers", "", true);
      this.setShowInModslist(false);
      this.bKL = db.minecraft.Vr();
      if (this.bKL != null) {
         this.bKX = this.bKL.T(-2, 120, 75);
         this.bKY = this.bKL.T(-2, 124, 79);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableTerminalSolver.isTrue() && asw.isInDungeon();
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fo) {
         fo var2 = (fo)var1;
         if (var2.kw().lb()) {
            this.bKN = new int[5][5];
            this.bKS = null;
            this.bKT = aq.d.NONE;
            this.bKW = false;
            this.bKP = 0;
            this.bKQ = aq.c.NONE;
            this.bKO.clear();
            this.bKR.clear();
            this.bKM.clear();
            this.currentIndex = 1;
         }

         if (var2.kw().Xa() && this.bKT == aq.d.ARROWS) {
            this.bKT = aq.d.NONE;
            this.bKM.clear();
         }
      }

      if (this.isEnabled() && asw.isInDungeon()) {
         if (var1 instanceof fT) {
            this.aUO();
         }

         if (var1 instanceof fd) {
            this.aUL();
         }

         if (var1 instanceof net.badlion.a.fb) {
            this.aUM();
         }

         if (var1 instanceof fY && this.bKT == aq.d.ARROWS) {
            float var3 = db.minecraft.UR().ake();
            this.cM(var3);
         }

         if (var1 instanceof eL) {
            eL var4 = (eL)var1;
            this.e(var4.kz(), var4.kx());
         }

         super.onEvent(var1);
      }
   }

   public boolean aUK() {
      switch (this.bKT) {
         case CORRECT_PANES:
         case TIMING:
            return true;
         default:
            return aiP.getSkyblockAddons().terminalSolvers.aUK();
      }
   }

   private void aUL() {
      synchronized (this.lock) {
         this.aUN();
      }
   }

   private void aUM() {
      if (this.bKT == aq.d.CORRECT_PANES || this.bKT == aq.d.TIMING) {
         this.bKU = this.bKT;
         this.bKT = aq.d.NONE;
      }
   }

   private void aUN() {
      synchronized (this.lock) {
         UP var2 = db.minecraft.UP();
         if (var2 != null) {
            Va var3 = var2.Zb();
            if (var3 instanceof UZ) {
               UZ var4 = (UZ)var3;
               String var5 = WY.getTextWithoutFormattingCodes(var4.ZQ());
               if (var5 != null && !var5.isEmpty()) {
                  aq.d var6;
                  if (var5.equals("Correct all the panes!")) {
                     var6 = aq.d.CORRECT_PANES;
                  } else if (var5.equals("Click the button on time!")) {
                     var6 = aq.d.TIMING;
                  } else {
                     var6 = aq.d.NONE;
                  }

                  if (this.bKV != null) {
                     if (var6 != aq.d.NONE && (this.bKT == aq.d.ARROWS || this.bKT == aq.d.SIMON_SAYS)) {
                        this.bKU = aq.d.NONE;
                     }

                     if (var6 != aq.d.NONE && var6 != this.bKU) {
                        this.bKT = var6;
                     } else if (var6 == this.bKU && !this.bKV.equals(var5)) {
                        this.bKT = var6;
                     } else if (this.bKV.equals(var5)) {
                        this.bKT = var6;
                     }
                  }

                  this.bKV = var5;
               }
            }
         }
      }
   }

   private void aUO() {
      if (++this.tick % 5L == 0L && this.bKL != null) {
         if (this.bKX == null) {
            this.bKX = this.bKL.T(-2, 120, 75);
            this.bKY = this.bKL.T(-2, 124, 79);
         }

         db.jp.l(() -> {
            synchronized (this.lock) {
               if (this.bKT == aq.d.ARROWS && db.minecraft.UP().b(this.bKY) > 100.0) {
                  this.bKT = aq.d.NONE;
               }

               if (this.bKT == aq.d.SIMON_SAYS && db.minecraft.UP().b(this.bKY) < 100.0) {
                  this.bKT = aq.d.NONE;
               }

               if (this.bKT == aq.d.NONE) {
                  this.aUP();
               }
            }
         });
      }
   }

   public void cM(float var1) {
      if (!this.bKR.isEmpty()) {
         this.dj(var1);
      }

      if (this.bKT == aq.d.ARROWS) {
         this.aUQ();
      } else if (this.bKQ == aq.c.PLAYER_PHASE && this.bKO.size() > this.bKP) {
         for (int var2 = this.bKP; var2 < this.bKO.size(); var2++) {
            Xk var3 = this.bKO.get(var2);
            this.a(var3, var2 - this.bKP);
         }
      }
   }

   private void dj(float var1) {
      for (Xk var3 : this.bKR) {
         XX var4 = this.qA.k(var3);
         if (var4 != null && !var4.alW().akU() && !var4.akK()) {
            ci.a(var3, bro, true, true, var1);
         }
      }
   }

   private void aUP() {
      this.qA = db.minecraft.kA();
      UP var1 = db.minecraft.UP();
      if (this.qA != null && var1 != null) {
         if (var1.b(this.bKY) <= 100.0) {
            if (this.bKM.size() < 25) {
               List var2 = this.qA.e(this.bKY.getX(), this.bKY.getY() + 1, this.bKY.getZ() + 1, this.bKX.getX() + 1, this.bKX.getY(), this.bKX.getZ());
               ArrayList var3 = new ArrayList();
               ArrayList var4 = new ArrayList();
               Iterator var5 = XH.b(this.bKX, this.bKY).iterator();
               int var6 = 0;

               while (var5.hasNext()) {
                  int var8 = var6 % 5;
                  int var9 = var6 / 5;
                  Vector2i var10 = new Vector2i(var8, var9);
                  XH var7 = (XH)var5.next();
                  UI var11 = null;

                  for (UI var13 : var2) {
                     if (var13.Xa()
                        && var7.getX() == (int)Math.floor(var13.lO())
                        && var7.getY() == (int)Math.floor(var13.lP())
                        && var7.getZ() == (int)Math.floor(var13.lQ())) {
                        var11 = var13;
                        break;
                     }
                  }

                  aq.b var33 = aq.b.NONE;
                  if (var11 != null) {
                     var33 = this.a(this.qA, var11, var7);
                     if (var33 == null) {
                        continue;
                     }

                     aq.a var36 = new aq.a(var11, var7.P(-1, 0, 0), var33, var10);
                     if (var33 != null) {
                        switch (var33) {
                           case RED_WOOL:
                              var4.add(var36);
                              break;
                           case GREEN_WOOL:
                              var3.add(var36);
                        }
                     }
                  }

                  this.bKM.put(var10, new aq.a(var11, var7.P(-1, 0, 0), var33, var10));
                  this.bKN[var8][var9] = var11 != null ? 1 : 0;
                  var6++;
               }

               LinkedList var26 = new LinkedList();
               ArrayList var27 = new ArrayList();

               for (aq.a var30 : var3) {
                  for (aq.a var37 : var4) {
                     Vector2i[][] var14 = new Vector2i[5][5];
                     var26.addLast(var30.bLe);
                     var14[var30.bLe.x][var30.bLe.y] = var30.bLe;

                     while (!var26.isEmpty()) {
                        Vector2i var15 = (Vector2i)var26.poll();

                        for (Xe var19 : Xe.values()) {
                           Vector2i var20 = null;
                           if (!var19.equals(Xe.NORTH) && !var19.equals(Xe.SOUTH)) {
                              Vector3i var21 = var19.getVector();
                              int var22 = var15.x + var21.x() >= 0
                                    && var15.x + var21.x() < 5
                                    && var15.y + var21.y() >= 0
                                    && var15.y + var21.y() < 5
                                    && this.bKN[var15.x + var21.x()][var15.y + var21.y()] != 0
                                 ? 1
                                 : 0;
                              if (var14[var15.x + var22 * var21.x()][var15.y + var22 * var21.y()] == null) {
                                 var20 = new Vector2i(var15.x + var22 * var21.x(), var15.y + var22 * var21.y());
                              }

                              if (var20 != null) {
                                 var26.addLast(var20);
                                 var14[var20.x][var20.y] = new Vector2i(var15.x, var15.y);
                                 if (var37.bLe.equals(var20)) {
                                    ArrayList var23 = new ArrayList();
                                    Vector2i var24 = var15;
                                    var23.add(var20);
                                    var23.add(var15);

                                    while (!var24.equals(var30.bLe)) {
                                       var24 = var14[var24.x][var24.y];
                                       var23.add(var24);
                                    }

                                    var27.add(var23);
                                    var26.clear();
                                    break;
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               ArrayList var29 = new ArrayList();
               if (this.bKN[0][4] == 1 && this.bKN[1][0] == 1 && this.bKN[2][4] == 1 && this.bKN[3][0] == 1 && this.bKN[4][4] == 1) {
                  for (int var31 = 0; var31 < var27.size(); var31++) {
                     if (((List)var27.get(var31)).size() == 8) {
                        var29.add(var31);
                     }
                  }
               }

               if (!var27.isEmpty()) {
                  for (int var32 = 0; var32 < var27.size(); var32++) {
                     if (!var29.contains(var32)) {
                        List var35 = (List)var27.get(var32);

                        for (int var38 = 0; var38 < var35.size() - 1; var38++) {
                           Vector2i var39 = (Vector2i)var35.get(var38);
                           Vector2i var40 = (Vector2i)var35.get(var38 + 1);
                           int var41 = var39.x - var40.x;
                           int var42 = var39.y - var40.y;

                           for (Xe var46 : Xe.values()) {
                              if (!var46.equals(Xe.NORTH) && !var46.equals(Xe.SOUTH)) {
                                 int var47 = var46.getVector().x();
                                 int var48 = var46.getVector().y();
                                 if (var41 == var47 && var42 == var48) {
                                    byte var49 = 0;
                                    switch (var46) {
                                       case EAST:
                                          var49 = 3;
                                          break;
                                       case WEST:
                                          var49 = 7;
                                          break;
                                       case DOWN:
                                          var49 = 5;
                                          break;
                                       case UP:
                                          var49 = 1;
                                    }

                                    aq.a var25 = this.bKM.get(var39);
                                    if (var25 != null) {
                                       var25.bLf = var49;
                                    }
                                    break;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               this.bKT = aq.d.ARROWS;
            }
         }

         if (XG.d(var1.lO(), var1.lP(), var1.lQ(), 111.0, 120.0, 92.0) <= 225.0) {
            this.bKT = aq.d.SIMON_SAYS;
         }
      }
   }

   private void aUQ() {
      for (aq.a var2 : this.bKM.values()) {
         if (var2.bLd.equals(aq.b.ARROW_FALSE) && var2.bLc != null) {
            int var3 = var2.aUS();
            if (var3 > 0) {
               this.a(var2.bLc, -1);
               this.a(new Vector3d(var2.bLc.getX(), var2.bLc.getY(), var2.bLc.getZ()), String.valueOf(var3));
            }
         }
      }
   }

   public boolean S(UI var1) {
      if (this.bKT == aq.d.ARROWS && !aiP.getSkyblockAddons().terminalSolverArrowPuzzleCancelMisclicks.isFalse() && var1.Xa() && (!ais.bhn.aGB() || !aP.bBE())) {
         int var2 = (int)(Math.floor(var1.lO()) - this.bKX.getX());
         int var3 = (int)(Math.floor(var1.lP()) - this.bKX.getY());
         int var4 = (int)(Math.floor(var1.lQ()) - this.bKX.getZ());
         if (var2 != 0) {
            return false;
         } else {
            Vector2i var5 = new Vector2i(var3, var4);
            aq.a var6 = this.bKM.get(var5);
            return var6 == null ? false : var6.aUT();
         }
      } else {
         return false;
      }
   }

   public void e(XX var1, Xk var2) {
      if (var2.getY() >= 120 && var2.getY() < 124 && var2.getZ() >= 92 && var2.getZ() < 96) {
         if (var2.getX() == 111) {
            if (var1.alW().akD().a(bKy) && !this.bKO.contains(var2)) {
               this.bKO.add(var2);
            }
         } else if (var2.getX() == 110) {
            if (var1.alW().akK()) {
               this.bKQ = aq.c.SIMON_PHASE;
               this.bKP = 0;
            } else if (var1.alW().akD().a(bKz)) {
               this.bKQ = aq.c.PLAYER_PHASE;
            }
         }
      }

      if (var2.getY() >= 126 && var2.getY() < 132 && var2.getX() >= 64 && var2.getX() < 70 && var2.getZ() == 50 && this.qA.k(var2).alW().akU()) {
         if (this.bKR.contains(var2)) {
            this.bKR.clear();
         }

         this.bKR.add(var2);
      }
   }

   public void C(Xk var1) {
      if (this.qA != null
         && var1 != null
         && this.qA.k(var1) != null
         && bKz.a(this.qA.k(var1).alW().akD())
         && var1.getX() == 110
         && var1.getY() == 121
         && var1.getZ() == 91) {
         this.bKP = 0;
         this.bKO.clear();
      } else {
         if (this.bKQ == aq.c.PLAYER_PHASE && this.qA != null && var1 != null && this.qA.k(var1) != null && bKz.a(this.qA.k(var1).alW().akD())) {
            if (this.bKP >= this.bKO.size()) {
               return;
            }

            Xk var2 = this.bKO.get(this.bKP);
            Xk var3 = var1.M(1, 0, 0);
            if (var3.getX() == var2.getX() && var3.getY() == var2.getY() && var3.getZ() == var2.getZ()) {
               this.bKP++;
            }
         }
      }
   }

   public void gt(int var1) {
      synchronized (this.lock) {
         if (!this.bKW && this.bKS != null && var1 == this.bKS[this.currentIndex] && this.currentIndex > this.bKS.length - 1) {
            this.bKW = true;
         }
      }
   }

   private void a(Vector3d var1, String var2) {
      db.iW.aes();
      Vector3d var3 = bi.l(db.ja.afe());
      db.iW.b(var3.negate());
      db.iW.z(var1.x + 1.0, var1.y + 0.6, var1.z + 0.5);
      db.iW.adX();
      if (!db.getInstance().fr().is1_17AndUp()) {
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      }

      float var4 = 1.6F;
      float var5 = var4 * 0.016666668F;
      Vw var6 = db.minecraft.getRenderManager();
      Vt var7 = db.minecraft.UO();
      float var8 = -var6.getPlayerViewY();
      float var9 = var6.getPlayerViewX();
      int var10 = db.minecraft.UO().cq(var2) / 2;
      db.iW.A(var8, 0.0F, 1.0F, 0.0F);
      db.iW.A(var9, 1.0F, 0.0F, 0.0F);
      db.iW.r(-var5, -var5, -var5);
      db.iW.adZ();
      db.iW.adW();
      db.iW.n(770, 771, 1, 0);
      var7.a(var2, -var10, 0, db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().terminalSolverArrowPuzzleTextColor, false, true);
      db.iW.aea();
      db.iW.adY();
      db.iW.aet();
   }

   private void a(Xk var1, int var2) {
      Vector3d var3 = bi.l(db.ja.afe());
      db.iW.aes();
      db.iW.b(var3.negate());
      db.iW.aen();
      db.iW.adZ();
      db.iW.adS();
      db.iW.n(770, 771, 1, 0);
      Vector3d var4 = new Vector3d(var1.getX(), var1.getY() + 0.25, var1.getZ());
      Vector3d var5 = new Vector3d(var1.getX(), var1.getY() + 0.75, var1.getZ());
      if (this.bKT == aq.d.ARROWS) {
         var4.add(1.25, 0.0, 0.75);
         var5.add(1.0, 0.0, 0.25);
      } else {
         var4.add(0.0, 0.0, 0.75);
         var5.add(-0.25, 0.0, 0.25);
      }

      switch (var2) {
         case -1:
            net.badlion.clientcommon.util.W.a(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().terminalSolverIndicatorColor.Ay());
            break;
         case 0:
            net.badlion.clientcommon.util.W.bindHexColorRGBA(-1727987968);
            break;
         case 1:
            net.badlion.clientcommon.util.W.bindHexColorRGBA(1728052992);
            break;
         default:
            net.badlion.clientcommon.util.W.bindHexColorRGBA(872349696);
      }

      this.c(var4, var5);
      db.iW.aem();
      db.iW.aea();
      db.iW.adT();
      db.iW.aet();
   }

   private void c(Vector3dc var1, Vector3dc var2) {
      Wf var3 = db.ja;
      var3.a(7, Wf.a.POSITION);
      var3.A(var2.x(), var1.y(), var2.z()).endVertex();
      var3.A(var2.x(), var2.y(), var2.z()).endVertex();
      var3.A(var1.x(), var2.y(), var2.z()).endVertex();
      var3.A(var1.x(), var1.y(), var2.z()).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x(), var1.y(), var1.z()).endVertex();
      var3.A(var1.x(), var2.y(), var1.z()).endVertex();
      var3.A(var2.x(), var2.y(), var1.z()).endVertex();
      var3.A(var2.x(), var1.y(), var1.z()).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x(), var2.y(), var1.z()).endVertex();
      var3.A(var1.x(), var2.y(), var2.z()).endVertex();
      var3.A(var2.x(), var2.y(), var2.z()).endVertex();
      var3.A(var2.x(), var2.y(), var1.z()).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x(), var1.y(), var2.z()).endVertex();
      var3.A(var1.x(), var1.y(), var1.z()).endVertex();
      var3.A(var2.x(), var1.y(), var1.z()).endVertex();
      var3.A(var2.x(), var1.y(), var2.z()).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var2.x(), var1.y(), var2.z()).endVertex();
      var3.A(var2.x(), var1.y(), var1.z()).endVertex();
      var3.A(var2.x(), var2.y(), var1.z()).endVertex();
      var3.A(var2.x(), var2.y(), var2.z()).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x(), var1.y(), var1.z()).endVertex();
      var3.A(var1.x(), var1.y(), var2.z()).endVertex();
      var3.A(var1.x(), var2.y(), var2.z()).endVertex();
      var3.A(var1.x(), var2.y(), var1.z()).endVertex();
      var3.RH();
   }

   private aq.b a(Yc var1, UI var2, Xk var3) {
      Vg var4 = var2.Xb();
      if (bKA.a(var4.kC())) {
         switch (var2.Xc()) {
            case EAST:
               var3 = var3.M(-1, 0, 0);
               break;
            case WEST:
               var3 = var3.M(1, 0, 0);
            case DOWN:
            case UP:
            default:
               break;
            case NORTH:
               var3 = var3.M(0, 0, 1);
               break;
            case SOUTH:
               var3 = var3.M(0, 0, -1);
         }

         return var1.k(var3).alW().akD().a(bKy) ? aq.b.ARROW_TRUE : aq.b.ARROW_FALSE;
      } else if (var4.aaI() == 14) {
         return aq.b.GREEN_WOOL;
      } else {
         return var4.aaI() == 5 ? aq.b.RED_WOOL : null;
      }
   }

   private static class a {
      public final UI bLb;
      public final Xk bLc;
      public final aq.b bLd;
      public final Vector2i bLe;
      public int bLf;
      public int bLg;
      public long bLh;

      public a(UI var1, Xk var2, aq.b var3, Vector2i var4) {
         this.bLb = var1;
         this.bLc = var2;
         this.bLd = var3;
         this.bLe = var4;
      }

      public int aUS() {
         if (this.bLb == null) {
            return -1;
         } else {
            int var1 = this.bLf - this.aUU();
            if (var1 < 0) {
               var1 += 8;
            }

            return var1;
         }
      }

      public boolean aUT() {
         if (this.bLb == null) {
            return false;
         } else if (this.aUS() == 0) {
            return true;
         } else {
            this.bLg = (this.aUU() + 1) % 8;
            this.bLh = System.currentTimeMillis();
            return false;
         }
      }

      private int aUU() {
         return System.currentTimeMillis() - this.bLh < 500L ? this.bLg : this.bLb.Xd();
      }
   }

   private static enum b {
      RED_WOOL,
      GREEN_WOOL,
      ARROW_TRUE,
      ARROW_FALSE,
      NONE;
   }

   private static enum c {
      PLAYER_PHASE,
      SIMON_PHASE,
      NONE;
   }

   public static enum d {
      SIMON_SAYS,
      ARROWS,
      CORRECT_PANES,
      TIMING,
      NONE;
   }
}
