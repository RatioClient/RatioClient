package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.badlion.clientcommon.event.Event;

public class aiH {
   private final Map<aiG.a, aiH.b> biI = new EnumMap<>(aiG.a.class);
   private final Consumer<Class<? extends Event>> biJ;

   public aiH(Consumer<Class<? extends Event>> var1) {
      this.biJ = var1;

      for (aiG.a var5 : aiG.a.values()) {
         this.biI.put(var5, new aiH.b(null));
      }
   }

   public <T extends Event> void a(aiG.a var1, Class<T> var2, Consumer<T> var3) {
      this.biJ.accept(var2);
      this.biI.get(var1).a(var2, var3);
   }

   public <T extends Event> void a(aiG.a var1, T var2, Class<T> var3) {
      this.biI.get(var1).a(var2, var3);
   }

   public void clear() {
      this.biI.values().forEach(aiH.b::clear);
   }

   public void a(aiG.a var1, ajZ var2) {
      this.biJ.accept(eI.class);
      this.biJ.accept(eO.class);
      this.biI.get(var1).a(var2);
   }

   private static class a<T extends Event> {
      private final List<Consumer<T>> biK = new ArrayList<>();

      private a() {
      }

      public void e(Consumer<T> var1) {
         this.biK.add(var1);
      }

      public void a(T var1) {
         for (Consumer var3 : this.biK) {
            var3.accept(var1);
         }
      }
   }

   private static class b {
      private final Map<Class<? extends Event>, aiH.a<? extends Event>> biI = new HashMap<>();
      private final List<ajZ> biL = new ArrayList<>();

      private b() {
      }

      public <T extends Event> void a(Class<T> var1, Consumer<T> var2) {
         this.A(var1).e(var2);
      }

      public <T extends Event> void a(T var1, Class<T> var2) {
         aiH.a var3 = this.z(var2);
         if (var3 != null) {
            var3.a(var1);
         }
      }

      private <T extends Event> aiH.a<T> z(Class<T> var1) {
         return (aiH.a<T>)this.biI.get(var1);
      }

      private <T extends Event> aiH.a<T> A(Class<T> var1) {
         return (aiH.a<T>)this.biI.computeIfAbsent(var1, var0 -> new aiH.a<>(null));
      }

      public void clear() {
         this.biI.clear();
         this.biL.clear();
      }

      public void a(ajZ var1) {
         if (this.biL.isEmpty()) {
            this.a(eO.class, this::d);
            this.a(eI.class, this::a);
         }

         this.biL.add(var1);
      }

      private void d(eO var1) {
         Xl var2 = akc.a(var1.kE(), 0, this.biL);
         if (var2 == null) {
            var1.setCancelled(true);
         } else {
            var1.b(var2);
         }
      }

      private void a(eI var1) {
         Xl var2 = akc.a(var1.kt(), 2, this.biL);
         if (var2 == null) {
            var1.setCancelled(true);
         } else {
            var1.a(var2);
         }
      }
   }
}
