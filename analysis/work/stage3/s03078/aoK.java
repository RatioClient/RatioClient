package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.List;

final class aoK implements Function<List<String>, Boolean> {
   public Boolean an(List<String> var1) {
      String var2 = (String)var1.get(var1.size() - 1);
      return var2.contains("SWORD") || var2.contains("BOW");
   }
}
