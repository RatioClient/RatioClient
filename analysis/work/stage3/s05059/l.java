package net.badlion.clientcommon.cef;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public enum l {
   HTML("html", "text/html"),
   PNG("png", "image/png"),
   WEBM("webm", "video/webm"),
   SVG("svg", "image/svg+xml"),
   JS("js", "text/javascript"),
   ICO("ico", "image/vnd.microsoft.icon"),
   TTF("ttf", "font/ttf"),
   CSS("css", "text/css"),
   MP4("mp4", "video/mp4"),
   GIF("gif", "image/gif");

   private final String fileEnding;
   private final String mimeType;
   private static final Map<String, l> mimeNameToType = new HashMap<>();

   private l(String var3, String var4) {
      this.fileEnding = var3;
      this.mimeType = var4;
   }

   public String getMimeType() {
      return this.mimeType;
   }

   public static l getMimeType(String var0) {
      int var1 = var0.lastIndexOf(".");
      if (var1 == -1) {
         return null;
      } else if (var1 + 1 >= var0.length()) {
         return null;
      } else {
         String var2 = var0.substring(var1 + 1);
         return mimeNameToType.get(var2);
      }
   }

   static {
      for (l var3 : values()) {
         mimeNameToType.put(var3.fileEnding, var3);
      }
   }
}
