package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class aaQ implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   aaQ(aaP var1) {
      this.aTR = var1;
   }

   public void g(MutableBoolean var1) {
      this.aTR.dr();
      aaP.a(this.aTR);
      int var2 = aaP.b(this.aTR);
      double var3 = this.aTR.getScaleX();
      boolean var5 = var1 != null && var1.booleanValue() && this.aTR.customBar.booleanValue();
      double var6 = var5 ? var3 * 0.99 : this.aTR.getScaleY();
      f var8 = this.aTR.aDS();
      var8.setSize(var8.getWidth(), var2);
      this.aTR.h(var3, var6);
      this.aTR.refreshSettingsPage();
   }
}
