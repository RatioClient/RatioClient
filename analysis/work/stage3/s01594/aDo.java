package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class aDo {
   private final Map<aNH, List<aCU>> cuP = new EnumMap<>(aNH.class);
   private final List<aCU> cuQ;

   public aDo(List<aCU> var1) {
      for (aCU var3 : var1) {
         List var4 = this.cuP.computeIfAbsent(var3.brv(), var0 -> new ArrayList<>());
         if (var3.isActive()) {
            var4.add(var3);
         }
      }

      this.cuQ = this.cuP.values().stream().flatMap(Collection::stream).filter(aCU::isActive).collect(Collectors.toList());
   }

   public List<aCU> f(aNH var1) {
      return this.cuP.get(var1);
   }

   public List<aCU> buE() {
      return this.cuQ;
   }
}
