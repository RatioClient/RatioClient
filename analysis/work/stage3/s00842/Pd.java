package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;

public class Pd {
   private final OV aFc;
   private final int Wf;
   private final Matrix4f aFd = new Matrix4f();
   private final Matrix4f aFe = new Matrix4f();
   private final Matrix4f aFf = new Matrix4f();
   private OZ aFg;
   private float aFh;
   private float aFi;

   public Pd(OV var1, int var2, int var3, int var4) {
      this.aFc = var1;
      this.Wf = var3;
      this.aFg = new OZ(var2, var3, var4, var4);
   }

   public void Su() {
      this.aFg.Sb();
   }

   public void Sv() {
      this.aFg.Sc();
   }

   public void H(int var1, int var2, int var3) {
      this.aFg.cleanUp();
      this.aFg = new OZ(var1, var2, var3, var3);
   }

   public void Sn() {
      Matrix4f var1 = db.jx.RO();
      Pb var2 = new Pb(var1);
      Vector3f var3 = db.jx.RQ();
      axb var4 = db.getInstance().getWrapper().getActiveModProfile().getShaders();
      double var5 = var4.bkR();
      float var7 = 16.0F * (float)var5;
      float var8 = var2.bQ(var7);
      Pc var9 = new Pc(var3, var2, this.aFh * var8, this.aFi * var8);
      this.aFd.set(var9.Ss());
      this.aFe.set(var9.St());
      var9.Ss().mul(var9.St(), this.aFf);
   }

   public void J(float var1, float var2) {
      this.aFh = var1;
      this.aFi = var2;
   }

   private void Sw() {
      this.aFd.mul(this.aFe, this.aFf);
   }

   public int getLayer() {
      return this.Wf;
   }

   public Matrix4f Sx() {
      return this.aFd;
   }

   public Matrix4f Sy() {
      return this.aFe;
   }

   public Matrix4f Sz() {
      return this.aFf;
   }

   public FloatBuffer SA() {
      FloatBuffer var1 = BufferUtils.createFloatBuffer(16);
      this.aFd.get(var1);
      ((Buffer)var1).rewind();
      return var1;
   }

   public FloatBuffer SB() {
      FloatBuffer var1 = BufferUtils.createFloatBuffer(16);
      this.aFe.get(var1);
      ((Buffer)var1).rewind();
      return var1;
   }

   public void b(FloatBuffer var1) {
      this.aFf.get(var1);
      ((Buffer)var1).position(var1.position() + 16);
   }
}
