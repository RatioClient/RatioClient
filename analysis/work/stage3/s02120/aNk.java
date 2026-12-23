package net.badlion.a;
import mc.*;

import java.util.List;
import org.jetbrains.annotations.Nullable;

public class aNk {
   public static final aMo<aNk> cNx = new aNl();
   public final aNk.b cSL;
   public final WJ cSM;
   @Nullable
   public final aNk.a cSN;

   public aNk(aNk.b var1, WJ var2, @Nullable aNk.a var3) {
      this.cSL = var1;
      this.cSM = var2;
      this.cSN = var3;
   }

   public static class a {
      public final String type;
      public final String cSO;
      public final List<Integer> cSP;
      public final String cSQ;
      public final String cSR;

      public a(String var1, String var2, List<Integer> var3, String var4, String var5) {
         this.type = var1;
         this.cSO = var2;
         this.cSP = var3;
         this.cSQ = var4;
         this.cSR = var5;
      }
   }

   public static enum b {
      SHADER_RESOURCE,
      MC_RESOURCE,
      RAW;
   }
}
