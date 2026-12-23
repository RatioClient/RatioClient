package net.badlion.a;
import mc.*;

import java.util.HashSet;
import net.badlion.clientcommon.util.Pair;

public class anw extends aiP {
   private transient anB<?> bBp;

   public void a(anB<?> var1) {
      this.bBp = var1;
   }

   @aiG
   public void c(fY var1) {
      HashSet var2 = new HashSet();
      this.bBp
         .aPZ()
         .limit(1000L)
         .forEach(
            var2x -> {
               net.badlion.clientcommon.util.ci.a(var2x.getX(), var2x.getY(), var2x.getZ(), 1.0, 1.0, 1.0, new aCN(-16711936), false, true, var1.lY());
               var2x.aPY()
                  .forEach(
                     var3 -> {
                        if (var2.add(Pair.of(var2x, var3))) {
                           net.badlion.clientcommon.util.ci.a(
                              var2x.getX() + 0.5,
                              var2x.getY() + 0.5,
                              var2x.getZ() + 0.5,
                              var3.getX() + 0.5,
                              var3.getY() + 0.5,
                              var3.getZ() + 0.5,
                              new aCN(1442775040),
                              1.0F,
                              false,
                              var1.lY()
                           );
                        }
                     }
                  );
            }
         );
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.bBp != null;
   }
}
