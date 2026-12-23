package net.badlion.a;
import mc.*;

import java.util.Map.Entry;
import org.jetbrains.annotations.Nullable;

class Tk implements Ui<String> {
   Tk(Tj var1, Entry var2) {
      this.aJS = var1;
      this.aJR = var2;
   }

   public void dx(@Nullable String var1) {
      new SZ(SZ.c(this.aJS.aJK), (Wr)SZ.d(this.aJS.aJK).get(), (aNr)this.aJR.getValue(), SZ.a(this.aJS.aJK));
   }
}
