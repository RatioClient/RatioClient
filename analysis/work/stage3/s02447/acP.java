package net.badlion.a;
import mc.*;

import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.io.FileUtils;

public class acP {
   private final adO aWq;
   private final Map<Date, adF> aWe = new ConcurrentHashMap<>();
   private Date aWC;
   private final AtomicInteger aWD;

   public acP() {
      this.aWq = aaN.aTw;
      this.aWC = adN.aup();
      this.aWD = new AtomicInteger(-1);
   }

   public synchronized adF atH() {
      return this.eN(false);
   }

   private synchronized adF eN(boolean var1) {
      Date var2 = adN.aup();
      if (!this.aWC.equals(var2)) {
         this.a(this.c(this.aWC));
         this.aWC = var2;
      }

      if (!var1) {
         this.aWD.set(140);
      }

      return this.c(this.aWC);
   }

   public adF atI() {
      return this.eN(true);
   }

   public adF c(Date var1) {
      if (this.aWe.containsKey(var1)) {
         return this.aWe.get(var1);
      } else {
         adF var2 = this.b(new adF(var1));
         this.aWe.put(var1, var2);
         return var2;
      }
   }

   public adG a(Date var1, Date var2) {
      if (var1.before(this.aWq.aus())) {
         var1 = this.aWq.aus();
      }

      Date var3 = adN.aup();
      if (var2.after(var3)) {
         var2 = var3;
      }

      adG var4 = new adG(var1, var2);
      int var5 = adN.b(var1, var2);
      int var6 = 0;

      for (Date var7 = var1; var6 < var5; var7 = adN.b(var7, 1L)) {
         var4.c(this.c(var7));
         var6++;
      }

      return var4;
   }

   public adG atJ() {
      return this.a(this.aWq.aus(), adN.aup());
   }

   public void a(adF var1) {
      this.aWe.put(var1.getDate(), var1);
      File var2 = var1.getFile();

      try {
         String var3 = aaN.aTv.toJson(var1);
         FileUtils.writeStringToFile(var2, var3, StandardCharsets.UTF_8);
         aaN.LOGGER.info("Saved " + var1.getFile().getName());
      } catch (IOException var4) {
         aaN.LOGGER.error("Could not write to " + var2, var4);
      }
   }

   private adF b(adF var1) {
      File var2 = var1.getFile();

      try {
         String var3 = FileUtils.readFileToString(var2);
         return var1.b((adz)aaN.aTv.fromJson(var3, adF.class));
      } catch (FileNotFoundException var4) {
         return var1;
      } catch (IllegalArgumentException | JsonSyntaxException var5) {
         aaN.LOGGER.warn(var2.getName() + " has invalid contents, resetting...");
      } catch (IOException var6) {
         aaN.LOGGER.error("Could not read " + var2.getName() + "!", var6);
      }

      this.a(var1);
      return var1;
   }

   public void atK() {
      if (this.aWD.get() > 0) {
         this.aWD.decrementAndGet();
      } else {
         if (this.aWD.get() == 0) {
            this.a(this.c(this.aWC));
            this.aWD.decrementAndGet();
         }
      }
   }
}
