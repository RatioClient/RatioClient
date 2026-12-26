package net.badlion.clientcommon.mods.render;
import mc.*;


class cA implements net.badlion.clientcommon.util.cx<cz.b> {




   public void update(net.badlion.clientcommon.mods.render.cz.b var1) {
      this.a(var1);
   }
   private final cz cee;
   cA(cz var1) {
      this.cee = var1;
   }

   public void a(cz.b var1) {
      double var2 = this.cee.getScaleX();
      double var4 = this.cee.getScaleY();
      cz.a(this.cee, var1);
      this.cee.ccY = var1 == cz.b.SIMPLE;
      this.cee.h(var2, var4);
      this.cee.refreshSettingsPage();
   }
}
