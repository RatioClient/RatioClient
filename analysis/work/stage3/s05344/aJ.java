package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.PO;
import net.badlion.a.Qf;
import net.badlion.a.Um;
import org.jetbrains.annotations.Nullable;

class aJ implements Um<Integer> {
   aJ(aB var1, AtomicReference var2) {
      this.cby = var1;
      this.aJM = var2;
   }

   public String i(@Nullable Integer var1) {
      ((Qf)((PO)this.aJM.get()).B(1)).setColor(var1);
      int var2 = var1 >> 16 & 0xFF;
      int var3 = var1 >> 8 & 0xFF;
      int var4 = var1 & 0xFF;
      return "Red: " + var2 + " Green: " + var3 + " Blue: " + var4;
   }
}
