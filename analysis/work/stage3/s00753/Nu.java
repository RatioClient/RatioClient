package net.badlion.a;
import mc.*;

public class Nu {
   private final String name;

   public Nu(String var1) {
      this.name = var1;
   }

   public void dn(boolean var1) {
      db.getInstance().fn().a(No.CLIENT_SKYBLOCK_EVENT, new Np().d("name", this.name).d("value", var1 ? "enabled" : "disabled").Qr());
   }
}
