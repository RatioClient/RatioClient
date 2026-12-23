package net.badlion.a;
import mc.*;

import java.util.UUID;

public class AU extends AP {
   public AU(iE var1, aCj var2, aGa var3) {
      super(var1, var2);
      UUID var4;
      String var5;
      aCN var6;
      aCN var7;
      if (var3 != null) {
         var4 = var3.getUuid();
         var5 = var3.getUsername();
         var6 = var3.bxo().getIconColor();
         var7 = var3.bxo().getTextColor();
      } else {
         var4 = var2.getUuid();
         var5 = var2.getName();
         var6 = aGe.OFFLINE.getIconColor();
         var7 = aGe.OFFLINE.getTextColor();
      }

      this.b(new DZ(var4, var6).bT("chat-dm-menu-open-chat-head"), var5);
      this.YP.a(new Jm(IR.a.NORMAL, var7));
   }
}
