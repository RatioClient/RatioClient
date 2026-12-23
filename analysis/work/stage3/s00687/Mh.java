package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import org.joml.Vector3i;

public class Mh {
   public void a(Mo var1, LT var2, Me var3) {
      if (!db.minecraft.isMainThread()) {
         throw new RuntimeException("World Optimisation must render on main thread");
      } else {
         var2.clear();
         LZ var4 = var2.MS();
         Map var5 = var3.auw[var4.ordinal()];
         if (var5 != null) {
            if (var4 == LZ.TRANSLUCENT) {
               this.a(var1, var3, var2);
            } else {
               HashMap var6 = new HashMap();
               Function var7 = var1x -> var3.aut.Nu();
               int[] var8 = var1.data();
               byte var9 = 0;
               int var10 = var1.size();

               while (var9 < var10) {
                  int var11 = var8[var9];
                  int var12 = var8[var9 + 1];
                  int var13 = var8[var9 + 2];
                  var9 += 3;
                  Vector3i var14 = new Vector3i();
                  Mf.a(var11, var12, var13, LW.atU, var14);
                  Me.c var15 = (Me.c)var5.get(var14);
                  if (var15 != null) {
                     Mo var16 = (Mo)var6.computeIfAbsent(var14, var7);
                     var16.E(var11, var12, var13);
                  }
               }

               for (Entry var18 : var6.entrySet()) {
                  Vector3i var19 = (Vector3i)var18.getKey();
                  this.a(var19, var4, (Mo)var18.getValue(), var3, var2);
                  var3.aut.a((Mo)var18.getValue());
               }
            }
         }
      }
   }

   public void a(Mo var1, Me var2, LT var3) {
      Vector3i var4 = null;
      Mo var5 = var2.aut.Nu();
      Map var6 = var2.auw[LZ.TRANSLUCENT.ordinal()];
      int[] var7 = var1.data();
      byte var8 = 0;
      int var9 = var1.size();

      while (var8 < var9) {
         int var10 = var7[var8];
         int var11 = var7[var8 + 1];
         int var12 = var7[var8 + 2];
         var8 += 3;
         Vector3i var13 = Mf.i(var10, var11, var12, LW.atU);
         if (var4 == null) {
            var4 = var13;
         }

         if (!var4.equals(var13)) {
            this.a((Me.c)var6.get(var4), var4, var5, var3);
            var5.clear();
            var4 = var13;
         }

         var5.E(var10, var11, var12);
      }

      if (var5.size() != 0) {
         this.a((Me.c)var6.get(var4), var4, var5, var3);
      }

      var2.aut.a(var5);
   }

   public void a(Vector3i var1, LZ var2, Mo var3, Me var4, LT var5) {
      Me.c var6 = var4.auw[var2.ordinal()].get(var1);
      if (var6 != null) {
         Me.a var7 = var6.Nt();
         boolean var8 = false;
         int[] var9 = var3.data();
         byte var10 = 0;
         int var11 = var3.size();

         while (var10 < var11) {
            int var12 = var9[var10];
            int var13 = var9[var10 + 1];
            int var14 = var9[var10 + 2];
            var10 += 3;
            Me.b var15 = var7.s(var12, var13, var14);
            if (var15 != null) {
               if (!var8) {
                  var5.a(var6.Nr().MC(), -1, var1);
                  var8 = true;
               }

               net.badlion.clientcommon.manager.buffer.g.a var16 = var15.Np();
               if (!var16.MG()) {
                  var5.a((int)var16.getSize() / 32 / 4 * 6, 0L, (int)var16.getAddress() / 32);
               }
            }
         }
      }
   }

   public void a(Me.c var1, Vector3i var2, Mo var3, LT var4) {
      if (var1 != null) {
         Me.a var5 = var1.Nt();
         boolean var6 = false;
         int[] var7 = var3.data();
         byte var8 = 0;
         int var9 = var3.size();

         while (var8 < var9) {
            int var10 = var7[var8];
            int var11 = var7[var8 + 1];
            int var12 = var7[var8 + 2];
            var8 += 3;
            Me.b var13 = var5.s(var10, var11, var12);
            net.badlion.clientcommon.manager.buffer.g.a var14;
            net.badlion.clientcommon.manager.buffer.g.a var15;
            if (var13 != null && (var14 = var13.Np()) != null && (var15 = var13.Nq()) != null) {
               net.badlion.clientcommon.manager.buffer.g var16 = var1.Nr();
               net.badlion.clientcommon.manager.buffer.g var17 = var1.Ns();
               if (!var14.MG() && !var15.MG()) {
                  if (!var6) {
                     var4.a(var16.MC(), var17.Mx(), var2);
                     var6 = true;
                  }

                  var4.a((int)var15.getSize() / 4, var15.getAddress(), (int)var14.getAddress() / 32);
               }
            }
         }
      }
   }
}
