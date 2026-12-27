package net.badlion.a;
import mc.*;


import java.util.Iterator;
import java.util.NoSuchElementException;

class Xr implements Iterator<Xl.a> {
   public Xl.a next() {
      return this.ajH();
   }





   private final Xl aNK;
   private final Iterator aNW;
   Xr(Xl var1, Iterator var2) {
      this.aNK = var1;
      this.aNW = var2;
   }

   @Override
   public boolean hasNext() {
      return this.aNW.hasNext();
   }

   public Xl.a ajH() {
      if (!this.hasNext()) {
         throw new NoSuchElementException("No more elements in Iterator!");
      } else {
         Xl var1 = (Xl)this.aNW.next();
         String var2 = "";
         if (!var1.ajx()) {
            var2 = var1.ajo();
         } else {
            var2 = var1.getString();
         }

         return new Xl.a(var2, var1.ajw());
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException("Use map() to remove parts of a component!");
   }
}
