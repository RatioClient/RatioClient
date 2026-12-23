package net.badlion.a;
import mc.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@aBN
public class aFS {
   private long id;
   private String name;
   private String description;
   private String authorName;
   private String video;
   private String downloadUrl;
   private String rpDownloadUrl;
   private List<String> images;
   private List<aFT> tags;
   private List<String> versions;
   private int likes;
   private int views;
   private int downloads;
   private long createdAt;
   private long updatedAt;
   private boolean liked;
   private final transient Map<String, String> loadedImages = new LinkedHashMap<>();

   public long getId() {
      return this.id;
   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }

   public String amY() {
      return this.authorName;
   }

   public String bxa() {
      return this.video;
   }

   public String bxb() {
      return this.downloadUrl;
   }

   public String bxc() {
      return this.rpDownloadUrl;
   }

   public List<String> Fe() {
      return this.images;
   }

   public List<aFT> anF() {
      return this.tags;
   }

   public List<String> bxd() {
      return this.versions;
   }

   public int bxe() {
      return this.likes;
   }

   public int bxf() {
      return this.views;
   }

   public int anN() {
      return this.downloads;
   }

   public long bxg() {
      return this.createdAt;
   }

   public long bxh() {
      return this.updatedAt;
   }

   public boolean bxi() {
      return this.liked;
   }

   public void hu(boolean var1) {
      this.liked = var1;
   }

   public Map<String, String> bxj() {
      return this.loadedImages;
   }
}
