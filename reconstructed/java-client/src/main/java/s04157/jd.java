package net.badlion.a;
import java.util.List;
import mc.*;


public class jd extends yM {
   public jd(int var1) {
      String var2 = "https://store.badlion.net/checkout/quick?productId=" + var1;
      IL var3 = ((IL)((IL)new IL(var2).a(new Kp(1250.0F), new Kp(800.0F))).a(Ks.a.CENTER, Ks.a.CENTER)).g(() -> db.getInstance().fI().o(jd.class)).a(var0 -> {
         if (!((List)var0).contains("/checkout/quick")) {
            db.getInstance().fI().o(jd.class);
         }
      });
      this.p(var3);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
