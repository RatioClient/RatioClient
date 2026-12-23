package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;
import java.util.Locale;

public class aOG implements Vc {
   private ave minecraft;

   public aOG(ave var1) {
      this.minecraft = var1;
   }

   @Override
   public Vb a(UY var1) {
      Object var2 = var1.cachedEnchant;
      if (var2 == null) {
         var1.cachedEnchant = var2 = new aOF(
            (aci)Preconditions.checkNotNull(aci.b(var1.name().toLowerCase(Locale.ROOT)), "Unknown enchantment: " + var1.name())
         );
      }

      return (Vb)var2;
   }
}
