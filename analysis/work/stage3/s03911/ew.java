package net.badlion.a;
import mc.*;

public class ew {
   public ez ps;
   public float pt;
   public int duration;
   public int pu;
   public float pv = 1.0F;
   public boolean pw;
   public boolean supportsRunning = false;
   public int px = -1;
   public boolean py = false;
   public boolean playing = true;
   public int priority;

   public ew(ez var1) {
      this(var1, false);
   }

   public ew(ez var1, boolean var2) {
      this.ps = var1;
      this.duration = var1.ke();
      this.pw = var2;
   }

   public ew(ez var1, boolean var2, int var3) {
      this(var1, var2);
      this.priority = var3;
   }

   public boolean isFinished() {
      return this.pw ? this.px == 0 : this.pt > this.duration;
   }

   public void update() {
      if (this.playing) {
         if (this.pw || this.pt <= this.duration) {
            this.pt = this.pt + this.pv;
         }

         if (this.pw) {
            if (this.pt >= this.duration && this.pv > 0.0F) {
               this.pt = this.pt - this.duration;
               if (this.px > 0) {
                  this.px--;
               }
            } else if (this.pt < 0.0F && this.pv < 0.0F) {
               this.pt = this.duration + this.pt;
               if (this.px > 0) {
                  this.px--;
               }
            }
         }
      }
   }

   public float u(float var1) {
      float var2 = this.pt + var1 * this.pv;
      if (this.pw) {
         if (var2 >= this.duration && this.pv > 0.0F) {
            var2 -= this.duration;
            if (this.px > 0) {
               this.px--;
            }
         } else if (this.pt < 0.0F && this.pv < 0.0F) {
            var2 += this.duration;
            if (this.px > 0) {
               this.px--;
            }
         }
      }

      return var2;
   }

   public void a(eA var1, float var2) {
      for (eD var4 : this.ps.pD) {
         eB var5 = var1.pF.get(var4.name);
         if (var5 != null) {
            var4.a(var5, this.u(var2));
         }
      }
   }

   public void a(eA var1, float var2, float var3) {
      for (eD var5 : this.ps.pD) {
         eB var6 = var1.pF.get(var5.name);
         if (var6 != null) {
            var5.a(var6, this.pt, var3);
         }
      }
   }
}
