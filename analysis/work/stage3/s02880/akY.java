package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.joml.Vector2i;
import org.joml.Vector3i;

public enum akY {
   F1(1, new Vector3i(-65, 70, -3), new Vector3i(-19, 90, 45), 46, 48, new Vector2i(-65, -3), null, 480, 480),
   F2(2, new Vector3i(-34, 54, -35), new Vector3i(18, 100, 15), 52, 50, new Vector2i(-34, -35), null, 499, 480),
   F3(3, new Vector3i(-33, 64, -34), new Vector3i(35, 118, 37), 68, 73, new Vector2i(-33, -34), null, 480, 501),
   F4(4, new Vector3i(-37, 53, -37), new Vector3i(47, 114, 47), 84, 84, new Vector2i(-33, -34), null, 480, 480),
   F5(5, new Vector3i(-35, 53, -5), new Vector3i(45, 112, 82), 80, 80, new Vector2i(-35, 2), null, 480, 480),
   F6(6, new Vector3i(-31, 51, -5), new Vector3i(13, 110, 135), 44, 99, new Vector2i(-31, -5), null, 388, 854),
   F7_0(7, new Vector3i(14, 161, 115), new Vector3i(42, 189, 153), 28, 38, new Vector2i(14, 115), null, 480, 480),
   F7_1(7, new Vector3i(33, 213, 11), new Vector3i(113, 255, 86), 100, 75, new Vector2i(33, 11), null, 505, 480),
   F7_2(7, new Vector3i(19, 160, -1), new Vector3i(127, 212, 107), 108, 108, new Vector2i(19, -1), null, 480, 480),
   F7_3(7, new Vector3i(-3, 103, 29), new Vector3i(111, 159, 143), 114, 114, new Vector2i(-3, 29), 64.0, 480, 480),
   F7_4(7, new Vector3i(-3, 54, 19), new Vector3i(111, 102, 133), 114, 94, new Vector2i(-3, 19), null, 480, 480),
   F7_5(7, new Vector3i(-5, 0, -5), new Vector3i(131, 53, 142), 136, 147, new Vector2i(-5, -5), null, 480, 523);

   public final int dungeonFloor;
   public final Vector3i topLeftBound;
   public final Vector3i bottomRightBound;
   public final int widthInWorld;
   public final int heightInWorld;
   public final Vector2i topLeft;
   public final Double renderSize;
   private final int imgWidth;
   private final int imgHeight;
   private final WJ image;

   private akY(int var3, Vector3i var4, Vector3i var5, int var6, int var7, Vector2i var8, Double var9, int var10, int var11) {
      this.dungeonFloor = var3;
      this.topLeftBound = var4;
      this.bottomRightBound = var5;
      this.widthInWorld = var6;
      this.heightInWorld = var7;
      this.topLeft = var8;
      this.renderSize = var9;
      this.imgWidth = var10;
      this.imgHeight = var11;
      this.image = db.jd.n("skyblockaddons", "dungeon/boss_minimap/" + this.name().toLowerCase(Locale.ROOT) + ".png");
   }

   public WJ getImage() {
      return this.image;
   }

   public int getTextureWidth() {
      return this.imgWidth;
   }

   public int getTextureHeight() {
      return this.imgHeight;
   }
}
