package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import org.joml.Vector3i;

public class aAI {
   private static final net.badlion.clientcommon.util.aJ cqX = new net.badlion.clientcommon.util.aJ();
   private Collection<aAF> cqY = new ArrayList<>();
   private net.badlion.clientcommon.manager.buffer.e asw;

   public void a(net.badlion.clientcommon.manager.buffer.c var1) {
      if (this.asw == null) {
         this.bpC();
         if (cqX.getByteBuffer().position() == 0) {
            return;
         }

         cqX.flip();
         this.asw = var1.b(cqX.getByteBuffer());
         cqX.clear();
      }
   }

   public net.badlion.clientcommon.manager.buffer.e bpz() {
      return this.asw;
   }

   public void bpA() {
      this.asw = null;
   }

   protected Collection<aAF> bpB() {
      return this.cqY;
   }

   protected void a(aAF var1) {
      this.cqY.add(var1);
   }

   private void bpC() {
      for (aAF var2 : this.cqY) {
         for (aAC var6 : aAC.SKIN_FACE_TYPES) {
            if (var2.d(var6)) {
               this.a(var2, var6);
            }
         }
      }
   }

   private void a(aAF var1, aAC var2) {
      Vector3i var3 = var2.getNormal();
      switch (var2) {
         case UP:
            this.f(var1.x, var1.y, var1.z, var1.cqV, var3.x, var3.y, var3.z);
            break;
         case DOWN:
            this.e(var1.x, var1.y, var1.z, var1.cqV, var3.x, var3.y, var3.z);
            break;
         case NORTH:
            this.d(var1.x, var1.y, var1.z, var1.cqV, var3.x, var3.y, var3.z);
            break;
         case SOUTH:
            this.c(var1.x, var1.y, var1.z, var1.cqV, var3.x, var3.y, var3.z);
            break;
         case WEST:
            this.a(var1.x, var1.y, var1.z, var1.cqV, var3.x, var3.y, var3.z);
            break;
         case EAST:
            this.b(var1.x, var1.y, var1.z, var1.cqV, var3.x, var3.y, var3.z);
      }
   }

   private void a(float var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.F(var1, var2 + 1.0F, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2 + 1.0F, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
   }

   private void b(float var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.F(var1 + 1.0F, var2, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2 + 1.0F, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2 + 1.0F, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
   }

   private void c(float var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.F(var1, var2 + 1.0F, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2 + 1.0F, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
   }

   private void d(float var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.F(var1 + 1.0F, var2 + 1.0F, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2 + 1.0F, var3).hC(var4).normal(var5, var6, var7);
   }

   private void e(float var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.F(var1 + 1.0F, var2 + 1.0F, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2 + 1.0F, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2 + 1.0F, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2 + 1.0F, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
   }

   private void f(float var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.F(var1, var2, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
      this.F(var1, var2, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2, var3).hC(var4).normal(var5, var6, var7);
      this.F(var1 + 1.0F, var2, var3 + 1.0F).hC(var4).normal(var5, var6, var7);
   }

   private aAI F(float var1, float var2, float var3) {
      cqX.ec(var1);
      cqX.ec(var2);
      cqX.ec(var3);
      return this;
   }

   private aAI hC(int var1) {
      cqX.putInt(net.badlion.clientcommon.util.V.aligned(var1));
      return this;
   }

   private void normal(float var1, float var2, float var3) {
      int var4 = (byte)(var1 * 127.0F) & 255;
      int var5 = (byte)(var2 * 127.0F) & 255;
      int var6 = (byte)(var3 * 127.0F) & 255;
      int var7 = var4 << 24 | var5 << 16 | var6 << 8;
      cqX.putInt(net.badlion.clientcommon.util.V.aligned(var7));
   }
}
