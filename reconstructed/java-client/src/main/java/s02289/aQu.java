package net.badlion.a;
import mc.*;
import mc.eu;
import mc.ex;
import mc.ey;
import mc.ez;
import mc.fa;
import mc.fb;


import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class aQu extends Xl {
   public Xl a(String var1, Xu var2) {
      return this.b(var1, var2);
   }


   private static final Function<eu, Xl> ik = new aQv();
   private final eu cXl;

   public aQu(eu var1) {
      this.cXl = var1;
   }

   @Override
   public boolean ajn() {
      return false;
   }

   @Override
   public String getString() {
      return this.cXl.e();
   }

   @Override
   public String ajo() {
      return this.cXl.c();
   }

   @Override
   public String ajq() {
      return this.cXl.d();
   }

   @Override
   public List<Xl> ajr() {
      List var1 = this.cXl.a();
      return var1.isEmpty() ? Collections.emptyList() : Lists.transform(var1, ik);
   }

   @Override
   public void ajs() {
      this.cXl.a().clear();
   }

   @Override
   public Date getDate() {
      return this.cXl.getDate();
   }

   public eu bJH() {
      return this.cXl;
   }

   @Override
   public Xl aju() {
      return new aQu(this.cXl.f());
   }

   @Override
   public Xl ajv() {
      return new aQu(this.cXl.createShallowCopy());
   }

   @Override
   public Xu ajw() {
      return new aQx(this.cXl.b());
   }

   @Override
   public void c(Xu var1) {
      this.cXl.a((ez)var1.ajS());
   }

   @Override
   public boolean ajx() {
      return this.cXl instanceof fa;
   }

   @Override
   public boolean ajy() {
      return this.cXl instanceof fb;
   }

   @Override
   public String ajz() {
      return this.cXl.getClass().getName();
   }

   @Override
   public Xl s(Xl var1) {
      if (var1 == null) {
         return this;
      } else {
         aQu var2 = null;
         if (var1 instanceof aQu) {
            var2 = (aQu)var1;
         } else {
            for (Xl.a var4 : var1) {
               if (var2 == null) {
                  var2 = this.b(var4.text, var4.aNY);
               } else {
                  var2.s(this.b(var4.text, var4.aNY));
               }
            }
         }

         if (var2 == null) {
            return this;
         } else {
            this.cXl.a(var2.cXl);
            return this;
         }
      }
   }

   @Override
   public void setDate(Date var1) {
      this.cXl.setDate(var1);
   }

   @Override
   public String ajA() {
      return eu.a.a(this.cXl);
   }

   public aQu b(String var1, Xu var2) {
      aQu var3 = new aQu(new fa(var1));
      var3.c(var2);
      return var3;
   }

   @Override
   public <T> void a(Xg<T> var1, T var2) {
      net.badlion.clientcommon.util.Z.a(this, var1, var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aQu var2 = (aQu)var1;
         return Objects.equals(this.cXl, var2.cXl);
      } else {
         return false;
      }
   }

   @Override
   public void a(WW var1) {
      eu var2 = this.cXl;
      if (var2 instanceof fa) {
         var1.eD(var2.e());
      } else if (var2 instanceof fb) {
         fb var3 = (fb)var2;
         var1.g(var3.i(), net.badlion.clientcommon.util.ab.m(var3.j()));
      } else if (var2 instanceof ey) {
         var1.d(((ey)var2).g(), null);
      } else {
         if (!(var2 instanceof ex)) {
            throw new IllegalStateException();
         }

         ex var4 = (ex)var2;
         var1.q(var4.g(), var4.h());
      }

      var1.b(this.ajw().ajK());
   }

   @Override
   public Iterator<Xl> ajD() {
      return Iterators.transform(this.cXl.iterator(), ik);
   }

   public Object ajt() {
      return this.bJH();
   }
}
