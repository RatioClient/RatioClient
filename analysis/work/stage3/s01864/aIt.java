package net.badlion.a;
import mc.*;

import com.google.common.base.Joiner;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Objects;

public class aIt {
   private static final int cBr = 20;
   public int cBs = 0;
   private final net.badlion.clientcommon.util.aF.a[] cBt;
   private final FloatBuffer cBu = net.badlion.clientcommon.util.aF.createDirectFloatBuffer(16);

   public aIt() {
      net.badlion.clientcommon.util.aF.a[] var1 = new net.badlion.clientcommon.util.aF.a[20];

      for (int var2 = 0; var2 < 20; var2++) {
         var1[var2] = new net.badlion.clientcommon.util.aF.a();
      }

      this.cBt = var1;
   }

   public void bzw() {
      this.bzy().bBy().get(this.cBu);
   }

   public FloatBuffer bzx() {
      return this.cBu;
   }

   public net.badlion.clientcommon.util.aF.a bzy() {
      int var1 = this.cBs;
      if (var1 < 0) {
         throw new RuntimeException("Matrix cache has underflowed!");
      } else {
         return this.cBt[var1];
      }
   }

   public net.badlion.clientcommon.util.aF.a bzz() {
      int var1 = ++this.cBs;
      if (var1 == 20) {
         this.bzB();
      }

      return this.cBt[var1];
   }

   public net.badlion.clientcommon.util.aF.a[] bzA() {
      return this.cBt;
   }

   private void bzB() {
      ArrayList var1 = new ArrayList();

      for (net.badlion.clientcommon.util.aF.a var5 : this.cBt) {
         var1.add(Objects.toString(var5.getId()));
      }

      db.jZ = "matrices: " + Joiner.on(',').join(var1);
      throw new net.badlion.clientcommon.util.cw("Matrix cache has overflowed!");
   }
}
