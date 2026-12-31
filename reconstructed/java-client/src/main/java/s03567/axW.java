package net.badlion.a;
import mc.*;


import java.io.IOException;
import java.util.BitSet;

public class axW {
   private final BitSet cnt;
   private int index = 0;

   public axW(axU var1) throws IOException {
      int var2 = var1.readInt();
      byte[] var3 = var1.hv(var2);
      this.cnt = BitSet.valueOf(var3);
   }

   public boolean read() {
      return this.cnt.get(this.index++);
   }
}
