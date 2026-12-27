package net.badlion.clientcommon.manager.buffer;
import mc.*;


import java.util.Iterator;

public class f<E> implements Iterable<f.b<E>> {
   static f.b a(f var0) {
      return var0.asV;
   }

   private f.b<E> asV = null;
   private f.b<E> asW = null;
   private int size = 0;

   public void a(f.b<E> var1) {
      this.size++;
      if (this.asV == null) {
         this.asV = var1;
         this.asW = this.asV;
      } else {
         this.asW.d(var1);
         this.asW = var1;
      }
   }

   public void a(f.b<E> var1, f.b<E> var2) {
      this.size++;
      f.b var3 = var1.atb;
      var2.ata = var1;
      var2.atb = var3;
      if (var1 == this.asW) {
         this.asW = var2;
         var1.atb = var2;
      } else {
         var1.atb = var2;
         var3.ata = var2;
      }
   }

   public void b(f.b<E> var1, f.b<E> var2) {
      this.size++;
      f.b var3 = var1.ata;
      var2.ata = var3;
      var2.atb = var1;
      if (var1 == this.asV) {
         this.asV = var2;
         var1.ata = var2;
      } else {
         var1.ata = var2;
         var3.atb = var2;
      }
   }

   public void b(f.b<E> var1) {
      this.size--;
      if (this.asV == var1) {
         this.asV = var1.atb;
      }

      if (this.asW == var1) {
         this.asW = var1.ata;
      }

      f.b var2 = var1.ata;
      f.b var3 = var1.atb;
      if (var2 != null) {
         var2.atb = var3;
      }

      if (var3 != null) {
         var3.ata = var2;
      }

      this.c(var1);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   @Override
   public Iterator<f.b<E>> iterator() {
      return new f.a();
   }

   private void c(f.b<E> var1) {
      var1.ata = null;
      var1.atb = null;
   }

   class a implements Iterator<f.b<E>> {
      f.b<E> asX = f.this.asV;
      f.b<E> asY = null;

      @Override
      public boolean hasNext() {
         return this.asX != null;
      }

      public f.b<E> MB() {
         f.b var1 = this.asX;
         this.asY = var1;
         this.asX = this.asX.atb;
         return var1;
      }

      @Override
      public f.b<E> next() {
         return this.MB();
      }

      @Override
      public void remove() {
         if (this.asY != null) {
            f.this.b(this.asY);
         }
      }
   }

   public static class b<E> {
      f.b<E> ata = null;
      f.b<E> atb = null;
      E atc;

      public b(E var1) {
         this.atc = (E)var1;
      }

      void d(f.b<E> var1) {
         this.atb = var1;
         var1.ata = this;
      }

      public E getItem() {
         return this.atc;
      }
   }
}
