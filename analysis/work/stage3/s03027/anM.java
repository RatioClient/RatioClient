package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class anM {
   @Nullable
   private final ajX bCg;
   private final boolean bCh;

   private anM(@Nullable ajX var1, boolean var2) {
      this.bCg = var1;
      this.bCh = var2;
   }

   public static anM a(@NotNull ajX var0) {
      return new anM(var0, false);
   }

   public static anM aQq() {
      return new anM(null, true);
   }

   public static anM aQr() {
      return new anM(null, false);
   }

   public static anM ie(String var0) {
      return var0.equals("ALL") ? aQq() : a(ajX.valueOf(var0));
   }

   public boolean b(ajX var1) {
      return this.bCh || this.bCg != null;
   }

   public boolean c(ajX var1) {
      return this.bCh || this.bCg == var1;
   }
}
