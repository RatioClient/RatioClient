package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.http.client.methods.HttpUriRequest;

@aBN
public class acq implements aco<aci> {
   private final Locale locale;

   private acq(aaN var1) {
      this.locale = var1.apB().getLocale();
   }

   public static acq a(aaN var0) {
      return new acq(var0);
   }

   public aci asR() {
      HttpUriRequest var1 = acc.a(this).f("lang", this.locale.toLanguageTag()).f("v", aaN.aTx.get()).build();
      acg var2 = acd.a(this, var1.getURI());
      return var2 == null ? new aci(false) : (aci)var2;
   }

   @Override
   public ace asP() {
      return ace.LOCALE;
   }
}
