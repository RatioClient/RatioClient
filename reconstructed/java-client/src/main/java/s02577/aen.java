package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class aen {
   private final Map<adV, aen.a> map = new HashMap<>();
   private final Yc qA = db.minecraft.kA();

   private aen.a b(adV var1) {
      return this.map.computeIfAbsent(var1, var2 -> new aen.a(var1, null));
   }

   public aen.a bj(int var1, int var2) {
      return this.b(new adV(var1, var2));
   }

   public XT ani() {
      return this.qA.ani();
   }

   public Yc kA() {
      return this.qA;
   }

   public class a {
      private final adV aXz;
      private Yh aYz;

      private a(adV var2) {
         this.aXz = var2;
      }

      a( net.badlion.a.adV v0,  net.badlion.a.aeo v1) {
         this(v0);
      }

      public List<aen.a> eB(int var1) {
         ArrayList var2 = new ArrayList();

         for (int var3 = -var1; var3 <= var1; var3++) {
            for (int var4 = -var1; var4 <= var1; var4++) {
               var2.add(aen.this.bj(var4 + this.aXz.auT(), var3 + this.aXz.auU()));
            }
         }

         return var2;
      }

      public int auM() {
         return this.aXz.auT();
      }

      public int auN() {
         return this.aXz.auU();
      }

      public Yh auZ() {
         return this.aYz;
      }

      public void a(Yh var1) {
         this.aYz = var1;
      }
   }
}
