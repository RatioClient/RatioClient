package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import org.joml.Vector3d;

public class agC extends ahs {
   public ahE aAn() {
      return this.getPaths().get(0);
   }

   public ahE aAo() {
      return this.getPaths().get(1);
   }

   public ahD a(ahE var1, int var2) {
      int var3 = 0;

      for (ahD var5 : var1.aAX()) {
         if (var3 == var2) {
            return var5;
         }

         var3++;
      }

      return null;
   }

   public ahG a(ahE var1, ahD var2) {
      for (ahG var4 : var1.aAY()) {
         if (var4.aBb() == var2) {
            return var4;
         }
      }

      return null;
   }

   public int a(ahE var1, long var2) {
      int var4 = 0;

      for (ahD var6 : var1.aAX()) {
         if (var6.getTime() == var2) {
            return var4;
         }

         var4++;
      }

      return -1;
   }

   public ahD b(ahE var1, long var2) {
      ahD var4 = null;

      for (ahD var6 : var1.aAX()) {
         if (var4 != null && var2 < var6.getTime() && var2 >= var4.getTime()) {
            return var4;
         }

         var4 = var6;
      }

      return var4 != null && var2 >= var4.getTime() ? var4 : null;
   }

   public long aAp() {
      long var1 = Long.MAX_VALUE;

      for (ahE var4 : this.getPaths()) {
         for (ahD var6 : var4.aAX()) {
            var1 = Math.min(var1, var6.getTime());
         }
      }

      return var1;
   }

   public long getEndTime() {
      long var1 = Long.MIN_VALUE;

      for (ahE var4 : this.getPaths()) {
         for (ahD var6 : var4.aAX()) {
            var1 = Math.max(var1, var6.getTime());
         }
      }

      return var1;
   }

   public boolean a(ahD var1) {
      return var1.aAV().contains(agD.bdY);
   }

   public boolean a(ahG var1) {
      return var1.aBd().aBn().contains(agD.bdY);
   }

   public void c(ahE var1, long var2) {
      this.a(var1, var2, false);
   }

   public void a(ahE var1, long var2, boolean var4) {
      if (var1.B(var2) == null) {
         ahe var5 = ahe.d(var1, var2);
         var5.a(this);
         if (var1.aAY().size() == 1) {
            ahy var6;
            if (var1 == this.aAn()) {
               var6 = agf.bdz.aAt();
            } else {
               var6 = var4 ? agf.bdz.aAs() : agf.bdz.aAr();
            }

            this.a(var1.aAY().iterator().next(), var6);
         }
      }
   }

   public void a(long var1, agw var3, int var4, int var5) {
      ahE var6 = this.aAo();
      this.a(var6, var1, var4 != -1);
      ahm.a var7 = ahm.d(var6, var6.B(var1));
      var7.a(agD.bdV, new Vector3d(var3.bdI));
      var7.a(agD.bdW, new agu(var3.bdJ));
      var7.a(agD.bdZ, var5);
      if (var4 != -1) {
         var7.a(agD.bdY, var4);
      }

      var7.aAU().a(this);
      this.a(var6);
      var6.aBa();
      var6.update();
   }

   public void c(long var1, int var3) {
      ahE var4 = this.aAn();
      this.c(var4, var1);
      ahm.a var5 = ahm.d(var4, var4.B(var1));
      var5.a(agD.bdX, var3);
      var5.aAU().a(this);
      var4.aBa();
      var4.update();
   }

   public void a(ahE var1) {
      if (var1 == this.aAo()) {
         ahG var2 = null;
         ArrayList var3 = new ArrayList();

         for (ahG var5 : var1.aAY()) {
            boolean var6 = this.a(var5.aBb());
            boolean var7 = this.a(var5.aBc());
            if (var2 != null) {
               if (var6 && var7 && !this.a(var2.aBb())) {
                  var5.b(agf.bdz.aAs());
               } else if (var6 && !var7) {
                  ahG var11 = this.a(var1, var5.aBc());
                  if (var11 != null && this.a(var11)) {
                     var5.b(var11.aBd().aBq());
                  } else if (this.a(var5)) {
                     var5.b(agf.bdz.aAr());
                  } else {
                     var5.b(var5.aBd().aBq());
                  }
               } else if (var5.aBd() != var2.aBd()) {
                  if (var5.aBd().equals(var2.aBd())) {
                     var5.b(var2.aBd());
                  } else {
                     for (ahy var9 : var3) {
                        if (var9 == var5.aBd()) {
                           var5.b(var5.aBd().aBq());
                           break;
                        }
                     }
                  }
               }
            } else if (var6 && var7) {
               var5.b(agf.bdz.aAs());
            }

            if (var2 != null && var5.aBd() == var2.aBd() && (this.b(var5) || this.b(var2))) {
               var5.b(var5.aBd().aBq());
            }

            boolean var12 = false;

            for (ahy var10 : var3) {
               if (var10 == var5.aBd()) {
                  var12 = true;
               }
            }

            if (!var12) {
               var3.add(var5.aBd());
            }

            var2 = var5;
         }
      }
   }

   public void a(ahG var1, ahy var2) {
      ahl var3 = ahl.b(var1, var2);
      var3.a(this);
   }

   public ahD a(ahE var1, ahD var2, long var3) {
      if (var1.B(var3) != null) {
         return null;
      } else {
         ahy var5 = null;

         for (ahG var7 : var1.aAY()) {
            if (var7.aBb() == var2) {
               var5 = var7.aBd();
               break;
            }
         }

         this.b(var1, var2);
         this.c(var1, var3);
         ahD var9 = var1.B(var3);

         for (ahL var8 : var2.aAV()) {
            var9.b(var8, var2.d(var8).get());
         }

         if (var5 != null) {
            ahG var11 = this.a(var1, var2);
            if (var11 != null) {
               this.a(var11, var5);
            }
         }

         this.a(var1);
         var1.aAZ();
         return var9;
      }
   }

   public void b(ahE var1, ahD var2) {
      ahj var3 = ahj.c(var1, var2);
      if (var3.getIndex() != -1) {
         var3.a(this);
         this.a(var1);
         var1.aBa();
         var1.update();
      }
   }

   public agC.a aAq() {
      long var1 = 0L;
      if (this.aAn().aAY().isEmpty()) {
         return agC.a.NO_TIMEFRAMES;
      } else {
         for (ahD var4 : this.aAn().aAX()) {
            long var5 = var4.d(agD.bdX).get().intValue();
            if (var5 < var1) {
               return agC.a.ILLEGAL_BACKWARD;
            }

            var1 = var5;
         }

         return this.aAo().aAY().isEmpty() ? agC.a.NO_CAMERA : agC.a.OK;
      }
   }

   private boolean b(ahG var1) {
      ahD var2 = var1.aBb();
      ahD var3 = var1.aBc();
      int var4 = var2.d(agD.bdZ).orElse(0);
      int var5 = var3.d(agD.bdZ).orElse(0);
      return var4 != var5;
   }

   public static enum a {
      OK,
      ILLEGAL_BACKWARD,
      NO_CAMERA,
      NO_TIMEFRAMES,
      NO_FRAMEBUFFER;
   }
}
