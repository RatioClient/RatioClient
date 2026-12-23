package net.badlion.a;
import mc.*;

import java.io.DataOutputStream;
import java.util.BitSet;

public class ayq {
   private final BitSet cnt = new BitSet();
   private int index = 0;

   public void b(DataOutputStream var1) {
      net.badlion.a.ays.push("RawBoolData");
      byte[] var2 = this.cnt.toByteArray();
      StringBuilder var3 = new StringBuilder();

      for (byte var7 : var2) {
         var3.append(String.format("%02X", var7)).append(" ");
      }

      net.badlion.a.ays.log("//Writing bools: " + var2.length + " len");
      net.badlion.a.ays.log("//Values: " + this.cnt);
      net.badlion.a.ays.hx(32);
      net.badlion.a.ays.comment("data length");
      net.badlion.a.ays.log("Int(" + var2.length + ")");
      var1.writeInt(var2.length);
      net.badlion.a.ays.hx(8 - this.index % 8);
      net.badlion.a.ays.comment("raw data");
      net.badlion.a.ays.log("Bytes(" + var3.toString().trim() + ")");
      var1.write(var2);
      net.badlion.a.ays.pop();
   }

   public void gM(boolean var1) {
      net.badlion.a.ays.log("Boolean(" + var1 + ")");
      net.badlion.a.ays.hx(1);
      this.cnt.set(this.index++, var1);
   }

   public void gN(boolean var1) {
      boolean var2 = var1;
      this.index++;

      for (int var3 = 0; var3 < this.index - 1; var3++) {
         boolean var4 = this.cnt.get(var3);
         this.cnt.set(var3, var2);
         var2 = var4;
      }
   }
}
