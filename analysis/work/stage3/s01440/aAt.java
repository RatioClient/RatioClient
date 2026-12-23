package net.badlion.a;
import mc.*;

import org.joml.Vector2i;
import org.joml.Vector3i;

public class aAt {
   private final aAw cqt;
   private final aAC cqu;
   private final Vector2i cqv;
   private final int sizeX;
   private final int sizeY;
   private final aAx[][] cqw;

   public aAt(aAw var1, aAC var2, Vector2i var3, int var4, int var5) {
      this.cqt = var1;
      this.cqu = var2;
      this.cqv = var3;
      this.sizeX = var4;
      this.sizeY = var5;
      this.cqw = new aAx[var4][var5];

      for (int var6 = 0; var6 < var4; var6++) {
         for (int var7 = 0; var7 < var5; var7++) {
            this.cqw[var6][var7] = new aAx(this, new Vector2i(var6, var7));
         }
      }
   }

   public void a(aAz var1, aAH var2, Vector3i var3, aBo var4) {
      for (aAx[] var8 : this.cqw) {
         for (aAx var12 : var8) {
            var12.a(var1, var2, var3, var4);
         }
      }
   }

   public aAC bph() {
      return this.cqu;
   }

   public aAw bpi() {
      return this.cqt;
   }

   public aAx b(Vector2i var1) {
      return this.cqw[var1.x][var1.y];
   }

   public Vector2i bpj() {
      return this.cqv;
   }

   public int getSizeX() {
      return this.sizeX;
   }

   public int getSizeY() {
      return this.sizeY;
   }
}
