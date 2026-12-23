package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;

public class asa {
   private final List<asa.b> nodes;

   public asa(asa.a[][] var1) {
      int var2 = var1.length;
      int var3 = var1[0].length;
      int var4 = var3 / 2;
      asa.b var5 = null;
      ArrayList<asa.b> var6 = new ArrayList();

      for (int var7 = 0; var7 < var2; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            if (var1[var7][var8].value() == 0) {
               boolean var9 = var7 == 0 && var8 == var4;
               asa.b var10 = new asa.b(var7, var8, var9, var1[var7][var8].bab(), null);
               if (var7 == var2 - 1 && var8 == var4) {
                  var5 = var10;
               }

               var6.add(var10);
            }
         }
      }

      for (asa.b var12 : var6) {
         for (asa.b var14 : var6) {
            if (var12.a(var14)) {
               var12.bad().add(var14);
            }
         }
      }

      this.nodes = this.a(var5, var6, new ArrayList<>());
   }

   private List<asa.b> a(asa.b var1, List<asa.b> var2, List<asa.b> var3) {
      if (var2.isEmpty()) {
         return null;
      } else {
         var2.remove(var1);
         var3.add(var1);

         for (asa.b var5 : var1.bad()) {
            if (!var3.contains(var5)) {
               if (var2.size() == 1 && ((asa.b)var2.get(0)).bac()) {
                  var3.add(var2.get(0));
                  return var3;
               }

               ArrayList var6 = new ArrayList(var2);
               ArrayList var7 = new ArrayList(var3);
               List var8 = this.a(var5, var6, var7);
               if (var8 != null) {
                  return var8;
               }
            }
         }

         return null;
      }
   }

   public List<asa.b> baa() {
      return this.nodes;
   }

   public static class a {
      private final int value;
      private final XH bVL;

      public a(int var1, XH var2) {
         this.value = var1;
         this.bVL = var2;
      }

      public int value() {
         return this.value;
      }

      public XH bab() {
         return this.bVL;
      }
   }

   public static class b {
      private final int x;
      private final int y;
      private final boolean bVM;
      private final List<asa.b> bVN = new ArrayList<>();
      private final XH kZ;

      private b(int var1, int var2, boolean var3, XH var4) {
         this.x = var1;
         this.y = var2;
         this.bVM = var3;
         this.kZ = var4;
      }

      b(int v0,  int v1,  boolean v2,  net.badlion.a.XH v3,  net.badlion.a.asb v4) {
         this(v0, v1, v2, v3);
      }

      public boolean a(asa.b var1) {
         return Math.abs(this.x - var1.x) == 1 && Math.abs(this.y - var1.y) == 0 || Math.abs(this.x - var1.x) == 0 && Math.abs(this.y - var1.y) == 1;
      }

      public boolean bac() {
         return this.bVM;
      }

      public List<asa.b> bad() {
         return this.bVN;
      }

      public XH bae() {
         return this.kZ;
      }
   }
}
