package net.badlion.a;
import mc.*;

import java.util.UUID;
import net.badlion.clientcommon.main.Launch;

public class AV extends zt {
   public AV(aCl var1) {
      KV var2 = db.getInstance().eZ();
      UUID var3 = UUID.fromString(var1.getUuid());
      aGa var4;
      if (Launch.BADLION_UUID.equals(var3)) {
         var4 = var2.LD();
      } else {
         var4 = var2.e(var3);
         if (var4 == null) {
            var4 = new aGa(var1.getUsername(), var3, false, false);
            var4.bxl();
         }
      }

      this.bT("chat-dm-menu-chat-user-line")
         .d(
            new zu[]{
               new DZ(var4.getUuid(), var4.bxo().getIconColor()).bT("chat-dm-menu-chat-head"),
               (zu)((Ah)new Ah(var4.getUsername()).bT("chat-dm-menu-chat-user")).a(new Jm(IR.a.NORMAL, var4.bxo().getTextColor())),
               new Ah(net.badlion.clientcommon.util.ct.aP(var1.getDate())).bT("chat-dm-menu-chat-date")
            }
         );
   }
}
