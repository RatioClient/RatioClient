package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class eD {
   public String name;
   public List<eC> channels = new ArrayList<>();

   public eD(String var1) {
      this.name = var1;
   }

   public void a(eB var1, float var2) {
      for (eC var4 : this.channels) {
         var4.a(var1, var2);
      }
   }

   public void a(eB var1, float var2, float var3) {
      for (eC var5 : this.channels) {
         var5.a(var1, var2, var3);
      }
   }

   public int ke() {
      int var1 = 0;

      for (eC var3 : this.channels) {
         int var4 = var3.pS.size();
         if (var4 > 0) {
            var1 = Math.max(var1, var3.pS.get(var4 - 1).pT);
         }
      }

      return var1;
   }
}
