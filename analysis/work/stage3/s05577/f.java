package net.badlion.clientcommon.type.cosmetics.request;
import mc.*;

import java.util.List;
import java.util.UUID;
import net.badlion.a.aBN;

@aBN
public class f {
   private Boolean fullUpdate;
   private List<f.a> players;

   public void Y(Boolean var1) {
      this.fullUpdate = var1;
   }

   public void aC(List<f.a> var1) {
      this.players = var1;
   }

   @aBN
   public static class a {
      private int t;
      private UUID u;

      public a(UUID var1, int var2) {
         this.u = var1;
         this.t = var2;
      }

      public int getType() {
         return this.t;
      }

      public UUID getUuid() {
         return this.u;
      }
   }
}
