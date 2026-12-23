package net.badlion.a;
import mc.*;

class la implements net.badlion.clientcommon.util.cx<String> {
   la(kW var1, UD var2) {
      this.Dx = var1;
      this.Dz = var2;
   }

   public void av(String var1) {
      UD var2 = new UD(var1, UD.a.DIRECTORY);
      var2.setPath(this.Dz.getPath() + "/");
      var2.h(this.Dz);
      var2.dy(true);
      this.Dz.getChildren().add(var2);
      kW.b(this.Dx).a(kW.qP(), kW.qQ());
      this.Dx.qK();
   }
}
