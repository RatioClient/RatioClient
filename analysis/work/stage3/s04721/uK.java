package net.badlion.a;
import mc.*;

import java.util.List;

public class uK extends yM {
   public uK(List<String> var1) {
      Gs var2 = new Gs().bT("resource-pack-preview-menu-image");
      var2.Fa().y(new AB("resource-pack-preview-menu").f(new uL(this)));
      var2.p(var1);
      zu var3 = ((Ab)new Ab().bT("resource-pack-preview-menu")).y(var2);
      this.p(var3);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
