package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.util.Map;

@aBN
public enum aBS {
   v1_7(false),
   v1_8(false),
   v1_12(false),
   v1_14(false),
   v1_14_2(false),
   v1_14_3(false),
   v1_14_4(false),
   v1_15(false),
   v1_15_1(false),
   v1_15_2(false),
   v1_16(false),
   v1_16_1(false),
   v1_16_2(false),
   v1_16_3(false),
   v1_16_4(false),
   v1_16_5(false),
   v1_17(false),
   v1_17_1(false),
   v1_18(false),
   v1_18_1(true),
   v1_18_2(true),
   v1_19(true),
   v1_19_1(true),
   v1_19_2(true),
   v1_19_3(true),
   v1_19_4(true),
   v1_20(true),
   v1_20_1(true),
   v1_20_2(true),
   v1_20_3(true),
   v1_20_4(true),
   v1_20_5(true),
   v1_20_6(true),
   v1_21(true),
   v1_21_1(true),
   v1_21_2(true),
   v1_21_3(true),
   v1_21_4(true),
   v1_21_5(true),
   v1_21_5_CRAFT_MINE(true),
   v1_21_6(true),
   v1_21_7(true),
   v1_21_8(true),
   v1_21_9(true),
   v1_21_10(true);

   private static Map<String, aBS> FORMATTED_TO_VERSION;
   private final boolean realms;
   private final String formattedString;

   private aBS(boolean var3) {
      this.realms = var3;
      this.formattedString = this.name().contains("CRAFT_MINE") ? "25w14craftmine" : this.name().replace("_", ".").substring(1);
   }

   public boolean isRealms() {
      return this.realms;
   }

   public boolean is1_7() {
      return this == v1_7;
   }

   public boolean is1_8() {
      return this == v1_8;
   }

   public boolean is1_12() {
      return this == v1_12;
   }

   public boolean is1_14() {
      return this.equals(v1_14) || this.equals(v1_14_2) || this.equals(v1_14_3) || this.equals(v1_14_4);
   }

   public boolean is1_15() {
      return this.equals(v1_15) || this.equals(v1_15_1) || this.equals(v1_15_2);
   }

   public boolean is1_16() {
      return this.equals(v1_16_5);
   }

   public boolean is1_15AndUp() {
      return this.ordinal() >= v1_15.ordinal();
   }

   public boolean is1_14AndUp() {
      return this.ordinal() >= v1_14.ordinal();
   }

   public boolean is1_12AndUp() {
      return this.ordinal() >= v1_12.ordinal();
   }

   public boolean is1_16AndUp() {
      return this.ordinal() >= v1_16.ordinal();
   }

   public boolean is1_17AndUp() {
      return this.ordinal() >= v1_17.ordinal();
   }

   public boolean is1_18AndUp() {
      return this.ordinal() >= v1_18.ordinal();
   }

   public boolean is1_19AndUp() {
      return this.ordinal() >= v1_19.ordinal();
   }

   public boolean is1_19_3AndUp() {
      return this.ordinal() >= v1_19_3.ordinal();
   }

   public boolean is1_19_4AndUp() {
      return this.ordinal() >= v1_19_4.ordinal();
   }

   public boolean is1_20AndUp() {
      return this.ordinal() >= v1_20.ordinal();
   }

   public boolean is1_20_2AndUp() {
      return this.ordinal() >= v1_20_2.ordinal();
   }

   public boolean is1_20_6AndUp() {
      return this.ordinal() >= v1_20_6.ordinal();
   }

   public boolean is1_21AndUp() {
      return this.ordinal() >= v1_21.ordinal();
   }

   public boolean is1_21_2AndUp() {
      return this.ordinal() >= v1_21_2.ordinal();
   }

   public boolean is1_21_5AndUp() {
      return this.ordinal() >= v1_21_5.ordinal();
   }

   public boolean is1_21_6AndUp() {
      return this.ordinal() >= v1_21_6.ordinal();
   }

   public boolean is1_8AndUp() {
      return this.ordinal() >= v1_8.ordinal();
   }

   public String toFormattedString() {
      return this.formattedString;
   }

   public boolean legacyGL() {
      return this.ordinal() <= v1_16_5.ordinal();
   }

   public static aBS fromFormattedString(String var0) {
      if (FORMATTED_TO_VERSION == null) {
         Builder var1 = ImmutableMap.builder();

         for (aBS var5 : values()) {
            var1.put(var5.formattedString, var5);
         }

         FORMATTED_TO_VERSION = var1.build();
      }

      return FORMATTED_TO_VERSION.get(var0);
   }

   public boolean isVersionDeprecated() {
      switch (this) {
         case v1_17_1:
         case v1_18_2:
         case v1_19:
         case v1_19_1:
         case v1_19_3:
         case v1_20_3:
            return true;
         default:
            return false;
      }
   }
}
