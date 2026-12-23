package net.badlion.a;
import mc.*;


import org.joml.Vector3d;
import org.joml.Vector3i;

public class XH implements Xx {

   @Override
   public Xx dO(int var1) {
      return this.dW(var1);
   }

   @Override
   public Xx dP(int var1) {
      return this.dX(var1);
   }

   @Override
   public Xx dQ(int var1) {
      return this.dY(var1);
   }

   @Override
   public Xx N(int var1, int var2, int var3) {
      return this.Q(var1, var2, var3);
   }

   @Override
   public Xk M(int var1, int var2, int var3) {
      return this.P(var1, var2, var3);
   }
   private int x;
   private int y;
   private int z;

   public XH() {
      this.x = 0;
      this.y = 0;
      this.z = 0;
   }

   public XH(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   public XH(Xk var1) {
      this.x = var1.getX();
      this.y = var1.getY();
      this.z = var1.getZ();
   }

   @Override
   public int getX() {
      return this.x;
   }

   @Override
   public int getY() {
      return this.y;
   }

   @Override
   public int getZ() {
      return this.z;
   }

   public XH P(int var1, int var2, int var3) {
      return new XH(this.x + var1, this.y + var2, this.z + var3);
   }

   public XH Q(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      return this;
   }

   public XH dW(int var1) {
      this.x = var1;
      return this;
   }

   public XH dX(int var1) {
      this.y = var1;
      return this;
   }

   public XH dY(int var1) {
      this.z = var1;
      return this;
   }

   public Vector3d akg() {
      return new Vector3d(this.x, this.y, this.z);
   }

   public Vector3d a(Vector3d var1) {
      return var1.set(this.x, this.y, this.z);
   }

   @Override
   public Object ajl() {
      return db.minecraft.Vr().T(this.x, this.y, this.z).ajl();
   }

   @Override
   public int ajm() {
      return (this.getY() + this.getZ() * 31) * 31 + this.getX();
   }

   @Override
   public Xk a(Xe var1, int var2) {
      Vector3i var3 = var1.getVector();
      int var4 = this.x + var3.x() * var2;
      int var5 = this.y + var3.y() * var2;
      int var6 = this.z + var3.z() * var2;
      return new XH(var4, var5, var6);
   }

   public void a(int var1, int var2, int var3, Xe var4) {
      Vector3i var5 = var4.getVector();
      this.x = var1 + var5.x();
      this.y = var2 + var5.y();
      this.z = var3 + var5.z();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XH var2 = (XH)var1;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.ajm();
   }

   public static Iterable<XH> b(Xk var0, Xk var1) {
      int var2 = Math.min(var0.getX(), var1.getX());
      int var3 = Math.min(var0.getY(), var1.getY());
      int var4 = Math.min(var0.getZ(), var1.getZ());
      int var5 = Math.max(var0.getX(), var1.getX());
      int var6 = Math.max(var0.getY(), var1.getY());
      int var7 = Math.max(var0.getZ(), var1.getZ());
      return new XI(var2, var3, var4, var5, var6, var7);
   }
}
