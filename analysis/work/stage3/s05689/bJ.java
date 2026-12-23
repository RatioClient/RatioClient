package net.badlion.clientcommon.util;
import mc.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import net.badlion.a.XP;

public class bJ {
   private SocketAddress cIw;

   bJ(String var1) {
      XP.b var2 = XP.eP(var1);
      this.cIw = new InetSocketAddress(var2.getIP(), var2.getPort());
   }

   public SocketAddress bCG() {
      return this.cIw;
   }

   public Long bCH() {
      Socket var1 = new Socket();

      try {
         long var2 = System.currentTimeMillis();
         var1.connect(this.cIw, 1000);
         var1.close();
         return System.currentTimeMillis() - var2;
      } catch (Exception var5) {
         if (!var1.isClosed()) {
            try {
               var1.close();
            } catch (IOException var4) {
            }
         }

         return -1L;
      }
   }
}
