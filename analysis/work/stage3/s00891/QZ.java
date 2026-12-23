package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.Nullable;

class QZ implements Ui<String> {
   QZ(QX var1, Sf var2, AtomicReference var3, Uh var4) {
      this.aIh = var1;
      this.aIi = var2;
      this.aIj = var3;
      this.aHG = var4;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.getGameSettings().ago();
      Wr var2 = db.jd.a(new Ra(this), this.aHG.translate("of.message.other.reset"), "");
      db.minecraft.k(var2);
   }
}
