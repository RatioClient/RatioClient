package net.badlion.a;
import mc.*;

import java.util.List;
import org.jetbrains.annotations.Nullable;

public class aFz {
   private static final WJ cyt = db.jd.dY("blc/textures/slideout/cosmetics/pause_button.png");
   private static final WJ cyu = db.jd.dY("blc/textures/slideout/cosmetics/play_button.png");
   private static final WJ cyv = db.jd.dY("blc/textures/slideout/cosmetics/reset_button.png");
   private static final WJ cyw = db.jd.dY("blc/textures/slideout/cosmetics/sneak_button.png");
   private final boolean ZU;
   private int width = 528;
   private int height = 580;
   private final aFw ZQ;
   private boolean cx;
   private boolean cyx;
   private boolean cyy = false;
   private long akP = System.currentTimeMillis();
   private float afx = 0.0F;
   @Nullable
   private aDF cyz;
   private int cyA;
   private int cyB;
   private boolean afy;
   private int afz;
   private float cyC;
   private boolean cyD;

   public aFz(boolean var1) {
      this.ZQ = new aFw();
      this.ZU = var1;
   }

   private void Ev() {
      if (!this.cx) {
         float var1 = 10000.0F;
         long var2 = System.currentTimeMillis();
         float var4 = (float)(var2 - this.akP) / var1;
         this.afx += var4 * 360.0F;
         this.akP = var2;
         if (this.cyz != null) {
            this.cyz.dQ(this.afx);
            float var5 = (float)XG.dU((int)(System.currentTimeMillis() / 100L % 360L)) * 20.0F;
            this.cyz.dR(var5);
         }
      } else {
         this.akP = System.currentTimeMillis();
      }

      if (this.cyz != null) {
         this.cyz.buV();
      }
   }

   public void a(int var1, int var2, aFw.a var3, List<aCU> var4) {
      this.a(var1, var2, 0.0F, var3, null, var4, false);
   }

   public void a(int var1, int var2, float var3, aFw.a var4, WJ var5, List<aCU> var6, boolean var7) {
      this.a(var1, var2, var3, var4, var5, var6, var7, false);
   }

   public void a(int var1, int var2, float var3, aFw.a var4, WJ var5, List<aCU> var6, boolean var7, boolean var8) {
      this.Ev();
      float var9;
      float var10;
      if (this.cyz != null) {
         var9 = this.cyz.WG();
         var10 = this.cyz.WH();
      } else {
         var9 = this.afx;
         var10 = 0.0F;
      }

      this.cyA = var1;
      this.cyB = var2;
      float var11 = 75.0F;
      float var12 = 75.0F;
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.ZU) {
         net.badlion.clientcommon.util.cc.V(var1, var2, this.width, this.height);
      }

      db.iW.aev();
      this.ZQ
         .a(
            var6,
            var4,
            var5,
            false,
            false,
            false,
            false,
            var1 + var12,
            var2 + var11,
            this.width - var12 * 2.0F,
            this.height - var11 * 2.0F,
            var3,
            var9,
            var10,
            true,
            var7,
            this.cyx,
            var8
         );
      db.iW.aew();
      if (this.ZU) {
         net.badlion.clientcommon.util.cc.bCY();
      }

      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.adZ();
      db.iW.dM(false);
      if (this.cyD) {
         gI.a((float)(var1 + 30), (float)(var2 + 30), 40.0F, 40.0F, this.cx ? cyu : cyt);
         gI.a((float)(var1 + 80), (float)(var2 + 30), 40.0F, 40.0F, cyv);
      }

      if (this.cyy) {
         gI.a((float)(var1 + 170), (float)(var2 + 30), 40.0F, 40.0F, cyw);
      }

      db.iW.dM(true);
   }

   public void tick() {
      this.ZQ.tick();
   }

   public boolean bR(int var1, int var2) {
      if (this.cyD) {
         if (var1 >= this.cyA + 30 && var1 < this.cyA + 70 && var2 >= this.cyB + 30 && var2 < this.cyB + 70) {
            this.bwe();
            return true;
         }

         if (var1 >= this.cyA + 80 && var1 < this.cyA + 120 && var2 >= this.cyB + 30 && var2 < this.cyB + 70) {
            this.bwf();
            return true;
         }

         if (this.cyy && var1 >= this.cyA + 170 && var1 < this.cyA + 210 && var2 >= this.cyB + 30 && var2 < this.cyB + 70) {
            this.cyx = !this.cyx;
            return true;
         }
      }

      if (var1 >= this.cyA && var1 < this.cyA + this.width && var2 >= this.cyB && var2 < this.cyB + this.height) {
         this.afy = true;
         this.afz = var1;
         this.cx = true;
         if (this.cyz != null) {
            this.cyz.bQ(var1, var2);
         }

         return true;
      } else {
         return false;
      }
   }

   public void bS(int var1, int var2) {
      if (this.cyz != null) {
         this.cyz.i(var1, var2, this.afy && db.minecraft.cG(0));
      }

      if (this.afy) {
         if (db.minecraft.cG(0)) {
            int var3 = this.afz - var1;
            this.afz = var1;
            this.afx += var3;
            this.afx %= 360.0F;
            if (this.afx < 0.0F) {
               this.afx += 360.0F;
            }
         } else {
            this.afy = false;
         }
      }
   }

   public void setWidth(int var1) {
      this.width = var1;
   }

   public void setHeight(int var1) {
      this.height = var1;
   }

   public void hp(boolean var1) {
      this.cyy = var1;
      if (!this.cyy && this.cyx) {
         this.cyx = false;
      }
   }

   public void hq(boolean var1) {
      this.cyz = var1 ? new aDF(15.0F) : null;
   }

   public void bwe() {
      this.cx = !this.cx;
      if (!this.cx && this.cyz != null) {
         this.afx = this.cyz.buW();
         this.akP = System.currentTimeMillis();
      }
   }

   public void bwf() {
      if (this.cyz != null) {
         int var1 = Math.round(this.cyz.buY().bHo() / 360.0F);
         float var2 = var1 * 360.0F;
         this.cyz.dQ(var2);
         this.cyz.dR(0.0F);
      } else {
         this.afx = 0.0F;
      }
   }

   public void cT(boolean var1) {
      this.cx = var1;
   }

   public boolean isPaused() {
      return this.cx;
   }

   public void ai(float var1) {
      if (this.cyz != null) {
         this.cyz.buY().h(var1);
         this.cyz.buY().g(var1);
      } else {
         this.afx = var1;
      }
   }

   public void hr(boolean var1) {
      this.cyD = var1;
   }

   public void lG(String var1) {
      this.ZQ.lF(var1);
   }
}
