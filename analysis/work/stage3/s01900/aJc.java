package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aJc {
   private final aJh cBG;

   public aJc(aJh var1) {
      this.cBG = var1;
   }

   public <I> void b(Class<I> var1, net.badlion.clientcommon.util.ac<I> var2) {
      db.getInstance().fj().a(this.cBG, this.D(var1), var1, var2);
   }

   public <O, I> String a(O var1, Class<I> var2, net.badlion.clientcommon.util.ac<I> var3) {
      return db.getInstance().fj().a(this.cBG, this.D(var1.getClass()), var1, var2, var3);
   }

   public <O> String a(@NotNull O var1, @Nullable Runnable var2) {
      return db.getInstance().fj().a(this.cBG, this.D(var1.getClass()), var1, var2);
   }

   public <O> void L(@NotNull O var1) {
      this.a(var1, null);
   }

   private String D(Class<?> var1) {
      aJe var2 = var1.getAnnotation(aJe.class);
      if (var2 == null) {
         throw new IllegalStateException(var1.getName() + " doesn't have a @StreamsMessageType annotation!");
      } else {
         return var2.value();
      }
   }
}
