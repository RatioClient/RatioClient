package net.badlion.a;
import mc.*;

public enum aGe {
   ONLINE(new net.badlion.clientcommon.util.U(0, 203, 54), new net.badlion.clientcommon.util.U(0, 203, 54), LC.cW("Online")),
   IDLE(new net.badlion.clientcommon.util.U(255, 128, 0), new net.badlion.clientcommon.util.U(255, 128, 0), LC.cW("Away")),
   DO_NOT_DISTURB(new net.badlion.clientcommon.util.U(220, 64, 64), new net.badlion.clientcommon.util.U(220, 64, 64), LC.cW("Do Not Disturb")),
   INVISIBLE(new net.badlion.clientcommon.util.U(133, 133, 133, 255), new net.badlion.clientcommon.util.U(133, 133, 133, 255), LC.cW("Invisible")),
   OFFLINE(new net.badlion.clientcommon.util.U(133, 133, 133, 255), new net.badlion.clientcommon.util.U(133, 133, 133, 255), LC.cW("Offline"));

   private final transient aCN textColor;
   private final transient aCN iconColor;
   private final transient String message;

   private aGe(net.badlion.clientcommon.util.U var3, net.badlion.clientcommon.util.U var4, String var5) {
      this.textColor = new aCN(var3);
      this.iconColor = new aCN(var4);
      this.message = var5;
   }

   public aCN getIconColor() {
      return this.iconColor;
   }

   public aCN getTextColor() {
      return this.textColor;
   }

   @Override
   public String toString() {
      return LC.translate(this.message);
   }
}
