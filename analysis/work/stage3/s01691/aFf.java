package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aFf extends aEJ.a<NH> {
   aFf(Class var1) {
      super(var1);
   }

   @Override
   public NH b(aFj var1) {
      float var2 = ThreadLocalRandom.current().nextFloat();
      return (NH)(var2 < 0.7 ? (var2 < 0.2F ? new On() : new Oo(aCN.afV)) : new Om(aCN.afV));
   }
}
