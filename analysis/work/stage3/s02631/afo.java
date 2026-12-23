package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afo {
   private static final Logger LOGGER = LogManager.getLogger(afo.class);
   private static final Pattern bbm = Pattern.compile("We've generated a random username for you: \\s*(?<nick>\\S+)");
   private final List<afm> bbn = new ArrayList<>();
   private final Cache<String, String> bbo = Caffeine.newBuilder().expireAfterAccess(5L, TimeUnit.MINUTES).maximumSize(5000L).build();
   private final Cache<Xl, Xl> bbp = Caffeine.newBuilder().expireAfterAccess(5L, TimeUnit.MINUTES).maximumSize(5000L).build();
   private final Set<String> bbq = new HashSet<>();
   private final List<Integer> bbr = new ArrayList<>(128);
   private int bbs;

   void a(afn var1) {
      Wr var2 = db.minecraft.US();
      if (var2 != null && var2.afK()) {
         VO var3 = var2.afL();
         int var4 = var2.afM();
         if (var3 != null && var4 < var3.adA()) {
            try {
               String var5 = var3.cZ(var4);
               if (var5 == null || var5.trim().isEmpty()) {
                  return;
               }

               try {
                  var5 = db.jd.dW(var5).ajo();
               } catch (NullPointerException | JsonSyntaxException var12) {
               }

               var5 = WY.getTextWithoutFormattingCodes(var5.replace("\n", " "));
               Matcher var6 = bbm.matcher(var5);
               if (var6.find()) {
                  String var7 = var6.group("nick");
                  this.z(var7, db.minecraft.lT().getUsername());
               }
            } catch (Exception var13) {
               LOGGER.warn("Failed to replace nick in book : " + var13.getMessage(), var13);
            }
         }
      }

      VF var14 = db.minecraft.UY();
      if (var14 != null) {
         VL var15 = db.minecraft.lT();
         UUID var17 = var15.getPlayerUUID();
         String var18 = var15.getUsername();

         for (VH var8 : var14.acT()) {
            UUID var9 = var8.getId();
            String var10 = var8.getName();
            boolean var11 = var9 != null && var9.equals(var17);
            if (var1.hideOwnName.isTrue() && var11 && !var1.selfName.isEmpty()) {
               this.z(var10, var1.selfName);
            } else if (var1.hideOwnName.isFalse() && var11) {
               if (!var10.equalsIgnoreCase(var18)) {
                  this.z(var10, var18);
               }
            } else if (var1.hideOtherNames.isTrue()) {
               this.z(var10, afn.wordManager.a(var1, var10));
            }
         }
      }
   }

   public String[] a(String[] var1, String var2) {
      afn var3 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
      if (var3.isEnabled() && !var3.hideNames.isFalse()) {
         String[] var4 = var2.split(" ");
         String var5 = var4[var4.length - 1];
         ArrayList var6 = new ArrayList();

         for (int var7 = 0; var7 < var1.length; var7++) {
            var1[var7] = this.apply(var1[var7]);
         }

         for (afm var8 : this.bbn) {
            if (var8.axn().toLowerCase(Locale.ROOT).startsWith(var5.toLowerCase(Locale.ROOT))) {
               var6.add(var8.axn());
            }
         }

         HashSet var10 = Sets.newHashSet(var1);
         var10.addAll(var6);
         return var10.toArray(new String[0]);
      } else {
         return var1;
      }
   }

   public String fS(String var1) {
      afn var2 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
      if (var2.isEnabled() && !var2.hideNames.isFalse()) {
         for (afm var4 : this.bbn) {
            var1 = var4.axm().matcher(var1).replaceAll(Matcher.quoteReplacement(var4.axl()));
         }

         return var1;
      } else {
         return var1;
      }
   }

   @aBP
   public String apply(String var1) {
      if (var1 == null) {
         return null;
      } else {
         Yl var2 = db.getInstance().getWrapper().getActiveModProfile();
         if (var2 == null) {
            return var1;
         } else {
            afn var3 = var2.getNickHider();
            if (var3.isEnabled() && !var3.hideNames.isFalse()) {
               String var4 = (String)this.bbo.getIfPresent(var1);
               if (var4 == null) {
                  var4 = this.fT(var1);
                  this.bbo.put(var1, var4);
               }

               return var4;
            } else {
               return var1;
            }
         }
      }
   }

   @aBP
   public Xl apply(Xl var1) {
      if (var1 == null) {
         return null;
      } else {
         Yl var2 = db.getInstance().getWrapper().getActiveModProfile();
         if (var2 == null) {
            return var1;
         } else {
            afn var3 = var2.getNickHider();
            if (var3.isEnabled() && !var3.hideNames.isFalse()) {
               Xl var4 = (Xl)this.bbp.getIfPresent(var1);
               if (var4 == null) {
                  var4 = var1.aju().b(new afp(this));
                  this.bbp.put(var1, var4);
               }

               return var4;
            } else {
               return var1;
            }
         }
      }
   }

   private String fT(String var1) {
      int var2 = 0;
      int var3 = 0;

      for (afm var5 : this.bbn) {
         if (var5.axk().matcher(var1).find()) {
            if (var3 >= this.bbr.size()) {
               this.bbr.add(var2);
            } else {
               this.bbr.set(var3, var2);
            }

            var3++;
         }

         var2++;
      }

      var2 = 0;

      for (int var9 : this.bbr) {
         if (++var2 > var3) {
            break;
         }

         afm var6 = this.bbn.get(var9);
         var1 = var6.axk().matcher(var1).replaceAll(Matcher.quoteReplacement(var6.axn()));
      }

      return var1;
   }

   void reset() {
      this.bbn.clear();
      this.bbo.invalidateAll();
      this.bbp.invalidateAll();
      this.bbq.clear();
      this.bbr.clear();
      this.axp();
   }

   private void z(String var1, String var2) {
      String var3 = var1.toLowerCase(Locale.ROOT);
      if (!this.bbq.contains(var3)) {
         if (!var1.isEmpty() && !var1.contains(" ")) {
            this.bbq.add(var3);
            byte var4 = 66;
            String var5 = "\\b" + Pattern.quote(var2) + "\\b";
            afm var6 = new afm(Pattern.compile(Pattern.quote(var1), var4), var1, Pattern.compile(var5, var4), var2);
            this.bbn.add(var6);
            Collections.sort(this.bbn, new afq(this));
            this.bbo.invalidateAll();
            this.bbp.invalidateAll();
            this.axp();
         }
      }
   }

   public int axo() {
      return this.bbs;
   }

   public void axp() {
      this.bbs++;
   }

   public boolean isActive() {
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      if (var1 == null) {
         return false;
      } else {
         afn var2 = var1.getNickHider();
         return var2.isEnabled() && !var2.hideNames.isFalse();
      }
   }
}
