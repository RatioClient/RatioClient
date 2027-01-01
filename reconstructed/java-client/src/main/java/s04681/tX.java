package net.badlion.a;
import mc.*;


public abstract class tX extends tU {
   private boolean Fk;

   public tX(String var1, String var2, String var3) {
      this(var1, var2, var3, false);
   }

   public tX(String var1, String var2, String var3, boolean var4) {
      super(var1, var2, var3, var4);
      this.aK(false);
      this.aG(false);
      this.aH(false);
      this.aM(false);
      this.aI(false);
      this.aJ(false);
      this.aP(true);
   }

   @Override
   protected void setup() {
      super.setup();
      this.Oq.d(new tY(this));
   }

   @Override
   public void qr() {
   }

   @Override
   public void wK() {
      this.Fk = true;
      super.wK();
   }

   @Override
   public void wL() {
      this.Fk = true;
      super.wL();
   }

   @Override
   public void close(boolean var1) {
      if (this.Fk) {
         super.close(var1);
      }
   }

   public void az(boolean var1) {
      this.Fk = var1;
   }

   static boolean a(tX var0, boolean var1) {
      var0.Fk = var1;
      return var1;
   }

   public boolean wM() {
      return this.Fk;
   }
}
