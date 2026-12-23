package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.List;

final class aoL implements Function<List<String>, Boolean> {
   public Boolean an(List<String> var1) {
      String var2 = (String)var1.get(var1.size() - 1);
      return var2.contains("HELMET") || var2.contains("CHESTPLATE") || var2.contains("LEGGINGS") || var2.contains("BOOTS");
   }
}
