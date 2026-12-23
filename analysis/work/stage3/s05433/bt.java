package net.badlion.clientcommon.mods.render;
import mc.*;

class bt implements net.badlion.clientcommon.util.cx<bs.a> {
   bt(bs var1) {
      this.ccz = var1;
   }

   public void a(bs.a var1) {
      if (var1 != bs.a(this.ccz)) {
         double var2 = this.ccz.getScaleX();
         double var4 = this.ccz.getScaleY();
         bs.a(this.ccz, var1);
         this.ccz.h(var2, var4);
         this.ccz.refreshSettingsPage();
      }
   }
}
