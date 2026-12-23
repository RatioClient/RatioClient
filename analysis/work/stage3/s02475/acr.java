package net.badlion.a;
import mc.*;

import java.util.UUID;
import org.apache.http.client.methods.HttpUriRequest;

@aBN
public class acr implements aco<acj> {
   private final String profileName;
   private final UUID profileId;
   private final String hash;
   private final int tips;

   private acr(String var1, UUID var2, String var3, int var4) {
      this.profileName = var1;
      this.profileId = var2;
      this.hash = var3;
      this.tips = var4;
   }

   public static acr a(String var0, UUID var1, String var2, int var3) {
      return new acr(var0, var1, var2, var3);
   }

   public acj asS() {
      HttpUriRequest var1 = acc.a(this)
         .f("username", this.profileName)
         .f("uuid", this.profileId.toString().replace("-", ""))
         .f("tips", this.tips)
         .f("v", aaN.aTx)
         .f("mc", aaN.aTy)
         .f("os", "Badlion")
         .f("hash", this.hash)
         .build();
      acg var2 = acd.a(this, var1.getURI());
      return var2 == null ? new acj(false) : (acj)var2;
   }

   @Override
   public ace asP() {
      return ace.LOGIN;
   }
}
