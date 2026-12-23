package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;

public class aQJ implements Ye {
   private Yc cXE;

   @Override
   public Xk T(int var1, int var2, int var3) {
      return new aQt(new cj(var1, var2, var3));
   }

   @Override
   public Xk ano() {
      return new aQt(cj.a);
   }

   @Override
   public List<Xk> c(Xk var1, Xk var2) {
      Iterable var3 = cj.a(((aQt)var1).bJG(), ((aQt)var2).bJG());
      LinkedList var4 = new LinkedList();

      for (cj var6 : var3) {
         var4.add(new aQt(var6));
      }

      return var4;
   }

   @Override
   public Yc anp() {
      if (this.cXE == null) {
         adp var1 = new adp(0L, adp.a.c, false, false, adr.c);
         ato var2 = new ato(var1, "FakeWorld");
         this.cXE = new aQG(new aQM(this, new aQK(this), var2, new aQL(this), new nt(), false));
      }

      return this.cXE;
   }

   @Override
   public Xi f(double var1, double var3, double var5, double var7, double var9, double var11) {
      return null;
   }
}
