package net.badlion.a;
import mc.*;

import java.util.Locale;

class ke implements Iq.a {
   ke(kb var1) {
      this.Cr = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      kb.a(this.Cr).setValue(var2);
      kb.b(this.Cr).ca(String.format(Locale.ROOT, "%.2f", kb.a(this.Cr).getValue()));
   }
}
