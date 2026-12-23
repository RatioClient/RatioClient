package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@aBN
public class YB {
   public static final int PROFILE_VERSION = 12;
   private String name;
   private String description;
   private List<String> tags = new ArrayList<>();
   private UUID profileUuid = null;
   private Integer version;
   private Integer originalVersion;
   private aBS mcVersionCreatedOn = null;
   private String badlionVersionCreatedOn = null;
   private Long uploadDate = null;
   private String guiScale = null;
   private String iconUrl = null;
   private UUID randomUUID = UUID.randomUUID();
   private transient String author;
   private transient String authorUuid;
   private transient int downloads = 0;
   private transient String profileJsonUrl;
   private transient String profileZipUrl;
   @Deprecated
   private boolean active = false;
   private boolean isPreset = false;
   private int orderPriority = 0;
   private transient WJ iconLocation;
   private transient String iconKey;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public List<String> anF() {
      return this.tags;
   }

   public String anG() {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : this.tags) {
         var1.append(var3);
         var1.append(", ");
      }

      var1.setLength(Math.max(0, var1.length() - 2));
      return var1.toString();
   }

   public void I(List<String> var1) {
      this.tags = var1;
   }

   public UUID anH() {
      return this.profileUuid;
   }

   public void eV(String var1) {
      this.profileUuid = UUID.fromString(var1);
   }

   public UUID randomUUID() {
      if (this.randomUUID == null) {
         this.randomUUID = UUID.randomUUID();
      }

      return this.randomUUID;
   }

   public Integer anI() {
      return this.version;
   }

   public void k(Integer var1) {
      this.version = var1;
   }

   public Integer anJ() {
      return this.originalVersion;
   }

   public void l(Integer var1) {
      this.originalVersion = var1;
   }

   public aBS anK() {
      return this.mcVersionCreatedOn;
   }

   public void a(aBS var1) {
      this.mcVersionCreatedOn = var1;
   }

   public String anL() {
      return this.badlionVersionCreatedOn;
   }

   public void eW(String var1) {
      this.badlionVersionCreatedOn = var1;
   }

   public String amY() {
      return this.author;
   }

   public void eT(String var1) {
      this.author = var1;
   }

   public String anM() {
      return this.authorUuid;
   }

   public void eX(String var1) {
      this.authorUuid = var1;
   }

   public int anN() {
      return this.downloads;
   }

   public void ec(int var1) {
      this.downloads = var1;
   }

   public void anO() {
      this.downloads++;
   }

   public String anP() {
      return this.profileJsonUrl;
   }

   public void eY(String var1) {
      this.profileJsonUrl = var1;
   }

   public String anQ() {
      return this.profileZipUrl;
   }

   public void eZ(String var1) {
      this.profileZipUrl = var1;
   }

   public String anR() {
      return this.iconUrl;
   }

   public void fa(String var1) {
      this.iconUrl = var1;
   }

   public boolean isActive() {
      return this.active;
   }

   public boolean isPreset() {
      return this.isPreset;
   }

   public void ex(boolean var1) {
      this.isPreset = var1;
   }

   public void v(WJ var1) {
      this.iconLocation = var1;
   }

   public WJ Wv() {
      return this.iconLocation;
   }

   public void fb(String var1) {
      this.iconKey = var1;
   }

   public String kr() {
      return this.iconKey;
   }

   public Long anS() {
      return this.uploadDate;
   }

   public void d(Long var1) {
      this.uploadDate = var1;
   }

   public String anT() {
      return this.guiScale;
   }

   public void fc(String var1) {
      this.guiScale = var1;
   }

   public void h(YB var1) {
      this.name = var1.name;
      this.description = var1.description;
      this.tags = new ArrayList<>(var1.tags);
      this.version = var1.version;
      this.originalVersion = var1.originalVersion;
      this.mcVersionCreatedOn = var1.mcVersionCreatedOn;
      this.badlionVersionCreatedOn = var1.badlionVersionCreatedOn;
      this.guiScale = var1.guiScale;
      this.iconUrl = var1.iconUrl;
   }

   public int anU() {
      return this.orderPriority;
   }

   public static String m(Integer var0) {
      if (var0 == null) {
         return "Unknown";
      } else {
         switch (var0) {
            case 0:
               return "Auto";
            case 1:
               return "Small";
            case 2:
               return "Normal";
            case 3:
               return "Large";
            default:
               return var0 + "x";
         }
      }
   }
}
