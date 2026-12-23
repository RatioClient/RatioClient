package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.BufferUtils;

public class cM extends bfd {
   ByteBuffer[] it;
   IntBuffer[] iu;
   public int[] faceVertexCount;
   private int iv;
   private int iw;

   public cM(int var1) {
      super(var1);
      int var2 = cq.values().length;
      this.it = new ByteBuffer[var2 + 1];
      this.iu = new IntBuffer[var2 + 1];
      this.faceVertexCount = new int[var2 + 1];

      for (int var3 = 0; var3 < var2; var3++) {
         ByteBuffer var4 = BufferUtils.createByteBuffer(this.a.capacity() / 6);
         this.it[var3] = var4;
         this.iu[var3] = var4.asIntBuffer();
      }

      this.it[var2] = this.a;
      this.iu[var2] = this.b;
   }

   public void c(cq var1) {
      if (eQ()) {
         int var2 = net.badlion.clientcommon.util.T.cEc.length;
         if (var1 != null) {
            var2 = net.badlion.clientcommon.util.T.f(Xe.values()[var1.ordinal()]);
         }

         this.faceVertexCount[this.iv] = this.e;
         this.a = this.it[var2];
         this.b = this.iu[var2];
         this.e = this.faceVertexCount[var2];
         this.iw = this.iv;
         this.iv = var2;
      }
   }

   @Override
   public void b(int var1) {
      boolean var2 = var1 > this.b.remaining();
      super.b(var1);
      if (var2) {
         this.it[this.iv] = this.a;
         this.iu[this.iv] = this.b;
      }
   }

   @Override
   public void e() {
      if (!eQ()) {
         super.e();
      } else {
         this.faceVertexCount[this.iv] = this.e;
         int var1 = 0;

         for (int var5 : this.faceVertexCount) {
            var1 += var5;
         }

         this.c(null);
         ((Buffer)this.b).limit(this.b.capacity());
         ((Buffer)this.b).position(this.faceVertexCount[this.faceVertexCount.length - 1] * this.g().f());
         if (this.b.capacity() < var1 * this.g().f()) {
            ByteBuffer var6 = this.a;
            this.a = BufferUtils.createByteBuffer(var1 * this.g().f() * 4);
            this.b = this.a.asIntBuffer();
            ((Buffer)var6).position(0);
            ((Buffer)var6).limit(this.faceVertexCount[this.faceVertexCount.length - 1] * this.g().f());
            this.a.put(var6);
            this.it[6] = this.a;
            this.iu[6] = this.b;
            LogManager.getLogger().warn("BLC: Increasing size of chunk culling global buffer");
         }

         for (int var7 = 0; var7 < cq.values().length; var7++) {
            IntBuffer var8 = this.iu[var7];
            ((Buffer)var8).flip();
            this.b.put(var8);
         }

         this.e = var1;
         super.e();
      }
   }

   @Override
   public void a(int var1, bmu var2) {
      if (!eQ()) {
         super.a(var1, var2);
      } else {
         for (int var3 = 0; var3 < cq.values().length + 1; var3++) {
            ((Buffer)this.it[var3]).clear();
            ((Buffer)this.iu[var3]).clear();
            this.faceVertexCount[var3] = 0;
         }

         super.a(var1, var2);
      }
   }

   public static boolean eQ() {
      return !modifiesChunkRendering();
   }
}
