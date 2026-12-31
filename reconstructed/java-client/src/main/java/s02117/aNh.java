package net.badlion.a;
import mc.*;

import java.io.IOException;


import java.util.List;
import java.util.Map;

public class aNh extends aMd {
   public final aMe<Map<Integer, List<String>>> cSd = new aMe<>();

   public aNh(String var1, List<String> var2) throws IOException {
      this.c(aMb.a.d(var1, var2));
      this.bEC();
      this.bGm();
   }

   @Override
   protected void bEC() {
      this.a("item.", this.cSd, aMp.b(aMp.cQo, aMp.a(aMp.cQz)));
   }
}
