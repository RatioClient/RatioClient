package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class aeF {
   private static final Logger LOGGER = LogManager.getLogger(aeF.class);
   private final aeC aYK;
   private final aeG aYL;
   private List<adW> aYM;

   public aeF(aeC var1, aeG var2) {
      this.aYK = var1;
      this.aYL = var2;
   }

   public void d(Vector3dc var1) {
      this.aYM = this.g(var1);
   }

   public void avb() {
      Iterator var1 = this.aYM.iterator();

      while (var1.hasNext()) {
         Semaphore var2 = adT.aXl;
         if (!var2.tryAcquire()) {
            return;
         }

         int var3;
         aeA var4;
         try {
            adW var5 = (adW)var1.next();
            var1.remove();
            var4 = this.aYK.e(var5.auV());
            var3 = var5.a(this.aYL);
            var4.setScale(var3);
         } catch (Exception var6) {
            var2.release();
            throw var6;
         }

         adT.aXm.execute(() -> {
            try {
               var4.a(var3, this.aYK.auJ(), this.aYL, this.aYK::isShuttingDown);
            } catch (Exception var13) {
               LOGGER.throwing(var13);
            } finally {
               if (Math.random() > 0.9) {
                  try {
                     Thread.sleep(1L);
                  } catch (InterruptedException var12) {
                  }
               }

               var2.release();
            }
         });
      }
   }

   private List<adW> g(Vector3dc var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      this.aYK.d(var3x -> {
         adW var4 = var3x.avx();
         int var5 = var4.a(this.aYL);
         if (var5 != 0) {
            if (var3x.getScale() != var5) {
               if (var3x.getScale() < var5 && var3x.getScale() > 0) {
                  var3.add(var4);
               } else {
                  var2.add(var4);
               }
            }
         }
      });
      var2.sort(Comparator.comparingDouble(var1x -> var1x.c(var1)));
      var3.sort(Comparator.comparingDouble(var1x -> var1x.c(var1)));
      Collections.reverse(var3);
      var3.addAll(var2);
      return var3;
   }
}
