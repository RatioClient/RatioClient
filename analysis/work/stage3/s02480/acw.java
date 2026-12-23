package net.badlion.a;
import mc.*;

public class acw {
   private static final String PREFIX = "&6A&eT &8> &7";
   private String text;
   private String aVY;
   private String url;

   private acw(boolean var1, String var2, Object... var3) {
      this.text = net.badlion.clientcommon.util.cm.q((var1 ? "&6A&eT &8> &7" : "") + var2, var3);
   }

   public static acw h(String var0, Object... var1) {
      return new acw(true, var0, var1);
   }

   public static acw a(boolean var0, String var1, Object... var2) {
      return new acw(var0, var1, var2);
   }

   public acw i(String var1, Object... var2) {
      this.url = net.badlion.clientcommon.util.cm.b(var1, false, var2);
      return this;
   }

   public acw j(String var1, Object... var2) {
      this.aVY = net.badlion.clientcommon.util.cm.q(var1, var2);
      return this;
   }

   public void send() {
      adI.f(this.text, this.url, this.aVY);
   }
}
