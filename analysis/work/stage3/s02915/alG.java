package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class alG {
   private final net.badlion.a.ama bwf;
   private final net.badlion.a.ama bwg;
   private final alw btG;
   private alL type;
   private List<alN> bwh = new ArrayList<>();
   private int bwi = -1;

   public alG(alw var1, alL var2, net.badlion.a.ama var3, net.badlion.a.ama var4) {
      this.btG = var1;
      this.type = null;
      this.bwf = var3;
      this.bwg = var4;
      this.a(var2);
   }

   public alL aLA() {
      return this.type;
   }

   public net.badlion.a.ama aLB() {
      return this.bwf;
   }

   public net.badlion.a.ama aLC() {
      return this.bwg;
   }

   public void a(alL var1) {
      if (this.type != var1) {
         this.bwh.add(new alN(this.type, var1));
         this.type = var1;
         if (this.type != alL.BLOOD && this.type != alL.WITHER) {
            this.btG.b(this);
         } else {
            this.btG.a(this);
         }
      }
   }

   public void b(alL var1) {
      this.type = var1;
   }

   public void af(List<alN> var1) {
      this.bwh = var1;
   }

   public void v(long var1) {
      while (this.N(var1)) {
      }
   }

   private boolean N(long var1) {
      if (this.bwi >= 0) {
         alN var3 = this.bwh.get(this.bwi);
         if (var3.getTimestamp() > var1) {
            this.bwi--;
            var3.e(this);
            return true;
         }
      }

      if (this.bwh.size() <= this.bwi + 1) {
         return false;
      } else {
         alN var4 = this.bwh.get(this.bwi + 1);
         if (var4.getTimestamp() < var1) {
            this.bwi++;
            var4.d(this);
            return true;
         } else {
            return false;
         }
      }
   }

   public List<alN> aLD() {
      return this.bwh;
   }
}
