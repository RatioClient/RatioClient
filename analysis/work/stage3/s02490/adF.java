package net.badlion.a;
import mc.*;

import com.google.common.base.Charsets;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class adF extends adz {
   private static final Pattern aWP = Pattern.compile("^(?<sent>\\d+)(:(?<received>\\d+))?$");
   private static final Pattern aWQ = Pattern.compile("^(?<game>[\\w\\s]+):(?<sent>\\d+)(:(?<received>\\d+))?$");
   @aBP
   protected Date date;

   public adF() {
   }

   public adF(Date var1) {
      this.date = var1;
   }

   public Date getDate() {
      return this.date;
   }

   public String auj() {
      return DATE_FORMATTER.format(this.date);
   }

   public File getFile() {
      return aaN.aTw.k(this.date);
   }

   public adF b(adz var1) {
      if (!(var1 instanceof adF)) {
         throw new IllegalArgumentException("Cannot merge with StatsDaily");
      } else {
         adF var2 = (adF)var1;
         if (!this.date.equals(var2.date)) {
            throw new IllegalArgumentException("Dates do not match!");
         } else {
            super.a(var1);
            return this;
         }
      }
   }

   public void save() {
      aaN.aTB.a(this);
   }

   public void auk() {
      adO var1 = aaN.aTw;
      File var2 = var1.j(this.date);
      if (var2.exists()) {
         acI.a var3 = aaN.aTC.b(this.date);

         try {
            List var4 = Files.readAllLines(var2.toPath(), Charsets.UTF_8);
            if (var4.size() < 2) {
               var1.delete(var2);
               return;
            }

            Matcher var5 = aWP.matcher((CharSequence)var4.get(0));
            if (var5.matches()) {
               this.tipsSent = Integer.parseInt(var5.group("sent"));
               if (var5.group("received") != null) {
                  this.tipsReceived = Integer.parseInt(var5.group("received"));
               }
            }

            if (var3 == acI.a.BACKTRACK) {
               this.tipsReceived /= 2;
            }

            this.xpSent = this.tipsSent * 50;
            this.xpReceived = (var3 == acI.a.BEFORE ? 30 : 60) * this.tipsReceived;
            Iterator var6 = var4.iterator();

            for (int var7 = 0; var7 < 2; var7++) {
               if (var6.hasNext()) {
                  var6.next();
               }
            }

            HashMap var16 = new HashMap();

            while (var6.hasNext()) {
               String var8 = (String)var6.next();
               if (aWQ.matcher(var8).matches()) {
                  String[] var9 = var8.split(":");
                  var16.put(var9[0], new ady(Integer.parseInt(var9[1]), var9.length > 2 ? Integer.parseInt(var9[2]) : 0));
               }
            }

            this.gameStatistics = var16;

            for (acH.b var19 : this.settings.ato()) {
               if (this.gameStatistics.containsKey(var19.getName())) {
                  ady var10 = this.gameStatistics.get(var19.getName());

                  for (String var12 : var19.atu()) {
                     this.a(var12, var10);
                  }
               }
            }

            for (acH.a var20 : this.settings.atp()) {
               for (String var22 : var20.ats()) {
                  if (this.gameStatistics.containsKey(var22)) {
                     ady var23 = this.gameStatistics.get(var22);

                     for (String var14 : var20.att()) {
                        this.a(var14, var23);
                     }
                  }
               }
            }

            var1.delete(var2);
            aaN.LOGGER.info("Migrated legacy stats file " + var2.getName());
            this.save();
         } catch (IOException var15) {
            aaN.LOGGER.error("Could not read file " + var2.getName(), var15);
            this.save();
         }
      }
   }
}
