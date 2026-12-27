package net.optifine.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.LinkedBlockingQueue;

public class HttpPipelineConnection {
   private String host;
   private int port;
   private Proxy proxy;
   private Socket socket;
   private final LinkedBlockingQueue<HttpPipelineRequest> queueSend = new LinkedBlockingQueue<>();
   private final LinkedBlockingQueue<HttpPipelineRequest> queueReceive = new LinkedBlockingQueue<>();

   public HttpPipelineConnection(String var1, int var2) {
      this(var1, var2, Proxy.NO_PROXY);
   }

   public HttpPipelineConnection(String var1, int var2, Proxy var3) {
      this.host = var1;
      this.port = var2;
      this.proxy = var3;
   }

   public String getHost() {
      return this.host;
   }

   public int getPort() {
      return this.port;
   }

   public Proxy getProxy() {
      return this.proxy;
   }

   public Socket getSocket() {
      return this.socket;
   }

   public void setSocket(Socket var1) {
      this.socket = var1;
   }

   public InputStream getInputStream() throws IOException {
      return this.socket.getInputStream();
   }

   public OutputStream getOutputStream() throws IOException {
      return this.socket.getOutputStream();
   }

   public void addRequest(HttpPipelineRequest var1) {
      this.queueSend.add(var1);
   }

   public HttpPipelineRequest getNextRequestSend() throws InterruptedException {
      return this.queueSend.take();
   }

   public HttpPipelineRequest getNextRequestReceive() throws InterruptedException {
      return this.queueReceive.take();
   }

   public void onRequestSent(HttpPipelineRequest var1) {
      this.queueReceive.add(var1);
   }

   public void onResponseReceived(HttpPipelineRequest var1, HttpResponse var2) {
   }

   public void onExceptionSend(HttpPipelineRequest var1, Exception var2) {
   }

   public void onExceptionReceive(HttpPipelineRequest var1, Exception var2) {
   }
}
