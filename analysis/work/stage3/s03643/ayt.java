package net.badlion.a;
import mc.*;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collection;

public class ayt extends net.badlion.a.ayn {
   public ayt(Collection<axS> var1) {
      super(var1);
   }

   @Override
   public String bmM() {
      StringBuilder var1 = new StringBuilder();
      var1.append("groupName,waypointName,x,y,z\n");

      for (axS var3 : this.cnz) {
         String var4 = Base64.getEncoder().encodeToString(var3.getName().getBytes(StandardCharsets.UTF_8));

         for (axR var6 : var3.bmu()) {
            String var7 = Base64.getEncoder().encodeToString(var6.getName().getBytes(StandardCharsets.UTF_8));
            var1.append(var4)
               .append(',')
               .append(var7)
               .append(',')
               .append(var6.getX())
               .append(',')
               .append(var6.getY())
               .append(',')
               .append(var6.lg())
               .append('\n');
         }
      }

      return var1.toString();
   }
}
