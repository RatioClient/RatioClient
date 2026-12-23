package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class aHn {
   private final int cAe;
   private final int cAf;
   private final int cAg;
   private final int numComponents;
   private final List<aHn.d> cAh;
   private final List<aHn.b> cAi;
   private final List<aHn.a> cAj;
   private final List<aHn.c> cAk;
   private List<List<aHo>> cAl;

   public aHn(int var1, int var2, int var3, int var4, List<aHn.d> var5, List<aHn.b> var6, List<aHn.a> var7, List<aHn.c> var8) {
      this.cAe = var1;
      this.cAf = var2;
      this.cAg = var3;
      this.numComponents = var4;
      this.cAh = var5;
      this.cAi = var6;
      this.cAj = var7;
      this.cAk = var8;
      this.bye();
   }

   private void bye() {
      ArrayList var1 = new ArrayList();

      for (aHn.c var3 : this.cAk) {
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < this.cAh.size(); var5++) {
            int var6 = 0;
            aHn.d var7 = this.cAh.get(var5);
            aHn.a var8 = this.cAj.get(var5);
            aHo var9 = new aHo(var8.cAm, var8.cAn);
            var9.cAr = var7.cAr;
            var9.cAm.x = var3.cAq.get(var7.cAt + var6++);
            var9.cAm.y = var3.cAq.get(var7.cAt + var6++);
            var9.cAm.z = var3.cAq.get(var7.cAt + var6++);
            var9.cAv.x = var3.cAq.get(var7.cAt + var6++);
            var9.cAv.y = var3.cAq.get(var7.cAt + var6++);
            var9.cAv.z = var3.cAq.get(var7.cAt + var6++);
            var4.add(var9);
            float var10 = 1.0F - var9.cAv.x * var9.cAv.x - var9.cAv.y * var9.cAv.y - var9.cAv.z * var9.cAv.z;
            var9.cAv.w = var10 < 0.0F ? 0.0F : (float)(-Math.sqrt(var10));
            if (var9.cAr >= 0) {
               aHo var11 = (aHo)var4.get(var9.cAr);
               Vector3f var12 = var9.cAm.rotate(var11.cAv, new Vector3f());
               var9.cAm = var11.cAm.add(var12, new Vector3f());
               var9.cAv = var11.cAv.mul(var9.cAv, new Quaternionf());
               var9.cAv = var9.cAv.normalize();
            }
         }

         var1.add(var4);
      }

      this.cAl = var1;
   }

   public int byf() {
      return this.cAg;
   }

   public int byg() {
      return this.cAe;
   }

   public int byh() {
      return this.cAf;
   }

   public List<List<aHo>> byi() {
      return this.cAl;
   }

   public static class a {
      private Vector3f cAm;
      private Vector3f cAn;

      public a(String var1) {
         String[] var2 = var1.split("\\s+");
         this.cAm = new Vector3f(Float.parseFloat(var2[2]), Float.parseFloat(var2[3]), Float.parseFloat(var2[4]));
         this.cAn = new Vector3f(Float.parseFloat(var2[7]), Float.parseFloat(var2[8]), Float.parseFloat(var2[9]));
      }
   }

   public static class b {
      private final Vector3f cAo;
      private final Vector3f cAp;

      public b(String var1) {
         String[] var2 = var1.split("\\s+");
         this.cAo = new Vector3f(Float.parseFloat(var2[2]), Float.parseFloat(var2[3]), Float.parseFloat(var2[4]));
         this.cAp = new Vector3f(Float.parseFloat(var2[7]), Float.parseFloat(var2[8]), Float.parseFloat(var2[9]));
      }
   }

   public static class c {
      List<Float> cAq;

      public c(List<Float> var1) {
         this.cAq = var1;
      }
   }

   public static class d {
      private final String pz;
      private final int cAr;
      private final int cAs;
      private final int cAt;
      private final String cAu;

      public d(String var1) {
         String[] var2 = var1.split("\\s+");
         this.pz = var2[1].replace("\"", "");
         this.cAr = Integer.parseInt(var2[2]);
         this.cAs = Integer.parseInt(var2[3]);
         this.cAt = Integer.parseInt(var2[4]);
         this.cAu = var2.length == 7 ? var2[6] : null;
      }
   }
}
