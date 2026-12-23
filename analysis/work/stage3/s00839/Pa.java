package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class Pa {
   private final List<Pd> aEO = new ArrayList<>();
   private final int aEP;
   private final FloatBuffer aEQ;
   private Vector3f aER = new Vector3f();
   private boolean Sb = false;
   private int aES;

   public Pa(OV var1, int var2, int var3, double var4) {
      this.aEP = var2;
      this.aES = this.aE(var3, var3);

      for (int var6 = 0; var6 < var2; var6++) {
         this.aEO.add(new Pd(var1, this.aES, var6, var3));
      }

      this.aEQ = BufferUtils.createFloatBuffer(16 * var2);
      this.m(var4);
   }

   private int aE(int var1, int var2) {
      int var3 = GL11.glGenTextures();
      GL11.glBindTexture(35866, var3);
      GL11.glTexParameteri(35866, 10240, 9729);
      GL11.glTexParameteri(35866, 10241, 9729);
      GL11.glTexParameteri(35866, 10242, 33069);
      GL11.glTexParameteri(35866, 10243, 33069);
      FloatBuffer var4 = BufferUtils.createFloatBuffer(4);
      ((Buffer)var4.put(1.0F).put(1.0F).put(1.0F).put(1.0F)).flip();
      db.jh.a(35866, 4100, var4);
      GL12.glTexImage3D(35866, 0, 33190, var1, var2, this.aEP, 0, 6402, 5121, (ByteBuffer)null);
      GL11.glBindTexture(35866, 0);
      return var3;
   }

   public void Sd() {
      Vector3f var1 = db.jx.RQ();
      Vector3f var2 = net.badlion.clientcommon.util.bi.N(0.0F, 0.0F, 0.0F);
      this.aER = var2.sub(var1).normalize();
      ((Buffer)this.aEQ).clear();

      for (Pd var4 : this.aEO) {
         var4.Sn();
         var4.b(this.aEQ);
      }

      ((Buffer)this.aEQ).rewind();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      this.Sb = true;
   }

   public void Se() {
      net.badlion.clientcommon.util.aF.glPopMatrix();
      this.Sb = false;
   }

   public void cq(int var1) {
      GL11.glDeleteTextures(this.aES);
      this.aES = this.aE(var1, var1);
      int var2 = 0;

      for (Pd var4 : this.aEO) {
         var4.H(this.aES, var2, var1);
         var2++;
      }
   }

   public void m(double var1) {
      float[] var3 = new float[]{0.0F, 0.1F, 0.3F, 1.0F};
      int var4 = 0;

      for (Pd var6 : this.aEO) {
         var6.J(var3[var4], var3[var4 + 1]);
         var4++;
      }
   }

   public FloatBuffer Sf() {
      return this.aEQ;
   }

   public int Sg() {
      return this.aEP;
   }

   public List<Pd> Sh() {
      return this.aEO;
   }

   public FloatBuffer Si() {
      return this.aEO.get(this.aEO.size() - 1).SA();
   }

   public FloatBuffer Sj() {
      return this.aEO.get(this.aEO.size() - 1).SB();
   }

   public Vector3f Sk() {
      return this.aER;
   }

   public int Sl() {
      return this.aES;
   }

   public boolean ei() {
      return this.Sb;
   }
}
