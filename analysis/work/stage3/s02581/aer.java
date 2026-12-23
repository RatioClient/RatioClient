package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class aer {
   private static final Logger LOGGER = LogManager.getLogger(aer.class);
   private final aeC aYK;
   private final aeG aYL;
   private List<adW> aYM;

   public aer(aeC var1, aeG var2) {
      this.aYK = var1;
      this.aYL = var2;
   }

   public void d(Vector3dc var1) {
      this.aYM = this.e(var1);
   }

   public void avb() {
      Iterator var1 = this.aYM.iterator();

      while (var1.hasNext()) {
         Semaphore var2 = adT.aXo;
         if (!var2.tryAcquire()) {
            return;
         }

         adW var3 = (adW)var1.next();
         var1.remove();
         aeA var4 = this.aYK.e(var3.auV());
         int var5 = var3.auW();
         int var6 = var4.getScale();
         var4.setScale(var5);
         boolean var7 = this.aYL.b(db.minecraft.kA().ani().getId(), var3.auV().auT(), var3.auV().auU(), 10000L);
         ArrayList var8 = new ArrayList();
         if (!var7) {
            for (int var9 = -2; var9 <= 2; var9++) {
               for (int var10 = -2; var10 <= 2; var10++) {
                  if (var9 != 0 || var10 != 0) {
                     adV var11 = new adV(var3.auV().auT() + var9, var3.auV().auU() + var10);
                     aeA var12 = this.aYK.e(var11);
                     if (var12 != null && var12.getScale() == 0) {
                        var8.add(var12);
                     }
                  }
               }
            }

            var8.sort(Comparator.comparingDouble(var1x -> var3.auV().a(var1x.avx().auV())));
         }

         adT.aXr.execute(() -> {
            try {
               try {
                  aen var7x = new aen();
                  var4.a(var5, var7, this.aYK.auJ(), var7x, this.aYL, 1, this.aYK::isShuttingDown);

                  for (aeA var9x : var8) {
                     if (this.aYK.isShuttingDown()) {
                        return;
                     }

                     int var10x = var9x.getScale();
                     if (var10x == 0) {
                        try {
                           int var11x = var9x.avx().auW();
                           var9x.setScale(var11x);
                           var9x.a(var11x, false, this.aYK.auJ(), var7x, this.aYL, 5, this.aYK::isShuttingDown);
                        } catch (adX var17) {
                           var9x.setScale(var10x);
                        }
                     }
                  }

                  return;
               } catch (adX var18) {
                  var4.setScale(var6);
               } catch (Exception var19) {
                  LOGGER.throwing(var19);
               }
            } finally {
               var2.release();
            }
         });
      }
   }

   private List<adW> e(Vector3dc var1) {
      ArrayList var2 = new ArrayList();
      this.aYK.d(var2x -> {
         if (this.a(var2x)) {
            var2.add(var2x.avx());
         }
      });
      var2.sort(Comparator.comparingDouble(var1x -> var1x.c(var1)));
      return var2;
   }

   private boolean a(aeA var1) {
      adW var2 = var1.avx();
      int var3 = var2.auW();
      int var4 = var2.a(this.aYL);
      return var3 != var4 ? true : this.aYL.b(var2.kA().ani().getId(), var2.auV().auT(), var2.auV().auU(), 10000L);
   }
}
