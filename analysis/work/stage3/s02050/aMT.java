package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

public class aMT {
   private final aMQ cRt;

   public aMT(aMQ var1) {
      this.cRt = var1;
   }

   @Nullable
   public String bGR() {
      if (this.cRt.bGJ() != null && this.cRt.bGK() != null) {
         aNn var1 = this.cRt.bGK().cSH.get();
         if (var1 == null) {
            return null;
         } else {
            Map var2 = var1.cSY;

            for (String var4 : var2.keySet()) {
               HashMap var5 = new HashMap();
               this.a(var5, var2, var4);
               boolean var6 = true;

               for (aMR var8 : this.cRt.bGJ()) {
                  String var9 = (String)var5.get(var8.fieldName);
                  if (var9 != null) {
                     String var10 = var8.bGO();
                     if (!Objects.equals(var9, var10)) {
                        var6 = false;
                        break;
                     }
                  }
               }

               if (var6) {
                  return var4;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private void a(Map<String, String> var1, Map<String, List<aNp>> var2, String var3) {
      List var4 = (List)var2.get(var3);
      if (var4 != null) {
         for (aNp var6 : var4) {
            if (var6.cSZ == aNp.a.SET_VALUE) {
               var1.put(var6.name, var6.value);
            } else if (var6.cSZ == aNp.a.COPY_PROFILE) {
               this.a(var1, var2, var6.name);
            }
         }
      }
   }

   public boolean ni(String var1) {
      if (this.cRt.bGK() == null) {
         return false;
      } else {
         aNn var2 = this.cRt.bGK().cSH.get();
         if (var2 == null) {
            return false;
         } else {
            List var3 = var2.cSY.get(var1);
            if (var3 == null) {
               return false;
            } else {
               HashMap var4 = new HashMap();

               for (aMR var6 : this.cRt.bGJ()) {
                  var4.put(var6.fieldName, var6);
               }

               this.a(var3, var4, var2);
               return true;
            }
         }
      }
   }

   private void a(List<aNp> var1, Map<String, aMR> var2, aNn var3) {
      if (var1 != null) {
         for (aNp var5 : var1) {
            switch (var5.cSZ) {
               case SET_VALUE:
                  if (var2.containsKey(var5.name)) {
                     ((aMR)var2.get(var5.name)).setValue(var5.value);
                  }
                  break;
               case DISABLE_PROGRAM:
                  this.cRt.ng(var5.name);
                  break;
               case COPY_PROFILE:
                  List var6 = var3.cSY.get(var5.name);
                  this.a(var6, var2, var3);
            }
         }
      }
   }
}
