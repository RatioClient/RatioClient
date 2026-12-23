package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class aMS {
   private final Set<aMR> cRM = new LinkedHashSet<>();

   public void a(aMR var1) {
      if (var1 != null) {
         boolean var2 = !this.cRM.add(var1);
         if (var2) {
            aMR var3 = this.b(var1);
            if (var3 == null) {
               return;
            }

            if (var3.bGP() || !var1.bGP()) {
               return;
            }

            this.cRM.remove(var3);
         }

         this.cRM.add(var1);
      }
   }

   public void y(Collection<aMR> var1) {
      for (aMR var3 : var1) {
         this.a(var3);
      }
   }

   private aMR b(aMR var1) {
      for (aMR var3 : this.cRM) {
         if (var3.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public Set<aMR> getOptions() {
      return this.cRM;
   }

   public boolean c(aMR var1) {
      HashSet var2 = new HashSet();

      for (aMR var4 : this.cRM) {
         if (var1.fieldName.equals(var4.fieldName)) {
            var2.add(var4.defaultValue);
         }
      }

      return var2.size() > 1;
   }
}
