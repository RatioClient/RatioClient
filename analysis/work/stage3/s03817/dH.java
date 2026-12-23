package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

@aBN
public class dH {
   private dH.a colorMode = dH.a.TRANSPARENT;
   private final MutableInt fontSize = new MutableInt(22);

   public void a(dH.a var1) {
      this.colorMode = var1;
   }

   public dH.a iO() {
      return this.colorMode;
   }

   public MutableInt iP() {
      return this.fontSize;
   }

   public static enum a {
      TRANSPARENT(LC.cW("Transparent")),
      DARK(LC.cW("Dark")),
      LIGHT(LC.cW("Light"));

      private String name;

      private a(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }
}
