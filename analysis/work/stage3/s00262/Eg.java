package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

class Eg implements net.badlion.clientcommon.util.cx<String> {
   Eg(Ef var1) {
      this.adw = var1;
   }

   public void av(String var1) {
      if (Ef.a(this.adw).isHidden()) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("type", "escape_menu_blc");
         db.getInstance().fn().a(No.CLIENT_GLOBAL_SEARCH_OPENED, var2);
      }

      Ef.a(this.adw).bj(false);
      Ef.a(this.adw).AY();
      Ef.b(this.adw).Eg().setPlaceholder(LC.b("Start typing to search..."));
      Ef.b(this.adw).K(1.0F);
      Ef.b(this.adw).AY();
      this.adw.Bl();
   }
}
