package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class aKX {
   private final List<aKX.b> cNb = new ArrayList<>();
   private int cNc = -1;
   List<aKX.a> cNd = null;
   private boolean cNe = false;

   aKX() {
   }

   public aKX a(int[] var1, WJ var2) {
      this.cNb.add(new aKX.b(var1, var2));
      return this;
   }

   public void reset() {
      this.cNb.clear();
      this.cNc = -1;
      this.cNe = false;
   }

   public void a(aKU var1) {
      int var2 = var1.bFi();
      aMf var3 = var1.bFj();
      aLs var4 = var1.bFk();
      this.cNe = true;
      if (this.cNd == null) {
         this.cNd = new ArrayList<>();
      }

      for (int var5 = 0; var5 < this.cNb.size(); var5++) {
         aKX.b var6 = this.cNb.get(var5);
         this.cNd.add(new aKX.a(var6.cNi, var2, var3, var4, var1.bEZ(), this.cNc));
      }

      this.cNb.clear();
   }

   public boolean bFp() {
      return this.cNd != null && !this.cNd.isEmpty();
   }

   public int bFq() {
      return this.cNc;
   }

   public void iT(int var1) {
      this.cNc = var1;
   }

   public List<aKX.b> bFr() {
      return this.cNb;
   }

   public List<aKX.a> bFs() {
      return this.cNd;
   }

   public void bFt() {
      if (this.cNd != null) {
         this.cNd.clear();
      }
   }

   public boolean bFu() {
      return this.cNe && this.cNb.isEmpty();
   }

   public static class a {
      public final WJ cNf;
      public final int cMy;
      public final aMf cMz;
      public final aLs cMA;
      public final aKW cNg;
      public final int cNc;

      public a(WJ var1, int var2, aMf var3, aLs var4, aKW var5, int var6) {
         this.cNf = var1;
         this.cMy = var2;
         this.cMz = var3;
         this.cMA = var4;
         this.cNg = var5;
         this.cNc = var6;
      }
   }

   public static class b {
      public final int[] cNh;
      public final WJ cNi;

      public b(int[] var1, WJ var2) {
         this.cNh = var1;
         this.cNi = var2;
      }
   }
}
