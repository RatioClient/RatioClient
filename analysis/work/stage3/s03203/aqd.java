package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class aqd extends yM {
   private static final Pattern bNq = Pattern.compile("^(.{1,30}) (.{1,30})");
   private static final int bNr = 60;
   private final EN<?> BI;
   private final zu<?> bNs;
   private final Wq bNt;
   private final boolean bNu;

   public aqd(Wq var1, boolean var2) {
      this.bNt = var1;
      this.bNu = var2;
      this.bQ("skyblock-ahbz-customsearch");
      zu var3 = ((Ab)new Ab().bT("ahbz-customsearch"))
         .d(
            new zu[]{
               new Ah(LC.b("Enter Query:")).bT("ahbz-customsearch-title"),
               new zt()
                  .bT("ahbz-customsearch-searchbar")
                  .d(
                     new zu[]{
                        this.BI = new EN<EN<?>>(var1x -> this.aWa(), this::aK).bT("ahbz-customsearch-search-field"),
                        ((AC)new AC("ahbz-customsearch-search", gP.vr).f(() -> this.aK(this.BI.Eg().DU()))).b(Ae.a.BOTH)
                     }
                  ),
               this.bNs = new Ab().bT("ahbz-customsearch-autocompletions"),
               new Ah(LC.b("Past Searches:")).bT("ahbz-customsearch-title"),
               ((Ab)new Ab().bT("ahbz-customsearch-pastsearches")).l(this.aVZ())
            }
         );
      this.BI.Eg().bf(60);
      this.BI.Eg().cb(true);
      this.c(new zu[]{var3});
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void Y(boolean var1) {
      this.aK("");
   }

   private void aK(String var1) {
      aqe.bNv = true;
      var1 = var1.trim();
      if (!var1.isEmpty()) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         Deque var3 = this.bNu ? var2.pastAhSearches : var2.pastBzSearches;
         var3.remove(var1);
         if (var3.size() == 5) {
            var3.removeLast();
         }

         var3.offerFirst(var1);
      }

      if (!var1.isEmpty()) {
         Wo var6 = db.minecraft.UT().afv();
         Xl var8 = var6.afB();
         if (var8 != null && !var8.ajo().contains("Cookie Buff\nNot active")) {
            String var10 = this.bNu ? "/ahsearch " : "/bz ";
            db.minecraft.UP().dP(var10 + var1);
            return;
         }
      }

      Xl[] var7 = this.bNt.afH();
      byte var9 = 30;
      if (var1.length() > var9) {
         Matcher var4 = bNq.matcher(var1);
         if (var4.matches()) {
            var7[0] = net.badlion.clientcommon.util.ab.mp(var4.group(1));
            var7[1] = net.badlion.clientcommon.util.ab.mp(var4.group(2));
         } else {
            var7[0] = net.badlion.clientcommon.util.ab.mp(var1.substring(0, var9 - 1));
         }
      } else {
         var7[0] = net.badlion.clientcommon.util.ab.mp(var1);
      }

      this.bNt.a(var7);
      this.bNt.close();
      if (!(db.minecraft.UP().Zb() instanceof UZ)) {
         db.minecraft.UP().Zi();
      }
   }

   private List<zu<?>> aVZ() {
      ArrayList var1 = new ArrayList();
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();

      for (String var5 : this.bNu ? var2.pastAhSearches : var2.pastBzSearches) {
         var1.add(new AO("ahbz-customsearch-pastsearches-button", var5).f(() -> this.aK(var5)));
      }

      return var1;
   }

   private void aWa() {
      if (this.BI != null) {
         String var1 = this.BI.Eg().DU();

         for (zu var3 : this.bNs.getChildren()) {
            var3.rE();
         }

         this.bNs.Bi();
         if (!var1.isEmpty()) {
            for (aoH var8 : ais.bhx.m(var1, this.bNu)) {
               List var4 = var8.BB().dB(false);
               String var5 = var4.size() >= 2 ? (String)var4.get(1) : var8.getInternalName();
               String var6 = var8.ix(var5);
               this.bNs.y(new Gb(var8.BB(), var6).f(() -> this.aK(WY.getTextWithoutFormattingCodes(var6))));
            }
         }

         this.bNs.Bl();
      }
   }
}
