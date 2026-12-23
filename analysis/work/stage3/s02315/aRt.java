package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class aRt implements aRs {
   private final aQR daj;
   private final Object dak;

   public aRt(Object var1, aQR var2) {
      this.dak = var1;
      this.daj = var2;
   }

   @Override
   public Set<String> getKeys() {
      return this.daj.J(this.dak);
   }

   @Override
   public aRs nr(String var1) {
      Object var2 = this.daj.a(this.dak, var1);
      return (aRs)(var2 == null ? aRr.dai : new aRt(var2, this.daj));
   }

   @Override
   public <T> List<T> ns(String var1) {
      List var2 = this.daj.b(this.dak, var1);
      if (var2 == null) {
         return Collections.emptyList();
      } else {
         ArrayList var3 = new ArrayList();

         for (Object var5 : var2) {
            var3.add(var5);
         }

         return var3;
      }
   }

   @Override
   public List<aRs> nt(String var1) {
      List var2 = this.daj.b(this.dak, var1);
      if (var2 == null) {
         return Collections.emptyList();
      } else {
         ArrayList var3 = new ArrayList();

         for (Object var5 : var2) {
            var3.add(new aRt(var5, this.daj));
         }

         return var3;
      }
   }

   @Override
   public String getString(String var1, String var2) {
      String var3 = this.daj.c(this.dak, var1);
      return var3 == null ? var2 : var3;
   }

   @Override
   public Integer a(String var1, Integer var2) {
      Integer var3 = this.daj.d(this.dak, var1);
      return var3 == null ? var2 : var3;
   }

   @Override
   public Long getLong(String var1, Long var2) {
      Long var3 = this.daj.e(this.dak, var1);
      return var3 == null ? var2 : var3;
   }

   @Override
   public Double a(String var1, Double var2) {
      Double var3 = this.daj.f(this.dak, var1);
      return var3 == null ? var2 : var3;
   }

   @Override
   public Boolean c(String var1, Boolean var2) {
      Boolean var3 = this.daj.g(this.dak, var1);
      return var3 == null ? var2 : var3;
   }

   @Override
   public byte[] getByteArray(String var1) {
      return this.daj.h(this.dak, var1);
   }

   @Override
   public boolean ej(String var1) {
      return this.daj.i(this.dak, var1);
   }

   @Override
   public byte b(String var1, byte var2) {
      Byte var3 = this.daj.j(this.dak, var1);
      return var3 == null ? var2 : var3;
   }

   public static <T> List<T> a(Object var0, aQR var1) {
      List var2 = (List)var0;
      if (var2 == null) {
         return Collections.emptyList();
      } else {
         ArrayList var3 = new ArrayList();

         for (Object var5 : var2) {
            var3.add(var5);
         }

         return var3;
      }
   }
}
