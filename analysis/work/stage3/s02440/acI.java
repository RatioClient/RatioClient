package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import org.apache.commons.io.FileUtils;

public class acI {
   private static final SimpleDateFormat aWp = new SimpleDateFormat("dd-MM-yyyy");
   private final adO aWq = aaN.aTw;
   private final File aWr = this.aWq.fB("upgrade-date.at");

   public void b(acG var1) {
      if (this.aWq.exists("options.at")) {
         var1.ati();
      }

      if (this.aWq.exists("tipped.at")) {
         this.aWq.delete("tipped.at");
      }

      this.atv();
      if (this.aWq.exists("upgrade-date.at")) {
         this.aWq.delete("upgrade-date.at");
      }
   }

   private void atv() {
      try {
         Files.walkFileTree(this.aWq.aur(), new HashSet<>(), 1, new acJ(this));
      } catch (IOException var2) {
         aaN.LOGGER.error("Could not migrate stats files", var2);
      }
   }

   public acI.a b(Date var1) {
      if (var1.before(aaN.aTJ.atn())) {
         return acI.a.BEFORE;
      } else {
         return var1.before(this.atw()) ? acI.a.BACKTRACK : acI.a.AFTER;
      }
   }

   private Date atw() {
      if (!this.aWr.exists()) {
         return aaN.aTJ.atn();
      } else {
         try {
            String var1 = FileUtils.readFileToString(this.aWr, StandardCharsets.UTF_8);
            return aWp.parse(var1);
         } catch (ParseException | NullPointerException | IOException var2) {
            return aaN.aTJ.atn();
         }
      }
   }

   public static enum a {
      BEFORE,
      BACKTRACK,
      AFTER;
   }
}
