package net.badlion.a;
import mc.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.List;

@aBN
public class amn {
   private final int dataVersion = 2;
   private final amg requirements;
   private final String rawData;
   private final amp meta;
   private final List<amq> sectionMetas;

   public amn(amb var1) {
      this.requirements = var1.aMl();
      this.meta = var1.aMo();
      this.sectionMetas = var1.aMp();
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      DataOutputStream var3 = new DataOutputStream(var2);
      var1.a(var3);
      this.rawData = Base64.getEncoder().encodeToString(var2.toByteArray());
   }

   public amb hM(String var1) {
      if (this.dataVersion != 1 && this.dataVersion != 2) {
         throw new IOException("Unknown route data version!");
      } else {
         byte[] var2 = Base64.getDecoder().decode(this.rawData);
         DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var2));
         amb var4 = amb.e(var3);
         var4.b(this.requirements);
         var4.setName(var1);
         var4.a(this.meta);
         var4.ag(this.sectionMetas);
         return var4;
      }
   }
}
