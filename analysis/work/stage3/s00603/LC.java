package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;

public class LC {
   public static String b(String var0, Object... var1) {
      if (db.jM == null) {
         throw new NullPointerException(
            "Cannot translate as translations manager is null!, If this is generated at startup use Translate.scan and Translate.translate instead"
         );
      } else {
         return db.jM.c(var0, var1);
      }
   }

   public static String cW(String var0) {
      return var0;
   }

   @aBP
   public static String translate(String var0, Object... var1) {
      return db.jM.c(var0, var1);
   }

   public static List<String> u(List<String> var0) {
      LinkedList var1 = new LinkedList();

      for (String var3 : var0) {
         var1.add(db.jM.c(var3));
      }

      return var1;
   }
}
