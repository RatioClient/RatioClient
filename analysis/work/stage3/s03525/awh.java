package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;

public class awh {
   private static final int cjQ = 5;
   private final ExecutorService cjR = aBu.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("map-grid-compiler-thread").build());
   private final awp cjS = new awp();
   private final Set<awj> cjT = new HashSet<>();
   private final Queue<net.badlion.a.awh.b> cjU = new ConcurrentLinkedQueue<>();
   private final Queue<awj> cjV = new ConcurrentLinkedQueue<>();
   private final awg cjW;
   private final awd cjd;
   private XT cjX = XT.OVERWORLD;

   public awh(awg var1, awd var2) {
      this.cjW = var1;
      this.cjd = var2;
   }

   public void update() {
      awj var1;
      while ((var1 = this.cjV.poll()) != null) {
         this.cjW.a(var1, awm.ckh);
         this.cjT.remove(var1);
      }

      net.badlion.a.awh.b var3;
      for (int var2 = 0; var2 <= 5 && (var3 = this.cjU.poll()) != null; var2++) {
         this.a(var3);
         this.cjT.remove(var3.cjY);
      }
   }

   private void b(awj var1) {
      int var2 = var1.auM();
      int var3 = var1.auN();
      net.badlion.a.awh.b var4 = new net.badlion.a.awh.b(var1, null);
      boolean var5 = false;

      for (int var6 = 0; var6 < 16; var6++) {
         for (int var7 = 0; var7 < 16; var7++) {
            int var8 = var7 + var2;
            int var9 = var6 + var3;
            awc var10 = this.cjd.b(this.cjX, var8, var9).orElse(awc.cjx);
            var4.a(var7, var6, new net.badlion.a.awh.a(var7, var6, var10.bjN(), null));
            var5 |= var10 != awc.cjx;
         }
      }

      if (var5) {
         this.cjU.add(var4);
      } else {
         this.cjV.add(var1);
      }
   }

   private void a(net.badlion.a.awh.b var1) {
      awo var2 = this.cjS.bkb();

      for (net.badlion.a.awh.a var6 : var1.cjZ) {
         var2.b(var6.x, var6.z, var6.data);
         var6.data = null;
      }

      this.cjW.a(var1.cjY, var2);
   }

   public void c(awj var1) {
      if (this.cjT.add(var1)) {
         this.cjR.execute(() -> this.b(var1));
      }
   }

   public void d(XT var1) {
      if (this.cjX != var1) {
         this.clear();
         this.cjX = var1;
      }
   }

   public void clear() {
      this.cjU.clear();
      this.cjV.clear();
      this.cjT.clear();
   }

   private static class a {
      private final int x;
      private final int z;
      private int[] data;

      private a(int var1, int var2, int[] var3) {
         this.x = var1;
         this.z = var2;
         this.data = var3;
      }
   }

   private static class b {
      private final awj cjY;
      private final net.badlion.a.awh.a[] cjZ = new net.badlion.a.awh.a[256];

      private b(awj var1) {
         this.cjY = var1;
      }

      private void a(int var1, int var2, net.badlion.a.awh.a var3) {
         int var4 = var1 + var2 * 16;
         this.cjZ[var4] = var3;
      }
   }
}
