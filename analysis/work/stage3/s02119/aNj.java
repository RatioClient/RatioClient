package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

public class aNj extends aMd {
   private final aMe<String> cNU = new aMe<>();

   @Override
   protected void bEC() {
      this.a("format", this.cNU, aMp.cQr);
   }

   @Nullable
   public static String bGU() {
      aNj var0 = aMb.b("texture.properties", aNj.class);
      return var0 == null ? null : var0.cNU.get();
   }
}
