package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class aKR implements Comparator<aKP> {
   public int a(aKP var1, aKP var2) {
      int var3 = var1.cLR.get();
      int var4 = var2.cLR.get();
      return var4 == var3 ? var1.bGr().getFileName().compareTo(var2.bGr().getFileName()) : var4 - var3;
   }
}
