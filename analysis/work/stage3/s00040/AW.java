package net.badlion.a;
import mc.*;

public class AW extends AP {
   public AW(iE var1, aCi var2) {
      super(var1, var2);
      var2.init();
      Ae var3 = (Ae)new Ae(var2.bqi()).bT("chat-dm-menu-open-chat-flag");
      if (var2.getChannel().equals("LC:INSIDER")) {
         var3.bT("chat-dm-menu-open-chat-insider");
      }

      this.b(var3, var2.getName());
   }
}
