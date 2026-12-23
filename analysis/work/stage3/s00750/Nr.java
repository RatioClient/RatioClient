package net.badlion.a;
import mc.*;

@aBN
public class Nr {
   private final String gameType;
   private final String mcVersion;

   public Nr(String var1) {
      this.gameType = var1;
      this.mcVersion = db.getInstance().fr().toFormattedString();
   }
}
