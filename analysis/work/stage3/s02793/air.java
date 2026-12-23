package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum air {
   v1_7(8),
   v1_8(1),
   v1_12(6),
   v1_14(14),
   v1_14_2(14),
   v1_14_3(14),
   v1_14_4(14),
   v1_15(14),
   v1_15_1(14),
   v1_15_2(14),
   v1_16(14),
   v1_16_1(14),
   v1_16_2(14),
   v1_16_3(14),
   v1_16_4(14),
   v1_16_5(14),
   v1_17(14),
   v1_17_1(14),
   v1_18(14),
   v1_18_1(14),
   v1_18_2(14),
   v1_19(14),
   v1_19_1(14),
   v1_19_2(14),
   v1_19_3(14),
   v1_19_4(14),
   v1_20(14),
   v1_20_1(14),
   v1_20_2(14),
   v1_20_3(14),
   v1_20_4(14),
   v1_20_5(14),
   v1_20_6(14),
   v1_21(14),
   v1_21_1(14),
   v1_21_2(14),
   v1_21_3(14),
   v1_21_4(14),
   v1_21_5(14),
   v1_21_5_CRAFT_MINE(14),
   v1_21_6(14),
   v1_21_7(14),
   v1_21_8(14),
   v1_21_9(14),
   v1_21_10(14);

   private static final Logger LOGGER = LogManager.getLogger(air.class);
   private final int fileFormatVersion;

   private air(int var3) {
      this.fileFormatVersion = var3;
   }

   public int getFileFormatVersion() {
      return this.fileFormatVersion;
   }

   public static air currentVersion() {
      aBS var0 = db.getInstance().fr();

      try {
         return valueOf(var0.name());
      } catch (IllegalArgumentException var2) {
         LOGGER.error("Missing ReplayMod enum for " + var0);
         return values()[values().length - 1];
      }
   }
}
