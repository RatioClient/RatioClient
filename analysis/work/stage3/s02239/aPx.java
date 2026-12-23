package net.badlion.a;
import mc.*;

import java.io.DataOutput;
import java.util.Set;

public class aPx implements VN {
   private final dn cVD;

   public aPx(dn var1) {
      this.cVD = var1;
   }

   @Override
   public boolean ej(String var1) {
      return this.cVD.c(var1);
   }

   @Override
   public byte getByte(String var1) {
      return this.cVD.d(var1);
   }

   @Override
   public double getDouble(String var1) {
      return this.cVD.i(var1);
   }

   @Override
   public String getString(String var1) {
      return this.cVD.j(var1);
   }

   @Override
   public byte[] getByteArray(String var1) {
      return this.cVD.k(var1);
   }

   @Override
   public short getShort(String var1) {
      return this.cVD.e(var1);
   }

   @Override
   public int ek(String var1) {
      return this.cVD.f(var1);
   }

   @Override
   public long getLong(String var1) {
      return this.cVD.g(var1);
   }

   @Override
   public int[] el(String var1) {
      return new int[0];
   }

   @Override
   public VO n(String var1, int var2) {
      return new aPy(this.cVD.c(var1, var2));
   }

   @Override
   public VO em(String var1) {
      return this.cVD.b(var1) != 9 ? null : new aPy((du)this.cVD.a(var1));
   }

   @Override
   public Object get(String var1) {
      return this.cVD.a(var1);
   }

   @Override
   public VN en(String var1) {
      return new aPx(this.cVD.m(var1));
   }

   @Override
   public void setString(String var1, String var2) {
      this.cVD.a(var1, var2);
   }

   @Override
   public void setByteArray(String var1, byte[] var2) {
      this.cVD.a(var1, var2);
   }

   @Override
   public void setShort(String var1, short var2) {
      this.cVD.a(var1, var2);
   }

   @Override
   public void o(String var1, int var2) {
      this.cVD.a(var1, var2);
   }

   @Override
   public void b(String var1, int[] var2) {
   }

   @Override
   public void a(String var1, VN var2) {
      this.cVD.a(var1, ((aPx)var2).cVD);
   }

   @Override
   public void a(String var1, VO var2) {
      this.cVD.a(var1, ((aPy)var2).bJq());
   }

   @Override
   public void eo(String var1) {
      this.cVD.o(var1);
   }

   @Override
   public Set<String> ady() {
      return this.cVD.c();
   }

   @Override
   public void a(String var1, DataOutput var2) {
      dn.a(var1, this.cVD, var2);
   }

   public dn bJp() {
      return this.cVD;
   }

   @Override
   public boolean m(String var1, int var2) {
      return this.cVD.b(var1, var2);
   }

   @Override
   public String toString() {
      return this.cVD.toString();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof aPx && ((aPx)var1).cVD.equals(this.cVD);
   }

   @Override
   public int hashCode() {
      return this.cVD.hashCode();
   }

   @Override
   public VN adz() {
      return new aPx((dn)this.cVD.b());
   }
}
