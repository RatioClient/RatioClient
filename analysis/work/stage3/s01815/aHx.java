package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;

@aBN
public class aHx {
   public String name;
   public List<String> tags;
   public aHx.a sortOrder;
   public UUID playerId;
   public Integer offset = 0;
   public Integer limit = 6;

   public static enum a {
      MOST_RECENT(LC.cW("Most Recent")),
      MOST_POPULAR(LC.cW("Most Popular")),
      LEAST_RECENT(LC.cW("Least Recent")),
      LEAST_POPULAR(LC.cW("Least Popular"));

      private final String niceName;

      private a(String var3) {
         this.niceName = var3;
      }

      public String getNiceName() {
         return this.niceName;
      }
   }
}
