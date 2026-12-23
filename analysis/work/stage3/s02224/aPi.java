package net.badlion.a;
import mc.*;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;

public class aPi implements VA {
   private static final Field cUW;
   private final bnp cUX;

   public aPi(bnp var1) {
      this.cUX = var1;
   }

   @Override
   public void a(VL var1, VA.a var2, boolean var3) {
      this.cUX.a(((avm)var1.adv()).e(), new aPj(this, var2), var3);
   }

   private Map<String, String> a(MinecraftProfileTexture var1) {
      Field var2 = cUW;
      Map var3 = null;
      if (var2 != null) {
         try {
            var3 = (Map)var2.get(var1);
         } catch (Exception var5) {
         }
      }

      return var3 == null ? Collections.emptyMap() : var3;
   }

   static {
      Field var0;
      try {
         var0 = MinecraftProfileTexture.class.getDeclaredField("metadata");
         var0.setAccessible(true);
      } catch (Exception var2) {
         var0 = null;
      }

      cUW = var0;
   }
}
