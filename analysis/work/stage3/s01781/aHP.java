package net.badlion.a;
import mc.*;

@aBN
public class aHP {
   private final String text;
   private final aHG action;
   private final String clickInfo;

   public aHP(String var1, aHG var2, String var3) {
      this.text = var1;
      this.action = var2;
      this.clickInfo = var3;
   }

   public String getText() {
      return this.text;
   }

   public aHG byT() {
      return this.action;
   }

   public String byU() {
      return this.clickInfo;
   }
}
