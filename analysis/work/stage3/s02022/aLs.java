package net.badlion.a;
import mc.*;

public enum aLs {
   CUTOUT_MIPPED("cutout_mipped"),
   CUTOUT("cutout"),
   TRANSLUCENT("translucent");

   public static final aLs[] VALUES = values();
   final String key;

   private aLs(String var3) {
      this.key = var3;
   }

   @Override
   public String toString() {
      return this.key;
   }
}
