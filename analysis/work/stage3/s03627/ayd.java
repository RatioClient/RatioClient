package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;

public class ayd extends axT {
   public ayd(String var1) {
      super(var1);
   }

   @Override
   protected Collection<axS> bmA() {
      String var1 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
      net.badlion.a.ayd.a var2 = (net.badlion.a.ayd.a)db.iR.fromJson(var1, net.badlion.a.ayd.a.class);
      ArrayList var3 = new ArrayList();

      for (ayg var5 : var2.categories) {
         var3.add(var5.bmJ());
      }

      return var3;
   }

   @aBN
   private static class a {
      public List<ayg> categories;
   }
}
