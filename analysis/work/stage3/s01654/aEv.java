package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;

public class aEv {
   public aCU K(UUID var1) {
      if (var1 == null) {
         return null;
      } else {
         boolean var2 = var1.equals(db.minecraft.UP().WI());
         aCX var3 = db.getInstance().eY();
         List var4 = var2 ? var3.a(aNH.BOW) : db.getInstance().eY().a(var1, aNH.BOW);
         return var4 != null && !var4.isEmpty() ? (aCU)var4.get(0) : null;
      }
   }

   public void aq(aCU var1) {
      aEr var2 = aEq.cxG.get(var1.brK());
      if (var2 instanceof aEt) {
         aEt var3 = (aEt)var2;
         var3.bvO();
      }
   }
}
