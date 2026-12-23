package net.optifine.http;

public class HttpPipelineConnection extends Thread {
   private final String url;
   public HttpPipelineConnection(String url, Object file, Object listener) { this.url = url; }
   public String getUrl() { return this.url; }
   public Object getFile() { return null; }
   public void close() {}
   public Exception getException() { return null; }
   public int getStatus() { return 0; }
}
