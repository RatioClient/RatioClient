package net.badlion.a;
import mc.*;

public class Fr extends zt {
   private final float agb;

   public Fr(float var1) {
      this.bT("mod-option-container-compact" + (db.getInstance().fu().hl() != nd.CENTER ? "-side" : ""));
      this.M(var1);
      this.r(1.0F, Float.MAX_VALUE);
      this.agb = var1;
   }

   public void G(zu<?> var1) {
      ((zu)((zu)var1.Q(6.0F)).S(0.0F)).q(this.agb - 16.0F, this.agb - 16.0F);

      for (zu var3 : var1.getChildren()) {
         var3.a(net.badlion.a.zw.a.INLINE);
      }

      this.y(var1);
   }
}
