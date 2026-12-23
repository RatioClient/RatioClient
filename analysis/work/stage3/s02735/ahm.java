package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class ahm implements ahg {
   private final int bfi;
   private final int index;
   private final Map<String, aim<Object>> bfp;
   private final Map<String, aim<Object>> bfq = new HashMap<>();
   private boolean bfh;

   private static String a(ahL var0) {
      assert var0 != null;

      ahM var1 = var0.aBu();
      return (var1 != null ? var1.getId() + ":" : "") + var0.getId();
   }

   public static ahm.a d(ahE var0, ahD var1) {
      return new ahm.a(var0.aAW().getPaths().indexOf(var0), Iterables.indexOf(var0.aAX(), Predicates.equalTo(var1)), null);
   }

   ahm(int var1, int var2, Map<String, aim<Object>> var3) {
      this.bfi = var1;
      this.index = var2;
      this.bfp = var3;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      ahE var2 = var1.getPaths().get(this.bfi);
      ahD var3 = (ahD)Iterables.get(var2.aAX(), this.index);

      for (Entry var5 : this.bfp.entrySet()) {
         ahL var6 = var1.gl((String)var5.getKey());
         if (var6 == null) {
            throw new IllegalStateException("Property " + (String)var5.getKey() + " unknown.");
         }

         aim var7 = (aim)var5.getValue();
         this.bfq.put((String)var5.getKey(), var3.d(var6));
         if (var7.isPresent()) {
            var3.b(var6, var7.get());
         } else {
            var3.e(var6);
         }
      }

      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      ahE var2 = var1.getPaths().get(this.bfi);
      ahD var3 = (ahD)Iterables.get(var2.aAX(), this.index);

      for (Entry var5 : this.bfq.entrySet()) {
         ahL var6 = var1.gl((String)var5.getKey());
         if (var6 == null) {
            throw new IllegalStateException("Property " + (String)var5.getKey() + " unknown.");
         }

         aim var7 = (aim)var5.getValue();
         this.bfp.put((String)var5.getKey(), var3.d(var6));
         if (var7.isPresent()) {
            var3.b(var6, var7.get());
         } else {
            var3.e(var6);
         }
      }

      this.bfh = false;
   }

   public static class a {
      private final int bfi;
      private final int bfr;
      private final Map<String, aim<Object>> bfs = new HashMap<>();

      private a(int var1, int var2) {
         this.bfi = var1;
         this.bfr = var2;
      }

      public <T> ahm.a a(ahL<T> var1, T var2) {
         this.bfs.put(ahm.a(var1), aim.F(var2));
         return this;
      }

      public ahm.a c(ahL var1) {
         this.bfs.put(ahm.a(var1), aim.aCm());
         return this;
      }

      public ahm aAU() {
         return new ahm(this.bfi, this.bfr, this.bfs);
      }
   }
}
