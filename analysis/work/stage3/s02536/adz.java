package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

@aBN
public abstract class adz {
   static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat("dd/MM/yyyy");
   private static final DecimalFormat FORMAT = (DecimalFormat)NumberFormat.getInstance(Locale.US);
   protected final transient acH settings;
   protected int tipsSent = 0;
   protected int tipsReceived = 0;
   protected int xpSent = 0;
   protected int xpReceived = 0;
   Map<String, ady> gameStatistics = new ConcurrentHashMap<>();

   public adz() {
      this.settings = aaN.aTJ;
   }

   public String atW() {
      return FORMAT.format(this.atX());
   }

   public int atX() {
      return this.tipsSent + this.tipsReceived;
   }

   public String atY() {
      return FORMAT.format(this.atZ());
   }

   public int atZ() {
      return this.tipsSent;
   }

   public void em(int var1) {
      this.tipsSent += var1;
   }

   public void en(int var1) {
      this.eq(var1);
      this.em(var1 / this.settings.atl());
   }

   public String aua() {
      return FORMAT.format(this.aub());
   }

   public int aub() {
      return this.tipsReceived;
   }

   public void eo(int var1) {
      this.tipsReceived += var1;
   }

   public void ep(int var1) {
      this.er(var1);
      this.eo(var1 / this.settings.atm());
   }

   public String auc() {
      return FORMAT.format(this.aud());
   }

   public int aud() {
      return this.xpSent + this.xpReceived;
   }

   public String aue() {
      return FORMAT.format(this.auf());
   }

   public int auf() {
      return this.xpSent;
   }

   public void eq(int var1) {
      this.xpSent += var1;
   }

   public String aug() {
      return FORMAT.format(this.auh());
   }

   public int auh() {
      return this.xpReceived;
   }

   public void er(int var1) {
      this.xpReceived += var1;
   }

   public Map<String, ady> aui() {
      return this.gameStatistics;
   }

   public void v(String var1, int var2) {
      this.e(var1, var2, 0);
   }

   public void w(String var1, int var2) {
      this.e(var1, 0, var2);
   }

   public void e(String var1, int var2, int var3) {
      this.a(var1, new ady(var2, var3));
   }

   protected void a(String var1, ady var2) {
      var2 = new ady(var2);

      for (acH.b var4 : this.settings.ato()) {
         if (var1.equals(var4.getName())) {
            for (String var6 : var4.atu()) {
               this.a(var6, var2);
            }

            return;
         }
      }

      for (acH.a var11 : this.settings.atp()) {
         for (String var13 : var11.ats()) {
            if (var1.equals(var13)) {
               for (String var8 : var11.att()) {
                  this.a(var8, var2);
               }

               return;
            }
         }
      }

      this.a(this.gameStatistics, var1, var2, new adA(this));
   }

   private <K, V> void a(Map<K, V> var1, K var2, V var3, adL<? super V, ? super V, ? extends V> var4) {
      Objects.requireNonNull(var4);
      Objects.requireNonNull(var3);
      Object var5 = var1.get(var2);
      Object var6 = var5 == null ? var3 : var4.apply(var5, var3);
      if (var6 == null) {
         var1.remove(var2);
      } else {
         var1.put(var2, var6);
      }
   }

   public adz a(adz var1) {
      this.tipsSent = this.tipsSent + var1.tipsSent;
      this.tipsReceived = this.tipsReceived + var1.tipsReceived;
      this.xpSent = this.xpSent + var1.xpSent;
      this.xpReceived = this.xpReceived + var1.xpReceived;

      for (Entry var3 : var1.gameStatistics.entrySet()) {
         this.a((String)var3.getKey(), (ady)var3.getValue());
      }

      return this;
   }

   public void print() {
      acB var1 = aaN.aTz;
      var1.asZ();
      ArrayList var2 = new ArrayList<>(this.gameStatistics.entrySet());
      Collections.sort(var2, new adB(this));

      for (Entry var4 : var2) {
         String var5 = (String)var4.getKey();
         ady var6 = (ady)var4.getValue();
         var1.fv("command.stats").a("coins", new adC(this, var5, var6));
      }

      var1.fv("command.stats").a("tips", new adE(this)).a("xp", new adD(this));
      if (this instanceof adF) {
         var1.m("command.stats.date", ((adF)this).auj());
      } else if (this instanceof adG) {
         adG var7 = (adG)this;
         var1.m("command.stats.dateRange", var7.aun(), var7.auo());
      }

      var1.asZ();
   }
}
