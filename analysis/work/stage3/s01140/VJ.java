package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

public interface VJ {
   void ec(String var1);

   void ed(String var1);

   void ee(String var1);

   void i(Xl var1);

   void setVersion(int var1);

   void ef(String var1);

   void i(BufferedImage var1);

   void eg(String var1);

   void eh(String var1);

   void dH(boolean var1);

   void o(long var1);

   void dI(boolean var1);

   void cW(int var1);

   void dJ(boolean var1);

   String getServerName();

   String Vy();

   String adc();

   Xl add();

   int getVersion();

   String ade();

   BufferedImage adf();

   String adg();

   String adh();

   boolean adi();

   long adj();

   boolean adk();

   int adl();

   boolean adm();

   VJ.a adn();

   VJ.b ado();

   void connect();

   boolean adp();

   public static enum a {
      NORMAL,
      LAN_DETECTED,
      LAN_SCANNING;
   }

   public static enum b {
      ENABLED(LC.cW("Enabled")),
      DISABLED(LC.cW("Disabled")),
      PROMPT(LC.cW("Prompt"));

      private final String message;

      private b(String var3) {
         this.message = var3;
      }

      public String getMessage() {
         return LC.translate(this.message);
      }
   }
}
