package net.badlion.a;
import mc.*;


public class Az extends AC<Az> {
   static boolean a(Az var0) {
      return var0.Yy;
   }

   private final II SL;
   private boolean Yy = false;
   private String Yz = LC.b("Double click to confirm");

   public Az(String var1) {
      this("", var1);
   }

   public Az(String var1, String var2) {
      this(var1, var2, (String[])null);
   }

   public Az(gN var1) {
      this("", var1);
   }

   public Az(String var1, gN var2) {
      this(var1, var2, (String[])null);
   }

   public Az(String var1, gN var2, String... var3) {
      this(var1, var2.nz(), var3);
   }

   public Az(String var1, String var2, String... var3) {
      super(var1, var2, var3);
      this.bT("confirm-button");
      this.CF.bT("confirm-icon");
      this.CF.d(new AA(this));
      this.y(this.SL = new II("").a(IJ.a.MOUSE_BOTTOM).cC(true));
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (db.minecraft.cG(0) && !this.H(var1, var2)) {
         this.bF(false);
      }

      return super.d(var1, var2, var3);
   }

   @Override
   public void onClick() {
      if (!this.Yy && !db.jG.k(Xv.a.KEY_LSHIFT)) {
         this.bF(true);
      } else {
         super.onClick();
      }
   }

   private void bF(boolean var1) {
      this.Yy = var1;
      if (var1) {
         this.SL.cA(this.Yz);
         this.SL.Bl();
         this.SL.cD(false);
      } else {
         this.SL.cA("");
         this.SL.cD(true);
      }
   }

   public Az cd(String var1) {
      this.Yz = var1;
      return this;
   }
}
