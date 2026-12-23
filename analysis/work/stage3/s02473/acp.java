package net.badlion.a;
import mc.*;

import org.apache.http.client.methods.HttpUriRequest;

public class acp implements aco<ach> {
   @aBP
   private final acf sessionKey;

   private acp(acf var1) {
      this.sessionKey = var1;
   }

   public static acp a(acf var0) {
      return new acp(var0);
   }

   public ach asQ() {
      HttpUriRequest var1 = acc.a(this).f("key", this.sessionKey).build();
      acg var2 = acd.a(this, var1.getURI());
      return var2 == null ? new ach(false) : (ach)var2;
   }

   @Override
   public ace asP() {
      return ace.KEEP_ALIVE;
   }
}
