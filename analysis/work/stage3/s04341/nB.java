package net.badlion.a;
import mc.*;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class nB extends qH {
   private static final DateFormat Hf = new SimpleDateFormat("MMM dd, yyyy HH:mm:ss");
   private final zu<?> Hg;
   private String Hh;

   public nB(Class<? extends yM> var1) {
      this.g(var1);
      zu var2 = ((Ab)new Ab().bT("popup-namehistory-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(new zu[]{new Ah(LC.b("Name History")).bT("popup-menu-header-title"), new AB("popup-menu").f(new nC(this))}),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(new zu[]{new Ah(LC.b("Profile Name:")).bT("popup-menu-label"), new EI(LC.b("Name"), new nD(this)).bk(16).bT("popup-menu-input-field")}),
               this.Hg = new zt().bT("popup-namehistory-menu-anchor")
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void aY(String var1) {
      db.jp.l(new nE(this, var1));
      this.Hh = var1;
   }
}
