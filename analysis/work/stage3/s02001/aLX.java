package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class aLX {
   private final Map<Object, Object> cPV = new ConcurrentHashMap<>();
   private volatile boolean active;

   public void update(boolean var1) {
      this.active = var1;
   }

   public boolean isActive() {
      return this.active;
   }

   public void KN() {
      this.cPV.clear();
   }

   public void d(Object var1, Object var2) {
      this.cPV.put(var1, var2);
   }

   public Object X(Object var1) {
      return this.cPV.get(var1);
   }

   public boolean t(WJ var1) {
      if (var1 == null) {
         return false;
      } else {
         Vy var2 = db.minecraft.UZ();
         List var3 = var2.acD();
         List var4 = var3;

         for (int var5 = var4.size() - 1; var5 >= 0; var5--) {
            WK var6 = (WK)var4.get(var5);
            if (var6.t(var1)) {
               return true;
            }
         }

         return false;
      }
   }
}
