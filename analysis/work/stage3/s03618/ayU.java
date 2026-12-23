package net.badlion.a;
import mc.*;

public class ayU extends Ys implements YL, Yp {
   public ayU() {
      super(LC.cW("Servers"), LC.cW("Create online servers to play with your community friends"), false, Yv.ALL);
   }

   @Override
   public void init() {
      this.iconTexture = db.jd.dY("blc/textures/gui/icon/plus.png");
      this.iconTextureKey = gP.vt.nz();
      super.init();
   }

   @Override
   public yM CU() {
      return net.badlion.clientcommon.cef.b.gE() ? new ayV(nc.rb(), "https://badlion.pockethost.app/") : null;
   }
}
