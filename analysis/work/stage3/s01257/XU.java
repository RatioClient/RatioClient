package net.badlion.a;
import mc.*;

public enum XU {
   WHITE(0, "white", Yf.aQa, 15790320, 16777215),
   ORANGE(1, "orange", Yf.aQh, 15435844, 16738335),
   MAGENTA(2, "magenta", Yf.aQi, 12801229, 16711935),
   LIGHT_BLUE(3, "light_blue", Yf.aQj, 6719955, 10141901),
   YELLOW(4, "yellow", Yf.aQk, 14602026, 16776960),
   LIME(5, "lime", Yf.aQl, 4312372, 12582656),
   PINK(6, "pink", Yf.aQm, 14188952, 16738740),
   GRAY(7, "gray", Yf.aQn, 4408131, 8421504),
   LIGHT_GRAY(8, "light_gray", Yf.aQo, 11250603, 13882323),
   CYAN(9, "cyan", Yf.aQp, 2651799, 65535),
   PURPLE(10, "purple", Yf.aQq, 8073150, 10494192),
   BLUE(11, "blue", Yf.aQr, 2437522, 255),
   BROWN(12, "brown", Yf.aQs, 5320730, 9127187),
   GREEN(13, "green", Yf.aQt, 3887386, 65280),
   RED(14, "red", Yf.aQu, 11743532, 16711680),
   BLACK(15, "black", Yf.aQv, 1973019, 0);

   private final int id;
   private final String name;
   private final Yf color;
   private final int textColor;
   private final int fireworkColor;
   private final aCN modColor;
   private static final XU[] VALUES = values();

   private XU(int var3, String var4, Yf var5, int var6, int var7) {
      this.id = var3;
      this.name = var4;
      this.color = var5;
      this.textColor = var7;
      this.fireworkColor = var6;
      this.modColor = new aCN(var5.aRc);
   }

   public int id() {
      return this.id;
   }

   public String getName() {
      return this.name;
   }

   public Yf color() {
      return this.color;
   }

   public int textColor() {
      return this.textColor;
   }

   public int fireworkColor() {
      return this.fireworkColor;
   }

   public aCN modColor() {
      return this.modColor;
   }

   public static XU fromMc(Enum<?> var0) {
      return var0 == null ? null : VALUES[var0.ordinal()];
   }

   @Override
   public String toString() {
      return this.name;
   }
}
