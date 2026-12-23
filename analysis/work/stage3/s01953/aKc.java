package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class aKc<T extends aKh<?, ?>> {
   private final List<aKc.a<T>> nodes = new ArrayList<>();

   public void d(aKc<T> var1) {
      this.nodes.add(new aKc.a<>(var1));
   }

   public void a(T var1) {
      this.nodes.add(new aKc.a<>((T)var1));
   }

   public void a(aKc.a<T> var1) {
      this.nodes.add(var1);
   }

   public List<aKc.a<T>> bDM() {
      return this.nodes;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (aKc.a var3 : this.nodes) {
         if (var3.bDN() == aKc.b.GROUP) {
            var1.append("(").append(var3.bDO().toString()).append(")");
         } else {
            var1.append(var3.bDP().getValue());
         }

         var1.append(" ");
      }

      return var1.toString();
   }

   public static class a<T extends aKh<?, ?>> {
      private aKc.b cKn;
      private aKc<T> cKo = null;
      private T cKp = (T)null;

      public a(aKc<T> var1) {
         this.cKo = var1;
         this.cKn = aKc.b.GROUP;
      }

      public a(T var1) {
         this.cKp = (T)var1;
         this.cKn = aKc.b.TOKEN;
      }

      public aKc.b bDN() {
         return this.cKn;
      }

      public aKc<T> bDO() {
         return this.cKo;
      }

      public T bDP() {
         return this.cKp;
      }

      @Override
      public String toString() {
         return this.cKn == aKc.b.GROUP ? this.cKo.toString() : this.cKp.toString();
      }
   }

   @aBN
   public static enum b {
      GROUP,
      TOKEN;
   }
}
