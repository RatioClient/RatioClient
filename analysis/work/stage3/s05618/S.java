package net.badlion.clientcommon.util;
import mc.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector4i;
import org.lwjgl.opengl.GL43;

public final class S {
   private final cr cDQ;
   private final int[] cDR;
   private final int[] cDS;
   private final Map<MutableInt, Integer> cDT = new HashMap<>();
   private final MutableInt cDU = new MutableInt();
   private Vector4i cDV = null;
   private int cDW = 0;

   public S(cr var1) {
      this(var1, null);
   }

   public S(cr var1, Vector4i var2) {
      this.cDQ = var1;
      this.cDR = new int[var1.size];
      this.cDS = new int[var1.size];
      Arrays.fill(this.cDR, -1);
      Arrays.fill(this.cDS, -1);
      this.cDV = var2;
   }

   public int ih(int var1) {
      if (var1 == -1) {
         return -1;
      } else {
         MutableInt var3 = this.cDU;
         var3.setValue(var1);
         Integer var4 = this.cDT.get(var3);
         int var2;
         if (var4 == null) {
            if (this.isFull()) {
               return -1;
            }

            var2 = this.bAS();
            this.bV(var1, var2);
            this.cDR[var2] = var1;
            this.cDW++;
            this.cDT.put(new MutableInt(var1), var2);
         } else {
            var2 = var4;
            if (this.cDR[var2] == -1) {
               if (this.isFull()) {
                  return -1;
               }

               this.cDR[var2] = var1;
               this.cDW++;
            }
         }

         return var2;
      }
   }

   private void bV(int var1, int var2) {
      if (this.cDV == null) {
         this.cDQ.ce(var1, var2);
      } else {
         GL43.glCopyImageSubData(var1, 3553, 0, this.cDV.x, this.cDV.y, 0, this.cDQ.aAT, 35866, 0, 0, 0, var2, this.cDV.z, this.cDV.w, 1);
      }
   }

   public void clear() {
      int[] var1 = this.cDR;
      int[] var2 = this.cDS;
      Map var3 = this.cDT;
      MutableInt var4 = this.cDU;

      for (int var5 = 0; var5 < var1.length; var5++) {
         if (var2[var5] != -1 && var1[var5] == -1) {
            var4.setValue(var2[var5]);
            var3.remove(var4);
         }

         var2[var5] = var1[var5];
         var1[var5] = -1;
      }

      this.cDW = 0;
   }

   public int bAS() {
      if (this.cDW == this.cDQ.size) {
         throw new RuntimeException("This array is full, please check if the array is full before usage");
      } else {
         int[] var1 = this.cDR;
         int[] var2 = this.cDS;

         for (int var3 = 0; var3 < var1.length; var3++) {
            if (var1[var3] == -1 && var2[var3] == -1) {
               return var3;
            }
         }

         for (int var5 = 0; var5 < var1.length; var5++) {
            if (var1[var5] == -1) {
               int var4 = var2[var5];
               this.cDU.setValue(var4);
               this.cDT.remove(this.cDU);
               var2[var5] = -1;
               return var5;
            }
         }

         throw new RuntimeException("Current frame indicates there is an empty frame but no empty frame was found");
      }
   }

   public void ii(int var1) {
      this.cDU.setValue(var1);
      Integer var2 = this.cDT.get(this.cDU);
      if (var2 != null) {
         this.bV(var1, var2);
      }
   }

   public boolean isFull() {
      return this.cDW == this.cDQ.size;
   }

   public cr Ot() {
      return this.cDQ;
   }
}
