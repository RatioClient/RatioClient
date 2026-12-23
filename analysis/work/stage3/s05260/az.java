package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.Ys;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class az extends Ys {
   private static final String bLA = "https://assets.badlion.net/mods/skyblock-trivia.json";
   private static final String bLB = "blc/skyblock/trivia.json";
   private static final Logger LOGGER = LogManager.getLogger(az.class);
   private transient Map<String, List<String>> bLC = new HashMap<>();
   private transient boolean bLD = false;
   private transient boolean bLE = false;
   private transient List<String> bLF = new ArrayList<>();
   private transient String bLG;

   public az() {
      super("Trivia Asker Solver", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      this.aVa();
      super.init();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableTriviaAskerSolver.isTrue() && asw.isInDungeon();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableTriviaAskerSolver.setValue(false);
      super.setDisabled();
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons();
   }

   public void A(Xl var1) {
      if (this.bLC != null) {
         String var2 = WY.getTextWithoutFormattingCodes(var1.ajo());
         if (!this.bLD
            || !var2.endsWith("answered the final question correctly!")
               && !var2.endsWith("chose the wrong answer! I shall never forget this moment of misrememberance.")) {
            if (!this.bLD) {
               if (var2.toLowerCase(Locale.ROOT).contains("[STATUE] Oruo the Omniscient".toLowerCase(Locale.ROOT))) {
                  this.bLD = true;
               }
            } else {
               if (var2.trim().contains("Question #")) {
                  this.bLE = true;
                  this.bLG = null;
                  return;
               }

               if (this.bLG == null && this.bLE) {
                  Pair var3 = this.iV(var2);
                  if ((Boolean)var3.getA()) {
                     this.bLG = (String)var3.getB();
                     if (this.bLG.equalsIgnoreCase("What SkyBlock year is it?")) {
                        this.bLF = Collections.singletonList("Year " + asA.baT());
                     } else {
                        this.bLF = this.iW(this.bLG);
                     }
                  }
               }
            }
         } else {
            this.cleanup();
         }
      }
   }

   public Pair<Boolean, String> iV(String var1) {
      var1 = var1.trim();

      for (Entry var3 : this.bLC.entrySet()) {
         if (var1.contains((CharSequence)var3.getKey())) {
            return Pair.of(true, var1);
         }
      }

      return Pair.of(false, null);
   }

   public List<String> aUY() {
      return this.bLF != null ? this.bLF : this.iW(this.bLG);
   }

   public List<String> iW(String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         Entry var2 = null;

         for (Entry var4 : this.bLC.entrySet()) {
            if (((String)var4.getKey()).equalsIgnoreCase(var1)) {
               var2 = var4;
               break;
            }
         }

         return var2 == null ? null : (List)var2.getValue();
      }
   }

   public boolean aUZ() {
      return this.bLD && this.bLE && this.isEnabled();
   }

   public String o(String var1, boolean var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      char var4 = var2 ? var3.triviaChatHighlightColor.getCode() : var3.triviaHoloHighlightColor.getCode();
      String var5 = var1;

      for (String var7 : this.bLF) {
         if (var1.contains(var7)) {
            int var8 = var1.indexOf(var7);
            if (var8 != -1) {
               String var9 = var1.substring(0, var8);
               String var10 = WY.getLastColors(var9);
               var5 = var9 + "§r§" + var4 + var5.substring(var8, var8 + var7.length()) + "§r" + var10 + var5.substring(var8 + var7.length());
            }
         }
      }

      return var5;
   }

   public Xl a(Xl var1, boolean var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      WY var4 = var2 ? var3.triviaChatHighlightColor : var3.triviaHoloHighlightColor;
      var1 = var1.aju();
      return this.a(null, var1, var4);
   }

   private Xl a(Xl var1, Xl var2, WY var3) {
      ArrayList var4 = new ArrayList<>(var2.ajr());
      ListIterator var5 = var4.listIterator();

      while (var5.hasNext()) {
         List var6 = this.b(var2, (Xl)var5.next(), var3);
         var5.remove();

         for (Xl var8 : var6) {
            var5.add(var8);
         }
      }

      var2.ajs();

      for (Xl var12 : var4) {
         var2.s(var12);
      }

      List var11 = this.c(var1, var2, var3);
      if (var11 == null) {
         return var2;
      } else {
         Xl var13 = net.badlion.clientcommon.util.ab.bBa();

         for (Xl var9 : var11) {
            var13.s(var9);
         }

         return var13;
      }
   }

   private List<Xl> b(Xl var1, Xl var2, WY var3) {
      List var4 = this.c(var1, var2, var3);
      return var4 != null ? var4 : Collections.singletonList(this.a(var1, var2, var3));
   }

   private List<Xl> c(Xl var1, Xl var2, WY var3) {
      String var4 = var2.getString();

      for (String var6 : this.bLF) {
         int var7 = var4.indexOf(var6);
         if (var7 != -1) {
            Xu var8 = var1 == null ? null : var1.ajw();
            Xu var9 = var2.ajw();
            Xl var10 = net.badlion.clientcommon.util.ab.mp(var4.substring(0, var7));
            var10.c(var9.ajK().d(var8));
            Xl var11 = net.badlion.clientcommon.util.ab.mp(var6);
            var11.c(var11.ajw().f(var3));
            Xl var12 = net.badlion.clientcommon.util.ab.mp(var4.substring(var7 + var6.length()));
            var12.c(var9.ajK().d(var8));
            return Arrays.asList(var10, var11, var12);
         }
      }

      return null;
   }

   private void aVa() {
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/skyblock-trivia.json", var1 -> {
         if (!var1.isSuccess()) {
            this.aVb();
            LOGGER.error("An error occurred while trying to load the trivia answers file!");
         } else {
            try {
               this.bLC = (Map<String, List<String>>)db.iQ.fromJson(var1.getContent(), new aA(this).getType());
            } catch (Exception var3) {
               LOGGER.error("Failed to parse trivia answers", var3);
            }
         }
      });
   }

   private void aVb() {
      try (InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/trivia.json")) {
         if (var1 == null) {
            LOGGER.error("Failed to load fallback trivia answers file!");
            return;
         }

         try (BufferedReader var3 = net.badlion.clientcommon.util.x.j(var1)) {
            this.bLC = (Map<String, List<String>>)db.iQ.fromJson(var3, new aB(this).getType());
         }
      } catch (Exception var34) {
         LOGGER.error("Failed to parse trivia answers", var34);
      }
   }

   private void cleanup() {
      this.bLG = null;
      this.bLE = false;
      this.bLD = false;
   }
}
