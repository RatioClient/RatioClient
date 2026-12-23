package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class asj extends aiP {
   private static final Pattern bWq = Pattern.compile(" {2}([+-][\\d,]+) ((?:\\w+ )+)\\((?:\\w+ )+Sack\\)");
   private final transient Map<String, Map<String, Integer>> bWr = new HashMap<>();
   @aiG
   private final ajZ.a bWs = new ajZ.a()
      .b(Pattern.compile("\\[Sacks\\] (?:\\+([\\d,]+) items?|(-[\\d,]+) items?|\\+([\\d,]+) items?, (-[\\d,]+) items?)\\. \\(Last \\d+s\\.\\)"))
      .aHW()
      .a((var1, var2) -> {
         HashSet var3 = new HashSet();

         for (Xl var5 : var1.qE.ajr()) {
            if (var5.ajw().ajL() != null && var5.ajw().ajL().ZM() && var5.getString().contains("item")) {
               Xl var6 = var5.ajw().ajL().ZP();
               String[] var7 = var6.ajp().split("\n");

               for (String var11 : var7) {
                  Matcher var12 = bWq.matcher(var11);
                  if (var12.matches()) {
                     int var13;
                     try {
                        var13 = Integer.parseInt(var12.group(1).replace("+", "").replace(",", ""));
                     } catch (NumberFormatException var16) {
                        continue;
                     }

                     String var14 = var12.group(2).trim();
                     String var15 = ais.bhx.aGb().get(var14);
                     if (var15 != null && (var13 > 0 ? var3.add("+" + var15) : var3.add("-" + var15))) {
                        this.A(var15, var13);
                     }
                  }
               }
            }
         }
      });

   public asj() {
      ais.bgW.a("sack-tracker", var1 -> {
         for (anU.a var3 : var1.allProfiles) {
            HashMap var4 = new HashMap();

            for (Entry var6 : new aKy(var3.thePlayer).mN("inventory").mN("sacks_counts").asMap().entrySet()) {
               ((aKy)var6.getValue()).bEt().ifPresent(var2 -> {
                  Integer var10000 = var4.put(var6.getKey(), var2);
               });
            }

            this.bWr.put(var3.cuteName, var4);
         }
      });
   }

   private void A(String var1, int var2) {
      this.baD().compute(var1, (var1x, var2x) -> var2x == null ? var2 : var2x + var2);
      db.getInstance().getActiveModProfile().passEvent(new fP(var1, var2));
   }

   public Map<String, Integer> baD() {
      return this.bWr.computeIfAbsent(asw.getProfileName(), var0 -> new HashMap<>());
   }

   public int jU(String var1) {
      return this.baD().getOrDefault(var1, 0);
   }
}
