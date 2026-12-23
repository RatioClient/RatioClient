package net.badlion.a;
import mc.*;

import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class anG implements anB<anF> {
   @Override
   public Stream<anF> aPZ() {
      return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new anE(), 0), false);
   }

   public anF ai(int var1, int var2, int var3) {
      return new anF(var1, var2, var3);
   }
}
