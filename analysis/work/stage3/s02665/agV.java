package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import net.badlion.clientcommon.util.Pair;

public class agV {
   private static final LinkedList<agS> bem = new LinkedList<>();

   public static void a(agS var0, ahH var1) {
      bem.add(var0);
      agU var2 = new agU(var0, true);
      agU var3 = new agU(var0, false);
      var1.c(new Pair<>(var2, var3));
   }

   public static void a(agS var0) {
      bem.remove(var0);
   }

   public static void aF() {
      bem.clear();
   }

   public static LinkedList<agS> aAC() {
      return bem;
   }
}
