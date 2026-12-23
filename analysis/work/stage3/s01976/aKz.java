package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aKz {
   private static final Logger LOGGER = LogManager.getLogger(aKz.class);
   private static final Pattern cKU = Pattern.compile("[A-Za-z]+:(?<listContents>\\[(?:0:(?<startDelimiter>.))?[^]].*?(?<endDelimiter>.)?])[,}]");
   private static final Pattern cKV = Pattern.compile("Name:\"(?<name>.*?)\"");
   private static final Map<Integer, String> cKW = new HashMap<>();

   public static void b(VO var0) {
      if (db.getInstance().fr().is1_12AndUp()) {
         int var1 = 0;

         for (int var2 = var0.adA(); var1 < var2; var1++) {
            VN var3 = var0.cY(var1);
            short var4 = var3.ej("id") ? var3.getShort("id") : -1;
            if (var4 != -1) {
               String var5 = cKW.get(Integer.valueOf(var4));
               if (var5 != null) {
                  var3.eo("id");
                  var3.setString("id", var5);
               }
            }
         }
      }
   }

   public static String mO(String var0) {
      if (db.getInstance().fr().is1_12AndUp()) {
         var0 = mP(var0);
         if (var0.contains("ench:[]")) {
            if (db.getInstance().fr().is1_14AndUp()) {
               var0 = var0.replace("ench:[]", "Enchantments:[{lvl:1s,id:\"minecraft:protection\"}]");
            } else {
               var0 = var0.replace("ench:[]", "ench:[{lvl:1s,id:\"minecraft:protection\"}]");
            }
         }

         if (var0.contains("HideFlags:254")) {
            var0 = var0.replace("HideFlags:254", "HideFlags:99");
         }

         if (db.getInstance().fr().is1_14AndUp() && !db.getInstance().fr().is1_20_6AndUp()) {
            Matcher var1 = cKV.matcher(var0);
            if (var1.find()) {
               String var2 = var1.group("name");
               var0 = var0.replace(var1.group(), "Name:" + net.badlion.clientcommon.util.ab.mr(var2).ajA() + "");
            }
         }
      }

      return var0;
   }

   private static String mP(String var0) {
      StringBuilder var1 = new StringBuilder();
      ArrayDeque var2 = new ArrayDeque();
      boolean var3 = false;
      char var4 = '\n';
      boolean var5 = false;
      boolean var6 = false;
      ArrayList var7 = new ArrayList();

      for (char var11 : var0.toCharArray()) {
         if (var3) {
            if (!var5 && var11 == '"') {
               var3 = false;
            }
         } else {
            switch (var11) {
               case '"':
                  var3 = true;
                  break;
               case '[':
                  var2.push(true);
                  break;
               case ']':
                  if (!var7.isEmpty()) {
                     for (char var13 : var7) {
                        var1.append(var13);
                     }

                     var7.clear();
                  }

                  var6 = false;
                  var2.pop();
                  break;
               case '{':
                  var2.push(false);
                  break;
               case '}':
                  var2.pop();
            }

            if (var2.peek() != null && (Boolean)var2.peek() && (var4 == '[' || var4 == ',')) {
               var6 = true;
            }
         }

         var5 = !var5 && var11 == '\\';
         var4 = var11;
         if (var6) {
            if (Character.isDigit(var11)) {
               var7.add(var11);
               continue;
            }

            if (var11 == ':') {
               var6 = false;
               var7.clear();
               continue;
            }

            if (var11 == ',') {
               var7.clear();
            }
         }

         var1.append(var11);
      }

      return var1.toString();
   }

   private static List<String> c(String var0, String[] var1) {
      ArrayList var2 = new ArrayList();
      Pattern var3 = Pattern.compile(String.format(Locale.ROOT, ":\\%s(?<tagListEntry>.*?)\\%s[,\\]]", var1[0], var1[1]));
      Matcher var4 = var3.matcher(var0);

      while (var4.find()) {
         var2.add(var4.group("tagListEntry"));
      }

      return var2;
   }

   private static String a(List<String> var0, String[] var1) {
      StringBuilder var2 = new StringBuilder("[");
      if (!var0.isEmpty() && var1[0] != null && var1[1] != null) {
         for (String var4 : var0) {
            var2.append(var1[0]);
            var2.append(var4);
            var2.append(var1[1]);
            var2.append(",");
         }

         var2.setLength(var2.length() - 1);
      }

      var2.append("]");
      return var2.toString();
   }

   public static Vg k(String var0, int var1, int var2) {
      var0 = var0.replace("minecraft:", "");
      if (db.getInstance().fr().is1_12AndUp()) {
         boolean var3 = true;
         int var4 = -1;

         try {
            var4 = Integer.parseInt(var0);
         } catch (NumberFormatException var9) {
            var3 = false;
         }

         if (db.getInstance().fr().is1_14AndUp()) {
            String var12;
            if (var3 && var4 != -1) {
               var12 = net.badlion.clientcommon.util.ba.idToNewName(var4, var1);
            } else {
               var12 = net.badlion.clientcommon.util.ba.oldNameToNewName(var0, var1);
            }

            if (var12 == null) {
               var12 = var0;
            }

            if (!"potion".equals(var0) && !"373".equals(var0)) {
               return db.minecraft.UW().c(var12, var2, var1);
            }

            if (var1 > 16000) {
               var12 = "splash_potion";
            }

            net.badlion.clientcommon.util.bb var13 = net.badlion.clientcommon.util.bb.fromDamage(var1);
            Vg var14 = db.minecraft.UW().c(var12, var2, var1);
            VN var15 = db.jd.abO();
            var15.setString("Potion", var13.toString().toLowerCase(Locale.ROOT));
            if (db.getInstance().fr().is1_20_6AndUp()) {
               var15.setString("id", "minecraft:potion");
            }

            var14.e(var15);
            return var14;
         }

         if (db.getInstance().fr().is1_12AndUp()) {
            String var5 = var0;
            if (!"potion".equals(var0) && !"373".equals(var0)) {
               return db.minecraft.UW().c(var0, var2, var1);
            }

            if (var1 > 16000) {
               var5 = "splash_potion";
            }

            net.badlion.clientcommon.util.bb var6 = net.badlion.clientcommon.util.bb.fromDamage(var1);
            byte var11 = 0;
            Vg var7 = db.minecraft.UW().c(var5, var2, var11);
            VN var8 = db.jd.abO();
            var8.setString("Potion", var6.toString().toLowerCase(Locale.ROOT));
            var7.e(var8);
            return var7;
         }
      }

      return db.minecraft.UW().c(var0, var2, var1);
   }

   public static void x(VN var0) {
      short var1 = var0.getShort("id");
      if (db.getInstance().fr().is1_12AndUp()) {
         if (db.getInstance().fr().is1_14AndUp()) {
            short var2 = 0;
            if (var0.ej("Damage")) {
               var2 = var0.getShort("Damage");
            }

            String var3 = net.badlion.clientcommon.util.ba.idToNewName(var1, var2);
            if (var3 != null) {
               var0.setString("id", var3);
            }

            if (var1 == 373) {
               if (var2 > 16000) {
                  var0.setString("id", "splash_potion");
               }

               net.badlion.clientcommon.util.bb var4 = net.badlion.clientcommon.util.bb.fromDamage(var2);
               var0.en("tag").setString("Potion", var4.toString().toLowerCase(Locale.ROOT));
            }
         } else if (db.getInstance().fr().is1_12AndUp()) {
            String var5 = db.minecraft.UW().cN(var1);
            var0.setString("id", var5);
            if (var1 == 373) {
               int var6 = var0.ek("Damage");
               if (var6 > 16000) {
                  var0.setString("id", "splash_potion");
               }

               var0.o("Damage", 0);
               net.badlion.clientcommon.util.bb var7 = net.badlion.clientcommon.util.bb.fromDamage(var6);
               var0.en("tag").setString("Potion", var7.toString().toLowerCase(Locale.ROOT));
            }
         }
      }
   }

   public static void ay(Vg var0) {
      if (var0.aaM() && var0.aaN().ej("SkullOwner")) {
         VN var1 = var0.aaN().en("SkullOwner");
         var1.setString("Name", "Biscut");
      }
   }

   static {
      Map var0 = cKW;
      var0.put(0, "minecraft:protection");
      var0.put(1, "minecraft:fire_protection");
      var0.put(2, "minecraft:feather_falling");
      var0.put(3, "minecraft:blast_protection");
      var0.put(4, "minecraft:projectile_protection");
      var0.put(5, "minecraft:respiration");
      var0.put(6, "minecraft:aqua_affinity");
      var0.put(7, "minecraft:thorns");
      var0.put(8, "minecraft:depth_strider");
      var0.put(9, "minecraft:frost_walker");
      var0.put(10, "minecraft:binding_curse");
      var0.put(16, "minecraft:sharpness");
      var0.put(17, "minecraft:smite");
      var0.put(18, "minecraft:bane_of_arthropods");
      var0.put(19, "minecraft:knockback");
      var0.put(20, "minecraft:fire_aspect");
      var0.put(21, "minecraft:looting");
      var0.put(22, "minecraft:sweeping");
      var0.put(32, "minecraft:efficiency");
      var0.put(33, "minecraft:silk_touch");
      var0.put(34, "minecraft:unbreaking");
      var0.put(35, "minecraft:fortune");
      var0.put(48, "minecraft:power");
      var0.put(49, "minecraft:punch");
      var0.put(50, "minecraft:flame");
      var0.put(51, "minecraft:infinity");
      var0.put(61, "minecraft:luck_of_the_sea");
      var0.put(62, "minecraft:lure");
      var0.put(65, "minecraft:loyalty");
      var0.put(66, "minecraft:impaling");
      var0.put(67, "minecraft:riptide");
      var0.put(68, "minecraft:channeling");
      var0.put(70, "minecraft:mending");
      var0.put(71, "minecraft:vanishing_curse");
   }
}
