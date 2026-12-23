package net.badlion.a;
import mc.*;

public class TQ {
   public final TQ.a aKu;
   public final String text;
   public final int aKv;
   public final int aKw;
   public final int width;
   public final int height;
   public Object aKx;

   public TQ(TQ.a var1, String var2, int var3, int var4, int var5, int var6, Object var7) {
      this.aKu = var1;
      this.text = var2;
      this.aKv = var3;
      this.aKw = var4;
      this.width = var5;
      this.height = var6;
      this.aKx = var7;
   }

   public TQ(Object var1) {
      this(TQ.a.OTHER, null, 0, 0, 0, 0, var1);
   }

   public static enum a {
      BUTTON,
      SLIDER,
      UNKNOWN_WIDGET,
      OTHER;
   }
}
