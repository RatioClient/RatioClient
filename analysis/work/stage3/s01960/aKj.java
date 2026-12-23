package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class aKj<V> {
   private final List<V[]> cKq = new ArrayList();

   private aKj(V... var1) {
      this.cKq.add(var1);
   }

   public static <V> aKj<V> o(V... var0) {
      return new aKj<>((V[])var0);
   }

   public aKj<V> p(V... var1) {
      this.cKq.add(var1);
      return this;
   }

   public int U(V var1) {
      for (int var2 = 0; var2 < this.cKq.size(); var2++) {
         Object[] var3 = (Object[])this.cKq.get(var2);

         for (Object var7 : var3) {
            if (Objects.equals(var7, var1)) {
               return this.cKq.size() - var2;
            }
         }
      }

      return 0;
   }
}
