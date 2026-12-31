package net.badlion.a;
import mc.*;


import java.io.InputStream;
import java.io.IOException;
import java.util.List;

class Ta extends Uh {
   private final SZ aJK;
   private final aMQ aJJ;
   Ta(SZ var1, List var2, aMQ var3) {
      super(var2);
      this.aJK = var1;
      this.aJJ = var3;
   }

   @Override
   protected InputStream j(String var1, String var2) throws IOException {
      aMM var3 = this.aJJ.bGD();
      if (!var3.ne(var1 + var2)) {
         var2 = "en_US.lang";
      }

      return var3.ne(var1 + var2) ? var3.nd(var1 + var2) : null;
   }
}
