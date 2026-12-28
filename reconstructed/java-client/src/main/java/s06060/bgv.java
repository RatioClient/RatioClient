package mc;
import java.util.IdentityHashMap;
import java.util.Map;

public class bgv {
   private Map<alz, bov> locationMap;

   public void a(afh var1, bgy var2) {
      var1.stateMapper = var2;
   }

   public void a(afh... var1) {
      for (afh var5 : var1) {
         var5.isBuiltin = true;
      }
   }

   public synchronized Map<alz, bov> a() {
      Map<alz, bov> var1 = this.locationMap;
      if (var1 == null) {
         var1 = new IdentityHashMap<>();
         bgw var2 = new bgw();

         for (afh var4 : afh.c) {
            if (!var4.isBuiltin) {
               bgy var5 = var4.stateMapper;
               if (var5 == null) {
                  var5 = var2;
               }

               if (var5 instanceof bgu) {
                  ((bgu)var5).putStateModelLocations(var1, var4);
               } else {
                  var1.putAll(var5.a(var4));
               }
            }
         }

         this.locationMap = var1;
      }

      return var1;
   }
}
