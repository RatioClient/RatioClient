package net.badlion.a;
import mc.*;

@aBN
public class Nq {
   private final Nq.a type;
   private final String mcVersion;
   private final String serverIp;
   private final String resolvedServerIp;

   public Nq() {
      String var1 = db.minecraft.Vy();
      this.type = Nq.a.resolve(var1);
      this.mcVersion = db.getInstance().fr().toFormattedString();
      if (this.type == Nq.a.MULTIPLAYER_SERVER) {
         this.serverIp = var1;
         this.resolvedServerIp = var1;
      } else {
         this.serverIp = this.resolvedServerIp = null;
      }
   }

   public void send() {
      if (this.type != Nq.a.NONE) {
         db.getInstance().fn().a(No.GAME_SESSION, db.iR.toJsonTree(this).getAsJsonObject());
      }
   }

   @aBN
   public static enum a {
      SINGLEPLAYER,
      REALMS,
      MULTIPLAYER_SERVER,
      LAN,
      NONE;

      public static Nq.a resolve(String var0) {
         switch (var0) {
            case "Realms":
               return REALMS;
            case "LAN":
               return LAN;
            case "Singleplayer":
               return SINGLEPLAYER;
            case "Not Connected":
               return NONE;
            default:
               return MULTIPLAYER_SERVER;
         }
      }
   }
}
