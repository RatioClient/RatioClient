package net.badlion.a;
import mc.*;

class wh implements At.a {
   wh(wf var1) {
      this.QT = var1;
   }

   @Override
   public void onClick() {
      awP var1 = awE.ckW;
      if (var1 != null) {
         String var2 = var1.ek() ? LC.b("Hide") : LC.b("Show");
         wf.e(this.QT).setLabel(var2);
      }
   }
}
