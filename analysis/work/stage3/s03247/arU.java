package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class arU extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(arU.class);
   private static Yc bVh;
   private static Vector3i bVi;
   private static Set<Vector3i> bVj;
   private static Set<Vector3i> bVk;
   private static Set<Vector3i> bVl;

   public arU() {
      super("TeleportPadSolver", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT && asw.isInDungeon()) {
         this.aZN();
         this.aZM();
      }
   }

   private void aZM() {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      if (var1 != null && var2 != null && bVi != null) {
         int var3 = XG.w(var1.lO());
         byte var4 = 69;
         int var5 = XG.w(var1.lQ());
         XX var6 = var2.k(db.minecraft.Vr().T(var3, var4, var5));
         if (var6.alW().akL()) {
            bVk.add(new Vector3i(var3, var4, var5));
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = this.getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableTeleportPadSolver.isTrue();
   }

   private void aZN() {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      if (var2 != null && var1 != null) {
         if (bVh != null && bVh != var2) {
            bVh = null;
            bVi = null;
            bVj = null;
            bVk = null;
            bVl = null;
         }

         if (bVi == null) {
            int var3 = XG.w(var1.lO());
            int var4 = XG.w(var1.lQ());
            boolean var5 = false;
            int var6 = 0;
            byte var7 = 69;
            HashSet var8 = new HashSet();

            for (int var9 = -5; var9 < 5; var9++) {
               for (int var10 = -5; var10 < 5; var10++) {
                  XX var11 = var2.k(db.minecraft.Vr().T(var3 + var9, var7, var4 + var10));
                  if (var11.alW().akL()) {
                     var8.add(new Vector3i(var3 + var9, var7, var4 + var10));
                     if (++var6 >= 2) {
                        var5 = true;
                        break;
                     }
                  }
               }
            }

            if (var5) {
               HashSet var17 = new HashSet();

               for (Vector3i var20 : new ArrayList(var8)) {
                  this.a(var2, var17, var20);
               }

               int var19 = var17.size();
               if (var19 >= 25) {
                  bVh = var2;
                  bVj = var17;
                  bVk = new HashSet<>();
                  bVl = new HashSet<>(var17);
                  long var21 = 0L;
                  long var13 = 0L;

                  for (Vector3i var16 : var17) {
                     var21 += var16.x;
                     var13 += var16.z;
                  }

                  bVi = new Vector3i((int)(var21 / var19), var7, (int)(var13 / var19));
                  LOGGER.info("[SBA Dungeons] Found " + bVj.size() + " teleport pad locations");
               }
            }
         }
      }
   }

   private void a(Yc var1, Set<Vector3i> var2, Vector3i var3) {
      this.a(var1, var2, var3.x - 2, var3.y, var3.z);
      this.a(var1, var2, var3.x + 2, var3.y, var3.z);
      this.a(var1, var2, var3.x, var3.y, var3.z - 2);
      this.a(var1, var2, var3.x, var3.y, var3.z + 2);
      this.a(var1, var2, var3.x - 6, var3.y, var3.z);
      this.a(var1, var2, var3.x + 6, var3.y, var3.z);
      this.a(var1, var2, var3.x, var3.y, var3.z - 6);
      this.a(var1, var2, var3.x, var3.y, var3.z + 6);
   }

   private void a(Yc var1, Set<Vector3i> var2, int var3, int var4, int var5) {
      XX var6 = var1.k(db.minecraft.Vr().T(var3, var4, var5));
      if (var6.alW().akL()) {
         XX var7 = var1.k(db.minecraft.Vr().T(var3 + 1, var4, var5 + 1));
         XX var8 = var1.k(db.minecraft.Vr().T(var3 + 1, var4, var5 - 1));
         XX var9 = var1.k(db.minecraft.Vr().T(var3 - 1, var4, var5 + 1));
         XX var10 = var1.k(db.minecraft.Vr().T(var3 - 1, var4, var5 - 1));
         Vector3i var11;
         if (var7.alW().akX()) {
            var11 = new Vector3i(var3 + 1, var4, var5 + 1);
         } else if (var8.alW().akX()) {
            var11 = new Vector3i(var3 + 1, var4, var5 - 1);
         } else if (var9.alW().akX()) {
            var11 = new Vector3i(var3 - 1, var4, var5 + 1);
         } else {
            if (!var10.alW().akX()) {
               return;
            }

            var11 = new Vector3i(var3 - 1, var4, var5 - 1);
         }

         if (var2.add(var11)) {
            this.a(var1, var2, new Vector3i(var3, var4, var5));
         }
      }
   }

   public void cM(float var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null && bVi != null) {
         if (bVi.distanceSquared(XG.w(var2.lO()), XG.w(var2.lP()), XG.w(var2.lQ())) <= 900L) {
            Vector3i var3 = bVl.size() == 1 ? bVl.iterator().next() : null;
            db.iW.aen();
            db.iW.adT();
            db.iW.adZ();
            db.iW.n(770, 771, 1, 0);
            ais var4 = this.getActiveModProfile().getSkyblockAddons();
            Wf var5 = db.ja;

            for (Vector3i var7 : bVk) {
               net.badlion.clientcommon.util.ci.a(var7, var4.teleportPadSolverOutlineColor, 2.0F, false, true, var1);
            }

            if (var3 != null) {
               Vector3i var8 = al(var3.x(), 69, var3.z());
               if (var8 != null) {
                  net.badlion.clientcommon.util.ci.a(var8, var4.teleportPadSolverCorrectColor, true, false, var1);
               }
            }

            GL11.glLineWidth(1.0F);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.aea();
            db.iW.adT();
            db.iW.aem();
         }
      }
   }

   public void aZO() {
      if (this.isEnabled() && asw.isInDungeon()) {
         UP var1 = db.minecraft.UP();
         if (var1 != null && bVi != null) {
            int var2 = XG.w(var1.lO());
            byte var3 = 69;
            int var4 = XG.w(var1.lQ());
            boolean var5 = false;

            for (Vector3i var7 : bVj) {
               if (var7.distanceSquared(var2, var3, var4) == 0L) {
                  var5 = true;
                  Vector3i var8 = al(var7.x(), 69, var7.z());
                  if (var8 != null) {
                     bVk.add(var8);
                  }
                  break;
               }
            }

            if (var5) {
               if (bVl.size() != 1) {
                  if (var1.lP() == 69.5
                     && Math.abs(var1.lO() % 1.0) == 0.5
                     && Math.abs(var1.lQ() % 1.0) == 0.5
                     && bVi.distanceSquared(XG.w(var1.lO()), XG.w(var1.lP()), XG.w(var1.lQ())) <= 900L) {
                     Vector3dc var15 = var1.WJ();
                     Vector3d var16 = var15.sub(0.0, var15.y(), 0.0, new Vector3d());
                     Vector3d var17 = var16.normalize(0.2, new Vector3d());
                     double var18 = var1.lO() + var17.x() * 5.0;
                     double var9 = var1.lQ() + var17.z() * 5.0;
                     HashSet var11 = new HashSet();

                     for (int var12 = 0; var12 < 150; var12++) {
                        var18 += var17.x();
                        var9 += var17.z();

                        for (Vector3i var14 : bVl) {
                           if (var14.distanceSquared(XG.w(var18), var3, XG.w(var9)) == 0L) {
                              var11.add(var14);
                           }
                        }
                     }

                     if (var11.isEmpty()) {
                        bVl = new HashSet<>(bVj);
                     } else {
                        bVl = var11;
                     }
                  }
               }
            }
         }
      }
   }

   private static Vector3i al(int var0, int var1, int var2) {
      Yc var3 = db.minecraft.kA();
      XX var4 = var3.k(db.minecraft.Vr().T(var0 + 1, var1, var2 + 1));
      XX var5 = var3.k(db.minecraft.Vr().T(var0 + 1, var1, var2 - 1));
      XX var6 = var3.k(db.minecraft.Vr().T(var0 - 1, var1, var2 + 1));
      XX var7 = var3.k(db.minecraft.Vr().T(var0 - 1, var1, var2 - 1));
      if (var4.alW().akL()) {
         return new Vector3i(var0 + 1, var1, var2 + 1);
      } else if (var5.alW().akL()) {
         return new Vector3i(var0 + 1, var1, var2 - 1);
      } else if (var6.alW().akL()) {
         return new Vector3i(var0 - 1, var1, var2 + 1);
      } else {
         return var7.alW().akL() ? new Vector3i(var0 - 1, var1, var2 - 1) : null;
      }
   }
}
