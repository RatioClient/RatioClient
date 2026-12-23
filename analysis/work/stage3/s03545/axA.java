package net.badlion.a;
import mc.*;

class axA implements Runnable {
   axA(axy var1, axB var2, String var3) {
      this.cmD = var1;
      this.cmE = var2;
      this.cmF = var3;
   }

   @Override
   public void run() {
      try {
         String var1 = db.getInstance().getWrapper().spotifyRequest(db.iR.toJson(this.cmE));
         axD var2 = (axD)db.iR.fromJson(var1, axD.class);
         axy.eR().info("RES " + var2.success + " ERR " + var2.error);
         if (!var2.success) {
            String var3 = var2.error;
            switch (var3) {
               case "UNKNOWN_ERROR":
               case "SPOTIFY_ERROR":
               case "failed":
                  axy.a(this.cmD, LC.b("Unable to {0} due to unknown error.", this.cmF));
                  break;
               case "NO_ACTIVE_DEVICES":
                  axy.a(this.cmD, LC.b("Unable to {0} because Spotify was unable to find any active devices.", this.cmF));
                  break;
               case "NOT_PREMIUM":
                  axy.a(this.cmD, LC.b("You must be a Spotify Premium to {0}.", this.cmF));
                  break;
               case "RATE_LIMIT":
                  axy.a(this.cmD, LC.b("Your {0} was denied due to Spotify rate limits. Please try again shortly.", this.cmF));
                  break;
               case "rate_limited":
                  axy.a(this.cmD, LC.b("Please do not spam the requests."));
            }
         }
      } catch (Exception var5) {
         axy.eR().info("[Music] Error changing " + this.cmE.type + " state.");
         axy.eR().catching(var5);
      }
   }
}
