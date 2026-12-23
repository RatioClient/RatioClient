package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.List;
import org.joml.Vector3i;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

public class Mf {
   private final Vector3i auJ;
   public net.badlion.clientcommon.manager.buffer.e[] auK;
   private Vector3i[] auL;
   public boolean[] auM;
   public boolean[] auN;
   private int[][] auO;
   private final int auP;
   private IntBuffer auQ;
   private IntBuffer auR;
   private net.badlion.clientcommon.manager.buffer.a auS;

   public Mf(Vector3i var1) {
      this(var1, LW.atU);
   }

   public Mf(Vector3i var1, int var2) {
      this.auJ = var1;
      this.auP = var2;
   }

   public void init() {
      int var1 = this.auP * this.auP * this.auP;
      this.auK = new net.badlion.clientcommon.manager.buffer.e[var1];
      this.auL = new Vector3i[var1];
      this.auM = new boolean[var1];
      this.auN = new boolean[var1];
      this.auO = new int[var1][6];
      Arrays.fill(this.auM, false);
      Arrays.fill(this.auN, true);
      if (this.auQ == null) {
         this.auQ = BufferUtils.createIntBuffer(var1 * 3);
         this.auR = BufferUtils.createIntBuffer(var1 * 3);
      }

      GL15.glBindBuffer(34962, db.iW.aeJ());
      GL30.glBindVertexArray(db.iW.aeI());
      this.auS = new net.badlion.clientcommon.manager.buffer.c("chunk-group");
   }

   public void v(int var1, int var2, int var3) {
      this.auN[this.x(var1, var2, var3)] = false;
   }

   public void w(int var1, int var2, int var3) {
      this.auN[this.x(var1, var2, var3)] = true;
   }

   public boolean Nv() {
      for (boolean var4 : this.auN) {
         if (!var4) {
            return false;
         }
      }

      this.delete();
      return true;
   }

   public void delete() {
      ((net.badlion.clientcommon.manager.buffer.c)this.auS).delete();
   }

   public void a(Vector3i var1) {
      int var2 = this.x(var1.x, var1.y, var1.z);
      this.auM[var2] = true;
   }

   public void x(List<Vector3i> var1) {
      ((Buffer)this.auQ).clear();
      ((Buffer)this.auR).clear();
      boolean var2 = false;
      UI var3 = db.minecraft.Vj();

      for (Vector3i var5 : var1) {
         int var6 = this.x(var5.x, var5.y, var5.z);
         var2 = true;
         net.badlion.clientcommon.manager.buffer.e var7 = this.auK[var6];
         if (var7 != null) {
            net.badlion.clientcommon.manager.buffer.h var8 = var7.asU;
            int var9 = var8.start;
            int var10 = var8.length;
            if (this.auO[var6] != null) {
               Vector3i var11 = this.auL[var6];
               net.badlion.clientcommon.util.T.a(var11.x, var11.y, var11.z, this.auO[var6], var3, var9 / 28, this.auQ, this.auR);
            } else {
               this.auQ.put(var9 / 28);
               this.auR.put(var10 / 28);
            }
         }
      }

      if (var2) {
         ((Buffer)this.auQ).flip();
         ((Buffer)this.auR).flip();
         ((net.badlion.clientcommon.manager.buffer.c)this.auS).bind();
         GL14.glMultiDrawArrays(7, this.auQ, this.auR);
         GL30.glBindVertexArray(db.iW.aeI());
      }
   }

   public void Nw() {
      Arrays.fill(this.auM, false);
   }

   public static Vector3i a(int var0, int var1, int var2, int var3, Vector3i var4) {
      int var5 = var0 >> 4;
      int var6 = var1 >> 4;
      int var7 = var2 >> 4;
      int var8 = (int)Math.floor((float)var5 / var3);
      int var9 = (int)Math.floor((float)var6 / var3);
      int var10 = (int)Math.floor((float)var7 / var3);
      var4.x = var8;
      var4.y = var9;
      var4.z = var10;
      return var4;
   }

   public static Vector3i i(int var0, int var1, int var2, int var3) {
      return a(var0, var1, var2, var3, new Vector3i());
   }

   public int x(int var1, int var2, int var3) {
      int var4 = var1 >> 4;
      int var5 = var2 >> 4;
      int var6 = var3 >> 4;
      return this.y(var4, var5, var6);
   }

   public int y(int var1, int var2, int var3) {
      Vector3i var4 = this.auJ;
      int var5 = this.auP;
      int var6 = var4.x * var5;
      int var7 = var4.y * var5;
      int var8 = var4.z * var5;
      return Math.abs(var1 - var6) * var5 * var5 + Math.abs(var2 - var7) * var5 + Math.abs(var3 - var8);
   }

   public void a(int[] var1, int var2, int var3, int var4) {
      this.auO[this.x(var2, var3, var4)] = var1;
   }

   public void a(int var1, int var2, int var3, net.badlion.clientcommon.manager.buffer.e var4) {
      int var5 = this.x(var1, var2, var3);
      this.auK[var5] = var4;
      this.auL[var5] = new Vector3i(var1 >> 4, var2 >> 4, var3 >> 4);
   }

   public int z(int var1, int var2, int var3) {
      net.badlion.clientcommon.manager.buffer.e var4 = this.auK[this.x(var1, var2, var3)];
      return var4 != null ? var4.id : -1;
   }

   public int Nx() {
      return -1;
   }

   public net.badlion.clientcommon.manager.buffer.a Ny() {
      return this.auS;
   }

   public Vector3i Nz() {
      return this.auJ;
   }
}
