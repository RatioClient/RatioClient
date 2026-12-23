package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Ud implements Ui<Boolean> {
   public void q(@Nullable Boolean var1) {
      if (var1 != null) {
         db.getInstance().fK().k("ofChatShadow", var1);
      }
   }
}
