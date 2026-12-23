package net.badlion.a;
import mc.*;

public enum gb {
   GRAPHICS(LC.cW("Fancy")),
   TEXT(LC.cW("Simple"));

   private final String niceName;

   private gb(String var3) {
      this.niceName = var3;
   }

   public String getNiceName() {
      return LC.translate(this.niceName);
   }
}
