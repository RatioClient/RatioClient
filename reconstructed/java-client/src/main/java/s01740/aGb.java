package net.badlion.a;
import mc.*;


@aBN
public class aGb {
   public static final aGb.a DEFAULT_ICON = new aGb.a(-1, "", null);
   private aGg state;
   private String name;
   private aGe onlineStatus;
   private boolean playing;
   private boolean favorite;
   private String server;
   private boolean insider;
   private long lastOnline;
   private aGb.a iconData;

   public aGg bxs() {
      return this.state;
   }

   public String getName() {
      return this.name;
   }

   public aGe bxt() {
      return this.onlineStatus;
   }

   public boolean bxp() {
      return this.playing;
   }

   public boolean isFavorite() {
      return this.favorite;
   }

   public String getServer() {
      return this.server;
   }

   public boolean yY() {
      return this.insider;
   }

   public long bxq() {
      return this.lastOnline;
   }

   public aGb.a bxr() {
      return this.iconData == null ? DEFAULT_ICON : this.iconData;
   }

   @aBN
   public static class a {
      private final int id;
      private final String extraData;

      private a(int var1, String var2) {
         this.id = var1;
         this.extraData = var2;
      }

      a(int var1, String var2, aGc var3) {
         this(var1, var2);
      }

      public int getId() {
         return this.id;
      }

      public String bxu() {
         return this.extraData;
      }
   }
}
