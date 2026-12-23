package net.badlion.a;
import mc.*;

public enum yn {
   ORIGINAL(LC.cW("Original Title Menu")),
   MINIMAL(LC.cW("Minimal Title Menu"));

   private final String niceName;

   private yn(String var3) {
      this.niceName = var3;
   }

   public String getNiceName() {
      return LC.translate(this.niceName);
   }
}
