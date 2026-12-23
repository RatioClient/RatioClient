package net.badlion.a;
import mc.*;

import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector3i;

public class aAx {
   private final aAt cqL;
   private final Vector2i cqM;

   aAx(aAt var1, Vector2i var2) {
      this.cqL = var1;
      this.cqM = var2;
   }

   public void a(aAz var1, aAH var2, Vector3i var3, aBo var4) {
      int var5 = this.b(var4);
      if (!hA(var5)) {
         boolean var6 = hB(var5);
         Vector3i var7 = this.g(var3);
         Vector2f var8 = this.c(var4);
         aAF var9 = new aAF(var7.x, var7.y, var7.z, var8.x, var8.y, var5);
         aAC var10 = this.cqL.bph();
         if (var1 == aAz.FANCY) {
            var9.c(var10);
         }

         boolean var11 = false;

         for (aAB var13 : aAB.directions()) {
            aAx var14 = this.a(var13, var3);
            aAC var15 = var10.getRelativeFace(var13);
            int var16 = var14.b(var4);
            if (var1 == aAz.FANCY && (!var6 || !hB(var16)) || var1 == aAz.FAST && hA(var16)) {
               var9.c(var15);
               var11 = true;
            }
         }

         if (var11 && this.bpu()) {
            var9.c(var10.getOpposite());
         }

         aAE var17 = var6 ? aAE.SOLID : aAE.TRANSPARENT;
         var2.a(var17, var9);
      }
   }

   private aAx a(aAB var1, Vector3i var2) {
      Vector2i var3 = this.cqM.add(var1.getVector(), new Vector2i());
      int var4 = this.cqL.getSizeX();
      int var5 = this.cqL.getSizeY();
      if (var3.x >= 0 && var3.y >= 0 && var3.x < var4 && var3.y < var5) {
         return this.cqL.b(var3);
      } else {
         aAC var6 = this.cqL.bph();
         aAC var7 = var6.getRelativeFace(var1);
         aAw var8 = this.cqL.bpi();
         aAt var9 = var8.b(var7);
         Vector3i var10 = var6.toWorldCoordinates(this.cqM, var2);
         Vector2i var11 = var7.fromWorldCoordinates(var10, var2);
         return var9.b(var11);
      }
   }

   private int b(aBo var1) {
      Vector2i var2 = this.bpv();
      return var1.bN(var2.x, var2.y);
   }

   private boolean bpu() {
      return this.cqM.x == 0 || this.cqM.y == 0 || this.cqM.x == this.cqL.getSizeX() - 1 || this.cqM.y == this.cqL.getSizeY() - 1;
   }

   private Vector3i g(Vector3i var1) {
      aAC var2 = this.cqL.bph();
      return var2.toWorldCoordinates(this.cqM, var1);
   }

   private Vector2i bpv() {
      return this.cqL.bpj().add(this.cqM, new Vector2i());
   }

   private Vector2f c(aBo var1) {
      Vector2i var2 = this.bpv();
      return new Vector2f((var2.x + 0.5F) / var1.getWidth(), (var2.y + 0.5F) / var1.getHeight());
   }

   private static boolean hA(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      return var1 <= 25;
   }

   private static boolean hB(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      return var1 == 255;
   }
}
