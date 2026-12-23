package net.badlion.a;
import mc.*;

import java.util.List;

public class eE {
   public short pT;
   public float value;
   public byte pU = 0;
   public float pV;
   public float pW;

   public static eE d(List<net.badlion.clientcommon.util.cl> var0) {
      if (var0.size() == 8) {
         float var1 = ((net.badlion.clientcommon.util.cl)var0.get(4)).bDg();
         float var2 = ((net.badlion.clientcommon.util.cl)var0.get(5)).bDg();
         float var3 = ((net.badlion.clientcommon.util.cl)var0.get(6)).bDg();
         float var4 = ((net.badlion.clientcommon.util.cl)var0.get(7)).bDg();
         return new eE(
            ((net.badlion.clientcommon.util.cl)var0.get(1)).parseInt(),
            ((net.badlion.clientcommon.util.cl)var0.get(2)).bDg(),
            ((net.badlion.clientcommon.util.cl)var0.get(3)).toString(),
            var1,
            var2,
            var3,
            var4
         );
      } else if (var0.size() == 4) {
         return new eE(
            ((net.badlion.clientcommon.util.cl)var0.get(1)).parseInt(),
            ((net.badlion.clientcommon.util.cl)var0.get(2)).bDg(),
            ((net.badlion.clientcommon.util.cl)var0.get(3)).toString()
         );
      } else {
         return var0.size() == 3
            ? new eE(((net.badlion.clientcommon.util.cl)var0.get(1)).parseInt(), ((net.badlion.clientcommon.util.cl)var0.get(2)).bDg())
            : null;
      }
   }

   public static byte ak(String var0) {
      if (var0.equals("CONSTANT")) {
         return 1;
      } else {
         return (byte)(var0.equals("BEZIER") ? 2 : 0);
      }
   }

   public static float e(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public eE(int var1, float var2) {
      this.pT = (short)var1;
      this.value = var2;
   }

   public eE(int var1, float var2, String var3) {
      this(var1, var2);
      this.pU = ak(var3);
   }

   public eE(int var1, float var2, String var3, float var4, float var5, float var6, float var7) {
      this(var1, var2, var3);
      this.pV = var5;
      this.pW = var7;
   }

   public float a(float var1, eE var2) {
      if (this.pU == 1) {
         return this.value;
      } else if (this.pU == 2) {
         float var3 = e(this.value, this.pW, var1);
         float var4 = e(this.pW, var2.pV, var1);
         float var5 = e(var2.pV, var2.value, var1);
         float var6 = e(var3, var4, var1);
         float var7 = e(var4, var5, var1);
         return e(var6, var7, var1);
      } else {
         return e(this.value, var2.value, var1);
      }
   }
}
