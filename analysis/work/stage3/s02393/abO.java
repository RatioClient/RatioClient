package net.badlion.a;
import mc.*;

public class abO extends Ys {
   public abO() {
      super(LC.cW("TcpNoDelay"), LC.cW("Send packets to servers faster (1.7 only)"), true);
      this.setForceEnabled(true);
      this.setForceReason(LC.cW("Optimized TCP delay is always enabled by default!"));
      this.forceAddMod = db.getInstance().fr().is1_7();
      this.forceNoLiteIcon = true;
   }

   @Override
   public void init() {
      this.iconDimension = new net.badlion.clientcommon.util.aU(92, 90);
      this.offsetX = -1;
      super.init();
   }
}
