package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.Iterator;

final class Xs implements Function<Xl, Iterator<Xl>> {
   Xs(Xl var1, boolean var2) {
      this.aNX = var1;
      this.aNJ = var2;
   }

   public Iterator<Xl> t(Xl var1) {
      return Xl.b(this.aNX, var1, this.aNJ);
   }
}
