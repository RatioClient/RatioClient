package net.badlion.a;
import mc.*;

import com.google.common.collect.Iterators;
import java.util.Iterator;

class aOM implements Iterable<Ve> {
   aOM(aOL var1) {
      this.cUw = var1;
   }

   @Override
   public Iterator<Ve> iterator() {
      return Iterators.transform(zw.e.iterator(), new aON(this));
   }
}
