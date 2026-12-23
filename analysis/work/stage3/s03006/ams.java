package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.badlion.clientcommon.util.Pair;

public class ams {
   private final Cache<amb, Boolean> bxu = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
   private final List<amw> bxv = new ArrayList<>();

   public ams() {
      this.bxv.add(new amw());
   }

   public void O(Vg var1) {
      if (var1.kC() != null) {
         amx var2 = amx.of(var1.kC()).orElse(null);
         amv var3 = amv.of(var1.kC()).orElse(null);
         if (var2 != null && var3 != null) {
            int var4 = var1.b(UY.EFFICIENCY);
            int var5 = db.minecraft.UP().YJ().stream().filter(var0 -> var0.ajY() == 3).findFirst().map(Xy::ajZ).orElse(0);
            this.bxv.add(new amw(var5, var4, var3, var2));
         }
      }
   }

   public boolean h(XX var1, Yc var2, Xk var3) {
      for (amw var5 : this.bxv) {
         if (var5.h(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   public boolean i(XX var1, Yc var2, Xk var3) {
      for (amw var5 : this.bxv) {
         if (var5.i(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   public boolean h(amb var1) {
      return !ais.bhD.aJA().isPresent() ? false : Boolean.TRUE.equals(this.bxu.get(var1, var2 -> {
         for (amh var4 : var1.aMh()) {
            if (!this.j(var4)) {
               return false;
            }
         }

         return true;
      }));
   }

   public boolean a(amb var1, amh var2) {
      if (!ais.bhD.aJA().isPresent()) {
         return false;
      } else {
         boolean var3 = false;

         for (amh var5 : var1.aMh()) {
            if (var5 == var2 || var3) {
               var3 = true;
               if (!this.j(var5)) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private boolean j(amh var1) {
      HashSet var2 = new HashSet();

      for (Pair var4 : var1.aMV()) {
         if (var4.getA() == aml.BREAK_BLOCK) {
            int[] var5 = (int[])var4.getB();
            var2.add(var5[0] + "," + var5[1] + "," + var5[2]);
         }
      }

      Xx var13 = db.minecraft.Vr().U(0, 0, 0);
      Yc var14 = db.minecraft.kA();
      alH var15 = ais.bhD.aJA().get().aKV().aLk();

      for (Pair var7 : var1.aMV()) {
         if (var7.getA() == aml.BREAK_BLOCK) {
            int[] var8 = (int[])var7.getB();
            int[] var9 = var15.h(var8);
            var13.N(var9[0], var9[1], var9[2]);
            XX var10 = var14.k(var13);
            boolean var11 = this.h(var10, var14, var13);
            if (!var11) {
               boolean var12 = this.i(var10, var14, var13);
               if (!var12) {
                  return false;
               }

               if (var2.contains(var8[0] + 1 + "," + var8[1] + "," + var8[2])
                  || var2.contains(var8[0] - 1 + "," + var8[1] + "," + var8[2])
                  || var2.contains(var8[0] + "," + (var8[1] + 1) + "," + var8[2])
                  || var2.contains(var8[0] + "," + (var8[1] - 1) + "," + var8[2])
                  || var2.contains(var8[0] + "," + var8[1] + "," + (var8[2] + 1))
                  || var2.contains(var8[0] + "," + var8[1] + "," + (var8[2] - 1))) {
                  return false;
               }
            }
         }
      }

      return true;
   }
}
