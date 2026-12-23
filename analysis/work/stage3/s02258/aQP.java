package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Vector4i;

public class aQP implements Yk {
   private atg cXI;

   public aQP(atg var1) {
      this.cXI = var1;
   }

   @Override
   public int eb(int var1) {
      return this.cXI.f[var1];
   }

   @Override
   public Map<String, Vector4i> any() {
      HashMap var1 = new HashMap();
      if (this.cXI.h != null) {
         for (Entry var3 : this.cXI.h.entrySet()) {
            var1.put(
               var3.getKey(), new Vector4i(((atf)var3.getValue()).a(), ((atf)var3.getValue()).b(), ((atf)var3.getValue()).c(), ((atf)var3.getValue()).d())
            );
         }
      }

      return var1;
   }

   @Override
   public WJ getResourceLocation() {
      return new aQl(ave.A().o.k().b(this.cXI).d);
   }
}
