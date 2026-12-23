package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amF extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(amF.class);
   private static final Pattern byh = Pattern.compile("^^\\s+\\+(?<amount>[\\d,]+) Copper");
   private static final Pattern byi = Pattern.compile("^\\s+\\+(?<amount>[\\d,]+) Garden Experience");
   private static final Pattern byj = Pattern.compile("^\\s+(?<itemName>.+?)( x(?<amount>[\\d,]+))?");
   private static final int byk = 29;
   private static final int byl = 13;
   private final amI bym = new amI();
   private final amE byn = new amE();
   private amF.a byo = null;

   @aiG
   private void e(fT var1) {
      if (db.minecraft.US() == null) {
         this.byo = null;
      } else {
         if (this.bym.isEnabled() || this.byn.isEnabled()) {
            if (this.aNE() && this.byo == null) {
               this.aND();
            }

            this.byn.KO();
         }
      }
   }

   @aiG
   private void b(fk var1) {
      if (this.byn.isEnabled() && this.aNE() && var1.kS() != null) {
         this.byn.b(var1);
      }
   }

   @aiG
   public void e(fo var1) {
      if (var1.lb()) {
         this.byo = null;
      }
   }

   public void c(Vg var1, List<String> var2) {
      if (!var1.isEmpty() && var1.aaG() && WY.getTextWithoutFormattingCodes(var1.getDisplayName()).trim().startsWith("Accept Offer")) {
         if (this.aNE() && this.byo != null && !this.byo.aNI().isEmpty()) {
            if (this.bym.isEnabled()) {
               this.bym.a(this.byo, var2);
            }

            if (this.byn.isEnabled()) {
               this.byn.ai(var2);
            }
         }
      }
   }

   private void aND() {
      ArrayList var1 = new ArrayList();
      int var2 = 0;
      int var3 = 0;
      UZ var4 = (UZ)db.minecraft.UP().Zb();
      Vg var5 = var4.cJ(29);
      List var6 = var5.dB(false);

      for (int var7 = 2; var7 < var6.size(); var7++) {
         String var8 = WY.getTextWithoutFormattingCodes((String)var6.get(var7));

         try {
            Matcher var9;
            if ((var9 = byi.matcher(var8)).matches() && var9.group("amount") != null) {
               var2 = Integer.parseInt(var9.group("amount"));
            }

            if ((var9 = byh.matcher(var8)).matches() && var9.group("amount") != null) {
               var3 = Integer.parseInt(var9.group("amount"));
            }

            if ((var9 = byj.matcher(var8)).matches() && var9.group("itemName") != null) {
               int var10 = 1;
               if (var9.group("amount") != null) {
                  var10 = Integer.parseInt(var9.group("amount"));
               }

               var1.add(new amJ(var9.group("itemName"), var10));
            }
         } catch (Exception var11) {
            LOGGER.error("error while trying to get visitor's offer data " + var11.getMessage());
            var3 = -1;
            var2 = -1;
         }
      }

      this.byo = new amF.a(var1, var2, var3, null);
   }

   public boolean aNE() {
      if (!this.byn.isEnabled() && !this.bym.isEnabled()) {
         return false;
      } else {
         UP var1 = db.minecraft.UP();
         if (var1 == null) {
            return false;
         } else if (!(var1.Zb() instanceof UZ)) {
            return false;
         } else {
            UZ var2 = (UZ)var1.Zb();
            if (var2.ZQ() == null) {
               return false;
            } else {
               String var3 = WY.getTextWithoutFormattingCodes(var2.ZQ());
               Vg var4 = var2.cJ(13);
               if (!var4.isEmpty() && var4.aaG() && WY.getTextWithoutFormattingCodes(var4.getDisplayName()).trim().startsWith(var3)) {
                  Vg var5 = var2.cJ(29);
                  return !var5.isEmpty() && var5.aaG() && WY.getTextWithoutFormattingCodes(var5.getDisplayName()).trim().startsWith("Accept Offer");
               } else {
                  return false;
               }
            }
         }
      }
   }

   public amF.a aNF() {
      return this.byo;
   }

   public static class a {
      private final List<amJ> byp;
      private final int byq;
      private final int byr;
      private int bys = 0;

      private a(List<amJ> var1, int var2, int var3) {
         this.byp = var1;
         this.byq = var2;
         this.byr = var3;
         this.aNG();
      }

      private void aNG() {
         int var1 = 0;

         for (amJ var3 : this.byp) {
            String var4 = var3.getName();
            var4 = var4.toUpperCase(Locale.ROOT).replace(" ", "_");
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var5 = ais.bhx.aGk().get(var4);
            if (var5 != null) {
               var1 = (int)(var1 + var5.average * var3.getCount());
            }
         }

         this.bys = var1;
      }

      public int aNH() {
         return this.bys;
      }

      public List<amJ> aNI() {
         return this.byp;
      }

      public int aNJ() {
         return this.byq;
      }

      public int aNK() {
         return this.byr;
      }
   }
}
