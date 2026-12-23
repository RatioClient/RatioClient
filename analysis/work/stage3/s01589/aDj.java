package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class aDj {
   private static final Random random = new Random();
   private aCU cuG;
   private List<aDj.a> cuH = new ArrayList<>();

   public void ai(aCU var1) {
      this.cuG = var1;
   }

   public void bud() {
      if (this.cuG != null) {
         for (aDj.a var2 : this.cuH) {
            if (this.cuG.brv() == var2.CH().brv() && this.cuG.bru() == var2.CH().bru()) {
               var2.bui();
               return;
            }
         }

         this.cuH.add(new aDj.a(this.cuG));
      }
   }

   public void bP(int var1, int var2) {
      if (var2 > var1) {
         this.bud();
      } else if (this.buh() && this.buf() > var2) {
         this.bue();
      }
   }

   public void bue() {
      int var1 = random.nextInt(this.cuH.size());
      aDj.a var2 = this.cuH.get(var1);
      var2.buj();
      if (var2.getCount() == 0) {
         this.cuH.remove(var1);
      }
   }

   public int buf() {
      int var1 = 0;

      for (aDj.a var3 : this.cuH) {
         var1 += var3.getCount();
      }

      return var1;
   }

   public List<aDj.a> bug() {
      return this.cuH;
   }

   public boolean buh() {
      return !this.cuH.isEmpty();
   }

   public class a {
      private final aCU Cf;
      private int count;

      public a(aCU var2) {
         this.Cf = var2;
         this.count = 1;
      }

      public final aCU CH() {
         return this.Cf;
      }

      public int getCount() {
         return this.count;
      }

      private void bui() {
         this.count++;
      }

      private void buj() {
         this.count--;
      }
   }
}
