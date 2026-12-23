package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;

public class aQI implements Yd {
   @Override
   public List<XZ> ann() {
      try {
         atr var1 = ave.A().f();
         List var2 = var1.b();
         ArrayList var3 = new ArrayList();
         int var4 = 0;

         for (ats var6 : var2) {
            var3.add(new aQF(var6, var4));
            var4++;
         }

         return var3;
      } catch (Exception var7) {
         LogManager.getLogger().error("Something went wrong getting saved worlds!", var7);
         return null;
      }
   }
}
