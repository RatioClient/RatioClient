package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class eF {
   public static void a(eF.a var0, List<eF.a> var1) {
      for (eF.a var3 : var1) {
         int var4 = var0.pX.size();
         int var5 = var0.pZ.size();
         int var6 = var0.pY.size();
         var0.pX.addAll(var3.pX);
         var0.pZ.addAll(var3.pZ);
         var0.pY.addAll(var3.pY);
         var0.qb.putAll(var3.qb);

         for (eF.b var8 : var3.oZ) {
            eF.b var9 = var8.j(var4, var5, var6);
            var9.pc = var0.qb.get(var9.qd);
            var0.oZ.add(var9);
         }
      }
   }

   public static eF.a c(InputStream var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      HashMap var5 = new HashMap();
      HashMap var6 = new HashMap();
      eF.b var7 = null;
      ez var8 = null;
      eD var9 = null;
      eC var10 = null;
      eA var11 = null;
      eF.f var12 = null;
      int var13 = 0;
      MutableInt var14 = new MutableInt();
      ArrayList var15 = new ArrayList(8);
      net.badlion.clientcommon.util.cl var16 = new net.badlion.clientcommon.util.cl();

      try (BufferedReader var17 = net.badlion.clientcommon.util.x.j(var0)) {
         while (true) {
            String var19 = var17.readLine();
            if (var19 == null) {
               return new eF.a(var1, var2, var3, var4, var5, var6);
            }

            var14.setValue(-1);
            String var20 = eG.a(var19, var14);
            switch (var20) {
               case "o":
                  var4.add(var7 = new eF.b(eG.a(var19, var14)));
                  var11 = null;
                  var12 = null;
                  break;
               case "o_arm":
                  var7.qd = eG.a(var19, var14);
                  break;
               case "v":
                  if (var12 != null) {
                     var12.kq();
                  }

                  var16.mG(var19);
                  var1.add(var12 = new eF.f(eG.a(var16, var14).bDg(), eG.a(var16, var14).bDg(), eG.a(var16, var14).bDg()));
                  break;
               case "vw":
                  var16.mG(var19);
                  eG.a(var16, var14);
                  int var39 = var16.startIndex;
                  int var40 = var16.endIndex;
                  float var41 = eG.a(var16, var14).bDg();
                  if (var41 != 0.0F) {
                     var12.qp.add(new eF.g(var19.substring(var39, var40), var41));
                  }
                  break;
               case "vt":
                  var16.mG(var19);
                  var2.add(new Vector2f(eG.a(var16, var14).bDg(), eG.a(var16, var14).bDg()));
                  break;
               case "vn":
                  var16.mG(var19);
                  var3.add(new Vector3f(eG.a(var16, var14).bDg(), eG.a(var16, var14).bDg(), eG.a(var16, var14).bDg()));
                  break;
               case "f":
                  var7.qc.add(new eF.d(eG.a(var19, var14), eG.a(var19, var14), eG.a(var19, var14)));
                  break;
               case "arm_name":
                  var13 = 0;
                  var11 = new eA(eG.a(var19, var14));
                  var6.put(var11.name, var11);
                  break;
               case "arm_action":
                  var11.action = eG.a(var19, var14);
                  break;
               case "arm_bone":
                  var16.mG(var19);
                  String var38 = eG.a(var19, var14);
                  String var23 = eG.a(var19, var14);
                  Vector3f var24 = new Vector3f(eG.a(var16, var14).bDg(), eG.a(var16, var14).bDg(), eG.a(var16, var14).bDg());
                  Matrix4f var25 = new Matrix4f();
                  float[] var26 = new float[16];

                  for (int var27 = 6; var27 < 22; var27++) {
                     var26[var27 - 6] = eG.a(var16, var14).bDg();
                  }

                  var25.set(var26).transpose();
                  var11.b(new eB(var13++, var38, var23, var24, var25));
                  break;
               case "an":
                  if (var8 != null) {
                     var8.pD.trimToSize();
                  }

                  String var37 = eG.a(var19, var14);
                  var5.put(var37, var8 = new ez());
                  break;
               case "ao":
                  String var22 = eG.a(var19, var14);
                  var8.pD.add(var9 = new eD(var22));
                  break;
               case "ag":
                  var16.mG(var19);
                  var9.channels.add(var10 = new eC(eG.a(var19, var14), eG.a(var16, var14).parseInt()));
                  break;
               case "kf":
                  var15.clear();
                  eG.a(var19, var15);
                  var10.pS.add(eE.d(var15));
            }
         }
      }
   }

   public static Map<String, eF.c> c(eF.a var0) {
      HashMap var1 = new HashMap();

      for (eF.b var3 : var0.oZ) {
         net.badlion.clientcommon.util.aL var4 = new net.badlion.clientcommon.util.aL();
         List var5 = var3.qc;
         int[] var6 = new int[var5.size() * 3 * 4];
         float[] var7 = new float[var5.size() * 3 * 4];
         float[] var8 = new float[var5.size() * 3 * 4];
         float[] var9 = new float[var5.size() * 3 * 2];
         float[] var10 = new float[var5.size() * 3 * 3];
         Arrays.fill(var6, -1);
         Arrays.fill(var7, -1.0F);
         int var11 = 0;

         for (eF.d var13 : var5) {
            for (eF.e var17 : var13.qk) {
               a(var11, var17, var3, var0, var4, var8, var9, var10, var7, var6);
               var11++;
            }
         }

         int[] var18 = var4.toArray();
         var1.put(var3.name, new eF.c(var8, var9, var10, var7, var6, var18, var3));
      }

      return var1;
   }

   public static eF.c d(eF.a var0) {
      net.badlion.clientcommon.util.aL var1 = new net.badlion.clientcommon.util.aL();
      ArrayList var2 = new ArrayList();

      for (eF.b var4 : var0.oZ) {
         var2.addAll(var4.qc);
      }

      float[] var13 = new float[var2.size() * 3 * 4];
      float[] var14 = new float[var2.size() * 3 * 2];
      float[] var5 = new float[var2.size() * 3 * 3];
      int var6 = 0;

      for (eF.d var8 : var2) {
         for (eF.e var12 : var8.qk) {
            a(var6, var12, null, var0, var1, var13, var14, var5, null, null);
            var6++;
         }
      }

      int[] var15 = var1.toArray();
      return new eF.c(var13, var14, var5, null, null, var15, null);
   }

   private static void a(
      int var0, eF.e var1, eF.b var2, eF.a var3, net.badlion.clientcommon.util.aL var4, float[] var5, float[] var6, float[] var7, float[] var8, int[] var9
   ) {
      var4.add(var0);
      if (var1.qm >= 0) {
         eF.f var10 = var3.pX.get(var1.qm);
         var5[var0 * 4] = var10.x;
         var5[var0 * 4 + 1] = var10.y;
         var5[var0 * 4 + 2] = var10.z;
         var5[var0 * 4 + 3] = 1.0F;
         if (var2 != null) {
            int var11 = 0;

            for (int var12 = Math.min(var10.qp.size(), 4); var11 < var12; var11++) {
               eF.g var13 = var10.qp.get(var11);
               eB var14 = var2.pc.pF.get(var13.name);
               var8[var0 * 4 + var11] = var13.qq;
               var9[var0 * 4 + var11] = var14.index;
            }
         }
      }

      if (var1.qn >= 0) {
         Vector2f var15 = var3.pY.get(var1.qn);
         var6[var0 * 2] = var15.x;
         var6[var0 * 2 + 1] = 1.0F - var15.y;
      }

      if (var1.qo >= 0) {
         Vector3f var16 = var3.pZ.get(var1.qo);
         var7[var0 * 3] = var16.x;
         var7[var0 * 3 + 1] = var16.y;
         var7[var0 * 3 + 2] = var16.z;
      }
   }

   public static class a {
      public List<eF.f> pX;
      public List<Vector2f> pY;
      public List<Vector3f> pZ;
      public List<eF.b> oZ;
      public Map<String, ez> qa;
      public Map<String, eA> qb;

      public a(List<eF.f> var1, List<Vector2f> var2, List<Vector3f> var3, List<eF.b> var4, Map<String, ez> var5, Map<String, eA> var6) {
         this.pX = var1;
         this.pY = var2;
         this.pZ = var3;
         this.oZ = var4;
         this.qa = var5;
         this.qb = var6;

         for (eF.b var8 : var4) {
            var8.pc = (eA)var6.get(var8.qd);
         }
      }

      public boolean ki() {
         return !this.oZ.isEmpty();
      }

      public void release() {
         this.pX = null;
         this.pY = null;
         this.pZ = null;
         this.oZ = null;
      }
   }

   public static class b {
      public String name;
      public List<eF.d> qc = new ArrayList<>();
      public String qd;
      public eA pc;

      public b(String var1) {
         this.name = var1;
      }

      public eF.b j(int var1, int var2, int var3) {
         eF.b var4 = new eF.b(this.name);
         var4.qd = this.qd;
         var4.pc = this.pc;

         for (eF.d var6 : this.qc) {
            var4.qc.add(var6.k(var1, var2, var3));
         }

         return var4;
      }
   }

   public static class c {
      private final float[] qe;
      private final float[] qf;
      private float[] qg;
      private float[] qh;
      private int[] qi;
      private int[] qj;
      private eA pc;

      public c(float[] var1, float[] var2, float[] var3, float[] var4, int[] var5, int[] var6, eF.b var7) {
         this.qe = var1;
         this.qg = var2;
         this.qf = var3;
         this.qh = var4;
         this.qi = var5;
         this.qj = var6;
         this.pc = var7.pc;
      }

      public void free() {
         this.qg = null;
         this.qh = null;
         this.qi = null;
         this.qj = null;
         this.pc = null;
      }

      public float[] kj() {
         return this.qe;
      }

      public float[] kk() {
         return this.qg;
      }

      public float[] kl() {
         return this.qf;
      }

      public float[] km() {
         return this.qh;
      }

      public int[] kn() {
         return this.qi;
      }

      public int[] ko() {
         return this.qj;
      }

      public eA kp() {
         return this.pc;
      }
   }

   public static class d {
      public final eF.e[] qk;

      public d(String var1, String var2, String var3) {
         this.qk = new eF.e[]{this.al(var1), this.al(var2), this.al(var3)};
      }

      public d() {
         this.qk = new eF.e[3];
      }

      private eF.e al(String var1) {
         eF.e var2 = new eF.e();
         int var3 = var1.indexOf(47);
         var2.qm = net.badlion.clientcommon.util.bx.parseInt(var1, 0, var3) - 1;
         int var4 = var1.indexOf(47, var3 + 1);
         if (var4 != -1) {
            if (var4 != var3 + 1) {
               var2.qn = net.badlion.clientcommon.util.bx.parseInt(var1, var3 + 1, var4) - 1;
            }

            int var5 = var1.indexOf(47, var4);
            if (var5 != -1) {
               var2.qo = net.badlion.clientcommon.util.bx.parseInt(var1, var5 + 1, var1.length()) - 1;
            }
         }

         return var2;
      }

      public eF.d k(int var1, int var2, int var3) {
         eF.d var4 = new eF.d();

         for (int var5 = 0; var5 < var4.qk.length; var5++) {
            eF.e var6 = this.qk[var5];
            var4.qk[var5] = new eF.e(var6.qm + var1, var6.qn + var3, var6.qo + var2);
         }

         return var4;
      }
   }

   public static class e {
      public static final int ql = -1;
      public int qm = -1;
      public int qn = -1;
      public int qo = -1;

      public e(int var1, int var2, int var3) {
         this.qm = var1;
         this.qn = var2;
         this.qo = var3;
      }

      public e() {
      }
   }

   public static class f {
      public float x;
      public float y;
      public float z;
      public List<eF.g> qp = new ArrayList<>();

      public f(float var1, float var2, float var3) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
      }

      public void kq() {
         List var1 = this.qp;
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            eF.g var3 = (eF.g)var2.next();
            if (var3.qq < 0.05) {
               var2.remove();
            }
         }

         if (var1.size() > 0) {
            float var6 = 0.0F;
            int var4 = 0;

            for (int var5 = var1.size(); var4 < var5; var4++) {
               var6 += ((eF.g)var1.get(var4)).qq;
            }

            if (var6 < 1.0F) {
               ((eF.g)var1.get(var1.size() - 1)).qq += 1.0F - var6;
            }
         }
      }
   }

   public static class g {
      public String name;
      public float qq;

      public g(String var1, float var2) {
         this.name = var1;
         this.qq = var2;
      }
   }
}
