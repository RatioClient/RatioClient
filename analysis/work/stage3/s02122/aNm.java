package net.badlion.a;
import mc.*;

public class aNm {
   private static final aJN cSc = new aJN();
   public static final aMo<aNm> cNx = (var0, var1) -> {
      int var2 = var0.indexOf(".");
      int var3 = var0.lastIndexOf(".");
      if (var2 != -1 && var3 != -1) {
         String var4 = var0.substring(var2 + 1, var3);
         aNm.a var5 = aNm.a.fromString(var4);
         if (var5 == null) {
            throw new Exception("Unrecognized expression type " + var4);
         } else {
            String var6 = var0.substring(var3 + 1);
            aNm var7 = new aNm(var6, var5, var1.getProperties().get(var0));
            var7.bGV();
            return var7;
         }
      } else {
         return null;
      }
   };
   public final String name;
   public final aNm.a cSS;
   public final String cST;
   private aJW<aJQ> cSU = null;

   public aNm(String var1, aNm.a var2, String var3) {
      this.name = var1;
      this.cSS = var2;
      this.cST = var3;
   }

   public void bGV() {
      this.cSU = cSc.mK(this.cST);

      for (aJQ var2 : this.cSU.Uz()) {
         if (var2.bDE() == aJQ.a.PUSH_IDENTIFIER && var2.bDF()[0].equals(this.name)) {
            throw new aJY("Variable '" + this.name + "=" + this.cST + "' references itself");
         }
      }
   }

   public aJW<aJQ> bGW() {
      return this.cSU;
   }

   @Override
   public String toString() {
      return "ShaderExpressionVariable{name='" + this.name + '\'' + ", type=" + this.cSS.key + ", expression='" + this.cST + '\'' + '}';
   }

   public static enum a {
      FLOAT("float"),
      INT("int"),
      BOOL("bool"),
      VEC2("vec2"),
      VEC3("vec3"),
      VEC4("vec4");

      public final String key;

      private a(String var3) {
         this.key = var3;
      }

      public static aNm.a fromString(String var0) {
         for (aNm.a var4 : values()) {
            if (var4.key.equalsIgnoreCase(var0)) {
               return var4;
            }
         }

         return null;
      }
   }
}
