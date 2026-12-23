package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class aDG implements aDA, aDJ {
   private static final Logger LOGGER = LogManager.getLogger(aDG.class);
   private static final Set<aCW> cvM = new HashSet<>();
   private final String cvN;
   protected final aDL cvO;
   protected final aCX kd;

   public aDG(String var1, aDL var2, aCX var3) {
      this.cvN = var1;
      this.cvO = var2;
      this.kd = var3;
   }

   @Override
   public String ak(aCU var1) {
      return this.cvN;
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      aDL.c var4 = this.cvO.al(var3);
      if (var4 == null) {
         Map var8 = this.kd.bsB().btS().get(var3.brv());
         if (var8 == null) {
            b(var3, 0);
            return false;
         } else {
            aNM var6 = this.kd.a(var3.bru(), var3.brv());
            if (var6 == null) {
               b(var3, 1);
               return false;
            } else {
               aNZ var7 = (aNZ)var8.get(var6.bHI());
               if (var7 == null) {
                  b(var3, 2);
                  return false;
               } else {
                  if (var7.bIB()) {
                     this.cvO.a(this, var3, var7);
                  } else {
                     b(var3, 3);
                  }

                  return false;
               }
            }
         }
      } else if (!var4.loaded) {
         return false;
      } else {
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.aeo();
         db.iW.adW();
         boolean var5 = this.a(var1, var2, var3, var4);
         db.iW.aea();
         db.iW.adV();
         db.iW.aep();
         return var5;
      }
   }

   public void a(aCZ var1, aCU var2) {
      this.cvO.a(this, var1, var2);
   }

   public abstract boolean a(aCZ var1, Wa var2, aCU var3, aDL.c var4);

   private static void b(aCU var0, int var1) {
      aCW var2 = var0.brK();
      if (cvM.add(var2)) {
         LOGGER.debug("Missing model for {} at {}", var2, var1);
      }
   }
}
