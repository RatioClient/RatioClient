package net.badlion.a;
import mc.*;

public class Ko extends Kj {
   private final float aoq;
   private float aok;

   public Ko(float var1) {
      this.aoq = var1;
   }

   @Override
   public float Ky() {
      return this.aok;
   }

   @Override
   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
      if (var2 != null) {
         float var5 = var2.Ky();
         if (var1 != null && !(var3 instanceof net.badlion.a.zw)) {
            gM var6 = var1.nv();
            if (var1 instanceof net.badlion.a.zw) {
               var6 = var1.Bd().nv();
            }

            if (var6.nn() != null) {
               JY var7 = var6.nn();
               if (var4 == Kj.a.WIDTH) {
                  var5 -= var7.Kq() + var7.Kp();
               } else {
                  var5 -= var7.Kn() + var7.Ko();
               }
            }

            JV var10 = var6.nT();
            if (var4 == Kj.a.WIDTH && var10 != null && var10.Bx() == net.badlion.a.zw.d.SCROLL) {
               JX var8 = var6.nV().nm();
               if (var8 != null) {
                  var5 -= var8.Kh() + var8.Kg() + 9.0F;
               }
            }
         }

         if (var3 != null && !(var3 instanceof net.badlion.a.zw) && var3.nm() != null) {
            JX var9 = var3.nm();
            if (var4 == Kj.a.WIDTH) {
               var5 -= var9.Kh() + var9.Kg();
            } else {
               var5 -= var9.Ke() + var9.Kf();
            }
         }

         this.aok = var5 * this.aoq;
         if (this.aoq == 0.0F || this.aok > 0.0F) {
            super.a(var1, var2, var3, var4);
         }
      }
   }

   @Override
   public Kl Kz() {
      return Kl.PARENT;
   }

   @Override
   public String KA() {
      return (int)(this.aoq * 100.0F) + "% | " + (int)this.aok + "px";
   }

   public Ko KJ() {
      Ko var1 = new Ko(this.aoq);
      if (this.initialized) {
         var1.initialized = true;
         var1.aok = this.aok;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Ko)) {
         return false;
      } else {
         Ko var2 = (Ko)var1;
         return var2.aoq == this.aoq;
      }
   }
}
