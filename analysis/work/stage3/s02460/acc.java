package net.badlion.a;
import mc.*;

import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;

public class acc {
   private static final String aVV = "https://api.autotip.pro/";
   private final RequestBuilder aVW;

   private acc(aco var1) {
      this.aVW = RequestBuilder.get().setUri("https://api.autotip.pro/" + var1.asP().getEndpoint());
   }

   public static acc a(aco var0) {
      return new acc(var0);
   }

   public acc f(String var1, Object var2) {
      this.aVW.addParameter(var1, String.valueOf(var2));
      return this;
   }

   public HttpUriRequest build() {
      return this.aVW.build();
   }
}
