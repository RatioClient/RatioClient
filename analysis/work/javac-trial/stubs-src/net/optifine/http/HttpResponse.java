package net.optifine.http;

public class HttpResponse {
   private byte[] body = new byte[0];
   public int length() { return this.body.length; }
   public byte[] getBody() { return this.body; }
   public int getStatus() { return 200; }
}
