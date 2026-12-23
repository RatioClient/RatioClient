package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;

@aBN
public class dA implements dB {
   String path;
   @Nullable
   List<String> excludeSettings;
   @Nullable
   List<String> conflicts;

   public dA(dA.b var1, @Nullable List<String> var2, @Nullable List<String> var3) {
      this.path = var1.getName();
      this.excludeSettings = var2;
      this.conflicts = var3;
   }

   @Override
   public net.badlion.clientcommon.cef.o gN() {
      return net.badlion.clientcommon.cef.o.OPEN_MENU;
   }

   public static class a {
      String path;
      List<String> oC;

      public a(String var1, List<String> var2) {
         this.path = var1;
         this.oC = var2;
      }
   }

   public static enum b {
      EMOTES,
      MENUS,
      CONTROLS,
      COSMETICS,
      SOCIAL,
      MODS,
      PROFILES,
      PREMIUM,
      EDIT_GUI("editGui");

      String name;

      private b() {
      }

      private b(String var3) {
         this.name = var3;
      }

      public String getName() {
         return this.name != null ? this.name : this.name().toLowerCase(Locale.US);
      }
   }
}
