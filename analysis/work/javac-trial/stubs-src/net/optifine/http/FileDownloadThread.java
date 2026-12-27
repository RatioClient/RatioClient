package net.optifine.http;

public class FileDownloadThread extends Thread {
   private final String url;
   public FileDownloadThread(String url, Object listener) { this.url = url; }
   public FileDownloadThread(String url, String target, Object listener) { this.url = url; }
   public FileDownloadThread(String url, Object outputFile, Object listener) { this.url = url; }
   public String getUrl() { return this.url; }
   public Object getFile() { return null; }
}
