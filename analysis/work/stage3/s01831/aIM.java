package net.badlion.a;
import mc.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@aBN
public class aIM {
   public long rp_id;
   public String website_name;
   public String ingame_name;
   public int size;
   public String thumbnail;
   public List<aIM.a> screenshots;
   public long download;
   public String description;
   public String category;
   public Integer rating;
   public String tags;
   public UUID creator;
   public String creator_name;
   public Date created_at;
   public Date updated_at;
   public transient String thumbnailKey;
   public transient boolean thumbnailLoaded = false;
   public transient boolean downloadingThumbnail;
   public transient boolean downloading;
   public transient Boolean downloaded;
   public transient volatile int downloadProgress;

   @aBN
   public static class a {
      public Date created_at;
      public String image_url;
      public transient boolean loaded = false;
      public transient String screenshotKey;
      public transient int width;
      public transient int height;
   }
}
