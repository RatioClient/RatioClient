package net.badlion.a;
import mc.*;

public class alf {
   public static void c(String var0, double var1, double var3, double var5, alf.a var7) {
      db.iW.aes();
      db.iW.y(var5, var5, 1.0);
      if (var7 == alf.a.BORDER) {
         String var8 = WY.getTextWithoutFormattingCodes(var0);
         db.minecraft.UO().c(var8, (float)(var1 / var5) - 1.0F, (float)(var3 / var5), -16777216, false);
         db.minecraft.UO().c(var8, (float)(var1 / var5) + 1.0F, (float)(var3 / var5), -16777216, false);
         db.minecraft.UO().c(var8, (float)(var1 / var5), (float)(var3 / var5) - 1.0F, -16777216, false);
         db.minecraft.UO().c(var8, (float)(var1 / var5), (float)(var3 / var5) + 1.0F, -16777216, false);
      }

      db.minecraft.UO().c(var0, (float)(var1 / var5), (float)(var3 / var5), -1, var7 == alf.a.SHADOW);
      db.iW.aet();
      db.iW.q(1.0F, 1.0F, 1.0F);
   }

   public static enum a {
      NORMAL,
      SHADOW,
      BORDER;
   }
}
