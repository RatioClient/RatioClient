package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.Iterator;
import java.util.List;

public class aQw implements Xt {
   private List<ava> cXm;
   private Iterator<ava> cKv;

   public aQw(List<ava> var1) {
      this.cXm = var1;
      this.cKv = this.cXm.iterator();
   }

   @Override
   public boolean isEmpty() {
      return this.cXm.isEmpty();
   }

   @Override
   public boolean hasNext() {
      return this.cKv.hasNext();
   }

   @Override
   public Xl ajI() {
      return new aQu(this.cKv.next().a());
   }

   @Override
   public void a(Function<Xl, Xl> var1, int var2) {
      while (this.cKv.hasNext()) {
         ava var3 = this.cKv.next();
         Xl var4 = (Xl)var1.apply(new aQu(var3.a()));
         var3.b = (eu)var4.ajt();
         if (--var2 != 0) {
            continue;
         }
         break;
      }

      this.ajJ();
   }

   @Override
   public void remove() {
      this.cKv.remove();
   }

   @Override
   public void ajJ() {
      this.cKv = this.cXm.iterator();
   }
}
