package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.Set;

public class aMf {
   public static final aMo<aMf> cNx = new aMg();
   public final String cQj;
   private final Map<String, Set<String>> properties;

   public aMf(String var1, Map<String, Set<String>> var2) {
      this.cQj = var1;
      this.properties = var2;
   }

   public boolean k(XX var1) {
      XW var2 = var1.alW();
      return !this.cQj.equals(var2.akY()) ? false : this.l(var1);
   }

   public boolean a(XY var1) {
      return !this.cQj.equals(var1.akY()) ? false : this.b(var1);
   }

   public boolean l(XX var1) {
      if (this.properties == null) {
         return true;
      } else {
         for (String var3 : this.properties.keySet()) {
            String var4 = var1.getPropertyValue(var3);
            Set var5 = this.properties.get(var3);
            if (!var5.contains(var4)) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean b(XY var1) {
      if (this.properties == null) {
         return true;
      } else {
         for (String var3 : this.properties.keySet()) {
            String var4 = var1.getPropertyValue(var3);
            Set var5 = this.properties.get(var3);
            if (!var5.contains(var4)) {
               return false;
            }
         }

         return true;
      }
   }
}
