package net.badlion.a;
import mc.*;

public class aqE extends Ay<aqE> {
   private final alB bOS;

   public aqE(alB var1, boolean var2) {
      this.bOS = var1;
      boolean var3 = var1.aJD() != null && !var1.isDead();
      this.bT("spirit-leap-button");
      Ah var4;
      this.y(var4 = (Ah)new Ah(this.getName()).bT("spirit-leap-button-text"));
      if (!var3) {
         var4.bT("spirit-leap-button-dead");
      } else if (var2) {
         var4.bT("spirit-leap-button-opener");
      }
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.bOS.g(this.np(), this.nq(), this.getHeight(), this.getHeight());
   }

   public String getName() {
      char var1 = '?';
      if (this.bOS.aJD() != null) {
         var1 = this.bOS.aJD().getFirstLetter();
      }

      return "[" + var1 + "] " + this.bOS.fs(true);
   }
}
