package net.badlion.a;
import mc.*;

public class Uz {
   public void a(double var1, double var3, double var5, Ux var7) {
      Uw var14 = var7.cz().t(var1, var3, var5);
      int var15 = XG.w(var14.minX);
      int var16 = XG.w(var14.maxX + 1.0);
      int var17 = XG.w(var14.minY);
      int var18 = XG.w(var14.maxY + 1.0);
      int var19 = XG.w(var14.minZ);
      int var20 = XG.w(var14.maxZ + 1.0);
      Uy var21 = new Uy(var7.cz(), var1, var3, var5);
      XH var22 = new XH();

      for (int var23 = var15; var23 < var16; var23++) {
         for (int var24 = var19; var24 < var20; var24++) {
            for (int var25 = var17 - 1; var25 < var18; var25++) {
               var22.Q(var23, var25, var24);
               var7.a(var14, var22, var21);
            }
         }
      }

      double var26 = var21.x;
      double var27 = var21.y;
      double var28 = var21.z;
      var7.m(var26, var27, var28);
      var7.b(var1 != var26, var3 != var27, var5 != var28);
   }
}
