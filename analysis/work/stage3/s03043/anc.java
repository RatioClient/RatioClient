package net.badlion.a;
import mc.*;

import java.util.Objects;
import java.util.Optional;

public class anc {
   private final Xk bAu;
   private int bAv = -ana.aPn().miningDelay.intValue();
   private int bAw;
   private boolean bAx;
   private int bAy;

   public anc(Xk var1) {
      this.bAu = var1;
   }

   public void aPq() {
      if (this.bAx) {
         this.bAx = false;
         this.bAv = 0;
      }

      this.bAv++;
      this.bAw = 0;
      this.aPt();
   }

   private int fS(int var1) {
      int var2 = this.getBlockStrength();
      if (var2 <= 0) {
         return 0;
      } else {
         int var3 = a(var2, var1, false, false);
         return XG.O((int)(this.bAv * 9.0F / var3), 0, 9);
      }
   }

   public boolean aPr() {
      this.bAw++;
      if (this.bAw > 1) {
         this.bAx = true;
      }

      return this.bAw >= (net.badlion.clientcommon.mods.render.cJ.bgo() * 2 + 100) / 1000.0 * 20.0;
   }

   public boolean aPs() {
      return this.bAx && this.bAy != 9;
   }

   public void cM(float var1) {
      net.badlion.clientcommon.util.ci.a(
         this.bAu.getX() + 0.5, this.bAu.getY() + 0.5, this.bAu.getZ() + 0.5, String.valueOf(this.bAv), false, true, false, var1
      );
   }

   public Xk ZB() {
      return this.bAu;
   }

   public int fT(int var1) {
      if (var1 >= 0) {
         int var2 = this.getBlockStrength();
         int var3 = a(var2, ana.bAq, false, false);
         int var4 = var1 * var3 / 9;
         int var5 = var4 + net.badlion.clientcommon.mods.render.cJ.bgo() / 50 - 2;
         if (var5 > this.bAv) {
            this.bAv = var5;
            this.aPt();
         }
      }

      return this.bAy;
   }

   private void aPt() {
      int var1 = this.bAy;
      this.bAy = this.fS(ana.bAq);
      if (ana.aPn().clientSideSound.isTrue() && this.bAy == 9 && var1 < 9) {
         ane var2 = null;
         if (ana.aPn().customSound.isTrue()) {
            var2 = new ane(
               asI.bbn().stream().filter(var0 -> Objects.equals(var0.bbk(), ana.aPn().customSoundSound)).findFirst().map(asH::getResourceLocation).orElse(null),
               ana.aPn().customSoundVolume.getValue(),
               1.0F
            );
         } else if (db.minecraft.kA() != null) {
            XX var3 = db.minecraft.kA().k(this.ZB());
            var2 = var3.amD();
         }

         if (var2 != null && var2.WC != null) {
            db.minecraft.a(var2.WC, (var2.bAz + 1.0F) / 2.0F, var2.pitch * 0.8F, this.ZB().getX() + 0.5F, this.ZB().getY() + 0.5F, this.ZB().getZ() + 0.5F);
         }
      }
   }

   private Optional<and> h(XX var1) {
      return and.getType(var1);
   }

   private int getBlockStrength() {
      Yc var1 = db.minecraft.kA();
      if (var1 == null) {
         return 0;
      } else {
         XX var2 = var1.k(this.ZB());
         return this.h(var2).map(and::getBlockStrength).orElseGet(() -> var2.alW().akE() ? (int)(var2.b(var1, this.ZB()) * 10.0F) : 0);
      }
   }

   private static int a(int var0, float var1, boolean var2, boolean var3) {
      if (var2) {
         var1 *= 1.3F;
      }

      if (var3) {
         var1 /= 5.0F;
      }

      int var4 = (int)Math.ceil(var0 * 30.0F / var1);
      return var4 <= 4 && var4 >= 1 ? 4 : var4;
   }

   public boolean aPu() {
      return !this.aPs() && this.getBlockStrength() > 0;
   }

   public boolean aPv() {
      return this.bAy == 9;
   }
}
