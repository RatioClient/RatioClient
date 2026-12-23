package net.badlion.a;
import mc.*;


import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class anQ {
   private static final Pattern bCw = Pattern.compile("[^0-9]");
   private static final Pattern bCx = Pattern.compile("[A-Za-z ]* (?<seconds>[0-9]*)s");
   public static final anQ.a bCy = new anQ.a(anP.RADIANT, 20, null);
   private Map<anP, anQ.a> bCz = new HashMap<>();

   private void a(anP var1, int var2) {
      this.bCz.put(var1, new anQ.a(var1, var2, null));
   }

   public anQ.a aQI() {
      Entry<anP, anQ.a> var1 = null;

      for (Entry<anP, anQ.a> var3 : this.bCz.entrySet()) {
         if (((anQ.a)var3.getValue()).timestamp + 100L > System.currentTimeMillis()) {
            if (var1 == null) {
               var1 = var3;
            } else if (var1.getKey().compareTo(var3.getKey()) < 0) {
               var1 = var3;
            }
         }
      }

      return var1 == null ? null : (anQ.a)var1.getValue();
   }

   public void G(UI var1) {
      if (var1.WM()) {
         String var2 = var1.WN().replace("§r", "");
         anP var3 = anP.getByDisplayname(var2);
         if (var3 != null && db.minecraft.UP() != null && var3.isInRadius(var1.f(db.minecraft.UP()))) {
            var2 = WY.getTextWithoutFormattingCodes(var2);
            Matcher var4 = bCx.matcher(var2);
            if (var4.matches()) {
               String var5 = var4.group("seconds");

               try {
                  this.a(var3, Integer.parseInt(var5));
               } catch (NumberFormatException var7) {
               }
            }
         }
      }

      if (var1.XB() != null && !var1.XB().isEmpty()) {
         Vg var9 = var1.XB();
         asA.ah(var9).ifPresent(var2x -> {
            anP var3x;
            if (var2x.endsWith("/22e2bf6c1ec330247927ba63479e5872ac66b06903c86c82b52dac9f1c971458")) {
               var3x = anP.WARNING_FLARE;
            } else if (var2x.endsWith("/9d2bf9864720d87fd06b84efa80b795c48ed539b16523c3b1f1990b40c003f6b")) {
               var3x = anP.ALERT_FLARE;
            } else {
               if (!var2x.endsWith("/c0062cc98ebda72a6a4b89783adcef2815b483a01d73ea87b3df76072a89d13b")) {
                  return;
               }

               var3x = anP.SOS_FLARE;
            }

            if (var3x.isInRadius(var1.f(db.minecraft.UP()))) {
               this.a(var3x, 1);
            }
         });
      }
   }

   public static String il(String var0) {
      return bCw.matcher(var0).replaceAll("");
   }

   public static class a {
      private final anP bCA;
      private final int bCB;
      private final long timestamp;

      private a(anP var1, int var2) {
         this.bCA = var1;
         this.bCB = var2;
         this.timestamp = System.currentTimeMillis();
      }

      a(net.badlion.a.anP v0,  int v1,  net.badlion.a.anR v2) {
         this(v0, v1);
      }

      public anP aQJ() {
         return this.bCA;
      }

      public int getSeconds() {
         return this.bCB;
      }
   }
}
