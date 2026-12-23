package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum awJ {
   NAME_ASC("Name Asc", true, new awK()),
   NAME_DESC("Name Desc", false, new awL()),
   SIZE_ASC("Amount Asc", true, new awM()),
   SIZE_DESC("Amount Desc", false, new awN());

   private static final Logger LOGGER = LogManager.getLogger(awJ.class);
   private final Comparator<awO> comparator;
   public final String label;
   public final boolean up;

   private awJ(String var3, boolean var4, Comparator<awO> var5) {
      this.label = var3;
      this.up = var4;
      this.comparator = var5;
   }

   public void sort(List<awO> var1) {
      try {
         Collections.sort(var1, this.comparator);
      } catch (Exception var3) {
         LOGGER.error("Could not sort the block list!", var3);
      }
   }

   public awJ next() {
      awJ[] var1 = values();
      return var1[(this.ordinal() + 1) % var1.length];
   }

   public static awJ fromString(String var0) {
      try {
         return valueOf(var0);
      } catch (Exception var2) {
         return NAME_ASC;
      }
   }
}
