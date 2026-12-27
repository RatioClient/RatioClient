package net.optifine.http;

import java.util.Map;

public class HttpRequest {
   private String method;
   private String file;
   private String http;
   private Map<String, String> headers;

   public String getMethod() {
      return this.method;
   }

   public String getFile() {
      return this.file;
   }

   public String getHttp() {
      return this.http;
   }

   public Map<String, String> getHeaders() {
      return this.headers;
   }
}
