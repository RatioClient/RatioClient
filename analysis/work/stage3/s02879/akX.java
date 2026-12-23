package net.badlion.a;
import mc.*;

import org.joml.Vector4d;
import org.joml.Vector4dc;

public abstract class akX {
   private final String bue;
   protected final akV bsC;
   private final net.badlion.clientcommon.util.p bug;
   private boolean buh;
   private int bui = 0;

   public akX(String var1, akV var2) {
      this.bue = var1;
      this.bsC = var2;
      this.bug = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
      this.buh = false;
   }

   public abstract void h(alj var1, alw var2, double var3, double var5, double var7, double var9);

   public abstract void c(alj var1, alw var2, double var3, double var5, double var7, double var9);

   public abstract boolean b(alj var1, alw var2);

   public boolean aKr() {
      return this.buh;
   }

   public double aKs() {
      return this.bug.getValue();
   }

   public double aKt() {
      if (this.bui == 0) {
         this.bui = db.minecraft.UO().cq(this.bue);
      }

      return this.bui * 0.75 + 5.0;
   }

   public String getName() {
      return this.bue;
   }

   public void c(alj var1, alw var2) {
      if (this.b(var1, var2)) {
         this.bug.d(10.0, 500L);
         if (!this.buh) {
            this.buh = true;
            this.bsC.a(this);
         }
      } else {
         this.bug.d(0.0, 500L);
         if (this.buh) {
            this.buh = false;
            this.bsC.aKn();
         }
      }
   }

   protected Vector4dc a(alj var1, alw var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      alB var15 = var2.aKV();
      if (var15 == null) {
         return new Vector4d(var3, var5, var7, var9);
      } else {
         if (var1.centeredMap.isTrue() && var1.spinnyMap.isFalse()) {
            db.iW.z((50.0 - var11) * this.bsC.btY, (50.0 - var13) * this.bsC.btY, 0.0);
            var7 += var11 - 50.0;
            var9 += var13 - 50.0;
         }

         if (var1.spinnyMap.isFalse()) {
            return new Vector4d(var3, var5, var7, var9);
         } else {
            db.iW.z((var3 + 50.0) * this.bsC.btY, (var5 + 50.0) * this.bsC.btY, 0.0);
            var7 -= var3 + 50.0;
            var9 -= var5 + 50.0;
            db.iW.A(-var15.aLp(), 0.0F, 0.0F, 1.0F);
            double var20 = Math.sin(var15.aLp() / 180.0F * Math.PI);
            double var22 = Math.cos(var15.aLp() / 180.0F * Math.PI);
            double var25 = var22 * var7 - var20 * var9;
            var9 = var20 * var7 + var22 * var9;
            if (var1.centeredMap.isTrue()) {
               db.iW.z((50.0 - var11) * this.bsC.btY, (50.0 - var13) * this.bsC.btY, 0.0);
               var25 += var11 - 50.0;
               var9 += var13 - 50.0;
            }

            return new Vector4d(-50.0, -50.0, var25, var9);
         }
      }
   }
}
