package net.badlion.clientcommon.type.cosmetics.request;
import mc.*;

import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aNH;

@aBN
public class c {
   private List<c.a> cosmetics;

   public c(List<c.a> var1) {
      this.cosmetics = var1;
   }

   public static class a {
      private int cosmeticId;
      private aNH type;

      public a(int var1, aNH var2) {
         this.cosmeticId = var1;
         this.type = var2;
      }
   }
}
