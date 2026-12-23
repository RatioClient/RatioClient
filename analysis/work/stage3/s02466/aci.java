package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Locale;

@aBN
public class aci extends acg {
   private Locale lang;
   private JsonObject locale;

   public aci() {
   }

   public aci(boolean var1) {
      super(var1);
   }

   public acy asE() {
      return new acy(this.lang, this.locale);
   }

   @Override
   public ace asD() {
      return ace.LOCALE;
   }
}
