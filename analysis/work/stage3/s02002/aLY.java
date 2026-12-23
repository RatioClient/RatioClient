package net.badlion.a;
import mc.*;

public class aLY extends aMd {
   private static final aLY cPW = new aLY();
   public final aMe<String> cPX = new aMe<String>().Y("_e");

   @Override
   protected void bEC() {
      this.a("suffix.emissive", this.cPX, aMp.cQr);
   }

   public static aLY bGl() {
      aLY var0 = aMb.b("emissive.properties", aLY.class);
      return var0 == null ? cPW : var0;
   }
}
