package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;

public class aED {
   private final int cxj;
   private final FloatBuffer cxS;

   public aED(List<Vector3f> var1, List<Vector2f> var2, List<Vector3f> var3, List<aEB> var4) {
      this.cxj = var4.size() * 3;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4.size() * 3 * 8);
      int var6 = 0;

      for (int var7 = var4.size(); var6 < var7; var6++) {
         aEB var8 = (aEB)var4.get(var6);
         int[] var9 = var8.bvV();
         int[] var10 = var8.bvW();
         int[] var11 = var8.bvX();

         for (int var12 = 0; var12 < 3; var12++) {
            Vector3f var13 = (Vector3f)var1.get(var9[var12] - 1);
            var5.put(var13.x);
            var5.put(var13.y);
            var5.put(var13.z);
            Vector2f var14 = (Vector2f)var2.get(var10[var12] - 1);
            var5.put(var14.x);
            var5.put(var14.y);
            Vector3f var15 = (Vector3f)var3.get(var11[var12] - 1);
            var5.put(var15.x);
            var5.put(var15.y);
            var5.put(var15.z);
         }
      }

      ((Buffer)var5).flip();
      this.cxS = var5;
   }

   public FloatBuffer bvY() {
      return this.cxS;
   }

   public int bvZ() {
      return this.cxj;
   }

   public aKu<Vector3f> bvp() {
      return new aEE(this, this.cxj, 8, 0, this.cxS);
   }

   public aKu<Vector2f> bwa() {
      return new aEF(this, this.cxj, 8, 3, this.cxS);
   }

   public aKu<Vector3f> bvr() {
      return new aEG(this, this.cxj, 8, 5, this.cxS);
   }
}
