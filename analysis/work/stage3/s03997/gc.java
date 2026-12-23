package net.badlion.a;
import mc.*;

public enum gc {
   MODE_1(WY.WHITE + "[" + WY.GOLD + "K" + WY.WHITE + "] V", new gd()),
   MODE_2(WY.GOLD + "K" + WY.WHITE + ": V", new ge()),
   MODE_3(WY.GOLD + "K" + WY.WHITE + " > V", new gf()),
   MODE_4(WY.WHITE + "(" + WY.GOLD + "K" + WY.WHITE + ") V", new gg()),
   MODE_5(WY.GOLD + "K" + WY.WHITE + " - V", new gh()),
   MODE_6(WY.WHITE + "<" + WY.GOLD + "K" + WY.WHITE + "> V", new gi());

   private final String exampleString;
   private final gc.b consumer;

   private gc(String var3, gc.b var4) {
      this.exampleString = var3;
      this.consumer = var4;
   }

   public String getExampleString() {
      return this.exampleString;
   }

   public String formatString(String var1, String var2) {
      return this.consumer.getText(var1, var2);
   }

   public int render(String var1, String var2, eh var3, gc.a var4) {
      return this.consumer.render(var3.jP().getValue() ? var1 : null, var2, var3, var4);
   }

   public interface a {
      int a(String var1, int var2, aCN var3);
   }

   public interface b {
      int render(String var1, String var2, eh var3, gc.a var4);

      String getText(String var1, String var2);
   }
}
