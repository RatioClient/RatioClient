package net.badlion.a;
import mc.*;


import com.google.common.base.Function;
import mc.amo;
import com.google.common.collect.Lists;
import java.util.List;

public class cG {
   private static final Function<amo, Iterable<Comparable>> ik = new cH();

   public static List<Iterable<Comparable>> c(List<amo> var0) {
      return Lists.transform(var0, ik);
   }
}
