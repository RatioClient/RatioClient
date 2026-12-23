package net.badlion.a;
import mc.*;

public class aae implements ZT<aCN> {
   public aCN f(Object[] var1) {
      if (var1.length == 0) {
         return new aCN();
      } else {
         return !(var1[0] instanceof Integer) ? new aCN() : new aCN((Integer)var1[0]);
      }
   }
}
