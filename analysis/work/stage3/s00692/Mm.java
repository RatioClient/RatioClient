package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.clientcommon.util.Internals;
import org.lwjgl.opengl.GL45;

public class Mm {
   private final int avk;
   private final int avl;
   private final int avm;
   private final ByteBuffer avr;
   private final IntBuffer avs;
   private final FloatBuffer avt;
   private final FloatBuffer avu;
   private final IntBuffer avv;
   public final long avw;
   private final Mn.b avo;
   private final int[] faceVertexCount;
   private boolean auZ = false;

   public Mm(
      int var1, int var2, int var3, ByteBuffer var4, IntBuffer var5, FloatBuffer var6, FloatBuffer var7, IntBuffer var8, Mn.b var9, int[] var10, long var11
   ) {
      this.avk = var1;
      this.avl = var2;
      this.avm = var3;
      this.avr = var4;
      this.avs = var5;
      this.avt = var6;
      this.avu = var7;
      this.avv = var8;
      this.avo = var9;
      this.faceVertexCount = var10;
      this.avw = var11;
   }

   public void a(Mn var1) {
      int var2 = this.avo.k(this.avk, this.avl, this.avm, this.avu.remaining() / 12);
      GL45.glNamedBufferSubData(this.avo.avT.NU(), var2, this.avu);
      int var3 = this.avo.j(this.avk, this.avl, this.avm, this.avv.remaining() / 2);
      GL45.glNamedBufferSubData(this.avo.avS.NU(), var3, this.avv);
      if (this.avs != null) {
         long var4 = this.avo.avU.bK(this.avs.remaining() * 4);
         GL45.glNamedBufferSubData(this.avo.avU.NU(), var4, this.avs);
      }

      if (this.avt != null) {
         long var16 = this.avo.avV.bK(this.avt.remaining() * 4);
         GL45.glNamedBufferSubData(this.avo.avV.NU(), var16, this.avt);
      }

      net.badlion.clientcommon.manager.buffer.g.a var17 = this.avo.B(this.avk, this.avl, this.avm);
      if (var17 != null) {
         var1.avB.a(var17);
      }

      int var5 = var2 / 48;
      int var6 = var3 / 8;
      int var7 = 0;

      for (int var8 = this.avr.remaining() / 8; var7 < var8; var7++) {
         int var9 = var7 * 2;
         int var10 = this.avr.getInt(var9 * 4);
         int var11 = this.avr.getInt((var9 + 1) * 4);
         int var12 = var10 & -67108864;
         int var13 = var11 & -67108864;
         int var14 = (var10 & 67108863) + var5;
         int var15 = (var11 & 67108863) + var6;
         this.avr.putInt(var9 * 4, var12 | var14 & 67108863);
         this.avr.putInt((var9 + 1) * 4, var13 | var15 & 67108863);
      }

      var17 = var1.avB.c(this.avr);
      this.avo.a(this.avk, this.avl, this.avm, var17);
      this.avo.a(this.avk, this.avl, this.avm, this.faceVertexCount);
      this.avo.ie++;
   }

   public void free() {
      if (!this.auZ) {
         this.auZ = true;
         Internals.UNSAFE.freeMemory(aJv.getAddress0(this.avr));
         Internals.UNSAFE.freeMemory(aJv.getAddress0(this.avu));
         Internals.UNSAFE.freeMemory(aJv.getAddress0(this.avv));
         if (this.avs != null) {
            Internals.UNSAFE.freeMemory(aJv.getAddress0(this.avs));
         }

         if (this.avt != null) {
            Internals.UNSAFE.freeMemory(aJv.getAddress0(this.avt));
         }
      }
   }

   public boolean NI() {
      return this.avo.ie == this.avw;
   }
}
