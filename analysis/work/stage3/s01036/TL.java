package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class TL implements Ui<Tr.a> {
   public void a(@Nullable Tr.a var1) {
      String var2 = var1 == Tr.a.ON ? "true" : (var1 == Tr.a.OFF ? "false" : "default");
      db.getInstance().fM().k("oldHandLight", var2);
   }
}
