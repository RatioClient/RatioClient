package net.badlion.a;
import mc.*;

final class aLw implements aMo<aLv> {
   public aLv e(String var1, aMb.a var2) {
      aLv var3 = new aLv();

      for (String var5 : aMp.a(aMp.cQr).parse(var1, var2)) {
         String var6 = "minecraft";
         String var7 = var5;
         if (var5.contains(":")) {
            String[] var8 = var5.split(":");
            var6 = var8[0];
            var7 = var5.substring(var5.indexOf(":") + 1);
         }

         aLv.a(var3).add(db.jd.dY(var6 + ":block/" + var7));
      }

      return var3;
   }
}
