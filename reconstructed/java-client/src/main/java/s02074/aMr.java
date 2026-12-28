package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;

public class aMr {
   static List a(aMr var0) {
      return var0.entries;
   }

   public static final aMo<aMr> cNx = new aMs();
   private final List<aMr.a> entries = new ArrayList<>();

   public boolean ap(UI var1) {
      if (!(var1 instanceof UM)) {
         return false;
      } else {
         UM var2 = (UM)var1;
         UM.a var3 = var2.Yi();

         for (aMr.a var5 : this.entries) {
            if (var3 == var5.cQE) {
               aMj var6 = var5.cQF;
               if (var6 == null) {
                  return true;
               }

               return var6.aa(var2.Yj());
            }
         }

         return false;
      }
   }

    static class a {
      private final UM.a cQE;
      private final aMj cQF;

      private a(UM.a var1, aMj var2) {
         this.cQE = var1;
         this.cQF = var2;
      }

      a(UM.a var1, aMj var2, aMs var3) {
         this(var1, var2);
      }
   }
}
