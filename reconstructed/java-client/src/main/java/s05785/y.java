package net.badlion.clientcommon.util;
import mc.*;


import net.badlion.a.Ly;
import net.badlion.a.db;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;

final class y extends aY<CloseableHttpClient> {
   protected CloseableHttpClient run() {
      return this.bAz();
   }

   protected CloseableHttpClient bAz() {
      HttpClientBuilder var1 = HttpClients.custom().setMaxConnTotal(Ly.arN).setMaxConnPerRoute(Ly.arN);
      if (db.iT) {
         SSLConnectionSocketFactory var2 = x.bAy();
         if (var2 != null) {
            var1.setSSLSocketFactory(var2);
         }
      }

      return var1.build();
   }
}
