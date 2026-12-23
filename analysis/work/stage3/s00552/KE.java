package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import org.apache.commons.lang3.mutable.MutableObject;

public class KE extends Kx<KE> {
   private static final MutableObject<String> apn = new MutableObject();
   public static int apo = -1;
   private static int app;
   private final KA<String> apq = new KA<>(null, true, true);
   private final List<net.badlion.clientcommon.util.ac<Integer>> apr = new ArrayList<>();
   private final List<Runnable> aps = new ArrayList<>();
   private final List<Runnable> apt = new ArrayList<>();
   private transient boolean apu;

   public KE() {
   }

   public KE(Ky var1) {
      super(var1);
   }

   public KE cI(String var1) {
      this.apq.l(var1);
      return this;
   }

   public KE h(Supplier<String> var1) {
      this.apq.a(var1);
      return this;
   }

   public KE b(net.badlion.clientcommon.util.ac<Integer> var1) {
      this.apr.add(var1);
      return this;
   }

   public KE h(Runnable var1) {
      this.apr.add(var1x -> {
         if (var1x == 0) {
            var1.run();
         }
      });
      return this;
   }

   public KE i(Runnable var1) {
      this.apr.add(var1x -> {
         if (var1x == 1) {
            var1.run();
         }
      });
      return this;
   }

   public KE j(Runnable var1) {
      this.aps.add(var1);
      return this;
   }

   public KE k(Runnable var1) {
      this.apt.add(var1);
      return this;
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      boolean var5 = this.apu;
      this.apu = var3 >= var1 && var4 >= var2 && var3 <= var1 + this.getWidth() && var4 <= var2 + this.getHeight();
      if (this.apu && !var5) {
         this.aps.forEach(Runnable::run);
      } else if (!this.apu && var5) {
         this.apt.forEach(Runnable::run);
      }

      if (this.apu) {
         String var6 = this.apq.get();
         if (var6 != null && !var6.isEmpty()) {
            apn.setValue(var6);
         }
      }

      super.r(var1, var2, var3, var4);
      if (apo != -1 && this.apu && !this.apr.isEmpty()) {
         this.apr.forEach(var0 -> var0.accept(apo));
         apo = -1;
      }
   }

   public boolean Ld() {
      return this.apu;
   }

   public static void Le() {
      if (db.minecraft.US() != null && (db.minecraft.US().afU() || db.minecraft.US().afR())) {
         byte var0 = -1;
         if (db.minecraft.cG(2)) {
            var0 = 2;
         } else if (db.minecraft.cG(1)) {
            var0 = 1;
         } else if (db.minecraft.cG(0)) {
            var0 = 0;
         }

         if (var0 != -1 && app == -1) {
            apo = var0;
         }

         app = var0;
      } else {
         app = -1;
      }
   }

   public static void Lf() {
      if (apn.getValue() != null) {
         db.iW.adX();
         db.iW.dM(false);
         String[] var0 = ((String)apn.getValue()).split("\n");
         apn.setValue(null);
         float var1 = (float)db.minecraft.kY() / net.badlion.clientcommon.util.cb.bCT();
         float var2 = db.minecraft.UK() - (float)db.minecraft.kZ() / net.badlion.clientcommon.util.cb.bCT();
         int var3 = 0;

         for (String var7 : var0) {
            int var8 = db.minecraft.UO().cq(var7);
            if (var8 > var3) {
               var3 = var8;
            }
         }

         int var10 = 8;
         if (var0.length > 1) {
            var10 = var0.length * 10;
         }

         var2 = Math.max(12.0F, var2);
         if (var2 + var10 - 12.0F > db.minecraft.UK()) {
            var2 = Math.max(0, db.minecraft.UK() - var10 + 12);
         }

         if (var1 + var3 + 12.0F > db.minecraft.UJ()) {
            alg.a(var1 - var3 - 24.0F, var2, Arrays.asList(var0));
         } else {
            alg.a(var1, var2, Arrays.asList(var0));
         }

         db.iW.adY();
         db.iW.dM(true);
      }
   }

   @Override
   public void clearCache() {
      this.apq.clearCache();
      super.clearCache();
   }
}
