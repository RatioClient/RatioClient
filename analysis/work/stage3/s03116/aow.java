package net.badlion.a;
import mc.*;

public class aow {
   private final String apiName;
   private final String ingameName;
   private final int x;
   private final int y;
   private final int z;
   private final String bEg;
   private final int bEh;
   private final int bEi;
   private final int bEj;
   private aow.a bEk = aow.a.UNKNOWN;

   public aow(String var1, String var2, int var3, int var4, int var5) {
      this.apiName = var1;
      this.ingameName = var2;
      this.x = var3;
      this.y = var4;
      this.z = var5;
      this.bEg = null;
      this.bEh = 0;
      this.bEi = 0;
      this.bEj = 0;
   }

   public aow(String var1, String var2, int var3, int var4, int var5, String var6, int var7, int var8, int var9) {
      this.apiName = var1;
      this.ingameName = var2;
      this.x = var3;
      this.y = var4;
      this.z = var5;
      this.bEg = var6;
      this.bEh = var7;
      this.bEi = var8;
      this.bEj = var9;
   }

   public void a(float var1, aCN var2) {
      if (this.bEk != aow.a.COLLECTED) {
         aCN var3 = var2.brk().dL(0.39215687F);
         net.badlion.clientcommon.util.ci.a(this.x, this.y, this.z, 1.0, 1.0, 1.0, var2, false, 3.0F, false, var1);
         net.badlion.clientcommon.util.ci.a(this.x, this.y, this.z, 1.0, 1.0, 1.0, var3, true, 1.0F, false, var1);
         if (this.bEg != null) {
            net.badlion.clientcommon.util.ci.a(this.bEh + 0.5, this.bEi + 0.5, this.bEj + 0.5, this.bEg, false, true, false, var1);
         }
      }
   }

   public String getApiName() {
      return this.apiName;
   }

   public String getIngameName() {
      return this.ingameName;
   }

   public aow.a aRt() {
      return this.bEk;
   }

   public void a(aow.a var1) {
      this.bEk = var1;
   }

   public double R(double var1, double var3, double var5) {
      return Math.pow(var1 - this.x, 2.0) + Math.pow(var3 - this.y, 2.0) + Math.pow(var5 - this.z, 2.0);
   }

   public static enum a {
      NOT_COLLECTED,
      UNKNOWN,
      COLLECTED;
   }
}
