package net.badlion.a;
import mc.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class aye extends axT {
   public aye(String var1) {
      super(var1);
   }

   @Override
   protected Collection<axS> bmA() {
      if (!this.data.startsWith("<Skytils-Waypoint-Data>(V1):")) {
         throw new IOException();
      } else {
         String var1 = this.data.replaceFirst("<Skytils-Waypoint-Data>\\(V1\\):", "");
         byte[] var2 = Base64.getDecoder().decode(var1);
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();

         try (GZIPInputStream var4 = new GZIPInputStream(new ByteArrayInputStream(var2))) {
            byte[] var6 = new byte[1024];

            int var7;
            while ((var7 = var4.read(var6)) > 0) {
               var3.write(var6, 0, var7);
            }
         }

         String var17 = var3.toString(StandardCharsets.UTF_8.name());
         aye.a var18 = (aye.a)db.iR.fromJson(var17, aye.a.class);
         ArrayList var19 = new ArrayList();

         for (ayg var8 : var18.categories) {
            var19.add(var8.bmJ());
         }

         return var19;
      }
   }

   @aBN
   private static class a {
      public List<ayg> categories;
   }
}
