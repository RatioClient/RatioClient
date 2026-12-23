package net.badlion.clientcommon.hooks;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.aBO;
import net.badlion.a.aCN;
import net.badlion.a.aDk;
import net.badlion.a.aKu;
import net.badlion.clientcommon.util.co;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class k {
   public static co<Integer> aoR;
   public static k.a aoS;
   public static Runnable aoT;
   public static Matrix4f aoU;

   public static int KV() {
      return aoR == null ? -1 : aoR.get();
   }

   public static boolean KW() {
      if (aoT != null) {
         aoT.run();
         aoT = null;
         return true;
      } else {
         return false;
      }
   }

   @aBO
   public interface a {
      void renderAsEntity(k.b<?> var1);
   }

   public static class b<T> {
      public final aKu<T> aoV;
      public final aKu<Vector2f> aoW;
      public final aKu<Vector3f> aoX;
      public final Runnable aoY;
      public final boolean aoZ;
      public Object apa;
      public String apb;
      public UI qw;
      public aCN modColor;
      public aDk glintData;

      public b(aKu<T> var1, aKu<Vector2f> var2, aKu<Vector3f> var3, Runnable var4, boolean var5, aCN var6) {
         this.aoV = var1;
         this.aoW = var2;
         this.aoX = var3;
         this.aoY = var4;
         this.aoZ = var5;
         this.modColor = var6;
      }

      public k.b<T> a(aDk var1) {
         this.glintData = var1;
         return this;
      }
   }
}
