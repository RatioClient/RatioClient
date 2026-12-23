package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aDe {
   private static final Logger LOGGER = LogManager.getLogger(aDe.class);
   private Map<aNH, Map<String, aNZ>> modelData;
   private final Map<aNH, Map<String, aDl>> cuy = new EnumMap<>(aNH.class);

   public aDe() {
      this.modelData = new EnumMap<>(aNH.class);
   }

   public void btQ() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/cosmetics/models.json");
      if (var1 == null) {
         LOGGER.info("ERROR: Unable to load cosmetic models json file! File is null");
      } else {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            aOe var4 = (aOe)db.iR.fromJson(var2, aOe.class);
            this.modelData = var4.bIG();
            this.btR();
            LOGGER.info("Loaded Models JSON!");
         } catch (FileNotFoundException var16) {
            LOGGER.info("ERROR: Unable to load cosmetic models json file! {}", var16.getMessage());
         } catch (Exception var17) {
            LOGGER.info("ERROR: Unable to load cosmetic models json file! {}", var17.getMessage());
            LOGGER.catching(var17);
         }
      }
   }

   private void btR() {
      for (Entry var2 : this.modelData.entrySet()) {
         aNH var3 = (aNH)var2.getKey();
         if (var3 == null) {
            LOGGER.info("ERROR: Null cosmetic type for model, verify models json file. Model data dump: {}", var2);
         } else {
            for (Entry var5 : ((Map)var2.getValue()).entrySet()) {
               aNZ var6 = (aNZ)var5.getValue();
               aDl var7 = new aDl(var6);
               Map var8 = this.cuy.computeIfAbsent(var3, var0 -> new HashMap<>());
               var8.put(var5.getKey(), var7);
               var7.e(var3);
            }
         }
      }
   }

   public aNZ a(aNH var1, String var2) {
      Map var3 = this.modelData.get(var1);
      return var3 != null ? (aNZ)var3.get(var2) : null;
   }

   public Map<aNH, Map<String, aNZ>> btS() {
      return this.modelData;
   }

   public Map<aNH, Map<String, aDl>> btT() {
      return this.cuy;
   }
}
