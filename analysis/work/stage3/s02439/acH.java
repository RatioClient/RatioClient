package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

@aBN
public class acH {
   private adQ latestVersion;
   private List<adR> versions;
   private String hypixelHeader;
   private int xpPerTipSent;
   private int xpPerTipReceived;
   private Date xpChangeDate;
   private List<acH.b> gameGroups;
   private List<acH.a> gameAliases;
   private List<adj> messages;
   private List<adl> statsMessages;

   public adQ atj() {
      return this.latestVersion;
   }

   public adR a(adQ var1) {
      for (adR var3 : this.versions) {
         if (var3.auu().equals(var1)) {
            return var3;
         }
      }

      return new adR(var1, adR.a.OPTIONAL, "&cVersion not found.");
   }

   public List<adR> b(adQ var1) {
      LinkedList var2 = new LinkedList();

      for (adR var4 : this.versions) {
         adQ var5 = var4.auu();
         if (var5.d(var1) > 0 && var5.d(this.latestVersion) < 1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public String atk() {
      return this.hypixelHeader;
   }

   public int atl() {
      return this.xpPerTipSent;
   }

   public int atm() {
      return this.xpPerTipReceived;
   }

   public Date atn() {
      return this.xpChangeDate;
   }

   public List<acH.b> ato() {
      return this.gameGroups;
   }

   public List<acH.a> atp() {
      return this.gameAliases;
   }

   public List<adj> atq() {
      return this.messages;
   }

   public List<adl> atr() {
      return this.statsMessages;
   }

   @aBN
   public static class a {
      private String alias;
      private List<String> aliases;
      private String game;
      private List<String> games;

      public List<String> ats() {
         return this.alias != null ? Collections.singletonList(this.alias) : this.aliases;
      }

      public List<String> att() {
         return this.game != null ? Collections.singletonList(this.game) : this.games;
      }
   }

   @aBN
   public static class b {
      private String name;
      private Set<String> games;

      public String getName() {
         return this.name;
      }

      public Set<String> atu() {
         return this.games;
      }
   }
}
