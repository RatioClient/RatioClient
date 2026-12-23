package net.badlion.a;
import mc.*;

import java.util.Comparator;
import java.util.Map.Entry;

class YP implements Comparator<Entry<String, YQ>> {
   YP(YO var1) {
      this.aSd = var1;
   }

   public int compare(Entry<String, YQ> var1, Entry<String, YQ> var2) {
      return Boolean.compare(((YQ)var1.getValue()).aoy(), ((YQ)var2.getValue()).aoy());
   }
}
