package net.badlion.a;
import mc.*;

import java.util.List;

final class Ua implements TR {
   @Override
   public boolean b(List<TQ> var1, int var2) {
      TQ var3 = (TQ)var1.get(var2);
      return var3.text != null && var3.aKu == TQ.a.SLIDER ? var3.text.startsWith(PP.aGA.translate("options.chat.width")) && var3.text.contains(": ") : false;
   }
}
