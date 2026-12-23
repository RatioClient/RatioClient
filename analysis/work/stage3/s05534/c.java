package net.badlion.clientcommon.mods.render.mousestrokes;
import mc.*;

import net.badlion.a.Yl;
import net.badlion.a.db;
import net.badlion.a.h;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class c implements cx<MutableBoolean> {
   c(MouseStrokes var1) {
      this.ckN = var1;
   }

   public void g(MutableBoolean var1) {
      Yl var2 = db.getInstance().getWrapper().getActiveModProfile();
      net.badlion.a.f var3 = MouseStrokes.a(this.ckN);
      if (var3 != null) {
         MouseStrokes.a(this.ckN, var3);
         var2.unregisterBox(var3);
         var2.removeBox(var3);
      }

      h var4 = this.ckN.createDefaultBox();
      if (var4 != null) {
         MouseStrokes.b(this.ckN, var4);
         var2.registerBox(MouseStrokes.b(this.ckN));
      }
   }
}
