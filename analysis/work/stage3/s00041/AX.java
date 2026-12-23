package net.badlion.a;
import mc.*;

import java.util.UUID;
import net.badlion.clientcommon.main.Launch;

public class AX extends zt {
   private final aCl YR;

   public AX(aCl var1) {
      this.YR = var1;
      aCc var2 = var1.bqm();
      if (var2 == null) {
         var2 = aCc.NONE;
      }

      this.bT("chat-dm-menu-chat-user-line");
      aGe var3 = aGe.OFFLINE;
      KV var4 = db.getInstance().eZ();
      if (var1.getUuid().equals(Launch.BADLION_UUID.toString())) {
         var3 = var4.LD().bxo();
      } else {
         aGa var5 = var4.e(UUID.fromString(var1.getUuid()));
         if (var5 != null) {
            var3 = var5.bxo();
         }
      }

      this.y(new DZ(UUID.fromString(var1.getUuid()), var3.getIconColor()).bT("chat-dm-menu-chat-head"));
      Ah var7 = (Ah)((Ah)new Ah(var1.getUsername()).bT("chat-dm-menu-chat-user")).a(new Jm(IR.a.NORMAL, new aCN(var2.getTagColor())));
      this.y(var7);
      if (var2 != aCc.NONE) {
         Ae var6 = (Ae)new Ae(var2.getTextureKey()).bT("chat-dm-menu-chat-icon");
         if (var2 == aCc.INSIDER) {
            var6.bT("chat-dm-menu-chat-icon-insider");
         }

         this.y(var6);
      }

      this.y(new Ah(net.badlion.clientcommon.util.ct.aP(var1.getDate())).bT("chat-dm-menu-chat-date"));
      this.c(Kc.MOUSE_CLICK);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 1 && this.H(var1, var2)) {
         boolean var4 = false;

         for (zu var6 : this.getChildren()) {
            if (var6.H(var1, var2)) {
               var4 = true;
               break;
            }
         }

         if (var4) {
            ((iE)this.Hv).a(this.YR, false, var1, var2);
         }

         return var4;
      } else {
         return false;
      }
   }
}
