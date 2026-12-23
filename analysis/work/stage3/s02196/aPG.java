package net.badlion.a;
import mc.*;

public class aPG implements Wb {
   private final bct cVJ;

   public aPG(bct var1) {
      this.cVJ = var1;
   }

   @Override
   public Wb aZ(int var1, int var2) {
      this.cVJ.b(var1, var2);
      return this;
   }

   @Override
   public Wb b(float var1, float var2, float var3, int var4, int var5, int var6) {
      this.cVJ.a(var1, var2, var3, var4, var5, var6);
      return this;
   }

   @Override
   public void b(float var1, float var2, float var3, int var4, int var5, int var6, float var7) {
      this.cVJ.a(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   public Wb b(String var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      this.cVJ.a(var1, var2, var3, var4, var5, var6, var7);
      return this;
   }

   @Override
   public Wb a(String var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8, int var9) {
      return this.b(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   public void t(float var1, float var2, float var3) {
      this.cVJ.a(var1, var2, var3);
   }

   @Override
   public void cj(float var1) {
      this.cVJ.f = var1;
   }

   @Override
   public void ck(float var1) {
      this.cVJ.g = var1;
   }

   @Override
   public void cl(float var1) {
      this.cVJ.h = var1;
   }

   @Override
   public float aeW() {
      return this.cVJ.f;
   }

   @Override
   public float aeX() {
      return this.cVJ.g;
   }

   @Override
   public float aeY() {
      return this.cVJ.h;
   }

   @Override
   public void a(String var1, Wb var2) {
      this.cVJ.a(((aPG)var2).cVJ);
   }

   @Override
   public void d(float var1, boolean var2) {
      this.cVJ.a(var1);
   }

   @Override
   public boolean JV() {
      return this.cVJ.j && !this.cVJ.k;
   }

   public bct bJt() {
      return this.cVJ;
   }

   @Override
   public float aeZ() {
      return this.cVJ.c;
   }

   @Override
   public float afa() {
      return this.cVJ.d;
   }

   @Override
   public float afb() {
      return this.cVJ.e;
   }
}
