package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Matrix4f;

public class eA {
   private static final Comparator<eB> pE = Comparator.comparingInt(var0 -> var0.index);
   public String name;
   public String action = "";
   public final Map<String, eB> pF = new HashMap<>();
   public final List<eB> pG = new ArrayList<>();
   public Matrix4f[] pH;
   public boolean enabled = false;
   private boolean initialized;

   public eA(String var1) {
      this.name = var1;
   }

   public void b(eB var1) {
      this.pF.put(var1.name, var1);
      this.pG.add(var1);
   }

   public void kf() {
      if (!this.initialized) {
         for (eB var2 : this.pF.values()) {
            if (!var2.pI.isEmpty()) {
               var2.pJ = this.pF.get(var2.pI);
               var2.pP.set(var2.pJ.pN).invert().mul(var2.pN);
            } else {
               var2.pP.set(var2.pN);
            }
         }

         this.pG.sort(pE);
         this.pH = new Matrix4f[this.pG.size()];
         this.initialized = true;
      }
   }

   public void kg() {
      for (eB var2 : this.pG) {
         this.pH[var2.index] = var2.kh();
      }
   }
}
