package net.badlion.a;
import mc.*;


import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Lp {
   private Set<Integer> ary = new HashSet<>();
   private List<Lp.a> arz = new LinkedList<>();

   public void k(int var1, boolean var2) {
      if (var1 >= 0) {
         if (!var2) {
            this.ary.remove(var1);
         } else {
            if (this.ary.contains(var1)) {
               return;
            }

            this.ary.add(var1);
         }

         this.l(var1, var2);
      }
   }

   private void l(int var1, boolean var2) {
      for (Lp.a var4 : this.arz) {
         if (db.jG.j(var4.alF) == var1) {
            var4.arA.da(var2);
         }
      }
   }

   public void a(Xv.a var1, Lp.b var2) {
      this.arz.add(new Lp.a(var1, var2, null));
   }

   public void a(Lp.b var1) {
      Iterator var2 = this.arz.iterator();

      while (var2.hasNext()) {
         Lp.a var3 = (Lp.a)var2.next();
         if (var3.arA.equals(var1)) {
            var2.remove();
         }
      }
   }

   private static class a {
      private final Xv.a alF;
      private final Lp.b arA;

      private a(Xv.a var1, Lp.b var2) {
         this.alF = var1;
         this.arA = var2;
      }

      a(Xv.a v0, Lp.b v1, Lq v2) {
         this(v0, v1);
      }
   }

   public interface b {
      void da(boolean var1);
   }
}
