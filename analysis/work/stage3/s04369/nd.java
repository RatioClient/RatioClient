package net.badlion.a;
import mc.*;

public enum nd {
   SLIDEOUT_SQUARE(LC.cW("Sidebar Menu")),
   SLIDEOUT(LC.cW("Sidebar List Menu")),
   CENTER(LC.cW("Center Menu"));

   private final String niceName;

   private nd(String var3) {
      this.niceName = var3;
   }

   public String getNiceName() {
      return LC.translate(this.niceName);
   }

   public static nd[] getTypes() {
      return new nd[]{SLIDEOUT_SQUARE, CENTER};
   }
}
