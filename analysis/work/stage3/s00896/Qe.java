package net.badlion.a;
import mc.*;

public class Qe extends PY {
   private final gN aHt;

   public Qe(gN var1, Qa var2, PP.a var3) {
      super(var2, var3.width, var3.height);
      this.aHt = var1;
   }

   public void render(int var1, int var2) {
      int var3 = this.getWidth();
      int var4 = this.getHeight();
      int var5 = this.Tu().aL(var3, var1);
      int var6 = this.Tu().aM(var4, var2);
      db.iW.adZ();
      gI.a(var5, var6, var3, var4, 0.0F, 0.0F, 0.0F, 0.0F, aCN.afV, true, false, null, this.aHt.nz(), 0.0F, 0.0F, 1.0F, 1.0F);
   }
}
