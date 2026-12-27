package net.optifine.http;

import java.util.concurrent.Future;

public class HttpPipelineRequest {
   private HttpRequest httpRequest;
   private Future<HttpResponse> responseFuture;

   public HttpPipelineRequest(HttpRequest var1) {
      this.httpRequest = var1;
   }

   public HttpRequest getHttpRequest() {
      return this.httpRequest;
   }

   public Future<HttpResponse> getHttpResponse() {
      return this.responseFuture;
   }

   public void setHttpResponse(Future<HttpResponse> var1) {
      this.responseFuture = var1;
   }
}
