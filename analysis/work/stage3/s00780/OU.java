package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;

public class OU {
   private final Map<OW, OR> aEE = new EnumMap<>(OW.class);
   private OW aEF = null;
   private OR aEG = null;

   public OU() {
      OY var1 = new OY();
      OX var2 = new OX();
      this.a(OW.CHUNK_SHADOW, var1);
      this.a(OW.CHUNK_SHADOW_CUTOUT, var1);
      this.a(OW.SOLID, var2);
      this.a(OW.CUTOUT, var2);
      this.a(OW.CUTOUT_MIPPED, var2);
      this.a(OW.TRANSLUCENT, var2);
   }

   public void a(OW var1) {
      if (this.aEF != null) {
         String var3 = String.format("Trying to start stage %s while %s has not ended yet!", var1, this.aEF);
         throw new IllegalStateException(var3);
      } else {
         OR var2 = this.aEE.get(var1);
         if (var2 != null) {
            var2.enable();
            this.aEG = var2;
         }

         this.aEF = var1;
      }
   }

   public void b(OW var1) {
      if (this.aEF != var1) {
         String var2 = String.format("Trying to end stage %s but it was never started!", var1);
         throw new IllegalStateException(var2);
      } else {
         if (this.aEG != null) {
            this.aEG.disable();
            this.aEG = null;
         }

         this.aEF = null;
      }
   }

   public <T extends OR> T c(OW var1) {
      return (T)this.aEE.get(var1);
   }

   public void a(OW var1, OR var2) {
      this.aEE.put(var1, var2);
   }

   public void d(OW var1) {
      this.aEE.remove(var1);
   }

   public <T extends OR> T RM() {
      return (T)this.aEG;
   }

   public OW RN() {
      return this.aEF;
   }

   public void reload() {
      for (OR var2 : this.aEE.values()) {
         var2.reload();
      }
   }
}
