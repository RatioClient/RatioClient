package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.clientcommon.util.Pair;
import org.joml.Matrix3f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class Ml implements Runnable {
   private final int avk;
   private final int avl;
   private final int avm;
   private final Mi avn;
   private final Mn.b avo;
   private final Mn.e avp;
   private final Queue<Mm> avq;
   private final LZ atD;

   public Ml(int var1, int var2, int var3, Mi var4, Mn.b var5, Mn.e var6, Queue<Mm> var7, LZ var8) {
      this.avk = var1;
      this.avl = var2;
      this.avm = var3;
      this.avn = var4;
      this.avo = var5;
      this.avp = var6;
      this.avq = var7;
      this.atD = var8;
   }

   @Override
   public void run() {
      try {
         this.NH();
      } finally {
         this.free();
      }
   }

   public void NH() {
      ByteBuffer var1 = this.avn.auX;
      Mn.e var2 = this.avp;
      Mj var3 = new Mj();
      LinkedList var4 = new LinkedList();
      LinkedList var5 = new LinkedList();
      int var6 = this.avk;
      int var7 = this.avl;
      int var8 = this.avm;
      float[] var9 = new float[12];
      Mq var10 = new Mq(var9);
      int var11 = var1.position();
      int var12 = var2.NB();
      float[] var13 = new float[32];
      FloatBuffer var14 = var1.asFloatBuffer();
      int var15 = 0;

      while (var15 < var12) {
         int var16 = var11 + var2.getOffset();
         ((Buffer)var14).position(var16 / 4);
         var14.get(var13);
         float var17 = Mn.bD(var13[0]);
         float var18 = Mn.bD(var13[1]);
         float var19 = Mn.bD(var13[2]);
         int var20 = var1.getInt(var16 + 12);
         float var21 = var13[4];
         float var22 = var13[5];
         int var23 = var1.getShort(var16 + 24) >> 4 & 15;
         int var24 = var1.getShort(var16 + 26) >> 4 & 15;
         var16 += 32;
         float var25 = Mn.bD(var13[8]);
         float var26 = Mn.bD(var13[9]);
         float var27 = Mn.bD(var13[10]);
         int var28 = var1.getInt(var16 + 12);
         float var29 = var13[12];
         float var30 = var13[13];
         int var31 = var1.getShort(var16 + 24) >> 4 & 15;
         int var32 = var1.getShort(var16 + 26) >> 4 & 15;
         var16 += 32;
         float var33 = Mn.bD(var13[16]);
         float var34 = Mn.bD(var13[17]);
         float var35 = Mn.bD(var13[18]);
         int var36 = var1.getInt(var16 + 12);
         float var37 = var13[20];
         float var38 = var13[21];
         int var39 = var1.getShort(var16 + 24) >> 4 & 15;
         int var40 = var1.getShort(var16 + 26) >> 4 & 15;
         var16 += 32;
         float var41 = Mn.bD(var13[24]);
         float var42 = Mn.bD(var13[25]);
         float var43 = Mn.bD(var13[26]);
         int var44 = var1.getInt(var16 + 12);
         float var45 = var13[28];
         float var46 = var13[29];
         int var47 = var1.getShort(var16 + 24) >> 4 & 15;
         int var48 = var1.getShort(var16 + 26) >> 4 & 15;
         var9[0] = var17 + (var6 << 4);
         var9[1] = var18 + (var7 << 4);
         var9[2] = var19 + (var8 << 4);
         var9[3] = var25 + (var6 << 4);
         var9[4] = var26 + (var7 << 4);
         var9[5] = var27 + (var8 << 4);
         var9[6] = var33 + (var6 << 4);
         var9[7] = var34 + (var7 << 4);
         var9[8] = var35 + (var8 << 4);
         var9[9] = var41 + (var6 << 4);
         var9[10] = var42 + (var7 << 4);
         var9[11] = var43 + (var8 << 4);
         Mq var49 = var10.NS();
         int var50 = var23 << 28 | var24 << 24 | var31 << 20 | var32 << 16 | var39 << 12 | var40 << 8 | var47 << 4 | var48;
         var49.awl = new Mn.f(var20, var28, var36, var44, var50, new float[]{var21, var22, var29, var30, var37, var38, var45, var46});
         var3.a(var49);
         var15++;
         var2.NL();
      }

      var15 = var3.NB();
      ByteBuffer var55 = this.createByteBuffer(var15 * 2 * 4);
      IntBuffer var56 = var55.asIntBuffer();
      int var57 = 0;
      FloatBuffer var58 = this.createFloatBuffer(12 * var15);
      int var59 = var3.NC();
      int var60 = 0;
      IntBuffer var61 = this.createIntBuffer(var59 * 2);
      Matrix3f var62 = new Matrix3f();
      Vector3f var63 = new Vector3f();
      List var64 = this.a(var3);
      Vector3f var65 = new Vector3f();
      int[] var66 = null;
      if (this.atD != LZ.TRANSLUCENT) {
         var66 = new int[7];
         var64.sort(Comparator.comparingInt(var1x -> {
            Vector3f var2x = var1x.NR();
            int var3x = 6;
            int var4x = 0;

            for (int var5x = Xe.VALUES.length; var4x < var5x; var4x++) {
               Xe var6x = Xe.VALUES[var4x];
               if (var65.set(var6x.getVector()).dot(var2x) > 0.999F) {
                  var3x = var4x;
                  break;
               }
            }

            var1x.awm = var3x;
            return var3x;
         }));

         for (Mq var69 : var64) {
            var66[var69.awm]++;
         }
      }

      Map var68 = this.avo.NM();
      Map var70 = this.avo.NN();
      Vector4i var71 = new Vector4i();
      this.avo.lock();
      long var72 = this.avo.avw++;

      for (Mq var75 : var64) {
         if (var75 instanceof Mq.a) {
            Mq.a var79 = (Mq.a)var75;
            Vector3f var84 = var79.NR();
            var62.identity();
            float var88 = (float)Math.toDegrees(Math.atan2(var84.z, var84.x)) - 90.0F;
            float var90 = (float)Math.toDegrees(Math.asin(var84.y));
            if (Math.abs(var90) != 90.0F) {
               var62.rotateY((float)Math.toRadians(-var88));
            }

            var62.rotateX((float)Math.toRadians(-var90));
            var62.invert();
            float[] var91 = var79.amn;
            int var92 = Mn.a(var79, var62, var63);
            int var93 = var92 >> 16;
            int var94 = var92 & 65535;
            Pair var95 = Mn.a(var79, var62, var63, 0);
            var79.awn.sort(Comparator.comparingInt(var4x -> Mn.a(var95, var4x, var62, var63, var93)));
            var58.put(var91);
            Mn.a(var56, var57++, var93, var94, var60);

            for (Mq var97 : var79.awn) {
               Mn.f var98 = var97.awl;
               var71.set(var98.awa, var98.awb, var98.awc, var98.awd);
               Integer var99 = (Integer)var68.get(var71);
               if (var99 == null) {
                  var99 = var68.size();
                  Vector4i var100 = new Vector4i(var71);
                  var68.put(var100, var99);
                  var5.add(var100);
               }

               Mn.a(var61, var98, var99, this.a(var97.awl.awe, var4, var70));
            }

            var60 += var79.awn.size();
         } else {
            var58.put(var75.amn);
            Mn.a(var56, var57++, 1, 1, var60++);
            Mn.f var78 = var75.awl;
            var71.set(var78.awa, var78.awb, var78.awc, var78.awd);
            Integer var83 = (Integer)var68.get(var71);
            if (var83 == null) {
               var83 = var68.size();
               Vector4i var87 = new Vector4i(var71);
               var68.put(var87, var83);
               var5.add(var87);
            }

            Mn.a(var61, var78, var83, this.a(var75.awl.awe, var4, var70));
         }
      }

      this.avo.release();
      ((Buffer)var58).clear();
      ((Buffer)var61).clear();
      FloatBuffer var74 = null;
      if (!var4.isEmpty()) {
         var74 = this.createFloatBuffer(var4.size() * 4);
         byte var76 = 0;

         for (Vector4f var85 : var4) {
            var85.get(var76, var74);
            var76 += 4;
         }
      }

      IntBuffer var77 = null;
      if (!var5.isEmpty()) {
         var77 = this.createIntBuffer(var5.size() * 4);
         byte var81 = 0;

         for (Vector4i var89 : var5) {
            var89.get(var81, var77);
            var81 += 4;
         }
      }

      Mm var82 = new Mm(var6, var7, var8, var55, var77, var74, var58, var61, this.avo, var66, var72);
      this.avq.add(var82);
   }

   public int a(float[] var1, List<Vector4f> var2, Map<Vector4f, Integer> var3) {
      Vector4f var4 = new Vector4f(var1[0], var1[1], var1[4], var1[5]);
      Integer var5 = (Integer)var3.get(var4);
      if (var5 == null) {
         var5 = var3.size();
         var3.put(var4, var5);
         var2.add(var4);
      }

      return var5;
   }

   private List<Mq> a(Mj var1) {
      Mj var2 = var1;
      Stream var3 = null;

      do {
         if (var3 == null) {
            var3 = var2.ave.stream();
         } else {
            var3 = Stream.concat(var3, var2.ave.stream());
         }

         var2 = var2.avf;
      } while (var2 != null);

      return var3.collect(Collectors.toList());
   }

   private ByteBuffer createByteBuffer(int var1) {
      return aJv.iJ(var1);
   }

   private FloatBuffer createFloatBuffer(int var1) {
      return aJv.iJ(var1 * 4).asFloatBuffer();
   }

   private IntBuffer createIntBuffer(int var1) {
      return aJv.iJ(var1 * 4).asIntBuffer();
   }

   public void free() {
      this.avn.free();
   }
}
