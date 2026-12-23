package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL20;

public class Mg implements LU {
   private Vector3i auT;
   private Vector3i auU;
   private final List<Vector3i> auV = new ArrayList<>();
   public Map<Vector3i, Mf> auW = new HashMap<>();

   @Override
   public void a(Vector3i var1, Vector3i var2) {
      if (this.auT == null || this.auU == null || !this.auT.equals(var1) || !this.auU.equals(var2)) {
         this.auT = var1;
         this.auU = var2;
         ArrayList var3 = new ArrayList();

         for (Vector3i var5 : this.auV) {
            if (this.auT.x > var5.x || this.auU.x < var5.x || this.auT.z > var5.z || this.auU.z < var5.z) {
               var3.add(var5);
            }
         }

         for (Vector3i var7 : var3) {
            this.a(new Vector3i(var7.x << 4, var7.y << 4, var7.z << 4), -1);
         }
      }
   }

   @Override
   public void MT() {
      for (Mf var2 : this.auW.values()) {
         var2.delete();
      }

      this.auV.clear();
      this.auW.clear();
   }

   @Override
   public void a(ByteBuffer var1, Vector3i var2, int var3, int[] var4) {
      if (var1.limit() != 0) {
         int var5 = var2.x;
         int var6 = var2.y;
         int var7 = var2.z;
         byte var8 = 28;
         int var9 = var1.limit() / var8;
         Vector3i var10 = net.badlion.clientcommon.util.bi.bBR();
         Vector3i var11 = Mf.a(var2.x, var2.y, var2.z, LW.atU, var10);
         int var12 = var2.x - var11.x * 16 * LW.atU;
         int var13 = var2.y - var11.y * 16 * LW.atU;
         int var14 = var2.z - var11.z * 16 * LW.atU;
         ByteOrder var15 = var1.order();
         var1.order(ByteOrder.LITTLE_ENDIAN);

         for (int var16 = 0; var16 < var9; var16++) {
            int var17 = var16 * var8;
            float var18 = var1.getFloat(var17);
            float var19 = var1.getFloat(var17 + 4);
            float var20 = var1.getFloat(var17 + 8);
            var1.putFloat(var17, var18 + var12);
            var1.putFloat(var17 + 4, var19 + var13);
            var1.putFloat(var17 + 8, var20 + var14);
         }

         var1.order(var15);
         Vector3i var21 = Mf.a(var5, var6, var7, LW.atU, var10);
         Mf var23 = this.auW.get(var21);
         if (var23 == null) {
            Vector3i var22;
            this.auW.put(var22 = new Vector3i(var21), var23 = new Mf(var22));
            var23.init();
         }

         net.badlion.clientcommon.manager.buffer.a var24 = var23.Ny();
         int var25 = var23.z(var5, var6, var7);
         var23.a(var4, var5, var6, var7);
         if (var25 == -1) {
            net.badlion.clientcommon.manager.buffer.e var26 = var24.b(var1);
            var23.a(var5, var6, var7, var26);
            this.auV.add(new Vector3i(var5 >> 4, var6 >> 4, var7 >> 4));
         } else {
            var24.b(var25, var1);
         }

         var23.v(var5, var6, var7);
      }
   }

   @Override
   public void a(Vector3i var1, int var2) {
      Vector3i var3 = net.badlion.clientcommon.util.bi.bBR();
      this.auV.remove(var3.set(var1.x >> 4, var1.y >> 4, var1.z >> 4));
      Vector3i var4 = Mf.a(var1.x, var1.y, var1.z, LW.atU, var3);
      Mf var5 = this.auW.get(var4);
      if (var5 != null) {
         var5.w(var1.x, var1.y, var1.z);
         if (var5.Nv()) {
            this.auW.remove(var4);
         }
      }
   }

   @Override
   public void a(List<Vector3i> var1, int var2, double var3, double var5, double var7) {
      if (var1 == null) {
         throw new RuntimeException("Chunks list can not be null");
      } else {
         HashSet var9 = new HashSet();
         HashMap var10 = new HashMap();
         Vector3i var11 = net.badlion.clientcommon.util.bi.bBR();

         for (Vector3i var13 : var1) {
            if (var13 == null) {
               throw new RuntimeException("Null chunks are sanitized upstream chunks should not be null");
            }

            Mf.a(var13.x, var13.y, var13.z, LW.atU, var11);
            Object var14 = (List)var10.get(var11);
            if (var14 == null) {
               var14 = new ArrayList();
               var10.put(net.badlion.clientcommon.util.bi.b(var11), var14);
            }

            var14.add(var13);
            Mf var15 = this.auW.get(var11);
            if (var15 != null) {
               if (var9.add(var15)) {
                  var15.Nw();
               }

               var15.a(var13);
            }
         }

         Object[] var21 = var9.toArray();
         LW var22 = (LW)db.jq.Ni();
         int var23 = var22.getShaderProgram().dq("renderView");

         for (Object var18 : var21) {
            Mf var19 = (Mf)var18;
            Vector3i var20 = var19.Nz();
            GL20.glUniform3f(var23, (float)(var3 - var20.x * 16 * LW.atU), (float)(var5 - var20.y * 16 * LW.atU), (float)(var7 - var20.z * 16 * LW.atU));
            var19.x((List<Vector3i>)var10.get(var20));
         }
      }
   }

   public int NA() {
      return this.auV.size();
   }
}
