package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Random;
import org.jetbrains.annotations.Nullable;

class aMD {
   private static final Random aqc = new Random();
   private int cQM = aqc.nextInt(Integer.MAX_VALUE);
   public final UI qw;
   public final int x;
   public final int y;
   public final int z;
   public final String cQN;
   private WJ texture = null;
   private boolean cQO = false;
   private int cQP = -1;
   public int cQQ = -1;
   private int cQR = -1;

   public aMD(UI var1) {
      Yc var2 = var1.kA();
      this.qw = var1;
      this.x = (int)var1.lO();
      this.y = (int)var1.lP();
      this.z = (int)var1.lQ();
      this.cQN = var2.S(this.x, this.y, this.z);
   }

   public WJ a(List<WJ> var1, @Nullable aMt var2) {
      if (this.cQR != -1 && this.cQR != this.cQQ) {
         this.cQM = aqc.nextInt(Integer.MAX_VALUE);
      }

      this.cQR = this.cQQ;
      this.cQO = true;
      this.cQP = net.badlion.clientcommon.hooks.f.KQ();
      if (var1 != null && !var1.isEmpty()) {
         int var3 = var2 != null ? var2.jd(this.cQM) : this.cQM % var1.size();
         return var3 >= var1.size() ? null : (this.texture = (WJ)var1.get(var3));
      } else {
         return null;
      }
   }

   public WJ bGt() {
      return this.texture;
   }

   public boolean bGu() {
      if (this.cQP != -1 && net.badlion.clientcommon.hooks.f.KQ() - this.cQP >= 20) {
         this.cQO = false;
         this.texture = null;
         this.cQP = -1;
         return false;
      } else {
         return this.cQO;
      }
   }

   public void bGv() {
      if (!this.cQO) {
         this.cQO = true;
         this.texture = null;
         this.cQP = net.badlion.clientcommon.hooks.f.KQ();
      }
   }
}
