package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import net.badlion.clientcommon.util.Pair;

public class amh {
   private final amb bxk;
   private List<int[]> bxl = new ArrayList<>();
   private List<Pair<aml, int[]>> bxm = new ArrayList<>();

   public amh(amb var1) {
      this.bxk = var1;
   }

   public amh(amh var1, amb var2) {
      this.bxk = var2;
      this.bxl = var1.bxl.stream().map(var0 -> (int[])((int[])var0).clone()).collect(Collectors.toList());
      this.bxm = var1.bxm.stream().map(var0 -> Pair.of(var0.getA(), var0.getB().clone())).collect(Collectors.toList());
   }

   public void a(aml var1, int[] var2) {
      this.bxm.add(Pair.of(var1, var2));
   }

   public void n(int[] var1) {
      if (!this.bxl.isEmpty()) {
         int[] var2 = this.bxl.get(this.bxl.size() - 1);
         if (var2[0] == var1[0] && var2[1] == var1[1] && var2[2] == var1[2]) {
            return;
         }

         if (this.bxl.size() >= 2) {
            int[] var3 = this.bxl.get(this.bxl.size() - 2);
            double[] var4 = new double[]{var3[0] - var2[0], var3[1] - var2[1], var3[2] - var2[2]};
            double[] var5 = new double[]{var3[0] - var1[0], var3[1] - var1[1], var3[2] - var1[2]};

            for (double[] var9 : new double[][]{var4, var5}) {
               double var10 = Math.sqrt(Math.pow(var9[0], 2.0) + Math.pow(var9[1], 2.0) + Math.pow(var9[2], 2.0));
               var9[0] /= var10;
               var9[1] /= var10;
               var9[2] /= var10;
            }

            if (XG.F(var5[0], var4[0], 0.01) && XG.F(var5[1], var4[1], 0.01) && XG.F(var5[2], var4[2], 0.01)) {
               var2[0] = var1[0];
               var2[1] = var1[1];
               var2[2] = var1[2];
               return;
            }
         }

         double var12 = Math.pow(var2[0] - var1[0], 2.0) + Math.pow(var2[1] - var1[1], 2.0) + Math.pow(var2[2] - var1[2], 2.0);
         if (var12 < 3.61) {
            return;
         }
      }

      this.bxl.add(var1);
   }

   public List<int[]> aMU() {
      return this.bxl;
   }

   public List<Pair<aml, int[]>> aMV() {
      return this.bxm;
   }

   public amb aMW() {
      return this.bxk;
   }

   public void a(DataOutputStream var1) {
      var1.writeInt(this.bxl.size());

      for (int[] var3 : this.bxl) {
         var1.writeInt(var3[0]);
         var1.writeInt(var3[1]);
         var1.writeInt(var3[2]);
      }

      var1.writeInt(this.bxm.size());

      for (Pair var6 : this.bxm) {
         var1.writeInt(((aml)var6.getA()).ordinal());
         int[] var4 = (int[])var6.getB();
         var1.writeInt(var4[0]);
         var1.writeInt(var4[1]);
         var1.writeInt(var4[2]);
      }
   }

   public static amh a(DataInputStream var0, amb var1) {
      amh var2 = new amh(var1);
      int var3 = var0.readInt();

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = var0.readInt();
         int var6 = var0.readInt();
         int var7 = var0.readInt();
         var2.bxl.add(new int[]{var5, var6, var7});
      }

      int var11 = var0.readInt();

      for (int var12 = 0; var12 < var11; var12++) {
         int var13 = var0.readInt();
         aml var14 = aml.values()[var13];
         int var8 = var0.readInt();
         int var9 = var0.readInt();
         int var10 = var0.readInt();
         var2.bxm.add(Pair.of(var14, new int[]{var8, var9, var10}));
      }

      return var2;
   }

   public boolean b(aml var1, int[] var2) {
      return this.bxm.stream().anyMatch(var2x -> var2x.getA() == var1 && Arrays.equals(var2x.getB(), var2));
   }

   public int getIndex() {
      return this.bxk.aMh().indexOf(this);
   }

   public amq aMX() {
      return this.bxk.b(this);
   }
}
