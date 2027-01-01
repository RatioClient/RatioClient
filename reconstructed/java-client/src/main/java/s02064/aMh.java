package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class aMh {
   static List a(aMh var0) {
      return var0.entries;
   }

   public static final aMo<aMh> cNx = new aMi();
   private final List<aMh.a> entries = new ArrayList<>();

   public boolean ap(UI var1) {
      if (!(var1 instanceof UK)) {
         return false;
      } else {
         UK var2 = (UK)var1;
         Iterator var3 = this.entries.iterator();
         if (var3.hasNext()) {
            aMh.a var4 = (aMh.a)var3.next();
            return var4.cQk == var2.Yf();
         } else {
            return false;
         }
      }
   }

   public static class a {
      private final UK.a cQk;

      private a(UK.a var1) {
         this.cQk = var1;
      }

      a(UK.a var1, aMi var2) {
         this(var1);
      }
   }
}
