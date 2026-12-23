package net.badlion.a;
import mc.*;

import org.joml.Vector3dc;

public interface Wf {
   int aLE = 655360;

   void RH();

   Vector3dc afe();

   void a(int var1, Wf.a var2);

   Wf A(double var1, double var3, double var5);

   Wf b(double var1, double var3);

   Wf di(int var1);

   Wf u(float var1, float var2, float var3);

   Wf B(float var1, float var2, float var3, float var4);

   default Wf dj(int var1) {
      float var2 = (var1 >> 16 & 0xFF) / 255.0F;
      float var3 = (var1 >> 8 & 0xFF) / 255.0F;
      float var4 = (var1 & 0xFF) / 255.0F;
      float var5 = (var1 >> 24 & 0xFF) / 255.0F;
      return this.B(var2, var3, var4, var5);
   }

   Wf p(int var1, int var2, int var3, int var4);

   Wf dk(int var1);

   void endVertex();

   public static enum a {
      POSITION,
      POSITION_TEX,
      POSITION_TEX_COLOR,
      POSITION_COLOR,
      POSITION_COLOR_FOG,
      POSITION_COLOR_LIGHTMAP,
      POSITION_TEX_COLOR_LIGHTMAP,
      ENTITY;
   }
}
