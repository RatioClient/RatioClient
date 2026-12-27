package net.optifine.http;

import java.util.Map;

public class HttpResponse {
   private int status;
   private String statusLine;
   private Map<String, String> headers;
   private byte[] body;

   public HttpResponse(int var1, String var2, Map<String, String> var3, byte[] var4) {
      this.status = var1;
      this.statusLine = var2;
      this.headers = var3;
      this.body = var4;
   }

   public int getStatus() {
      return this.status;
   }

   public String getStatusLine() {
      return this.statusLine;
   }

   public Map<String, String> getHeaders() {
      return this.headers;
   }

   public byte[] getBody() {
      return this.body;
   }
}
