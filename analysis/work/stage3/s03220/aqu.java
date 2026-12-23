package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class aqu extends aqh {
   private final Map<String, Map<String, aqk>> bOw = new HashMap<>();
   private long bOx = 0L;

   public aqu(aqg var1) {
      super(var1);
   }

   public void aWA() {
      Map var1 = this.bOw.get(this.aWh());
      if (var1 != null) {
         for (aqk var3 : var1.values()) {
            if (var3.selected) {
               var3.bOd = true;
            }
         }
      }
   }

   public boolean S(String var1, String var2) {
      return this.V(var1, var2).selected;
   }

   public void T(String var1, String var2) {
      this.V(var1, var2).selected = true;
   }

   public boolean jo(String var1) {
      Map var2 = this.bOw.get(var1);
      if (var2 != null) {
         for (aqk var4 : var2.values()) {
            if (var4.selected) {
               return true;
            }
         }
      }

      return false;
   }

   public void ji(String var1) {
      this.bOw.remove(var1);
   }

   public String a(String var1, int var2, int var3, int var4, int var5, String var6, boolean var7) {
      aqk var8 = this.V("textinput", var1);
      var8.width = var4;
      var8.height = var5;
      int var9 = var7 ? 2 : 1;
      this.a(var2, var3, var4, var5, var8, var9);
      if (var8.selected) {
         this.a(var8);
      }

      boolean var10 = (System.currentTimeMillis() - this.bOx) % 650L < 325L;
      boolean var11 = (var8.bOh < var8.text.length() || var8.text.length() >= var8.bOe) && var8.selected;
      String var12 = this.a(var6, var8, var10, var11);
      if (this.aWd().bNY) {
         this.a(var2, var3, var4, var5, var7, var8, var10, var11, var12);
      }

      if (var8.bOd) {
         var8.selected = false;
         var8.bOd = false;
      }

      if (this.bNS.D(var2 - 4 * var9, var3 - 4 * var9, var4 + 8 * var9, var5 + 8 * var9)) {
         this.aWk().au(null);
      }

      return var8.text;
   }

   private void a(int var1, int var2, int var3, int var4, boolean var5, aqk var6, boolean var7, boolean var8, String var9) {
      if (var5) {
         this.bNS.z(var1 - 2, var2 - 2, var3 + 4, var4 + 4);
      }

      this.bNS.A(var1, var2, var3, var4);
      double var10 = var4 / 10.0;
      this.bNS.pushState();
      this.bNS.w(var1, var2, var3, var4);
      int var12 = (int)(var1 + this.bNS.cq(var6.text.substring(var6.bOf, Math.max(var6.bOf, var6.bOh))) * var10);
      if (var6.selected && var6.bOg != var6.bOh) {
         int var13 = (int)(var1 + this.bNS.cq(var6.text.substring(var6.bOf, Math.max(var6.bOf, var6.bOg))) * var10);
         this.bNS.f(var13 + 1, var2, var12 - var13, var4, -865704193);
      }

      this.bNS.b(var9, var1 + 1, var2 + 1, !var6.text.equals("") || var6.selected, (float)var10);
      this.bNS.aWe();
      if (var7 && var8) {
         this.bNS.f(var12, var2, 1, var4, -3750202);
      }
   }

   @NotNull
   private String a(String var1, aqk var2, boolean var3, boolean var4) {
      String var5 = var2.text;
      if (var5.equals("") && !var2.selected) {
         var5 = WY.GRAY + var1;
      } else if (var2.selected) {
         if (var2.bOg != var2.bOh) {
            var5 = var2.text.substring(var2.bOf, Math.max(var2.bOf, Math.min(var2.bOh, var2.bOg)))
               + WY.BLUE
               + var2.text.substring(Math.min(var2.bOh, var2.bOg), Math.max(var2.bOh, var2.bOg))
               + WY.RESET
               + var2.text.substring(Math.max(var2.bOh, var2.bOg));
         } else {
            var5 = var2.text.substring(var2.bOf);
         }

         if (var3 && !var4) {
            var5 = var5 + "_";
         }
      }

      return var5;
   }

   private void a(aqk var1) {
      for (aql var3 : this.aWs().aWw()) {
         if (var3.bOi) {
            if (var3.key == 1) {
               var1.selected = false;
            }

            this.bNS.aWf().handleKeyPressOnState(var1, var3.azr, var3.key);
            this.bOx = System.currentTimeMillis();
         }
      }

      this.aWs().aWw().clear();
   }

   private void a(int var1, int var2, int var3, int var4, aqk var5, int var6) {
      aqo var7 = this.bNS.B(var1 - 4 * var6, var2 - 4 * var6, var3 + 8 * var6, var4 + 8 * var6);
      if (var7 != null) {
         if (var5.selected) {
            this.bNS.aWf().handleMousePressOnState(var5, var7.getButton(), var7.x - var1 + 6, var7.y - var2);
         }

         var5.selected = true;
         var5.bOd = false;
         this.bOx = System.currentTimeMillis();
      }
   }

   private aqk V(String var1, String var2) {
      Object var3 = this.bOw.get(this.aWh());
      if (var3 == null) {
         var3 = new HashMap();
         this.bOw.put(this.aWh(), (Map<String, aqk>)var3);
      }

      aqk var4 = (aqk)var3.get(var1 + "-" + var2);
      if (var4 == null) {
         var4 = new aqk(0, 0, 1000);
         var3.put(var1 + "-" + var2, var4);
      }

      return var4;
   }
}
