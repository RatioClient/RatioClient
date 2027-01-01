package net.badlion.a;
import mc.*;


final class aNq implements aMo<aNp> {
   public aNp parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.G(var1, var2);
   }
   public aNp G(String var1, aMb.a var2)  throws Exception {
      var1 = var1.trim();
      String[] var3 = var1.split("[:=]");
      if (var3.length != 1) {
         String var9 = var3[0];
         String var10 = var3[1];
         return new aNp(var9, var10, aNp.a.SET_VALUE);
      } else if (var1.startsWith("profile.")) {
         var3 = var1.split("\\.");
         return new aNp(var3[1], null, aNp.a.COPY_PROFILE);
      } else if (var1.startsWith("!program.")) {
         var3 = var1.split("\\.");
         return new aNp(var3[1], null, aNp.a.DISABLE_PROGRAM);
      } else {
         String var4 = var1;
         String var5 = "ON";
         if (var1.startsWith("!")) {
            var4 = var1.substring(1);
            var5 = "OFF";
         }

         return new aNp(var4, var5, aNp.a.SET_VALUE);
      }
   }
}
