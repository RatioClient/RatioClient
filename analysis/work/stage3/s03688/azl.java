package net.badlion.a;
import mc.*;

@aBN
public enum azl {
   ABUSIVE_LANGUAGE(LC.cW("Abusive language")),
   HARASSMENT(LC.cW("Harassment")),
   RUDE_LANGUAGE(LC.cW("Rude language")),
   TROLLING(LC.cW("Trolling"));

   private final String string;

   private azl(String var3) {
      this.string = var3;
   }

   public String getLocalizedName() {
      return LC.translate(this.string);
   }
}
