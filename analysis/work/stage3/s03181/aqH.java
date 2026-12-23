package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import org.joml.Vector3d;

public class aqH extends aiP {
   private static final long bPD = 3750L;
   private static final long bPE = 1850L;
   private final ArrayList<aqH.a> bPF = new ArrayList<>();
   private int bPG = -1;
   private int bPH = -1;
   private int bBu = -1;
   private int bPI = -1;

   @aiG
   private void e(fT var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         int var3 = this.gD((int)var2.lO());
         int var4 = this.gD((int)var2.lQ());
         if (var4 != this.bPI || var3 != this.bBu) {
            this.bPI = var4;
            this.bBu = var3;
            this.bPF.clear();
            this.bPG = -1;
            this.bPH = -1;

            for (UI var6 : db.minecraft.kA().getEntities()) {
               if (this.bPG == -1 && var6 instanceof UO) {
                  UO var7 = (UO)var6;
                  if (var6.WL() && this.b(var7)) {
                     this.a(var7);
                  }
               }
            }
         }

         for (aqH.a var9 : this.bPF) {
            var9.tick();
         }
      }
   }

   @aiG
   private void c(fY var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!var2.enableBloodCampAssist.isFalse()) {
         float var3 = db.minecraft.UR().ake();

         for (aqH.a var5 : this.bPF) {
            var5.cM(var3);
         }
      }
   }

   @aiG
   private void b(fo var1) {
      if (var1.lb()) {
         this.bPF.clear();
         this.bPG = -1;
         this.bPH = -1;
      }
   }

   private void a(UO var1) {
      if (this.bPG != -1) {
         if (var1.cI(4).kC().aad()) {
            int var6 = this.gD((int)var1.lO());
            int var8 = this.gD((int)var1.lQ());
            if (var6 == this.bPG && var8 == this.bPH) {
               for (aqH.a var9 : this.bPF) {
                  if (var9.equals(var1)) {
                     return;
                  }
               }

               this.bPF.add(new aqH.a(var1));
            }
         }
      } else {
         String var2 = asA.aj(var1.cI(4));
         if (var2 != null && var2.equals(db.minecraft.UP().getName())) {
            this.bPG = this.gD((int)var1.lO());
            this.bPH = this.gD((int)var1.lQ());
            this.bPF.clear();

            for (UI var4 : db.minecraft.kA().getEntities()) {
               if (var4 instanceof UO) {
                  UO var5 = (UO)var4;
                  if (var4.WL() && this.b(var5)) {
                     this.a(var5);
                  }
               }
            }
         }
      }
   }

   private boolean b(UO var1) {
      return !var1.WM()
         && var1.cI(4) != null
         && !var1.cI(4).isEmpty()
         && var1.lP() > 71.0
         && XG.F(var1.lO(), var1.Xu(), 0.001)
         && XG.F(var1.lP(), var1.Xv(), 0.001)
         && XG.F(var1.lQ(), var1.Xw(), 0.001);
   }

   private int gD(int var1) {
      return (int)Math.floor((var1 + 8) / 32) * 32 - 8;
   }

   private static class a {
      private final UI qw;
      private final Vector3d bPJ;
      private Vector3d bPK;
      private Vector3d bPL;
      private boolean bPM = false;
      private long bPN = -1L;
      private long bPO = 0L;
      private long bPP = 0L;

      public a(UI var1) {
         this.qw = var1;
         this.bPJ = this.aXe();
         this.bPK = this.aXe();
         this.bPL = this.aXe();
      }

      public void tick() {
         if (!this.qw.isDead()) {
            Vector3d var1 = this.aXe();
            if (this.bPN == -1L && this.bPJ.distanceSquared(var1) > 0.2) {
               this.bPN = System.currentTimeMillis();
            }

            if (this.bPN != -1L) {
               long var2 = System.currentTimeMillis() - this.bPN;
               Vector3d var4 = var1.sub(this.bPJ, new Vector3d()).div(var2);
               long var5 = 3750L;
               double var7 = var4.lengthSquared();
               if (var7 > 3.0E-5) {
                  var5 = 1850L;
               }

               this.bPL = this.bPK;
               this.bPK = this.bPJ.add(var4.mul(var5), new Vector3d());
               if (this.bPL == null) {
                  this.bPL = this.bPK;
               }

               int var9 = net.badlion.clientcommon.mods.render.cJ.bgo() + 50;
               long var10 = var5 - var2;
               if (var10 < var9) {
                  this.bPM = true;
                  this.bPO = 0L;
               } else {
                  this.bPO = var10 - var9;
               }
            }
         }
      }

      private Vector3d aXe() {
         return new Vector3d(this.qw.lO(), this.qw.lP() + 1.2, this.qw.lQ());
      }

      public void cM(float var1) {
         if (this.bPN != -1L) {
            if (this.qw.isDead()) {
               if (this.bPP == 0L) {
                  this.bPP = System.currentTimeMillis();
               }

               if (System.currentTimeMillis() - this.bPP > 500L) {
                  return;
               }
            }

            Vector3d var2 = this.dk(var1);
            Vector3d var3 = this.aXe();
            ais var4 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            String var5 = String.format("%.2f", this.bPO / 1000.0);
            net.badlion.clientcommon.util.ci.a(var2.get(0), var2.get(1) + 1.2, var2.get(2), var5, false, true, true, false, var1);
            if (var4.bloodCampAssistShowLine.isTrue()) {
               net.badlion.clientcommon.util.ci.a(var3, var2, new aCN(-65536), 1.0F, true, var1);
            }

            if (this.bPM) {
               net.badlion.clientcommon.util.ci.a(var2.get(0) - 0.5, var2.get(1), var2.get(2) - 0.5, 1.0, 1.0, 1.0, new aCN(-16776961), false, true, var1);
            } else {
               net.badlion.clientcommon.util.ci.a(var2.get(0) - 0.5, var2.get(1), var2.get(2) - 0.5, 1.0, 1.0, 1.0, new aCN(-65536), false, true, var1);
               if (var4.bloodCampAssistShowPingBox.isTrue()) {
                  int var6 = net.badlion.clientcommon.mods.render.cJ.bgo() + 50;
                  if (var6 == -1) {
                     return;
                  }

                  Vector3d var7 = this.aXf();
                  net.badlion.clientcommon.util.ci.a(var7.get(0) - 0.5, var7.get(1), var7.get(2) - 0.5, 1.0, 1.0, 1.0, new aCN(-16711936), false, true, var1);
               }
            }
         }
      }

      public Vector3d dk(float var1) {
         return new Vector3d(this.bPK).mul(var1).add(new Vector3d(this.bPL).mul(1.0F - var1));
      }

      public Vector3d aXf() {
         int var1 = net.badlion.clientcommon.mods.render.cJ.bgo() + 50;
         long var2 = System.currentTimeMillis() - this.bPN;
         Vector3d var4 = this.aXe().sub(this.bPJ, new Vector3d()).div(var2);
         return this.bPJ.add(var4.mul(var2 + var1), new Vector3d());
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == null) {
            return false;
         } else {
            return var1 instanceof aqH.a ? ((aqH.a)var1).qw.equals(this.qw) : this.qw.equals(var1);
         }
      }
   }
}
