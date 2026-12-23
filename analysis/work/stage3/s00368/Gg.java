package net.badlion.a;
import mc.*;

public class Gg extends Ge {
   public Gg(PI var1, pm var2) {
      super(var1, var2);
      this.ahs = false;
   }

   @Override
   protected zt EQ() {
      zt var1 = new zt().bT("ts-menu-name-anchor");
      this.a(var1);
      String var2 = this.ahn.name;
      int var3 = var2.indexOf(93);
      String var4 = var2.substring(0, var3 + 1);
      var2 = var2.substring(var3 + 1);
      if (!var2.isEmpty()) {
         char var5 = var4.charAt(1);
         if (var5 == 'l' || var5 == 'r' || var5 == 'c') {
            var1.y(new Ah(var2).bT("ts-menu-spacer-name"));
         } else if (var5 == '*') {
            float var6 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 22.0F, var2);
            double var7 = Math.floor(400.0F / var6);
            StringBuilder var9 = new StringBuilder("");

            for (int var10 = 0; var10 < var7; var10++) {
               var9.append(var2);
            }

            var1.y(new Ah(var9.toString()).bT("ts-menu-name-channel-name"));
         }
      }

      return var1;
   }
}
