package net.badlion.a;
import mc.*;

public class Qa {
   private final Qa.b aHg;
   private boolean aHh = false;
   private boolean aHi = false;
   private boolean aHj = false;
   private boolean aHk = false;
   private boolean aHl = false;
   private boolean aHm = false;

   public Qa(int var1, int var2) {
      this(new Qa.a(var1, var2, null));
   }

   public Qa(Uj var1) {
      if (var1 instanceof Qa.b) {
         this.aHg = (Qa.b)var1;
      } else {
         this.aHg = new Qa.b(var1);
      }
   }

   public Qa Ty() {
      Qa var1 = new Qa(this.aHg);
      var1.aHh = this.aHh;
      var1.aHi = this.aHi;
      var1.aHj = this.aHj;
      var1.aHk = this.aHk;
      var1.aHl = this.aHl;
      var1.aHm = this.aHm;
      return var1;
   }

   public int aL(int var1, int var2) {
      int var3 = this.aHg.aL(var1, var2);
      if (this.aHj) {
         var3 -= var1 / 2;
      }

      if (this.aHh) {
         var3 += var2 / 2;
      } else if (this.aHl) {
         var3 += var2;
      }

      return var3;
   }

   public int aM(int var1, int var2) {
      int var3 = this.aHg.aM(var1, var2);
      if (this.aHk) {
         var3 -= var1 / 2;
      }

      if (this.aHi) {
         var3 += var2 / 2;
      } else if (this.aHm) {
         var3 += var2;
      }

      return var3;
   }

   public Qa Tz() {
      this.aHj = true;
      return this;
   }

   public Qa TA() {
      this.aHk = true;
      return this;
   }

   public Qa TB() {
      this.Tz();
      this.TA();
      return this;
   }

   public Qa TC() {
      this.aHh = true;
      this.aHl = false;
      return this;
   }

   public Qa TD() {
      this.aHi = true;
      this.aHm = false;
      return this;
   }

   public Qa TE() {
      this.TC();
      this.TD();
      return this;
   }

   public Qa TF() {
      this.aHl = true;
      this.aHh = false;
      return this;
   }

   public Qa TG() {
      this.aHm = true;
      this.aHi = false;
      return this;
   }

   public void TH() {
      this.aHg.cA(0);
   }

   public Qa.b TI() {
      return this.aHg;
   }

   private static class a implements Uj {
      private final int x;
      private final int y;

      private a(int var1, int var2) {
         this.x = var1;
         this.y = var2;
      }

      @Override
      public int aL(int var1, int var2) {
         return this.x;
      }

      @Override
      public int aM(int var1, int var2) {
         return this.y;
      }
   }

   public static class b implements Uj {
      private final Uj aHn;
      private int aHo = 0;

      public b(Uj var1) {
         this.aHn = var1;
      }

      @Override
      public int aL(int var1, int var2) {
         return this.aHn.aL(var1, var2);
      }

      @Override
      public int aM(int var1, int var2) {
         return this.aHn.aM(var1, var2) + this.TJ();
      }

      public int TJ() {
         return this.aHo;
      }

      public void cA(int var1) {
         this.aHo = var1;
      }
   }
}
