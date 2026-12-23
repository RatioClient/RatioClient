package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.commons.lang3.SystemUtils;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class Md {
   private final List<Vector3i>[] aun = new List[LZ.VALUES.length];
   private final LT[] auo = new LT[LZ.VALUES.length];

   public Md() {
      boolean var1 = SystemUtils.IS_OS_WINDOWS && GL11.glGetString(7937).toLowerCase(Locale.ROOT).contains("nvidia");
      int var2 = 0;

      for (int var3 = this.aun.length; var2 < var3; var2++) {
         this.aun[var2] = new ArrayList<>();
         this.auo[var2] = new LT(LZ.VALUES[var2], var1);
      }
   }

   public List<Vector3i> a(LZ var1) {
      return this.aun[var1.ordinal()];
   }

   public LT b(LZ var1) {
      return this.auo[var1.ordinal()];
   }

   public void clearAll() {
      int var1 = 0;

      for (int var2 = this.aun.length; var1 < var2; var1++) {
         if (!this.aun[var1].isEmpty()) {
            this.aun[var1].clear();
            this.auo[var1].clear();
         }
      }
   }
}
