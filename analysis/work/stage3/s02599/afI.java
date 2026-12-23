package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class afI implements Comparator<afK> {
   public int a(afK var1, afK var2) {
      return var1.getName().compareTo(var2.getName());
   }
}
