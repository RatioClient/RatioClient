package net.badlion.clientcommon.type.cosmetics.response;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.aBN;

@aBN
public class d {
   private List<d.a> images = new ArrayList<>();

   public List<d.a> Fe() {
      return this.images;
   }

   @aBN
   public class a {
      private String url;
      private long upload_time;
      private String state;
      private String name;
      private int id;

      public String getUrl() {
         return this.url;
      }

      public long bwU() {
         return this.upload_time;
      }

      public String getState() {
         return this.state;
      }

      public String getName() {
         return this.name;
      }

      public int getId() {
         return this.id;
      }
   }
}
