package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class aqw extends aqh {
   private final Map<String, Map<String, aqx>> bOA = new HashMap<>();
   private int bOB = 0;
   private Set<String> bOC = new HashSet<>();
   private String bOD = null;

   public aqw(aqg var1) {
      super(var1);
   }

   @Override
   public void start() {
      this.bOB = 0;
      this.bOC.clear();
   }

   @Override
   public void end() {
      Map var1 = this.bOA.get(this.aWh());
      if (var1 != null) {
         ArrayList var2 = new ArrayList();

         for (String var4 : var1.keySet()) {
            if (!this.bOC.contains(var4)) {
               var2.add(var4);
            }
         }

         for (String var6 : var2) {
            ((aqx)var1.remove(var6)).delete();
         }
      }
   }

   public void jp(String var1) {
      Map var2 = this.bOA.get(var1);
      if (var2 != null) {
         for (aqx var4 : var2.values()) {
            var4.delete();
         }
      }

      this.bOA.remove(var1);
   }

   public void R(String var1, String var2) {
      Map var3 = this.bOA.get(var1);
      if (var3 != null) {
         aqx var4 = (aqx)var3.get(var2);
         if (var4 != null) {
            var4.delete();
            var3.remove(var1);
         }
      }
   }

   public aqx jq(String var1) {
      Object var2 = this.bOA.get(this.aWh());
      if (var2 == null) {
         var2 = new HashMap();
         this.bOA.put(this.aWh(), (Map<String, aqx>)var2);
      }

      return (aqx)var2.get(var1);
   }

   private aqx a(String var1, int var2, int var3, aqw var4) {
      this.bOC.add(var1);
      Object var5 = this.bOA.get(this.aWh());
      if (var5 == null) {
         var5 = new HashMap();
         this.bOA.put(this.aWh(), (Map<String, aqx>)var5);
      }

      aqx var6 = (aqx)var5.get(var1);
      if (var6 == null) {
         var6 = new aqx(var1, var2, var3, var4);
         var5.put(var1, var6);
      }

      return var6;
   }

   public void c(String var1, int var2, int var3, int var4, int var5) {
      if (this.isSupported()) {
         if (!this.aWj().G(var2, var3, var4, var5)) {
            this.bOD = var1;
            if (this.bOB++ <= 1) {
               aqx var6 = this.a(var1, var4, var5, this);
               var6.F(var2, var3, var4, var5);
               this.bNS.pushState();
               if (!var6.bOK) {
                  this.bNS.fW(false);
               } else {
                  this.aWj().update();
                  var6.aWD();
                  this.bNS.fX(false);
               }
            }
         }
      }
   }

   private boolean isSupported() {
      return Nf.isSupported();
   }

   public void jl(String var1) {
      if (this.isSupported()) {
         if (var1.equals(this.bOD)) {
            this.bOD = null;
            if (this.bOB-- <= 1) {
               aqx var2 = this.jq(var1);
               if (var2.bOK) {
                  var2.aWE();
                  var2.bOK = false;
               }

               this.bNS.aWe();
               var2.render();
            }
         }
      }
   }

   public void U(String var1, String var2) {
      Map var3 = this.bOA.get(var1);
      if (var3 != null) {
         aqx var4 = (aqx)var3.get(var2);
         if (var4 != null) {
            var4.bOK = true;
         }
      }
   }

   public void jm(String var1) {
      aqx var2 = this.jq(var1);
      if (var2 != null) {
         var2.bOK = true;
      }
   }

   public int aWB() {
      return this.bOB;
   }

   public aqi aWC() {
      return this.aWd();
   }
}
