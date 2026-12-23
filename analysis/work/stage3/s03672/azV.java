package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azV implements azX {
   private static final Logger LOGGER = LogManager.getLogger(azV.class);
   public static final String cpz = "Tried to access empty options ({})";

   @Override
   public void load() {
      LOGGER.warn("Tried to load empty options");
   }

   @Override
   public void save() {
      LOGGER.warn("Tried to save empty options");
   }

   @Override
   public String ac(String var1, String var2) {
      LOGGER.warn("Tried to access empty options ({})", var1);
      return var2;
   }

   @Override
   public Integer C(String var1, int var2) {
      LOGGER.warn("Tried to access empty options ({})", var1);
      return var2;
   }

   @Override
   public Double c(String var1, double var2) {
      LOGGER.warn("Tried to access empty options ({})", var1);
      return var2;
   }

   @Override
   public Float f(String var1, float var2) {
      LOGGER.warn("Tried to access empty options ({})", var1);
      return var2;
   }

   @Override
   public Boolean q(String var1, boolean var2) {
      LOGGER.warn("Tried to access empty options ({})", var1);
      return var2;
   }

   @Override
   public void k(String var1, Object var2) {
      LOGGER.warn("Tried to access empty options ({})", var1);
   }

   @Override
   public void clear() {
      LOGGER.warn("Tried to clear empty options");
   }

   @Override
   public boolean ln(String var1) {
      LOGGER.warn("Tried to access empty options ({})", var1);
      return false;
   }

   @Override
   public int boH() {
      LOGGER.warn("Tried to access empty options ({})", "optionCount()");
      return 0;
   }
}
