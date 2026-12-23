package net.badlion.a;
import mc.*;

import org.joml.Vector2i;
import org.joml.Vector3i;

public enum aAC {
   UP(new Vector3i(1, 0, 0), new Vector3i(0, 0, -1), new Vector3i(0, -1, 0)),
   DOWN(new Vector3i(1, 0, 0), new Vector3i(0, 0, -1), new Vector3i(0, 1, 0)),
   NORTH(new Vector3i(1, 0, 0), new Vector3i(0, 1, 0), new Vector3i(0, 0, -1)),
   SOUTH(new Vector3i(-1, 0, 0), new Vector3i(0, 1, 0), new Vector3i(0, 0, 1)),
   WEST(new Vector3i(0, 0, -1), new Vector3i(0, 1, 0), new Vector3i(-1, 0, 0)),
   EAST(new Vector3i(0, 0, 1), new Vector3i(0, 1, 0), new Vector3i(1, 0, 0));

   public static final aAC[] SKIN_FACE_TYPES = values();
   private final Vector3i dirX;
   private final Vector3i dirY;
   private final Vector3i normal;

   private aAC(Vector3i var3, Vector3i var4, Vector3i var5) {
      this.dirX = var3;
      this.dirY = var4;
      this.normal = var5;
   }

   public Vector3i getDirX() {
      return this.dirX;
   }

   public Vector3i getDirY() {
      return this.dirY;
   }

   public Vector3i getNormal() {
      return this.normal;
   }

   public aAC getRelativeFace(aAB var1) {
      Vector3i var2 = this.dirX.mul(var1.getVector().x, new Vector3i());
      Vector3i var3 = this.dirY.mul(var1.getVector().y, new Vector3i());
      Vector3i var4 = var2.add(var3);
      return byNormal(var4);
   }

   public aAC getOpposite() {
      return byNormal(this.normal.negate(new Vector3i()));
   }

   public Vector3i toWorldCoordinates(Vector2i var1, Vector3i var2) {
      Vector3i var3 = this.dirX.mul(var1.x, new Vector3i()).add(this.dirY.mul(var1.y, new Vector3i()));
      switch (this) {
         case UP:
         default:
            return var3.add(0, 0, var2.z - 1);
         case DOWN:
            return var3.add(0, var2.y - 1, var2.z - 1);
         case NORTH:
            return var3;
         case SOUTH:
            return var3.add(var2.x - 1, 0, var2.z - 1);
         case WEST:
            return var3.add(0, 0, var2.z - 1);
         case EAST:
            return var3.add(var2.x - 1, 0, 0);
      }
   }

   public Vector2i fromWorldCoordinates(Vector3i var1, Vector3i var2) {
      int var3 = this.getResolution(this.dirX, var1);
      int var4 = this.getResolution(this.dirY, var1);
      Vector2i var5 = new Vector2i(var3, var4);
      switch (this) {
         case UP:
         default:
            return var5.add(0, var2.z - 1);
         case DOWN:
            return var5.add(0, var2.z - 1);
         case NORTH:
            return var5;
         case SOUTH:
            return var5.add(var2.x - 1, 0);
         case WEST:
            return var5.add(var2.z - 1, 0);
         case EAST:
            return var5;
      }
   }

   private int getResolution(Vector3i var1, Vector3i var2) {
      Vector3i var3 = var2.mul(var1, new Vector3i());
      return var3.x + var3.y + var3.z;
   }

   public static aAC byNormal(Vector3i var0) {
      for (aAC var4 : SKIN_FACE_TYPES) {
         if (var4.normal.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Invalid normal for face type: " + var0);
   }
}
