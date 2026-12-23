package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class pI {
   private static final String Ku = "https://badlion.pockethost.app/public-server-list.json";
   private static List<pH> Kv = null;
   private static final int Kw = 5;
   private static long Kx = 0L;

   public void a(pJ var1) {
      if (this.vh()) {
         this.a(Kv, var1);
      } else {
         db.jp.l(() -> this.b(var1));
      }
   }

   private boolean vh() {
      return System.currentTimeMillis() < Kx && Kv != null;
   }

   private void a(List<pH> var1, pJ var2) {
      var1.sort((var1x, var2x) -> {
         boolean var3 = var2.fu().I(var1x.getName());
         boolean var4x = var2.fu().I(var2x.getName());
         return var3 != var4x ? Boolean.compare(var4x, var3) : var2x.vg() - var1x.vg();
      });

      for (pH var4 : var1) {
         VJ var5 = this.a(var4);
         Gm var6 = new Gm(var2, var4, var5);
         var6.a(var2);
         var2.a(var5, var6, new zV.a(var4.getName(), var6));
      }
   }

   private VJ a(pH var1) {
      VJ var2 = db.jf.o(var1.getName(), var1.vf());
      var2.o(-3L);
      var2.ef(var1.getVersion());
      return var2;
   }

   private void b(pJ var1) {
      List var2 = this.vi();
      if (var2 != null) {
         Kv = var2;
         Kx = System.currentTimeMillis() + 300000L;
         db.minecraft.q(() -> this.a(var2, var1));
      }
   }

   private List<pH> vi() {
      try {
         HttpURLConnection var1 = (HttpURLConnection)new URL("https://badlion.pockethost.app/public-server-list.json").openConnection();
         var1.setDoOutput(true);

         List var4;
         try (InputStream var2 = var1.getInputStream()) {
            var4 = (List)db.iR.fromJson(new InputStreamReader(var2), net.badlion.clientcommon.util.bO.a(List.class, pH.class));
         }

         return var4;
      } catch (IOException var16) {
         return null;
      }
   }
}
