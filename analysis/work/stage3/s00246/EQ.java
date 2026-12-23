package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;

class EQ implements Predicate<Character> {
   public boolean apply(Character var1) {
      return '0' <= var1 && var1 <= '9' || var1 == '.' || var1 == '-';
   }
}
