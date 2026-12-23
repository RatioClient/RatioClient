package net.optifine.http;

public class HttpRequest {
   public String getMethod() { return "GET"; }
   public String getHttp() { return "HTTP/1.1"; }
   public byte[] getBytes() { return new byte[0]; }
   public Object getHeaders() { return null; }
   public Object getFile() { return null; }
   public void write(java.io.OutputStream out) {}
   public Object getHttpRequest() { return this; }
}
