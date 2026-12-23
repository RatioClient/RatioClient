package net.badlion.a;
import mc.*;

public class apg {
   private final apk bEU;
   private final String text;

   public apg(String var1, apk var2) {
      this.bEU = var2;
      this.text = var1;
   }

   public apk aSA() {
      return this.bEU;
   }

   public String getText() {
      return this.text;
   }

   public int getWidth() {
      int var1 = (int)ais.bhB.iC(this.text);
      if (this.bEU == apk.PLAYER && !db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arN()) {
         var1 += 10;
      }

      if (this.bEU == apk.TEXT) {
         var1 += 4;
      }

      return var1;
   }
}
