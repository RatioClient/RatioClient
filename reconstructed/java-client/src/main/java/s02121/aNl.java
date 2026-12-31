package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.Locale;

final class aNl implements aMo<aNk> {
   public aNk parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.D(var1, var2);
   }
   public aNk D(String var1, aMb.a var2) throws Exception {
      var1 = var1.toLowerCase(Locale.ROOT);
      String[] var3 = var1.split("\\s+");
      if (var3.length == 1) {
         WJ var12 = aNi.cSe.parse(var1, var2);
         aNk.b var13 = var12.toString().startsWith("shaders/") ? aNk.b.SHADER_RESOURCE : aNk.b.MC_RESOURCE;
         return new aNk(var13, var12, null);
      } else {
         WJ var4 = aNi.cSe.parse(var3[0], var2);
         String var5 = var3[1];
         String var6 = var3[2];
         ArrayList var7 = new ArrayList();
         String var8 = var3[var3.length - 2];
         String var9 = var3[var3.length - 1];

         for (int var10 = 3; var10 < var3.length - 2; var10++) {
            var7.add(Integer.parseInt(var3[var10]));
         }

         return new aNk(aNk.b.RAW, var4, new aNk.a(var5, var6, var7, var8, var9));
      }
   }
}
