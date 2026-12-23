package net.badlion.a;
import mc.*;

public class aEB {
   private final int[] cxO = new int[]{-1, -1, -1, -1};
   private final int[] cxP = new int[]{-1, -1, -1, -1};
   private final int[] cxQ = new int[]{-1, -1, -1, -1};
   private aEC cxR;

   public aEC bvS() {
      return this.cxR;
   }

   public boolean bvT() {
      return this.cxP[0] != -1;
   }

   public boolean bvU() {
      return this.cxQ[0] != -1;
   }

   public int[] bvV() {
      return this.cxO;
   }

   public int[] bvW() {
      return this.cxQ;
   }

   public int[] bvX() {
      return this.cxP;
   }

   public aEB(int[] var1) {
      this.cxO[0] = var1[0];
      this.cxO[1] = var1[1];
      this.cxO[2] = var1[2];
   }

   public aEB(int[] var1, int[] var2) {
      this.cxO[0] = var1[0];
      this.cxO[1] = var1[1];
      this.cxO[2] = var1[2];
      this.cxP[0] = var2[0];
      this.cxP[1] = var2[1];
      this.cxP[2] = var2[2];
   }

   public aEB(int[] var1, int[] var2, int[] var3, aEC var4) {
      this.cxO[0] = var1[0];
      this.cxO[1] = var1[1];
      this.cxO[2] = var1[2];
      this.cxQ[0] = var3[0];
      this.cxQ[1] = var3[1];
      this.cxQ[2] = var3[2];
      this.cxP[0] = var2[0];
      this.cxP[1] = var2[1];
      this.cxP[2] = var2[2];
      this.cxR = var4;
   }
}
