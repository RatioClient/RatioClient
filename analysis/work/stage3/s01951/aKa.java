package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.TreeMap;

public abstract class aKa<T extends aKh<?, ?>> {
   protected abstract boolean a(aJZ<T> var1);

   protected abstract boolean b(aJZ<T> var1);

   protected abstract boolean c(aJZ<T> var1);

   protected abstract int d(aJZ<T> var1);

   public aKc<T> aQ(List<T> var1) {
      Stack var2 = new Stack();
      var2.push(new aKc());
      aJZ var3 = new aJZ();
      var3.cKk = var1;
      var3.cKl = 0;

      for (aKh var5 : var1) {
         var3.cKj = (T)var5;
         var3.cKl++;
         if (this.a(var3)) {
            aKc var6 = new aKc();
            ((aKc)var2.peek()).d(var6);
            var2.push(var6);
         } else if (this.b(var3)) {
            if (var2.size() == 1) {
               throw new aKb(var3.cKl, "Invalid closing token");
            }

            var2.pop();
         } else {
            ((aKc)var2.peek()).a((T)var5);
         }
      }

      if (var2.size() != 1) {
         var3.cKl = 0;

         for (aKh var9 : var1) {
            var3.cKj = (T)var9;
            var3.cKl++;
            if (this.a(var3)) {
               throw new aKb(var3.cKl, "Non-closed group");
            }
         }

         throw new aKb(-1, "Non-closed group");
      } else {
         aKc var7 = (aKc)var2.pop();
         this.a(var3, var7);
         return var7;
      }
   }

   private void a(aJZ<T> var1, aKc<T> var2) {
      TreeMap var3 = new TreeMap(Comparator.reverseOrder());
      List var4 = var2.bDM();

      for (int var5 = 0; var5 < var4.size(); var5++) {
         aKc.a var6 = (aKc.a)var4.get(var5);
         if (var6.bDN() == aKc.b.GROUP) {
            this.a(var1, var6.bDO());
         } else if (var6.bDN() == aKc.b.TOKEN) {
            var1.cKj = (T)var6.bDP();
            var1.cKl = var1.cKk.indexOf(var1.cKj);
            int var7 = this.d(var1);
            if (var7 != 0) {
               var3.computeIfAbsent(var7, var0 -> new ArrayList<>()).add(var5);
            }
         }
      }

      for (List var15 : var3.values()) {
         for (int var8 : var15) {
            int var9 = 0;
            int var10 = var4.size() - 1;

            for (int var11 = var8 - 1; var11 >= 0; var11--) {
               aKc.a var12 = (aKc.a)var4.get(var11);
               if (var12 != null && var12.bDN() == aKc.b.TOKEN) {
                  var1.cKj = (T)var12.bDP();
                  var1.cKl = var1.cKk.indexOf(var1.cKj);
                  if (this.c(var1)) {
                     var9 = var11 + 1;
                     break;
                  }
               }
            }

            for (int var17 = var8 + 1; var17 < var4.size(); var17++) {
               aKc.a var19 = (aKc.a)var4.get(var17);
               if (var19 != null && var19.bDN() == aKc.b.TOKEN) {
                  var1.cKj = (T)var19.bDP();
                  var1.cKl = var1.cKk.indexOf(var1.cKj);
                  if (this.c(var1)) {
                     var10 = var17 - 1;
                     break;
                  }
               }
            }

            aKc var18 = new aKc();

            for (int var20 = var9; var20 <= var10; var20++) {
               aKc.a var13 = (aKc.a)var4.set(var20, null);
               var18.a(var13);
            }

            var4.set(var8, new aKc.a(var18));
         }
      }

      this.c(var2);
   }

   private void c(aKc<T> var1) {
      Iterator var2 = var1.bDM().iterator();

      while (var2.hasNext()) {
         aKc.a var3 = (aKc.a)var2.next();
         if (var3 == null) {
            var2.remove();
         } else if (var3.bDN() == aKc.b.GROUP) {
            this.c(var3.bDO());
         }
      }
   }
}
