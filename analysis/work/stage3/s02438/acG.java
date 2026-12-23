package net.badlion.a;
import mc.*;

import com.google.common.base.Charsets;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Locale;
import org.apache.commons.io.FileUtils;

public class acG {
   private transient File aWo;
   @aBP
   private boolean enabled = true;
   @aBP
   private Locale locale = Locale.forLanguageTag("en-US");
   @aBP
   private acz messageOption = acz.SHOWN;

   public acG() {
      this.init();
   }

   public void init() {
      this.aWo = aaN.aTw.fB("config.at");
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public acG a(aaN var1, boolean var2) {
      this.enabled = var2;
      if (var2 != var1.isEnabled()) {
         var1.setEnabled(var2);
      }

      return this;
   }

   public acG b(aaN var1) {
      this.a(var1, !this.isEnabled());
      return this;
   }

   public Locale getLocale() {
      return this.locale;
   }

   public acG a(Locale var1) {
      this.locale = var1;
      return this;
   }

   public acz ate() {
      return this.messageOption;
   }

   public acG b(acz var1) {
      this.messageOption = var1;
      return this;
   }

   public acG atf() {
      this.messageOption = this.messageOption.next();
      return this;
   }

   public acG atg() {
      try {
         String var1 = aaN.aTv.toJson(this);
         FileUtils.writeStringToFile(this.aWo, var1, StandardCharsets.UTF_8);
      } catch (IOException var2) {
         aaN.LOGGER.error("Could not write config to " + this.aWo, var2);
      }

      return this;
   }

   public acG ath() {
      try {
         String var1 = FileUtils.readFileToString(this.aWo);
         return this.a((acG)aaN.aTv.fromJson(var1, acG.class)).atg();
      } catch (FileNotFoundException var2) {
         aaN.LOGGER.info("config.at does not exist, creating...");
      } catch (JsonSyntaxException var3) {
         aaN.LOGGER.warn("config.at has invalid contents, resetting...");
      } catch (IOException var4) {
         aaN.LOGGER.error("Could not read config.at!", var4);
      }

      return this.atg();
   }

   public acG ati() {
      adO var1 = aaN.aTw;
      File var2 = var1.fB("options.at");
      if (!var2.exists()) {
         return this;
      } else {
         try {
            List var3 = Files.readAllLines(var1.fC("options.at"), Charsets.UTF_8);
            if (var3.size() < 2) {
               return this;
            } else {
               this.enabled = Boolean.parseBoolean((String)var3.get(0));

               try {
                  this.messageOption = acz.valueOf((String)var3.get(1));
               } catch (NullPointerException | IllegalArgumentException var5) {
                  this.messageOption = acz.SHOWN;
               }

               var1.delete(var2);
               return this.atg();
            }
         } catch (IOException var6) {
            aaN.LOGGER.error("Could not read legacy options.at file!");
            return this.atg();
         }
      }
   }

   private acG a(acG var1) {
      this.enabled = var1.enabled;
      this.locale = var1.locale == null ? this.locale : var1.locale;
      this.messageOption = var1.messageOption == null ? this.messageOption : var1.messageOption;
      return this;
   }
}
