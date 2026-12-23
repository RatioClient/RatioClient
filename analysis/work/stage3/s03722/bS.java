package net.badlion.a;
import mc.*;

public class bS extends bht {
   private final bmt gE = bqs.f() ? new bmt(bms.f) : null;

   public bS(adm var1, bfr var2, cj var3, int var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public bmt b(int var1) {
      return this.gE;
   }

   @Override
   public void b(float var1, float var2, float var3, bhn var4) {
      bK var5 = new bK();
      cj var6 = this.j();
      cj var7 = var6.a(15, 15, 15);
      var4.f().lock();
      ce var9 = (ce)this.d;
      awE.gI(true);

      try {
         bff var8;
         try {
            if (var4.a() != bhn.a.b) {
               return;
            }

            if (var6.n() < 0 || var6.p() < 0 || var6.n() >= var9.eh().getWidth() || var6.p() >= var9.eh().getLength()) {
               var4.a(bhq.a);
               return;
            }

            var8 = new bff(this.d, var6.a(-1, -1, -1), var7.a(1, 1, 1), 1);
            var4.a(var5);
         } finally {
            var4.f().unlock();
         }

         bhw var10 = new bhw();
         if (!var8.W()) {
            a++;
            bdb var11 = ave.A().f;
            awE var12 = db.getInstance().getWrapper().getActiveModProfile().getSchematica();
            adf var13 = adf.d;
            bfd var14 = var4.d().a(var13);
            bE.d(var12.blockDelta.doubleValue());

            for (cj var16 : cj.a(var6, var7)) {
               if (var9.I(var16) && var9.ej().shouldUseLayer(var9, var16.o())) {
                  boolean var17 = false;
                  byte var18 = 0;
                  int var19 = 0;
                  alz var20 = var9.p(var16);
                  afh var21 = var20.c();
                  if (var21.c()) {
                     var10.a(var16);
                  }

                  XH var22 = var9.em();
                  cj var23 = var16.a(var22.getX(), var22.getY(), var22.getZ());
                  alz var24 = var11.p(var23);
                  afh var25 = var24.c();
                  boolean var26 = var9.d(var16);
                  boolean var27 = var11.d(var23);
                  if (!var27 && var26 && var12.highlightAir.isTrue()) {
                     var17 = true;
                     var18 = 63;
                     var19 = 12517567;
                  }

                  if (!var17) {
                     if (var12.highlight.isTrue()) {
                        if (!var27) {
                           if (var21 != var25) {
                              var17 = true;
                              var19 = 16711680;
                           } else if (var21.c(var20) != var25.c(var24)) {
                              var17 = true;
                              var19 = 12541696;
                           }
                        } else if (!var26) {
                           var17 = true;
                           var19 = 49151;
                        }
                     }

                     if (var17) {
                        if (var21.a(var9, var16.a(cq.a), cq.a)) {
                           var18 |= 1;
                        }

                        if (var21.a(var9, var16.a(cq.b), cq.b)) {
                           var18 |= 2;
                        }

                        if (var21.a(var9, var16.a(cq.c), cq.c)) {
                           var18 |= 4;
                        }

                        if (var21.a(var9, var16.a(cq.d), cq.d)) {
                           var18 |= 8;
                        }

                        if (var21.a(var9, var16.a(cq.e), cq.e)) {
                           var18 |= 16;
                        }

                        if (var21.a(var9, var16.a(cq.f), cq.f)) {
                           var18 |= 32;
                        }
                     }
                  }

                  if (var17 && var18 != 0) {
                     if (!var5.d(var13)) {
                        var5.c(var13);
                        this.a(var14, var6);
                     }

                     bE.a(var14, var16, var18, 1056964608 | var19);
                     var5.a(var13);
                  }
               }
            }

            if (var5.d(var13)) {
               this.a(var13, var1, var2, var3, var14, var5);
            }
         }

         var5.a(var10.a());
      } finally {
         awE.gI(false);
      }
   }

   @Override
   public void a(bfd var1, cj var2) {
      var1.a(7, bms.f);
      var1.c((double)(-var2.n()), (double)(-var2.o()), (double)(-var2.p()));
   }

   @Override
   public void a() {
      super.a();
      if (this.gE != null) {
         this.gE.c();
      }
   }
}
