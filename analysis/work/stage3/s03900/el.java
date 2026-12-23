package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class el {
   public String name;
   public eF.a oY;
   public List<em> oZ;

   public el(String var1, eF.a var2) {
      this.name = var1;
      this.oY = var2;
      this.oZ = new ArrayList<>();
   }

   public void a(eF.a var1) {
      this.oY = var1;
      this.delete();
      this.b(var1);
   }

   public void b(eF.a var1) {
      Map var2 = eF.c(var1);
      ArrayList var3 = new ArrayList();

      for (Entry var5 : var2.entrySet()) {
         eF.c var6 = (eF.c)var5.getValue();
         em var7 = new em((String)var5.getKey(), var6);
         if (var7.name.startsWith("prop_")) {
            var3.add(var7);
         } else {
            this.oZ.add(var7);
         }
      }

      this.oZ.addAll(var3);
      this.oY.release();
   }

   public void delete() {
      for (em var2 : this.oZ) {
         var2.delete();
      }

      this.oZ.clear();
   }
}
