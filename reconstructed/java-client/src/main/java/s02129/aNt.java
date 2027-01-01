package net.badlion.a;
import mc.*;


final class aNt implements aMo<aNs> {
   public aNs parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.H(var1, var2);
   }
   public aNs H(String var1, aMb.a var2)  throws Exception {
      var1 = var1.trim();
      if (var1.startsWith("[") && var1.endsWith("]")) {
         return new aNs(var1.replace("[", "").replace("]", ""), aNs.a.SCREEN);
      } else if ("<profile>".equals(var1)) {
         return new aNs(null, aNs.a.PROFILE);
      } else if ("<empty>".equals(var1) || "<skip>".equals(var1)) {
         return new aNs(null, aNs.a.EMPTY);
      } else {
         return !"*".equals(var1) && !"<all>".equals(var1) ? new aNs(var1, aNs.a.OPTION) : new aNs(null, aNs.a.ALL);
      }
   }
}
