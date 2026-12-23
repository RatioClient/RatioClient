package net.badlion.a;
import mc.*;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.badlion.clientcommon.event.Event;

public final class aiF {
   private static List<Class<?>> getAllSuperclasses(Class<?> var0) {
      ArrayList var1 = new ArrayList();

      do {
         var1.add(var0);
         var0 = var0.getSuperclass();
      } while (var0 != null);

      return var1;
   }

   public static void b(Class<?> var0, Class<? extends Annotation> var1) {
      for (Class var3 : getAllSuperclasses(var0)) {
         for (Method var7 : var3.getDeclaredMethods()) {
            if (var7.isAnnotationPresent(var1) && Modifier.isStatic(var7.getModifiers())) {
               throw new IllegalStateException(
                  "All methods annotated with @" + var1.getName() + " must not be static (" + var3.getName() + "#" + var7.getName() + ")"
               );
            }
         }
      }
   }

   public static void c(Class<?> var0, Class<? extends Annotation> var1) {
      for (Class var3 : getAllSuperclasses(var0)) {
         for (Field var7 : var3.getDeclaredFields()) {
            if (var7.isAnnotationPresent(var1) && Modifier.isFinal(var7.getModifiers())) {
               throw new IllegalStateException(
                  "All fields annotated with @" + var1.getName() + " must not be final (" + var3.getName() + "#" + var7.getName() + ")"
               );
            }
         }
      }
   }

   public static void d(Class<?> var0, Class<? extends Annotation> var1) {
      for (Class var3 : getAllSuperclasses(var0)) {
         for (Field var7 : var3.getDeclaredFields()) {
            if (var7.isAnnotationPresent(var1) && Modifier.isStatic(var7.getModifiers())) {
               throw new IllegalStateException(
                  "All fields annotated with @" + var1.getName() + " must not be static (" + var3.getName() + "#" + var7.getName() + ")"
               );
            }
         }
      }
   }

   public static Stream<Method> e(Class<?> var0, Class<? extends Annotation> var1) {
      return getAllSuperclasses(var0).stream().flatMap(var0x -> Arrays.stream(var0x.getDeclaredMethods())).filter(var1x -> var1x.isAnnotationPresent(var1));
   }

   public static Stream<Field> f(Class<?> var0, Class<? extends Annotation> var1) {
      return getAllSuperclasses(var0).stream().flatMap(var0x -> Arrays.stream(var0x.getDeclaredFields())).filter(var1x -> var1x.isAnnotationPresent(var1));
   }

   public static Class<? extends Event> a(Method var0, Class<?> var1) {
      Class[] var2 = var0.getParameterTypes();
      if (var2.length == 0) {
         throw new IllegalStateException("EventHandler " + var1.getName() + "#" + var0.getName() + " has no parameters");
      } else if (var2.length != 1) {
         throw new IllegalStateException("EventHandler " + var1.getName() + "#" + var0.getName() + " has an incorrect number of parameters (expected 1)");
      } else if (!Event.class.isAssignableFrom(var2[0])) {
         throw new IllegalStateException("EventHandler " + var1.getName() + "#" + var0.getName() + " parameter is not an instance of Event!");
      } else {
         return var2[0];
      }
   }
}
