package net.badlion.a;
import mc.*;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Internals;

public final class aiL {
   private static final Lookup biM;

   public static Consumer<? extends Event> a(Method var0, Object var1) {
      try {
         Class var2 = aiF.a(var0, var1.getClass());
         Lookup var3 = biM.in(var0.getDeclaringClass());
         MethodHandle var4 = var3.unreflect(var0);
         CallSite var5 = LambdaMetafactory.metafactory(
            var3,
            "accept",
            MethodType.methodType(Consumer.class, var1.getClass()),
            MethodType.methodType(void.class, Object.class),
            var4,
            MethodType.methodType(void.class, var2)
         );
         return (Consumer)var5.getTarget().invoke((Object)var1);
      } catch (Throwable var7) {
         throw new RuntimeException(var7);
      }
   }

   public static Runnable b(Method var0, Object var1) {
      try {
         Lookup var2 = biM.in(var0.getDeclaringClass());
         MethodHandle var3 = var2.unreflect(var0);
         CallSite var4 = LambdaMetafactory.metafactory(
            var2, "run", MethodType.methodType(Runnable.class, var1.getClass()), MethodType.methodType(void.class), var3, MethodType.methodType(void.class)
         );
         return (Runnable)var4.getTarget().invoke((Object)var1);
      } catch (Throwable var5) {
         throw new RuntimeException(var5);
      }
   }

   static {
      Lookup var0;
      try {
         Field var1 = Lookup.class.getDeclaredField("IMPL_LOOKUP");
         long var2 = Internals.UNSAFE.staticFieldOffset(var1);
         var0 = (Lookup)Internals.UNSAFE.getObject(Lookup.class, var2);
      } catch (Throwable var4) {
         var0 = null;
      }

      biM = var0;
   }
}
