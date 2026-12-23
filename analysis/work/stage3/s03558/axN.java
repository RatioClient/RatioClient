package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;

public class axN {
   public static final axN cmY = new axN();
   private static final Pattern cmZ = Pattern.compile("[xyzXYZ][=: ]+[+-]?\\d+\\.?\\d+");
   private static final String cna = "[=:, ]+";
   private static final Pattern cnb = Pattern.compile(
      "(?<=[^\\w§,.\\p{Sc}]|^)(?<x>[+-]?\\d+(?:\\.\\d+)?)(?<seperator>[, ]+)(?<y>[+-]?\\d+(?:\\.\\d+)?)\\k<seperator>(?<z>[+-]?\\d+(?:\\.\\d+)?)(?=[^\\w,.]|$)(?! [Cc]oins)"
   );
   private static final Pattern cnc = Pattern.compile(
      "(?<=[^\\w§,.\\p{Sc}]|^)(?<x>[+-]?\\d+(?:\\.\\d+)?)[, ]+(?<z>[+-]?\\d+(?:\\.\\d+)?)(?=[^\\w,.]|$)(?! [Cc]oins)"
   );

   private axN() {
   }

   @Nullable
   public Xl b(Xl var1, boolean var2) {
      try {
         AtomicBoolean var3 = new AtomicBoolean(false);
         Xl var4 = var1.aju()
            .b(
               var3x -> {
                  List var4x = this.lb(var3x.text);
                  if (var4x.isEmpty()) {
                     return Collections.singletonList(var3x);
                  } else {
                     ArrayList var5x = new ArrayList();

                     for (int var6 = 0; var6 < var4x.size(); var6++) {
                        axO var7 = var6 == 0 ? null : (axO)var4x.get(var6 - 1);
                        axO var8 = (axO)var4x.get(var6);
                        axO var9 = var6 == var4x.size() - 1 ? null : (axO)var4x.get(var6 + 1);
                        String var10 = var3x.text.substring(var7 != null ? var7.blX() : 0, var8.blW());
                        String var11 = var3x.text.substring(var8.blW(), var8.blX());
                        String var12 = var9 == null ? var3x.text.substring(var8.blX()) : null;
                        var5x.add(new Xl.a(var10, var3x.aNY.ajK()));
                        Xu var13 = var3x.aNY
                           .ajK()
                           .c(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(LC.b("Click to create a Waypoint @ {0}", var8.toString())))
                           .c(UV.a.RUN_COMMAND, "/blcparsedwp " + var8.getX() + " " + var8.getY() + " " + var8.lg());
                        if (var2) {
                           var13.eu(true);
                        }

                        var5x.add(new Xl.a(var11, var13));
                        if (var12 != null) {
                           var5x.add(new Xl.a(var12, var3x.aNY.ajK()));
                        }
                     }

                     var3.set(true);
                     return var5x;
                  }
               }
            );
         if (var3.get()) {
            return var4;
         }
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      return null;
   }

   private List<axO> lb(String var1) {
      ArrayList var2 = new ArrayList();
      Matcher var3 = cmZ.matcher(var1);
      axO var4 = null;

      while (var3.find()) {
         int var5 = var3.start();
         int var6 = var3.end();
         if (var4 == null) {
            var4 = new axO(var5);
         }

         String[] var7 = var1.substring(var5, var6).replaceAll("[=:, ]+", " ").trim().split(" ");
         String var8 = var7[0];
         String var9 = var7[1];
         if (!var4.aa(var8, var9)) {
            if (var4.validate()) {
               var2.add(var4);
            }

            var4 = new axO(var5);
            var4.aa(var8, var9);
         }

         var4.hu(var6);
         if (var4.isComplete()) {
            if (var4.validate()) {
               var2.add(var4);
            }

            var4 = null;
         }
      }

      if (var4 != null && var4.validate()) {
         var2.add(var4);
      }

      var3 = cnb.matcher(var1);
      aMj var15 = new aMj();

      while (var3.find()) {
         int var16 = var3.start();
         int var18 = var3.end();
         var15.ranges.add(Pair.of(var16, var18));
         String var20 = var3.group("x");
         String var22 = var3.group("y");
         String var10 = var3.group("z");
         var4 = new axO(var16, var18);
         var4.aa("x", var20);
         var4.aa("y", var22);
         var4.aa("z", var10);
         if (var4.validate()) {
            var2.add(var4);
         }
      }

      var3 = cnc.matcher(var1);

      while (var3.find()) {
         int var17 = var3.start();
         int var19 = var3.end();
         if (!var15.ch(var17, var19)) {
            String var21 = var3.group("x");
            String var23 = var3.group("z");
            var4 = new axO(var17, var19);
            var4.aa("x", var21);
            var4.aa("z", var23);
            if (var4.validate()) {
               var2.add(var4);
            }
         }
      }

      var2.sort(Comparator.comparingInt(axO::blW));
      return var2;
   }
}
