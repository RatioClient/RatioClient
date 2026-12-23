package net.badlion.a;
import mc.*;

class aap implements At.a {
   aap(aan var1, aeK var2, EI var3) {
      this.aSZ = var1;
      this.aSY = var2;
      this.aTa = var3;
   }

   @Override
   public void onClick() {
      Vg var1 = db.minecraft.UP().YD();
      if (!var1.isEmpty()) {
         String var2 = var1.aaF().replace("minecraft:", "");
         this.aSY.w(var1);
         this.aSY.setName(var1.aaF());
         this.aTa.ck(var2.replace("_", " "));
      }
   }
}
