package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;

public class aph extends aiP {
   public static final String bEV = "HYPIXEL.NET";
   private static final Pattern bEW = Pattern.compile("Cookie Buff(?:§.)*(?:\\n(§.)*§7.+)*");
   private static final Pattern bEX = Pattern.compile("(?<firstPart>§e[A-Za-z ]+)(?<secondPart> §f[0-9dhms ]+)");
   private static final String bEY = "[^\\w ]";
   public static Pattern bEZ = Pattern.compile(
      "^\\[(?<sbLvl>\\d{1,3})\\] (?:\\[(?<rank>YOUTUBE|ADMIN)\\] )?(?<name>\\w{1,16})(?: (?<emblem>[^☀♲Ⓑቾ⚒])?(?<gamemode>[☀♲Ⓑ])?(?<faction>[ቾ⚒])?)?(?: \\((?<dungeonClass>\\w+)(?: (?<classLevelRoman>[IVXLC]+))?\\))?(?: (?<guest>\\[✌\\]))?$"
   );
   private String profileName;
   private List<apf> bFa;
   private Map<String, apl> bFb = new HashMap<>();
   @aiG
   private final ajZ.a bFc = new ajZ.a().aHW().b(Pattern.compile("Your profile was changed to: (?<name>([A-Za-z ]+)).*")).a((var1, var2) -> {
      String var3 = var2.group("name").trim();
      if (this.profileName == null || !this.profileName.equals(var3)) {
         ais.bhA.iz(var3);
      }
   });
   @aiG
   private final ajZ.a bFd = new ajZ.a().aHW().b(Pattern.compile("You are playing on profile: (?<name>([A-Za-z ]+)).*")).a((var1, var2) -> {
      String var3 = var2.group("name").trim();
      if (this.profileName == null || !this.profileName.equals(var3)) {
         ais.bhA.iz(var3);
      }
   });

   public List<apf> aSB() {
      return this.bFa;
   }

   @aiK(
      aDT = 5,
      aDR = true
   )
   private void parse() {
      boolean var1 = asw.isOnSkyblock();
      if (!var1 && this.bFa != null) {
         this.bFa = null;
      } else {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         VF var3 = db.minecraft.UY();
         List var4 = var3 == null ? Collections.emptyList() : var3.acU();
         ar(var4);
         if (!var2.isEnabled() || !var2.compactTabList.isTrue()) {
            this.bFa = null;
         } else if (var1) {
            if (db.minecraft.UP() == null) {
               this.bFa = null;
            } else if (var4.size() < 80) {
               this.bFa = null;
            } else {
               var4 = var4.subList(0, 80);
               List var5 = this.ap(var4);
               var5.add(this.aSC());
               this.aq(var5);
               this.bFa = new LinkedList<>();
               apf var6 = new apf();
               this.bFa.add(var6);
               this.a(var5, var6);
            }
         }
      }
   }

   private apd b(List<apd> var1, String var2) {
      for (apd var4 : var1) {
         if (var2.equals(var4.getTitle())) {
            return var4;
         }
      }

      return null;
   }

   public void iz(String var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      this.setProfileName(var1);
      ais.bhI.gR(var1);
      ais.bhJ.aQi();
      aqc.bNj.gR(var1);
      var2.aCA().aUz();
      FairySoulWaypoints.iP(var1);
      ais.bhY.gR(var1);
      if (var2.enableBaitList.isTrue()) {
         ais.bhw.aEo();
      }

      var2.deadCatWaypoints.aRv();
      var2.enigmaSoulWaypoints.aRv();
   }

   private List<apd> ap(List<VH> var1) {
      Wo var2 = db.minecraft.UT().afv();
      LinkedList var3 = new LinkedList();

      for (byte var4 = 0; var4 < var1.size(); var4 += 20) {
         String var5 = asB.ki(var2.a((VH)var1.get(var4)));
         apd var6 = this.b(var3, var5);
         if (var6 == null) {
            var6 = new apd(var5);
            var3.add(var6);
         }

         for (int var7 = var4 + 1; var7 < var1.size() && var7 < var4 + 20; var7++) {
            var6.iy(var2.a((VH)var1.get(var7)));
         }
      }

      return var3;
   }

   private apd aSC() {
      Wo var1 = db.minecraft.UT().afv();
      apd var2 = new apd("§2§lOther");
      Xl var3 = var1.afB();
      String var4 = var3 == null ? "" : var3.ajq();
      Matcher var5 = bEW.matcher(var4);
      if (var5.matches() && var5.group().contains("Not active!")) {
         var4 = var5.replaceAll("Cookie Buff \n§r§7Not Active");
      }

      for (String var7 : new ArrayList<>(Arrays.asList(var4.split("\n")))) {
         if (!var7.contains("HYPIXEL.NET")) {
            var5 = bEX.matcher(asB.kk(var7));
            if (var5.matches()) {
               String var8 = asB.ki(var5.group("firstPart"));
               if (!var8.contains("§l")) {
                  var8 = " " + var8;
               }

               var2.iy(var8);
               var7 = var5.group("secondPart");
            }

            var7 = asB.ki(var7);
            if (!var7.contains("§l")) {
               var7 = " " + var7;
            }

            var2.iy(var7);
         }
      }

      return var2;
   }

   private void aq(List<apd> var1) {
      for (apd var3 : var1) {
         ape var4 = null;

         for (String var6 : var3.aSy()) {
            if (asB.ki(var6).isEmpty()) {
               var4 = null;
            } else {
               if (var4 == null) {
                  var3.a(var4 = new ape(var3));
               }

               var4.iy(var6);
            }
         }
      }
   }

   private void a(List<apd> var1, apf var2) {
      String var3 = null;

      for (apd var5 : var1) {
         for (ape var7 : var5.aMh()) {
            int var8 = var7.size();
            boolean var9 = false;
            if (var3 != var7.aSz().getTitle()) {
               var9 = true;
               var8++;
            }

            int var10 = var2.size();
            if (var8 >= 12) {
               if (var10 >= 25) {
                  this.bFa.add(var2 = new apf());
                  var10 = 1;
               } else if (var2.size() > 0) {
                  var2.a(new apg("", apk.TEXT));
               }

               if (var9) {
                  var3 = var7.aSz().getTitle();
                  var2.a(new apg(var3, apk.TITLE));
                  var10++;
               }

               for (String var14 : var7.aSy()) {
                  if (var10 >= 25) {
                     this.bFa.add(var2 = new apf());
                     var10 = 1;
                  }

                  var2.a(new apg(var14, apk.fromLine(var14)));
                  var10++;
               }
            } else {
               if (var10 + var8 > 25) {
                  this.bFa.add(var2 = new apf());
               } else if (var2.size() > 0) {
                  var2.a(new apg("", apk.TEXT));
               }

               if (var9) {
                  var3 = var7.aSz().getTitle();
                  var2.a(new apg(var3, apk.TITLE));
               }

               for (String var12 : var7.aSy()) {
                  var2.a(new apg(var12, apk.fromLine(var12)));
               }
            }
         }
      }
   }

   public static void ar(List<VH> var0) {
      new ArrayList();
      new ArrayList();
      boolean var5 = false;
      ArrayList var6 = new ArrayList();
      apl var7 = null;
      boolean var8 = true;

      for (int var9 = 0; var9 < var0.size(); var9++) {
         VH var10 = (VH)var0.get(var9);
         if (var10 != null) {
            Xl var11 = var10.YU();
            if (var11 != null && var11.ajt() != null) {
               String var12 = var11.ajo();
               if (var12 != null) {
                  if (var12.startsWith("     ")) {
                     String var13 = var12.trim();
                     if ("Info".equals(var13)) {
                        var5 = true;
                     }
                  } else if (var5) {
                     if (var12.startsWith(" ")) {
                        var8 = true;
                        if (var7 != null) {
                           var7.M(var12, var11.ajq());
                        }
                     } else if (var12.trim().isEmpty()) {
                        var8 = true;
                     } else {
                        if (var8) {
                           var7 = new apl();
                           var7.iE(var12);
                           var6.add(var7);
                        } else {
                           var7.iE(var12);
                        }

                        var8 = false;
                     }
                  }

                  var12 = var12.trim();
                  if (var12.startsWith("Profile: ") && !asw.isInTheRift()) {
                     String var15 = var12.replace("Profile: ", "").replaceAll("[^\\w ]", "").trim();
                     if (var15.startsWith("Not Allowed")) {
                        var15 = "Not Allowed To Quit Skyblock Ever Again";
                     } else if (var15.startsWith("Complain")) {
                        var15 = "Complain Everyday";
                     }

                     if (!var15.equals(asw.getProfileName())) {
                        ais.bhA.iz(var15);
                     }
                  }
               }
            }
         }
      }

      ais.bhA.as(var6);
   }

   private void as(List<apl> var1) {
      HashMap var2 = new HashMap();

      for (apl var4 : var1) {
         var2.put(var4.getName(), var4);
      }

      this.bFb = var2;
   }

   public Optional<apl> iA(String var1) {
      return Optional.ofNullable(this.bFb.get(var1));
   }

   public static aph.a iB(String var0) {
      Matcher var1 = bEZ.matcher(var0);
      if (!var1.matches()) {
         return null;
      } else {
         int var2;
         try {
            var2 = Integer.parseInt(var1.group("sbLvl"));
         } catch (Exception var10) {
            return null;
         }

         String var3 = var1.group("rank");
         String var4 = var1.group("name");
         String var5 = var1.group("emblem");
         String var6 = var1.group("gamemode");
         String var7 = var1.group("faction");
         String var8 = var1.group("dungeonClass");
         String var9 = var1.group("classLevelRoman");
         return new aph.a(var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   private void setProfileName(String var1) {
      this.profileName = var1;
      asw.setProfileName(var1);
   }

   public String getProfileName() {
      return this.profileName;
   }

   public static class a {
      private final int level;
      private final String bFe;
      private final String playerName;
      private final String bFf;
      private final String bFg;
      private final String bFh;
      private final String bFi;
      private final String bFj;

      public a(int var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8) {
         this.level = var1;
         this.bFe = var2;
         this.playerName = var3;
         this.bFf = var4;
         this.bFg = var5;
         this.bFh = var6;
         this.bFi = var7;
         this.bFj = var8;
      }

      public int getLevel() {
         return this.level;
      }

      public String aSD() {
         return this.bFe;
      }

      public String getPlayerName() {
         return this.playerName;
      }

      public String aSE() {
         return this.bFf;
      }

      public String aSF() {
         return this.bFg;
      }

      public String aSG() {
         return this.bFh;
      }

      public String aSH() {
         return this.bFi;
      }

      public String aSI() {
         return this.bFj;
      }
   }
}
