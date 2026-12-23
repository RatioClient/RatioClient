package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class SZ {
   private static final Logger LOGGER = LogManager.getLogger(SZ.class);
   private final aMQ aJG;
   private final AtomicReference<Wr> aJH = new AtomicReference<>();
   private final PP aJI;
   private final int maxY;

   public SZ(aMQ var1, Wr var2) {
      this(var1, var2, null, null);
   }

   public SZ(aMQ var1, Wr var2, @Nullable aNr var3, @Nullable Integer var4) {
      this.aJG = var1;
      Ta var5 = new Ta(this, Collections.singletonList("shaders/lang/"), var1);
      String var6 = PP.aGA.translate("of.options.shaderOptionsTitle");
      if (var3 != null && var3.name != null) {
         String var7 = this.a("screen." + var3.name, var3.name, var5);
         var6 = var6 + " (" + var7 + ")";
      }

      this.aJI = db.jd.abS().Tn();
      this.aJI.cx(1000);
      this.aJI.a(var6, -1, new Qa(0, 15).TC().TB());
      Collection var11 = var1.bGJ();
      if (var11 != null && !var11.isEmpty()) {
         aNn var8 = var1.bGK() == null ? null : var1.bGK().cSH.get();
         int var9;
         if (var8 == null) {
            var9 = this.a(var11, var5, null);
         } else {
            var9 = this.a(var3, var11, var5, var8);
         }

         if (var4 == null) {
            var4 = var9;
         } else {
            var4 = Math.max(var9, var4);
         }
      }

      if (var4 == null) {
         var4 = 100;
      }

      this.maxY = var4;
      PP.a var12 = PP.a.aGJ;
      this.aJI.a(PP.aGA.translate("controls.reset"), new Qa(-var12.width / 2 - 10, var4 + 5).TC().Tz(), var12, new Tf(this, var1, var2, var3));
      this.aJI.a(PP.aGA.translate("gui.done"), new Qa(var12.width / 2 + 10, var4 + 5).TC().Tz(), var12, new Tg(this, var2));

      try {
         var1.close();
      } catch (IOException var10) {
         LOGGER.throwing(var10);
      }

      this.aJI.b(new Th(this, var1, var2, var3));
      this.aJI.b(new Ti(this, var3, var1));
      PO var13 = this.aJI.Tq();
      var13.setId("shaderOptions");
      this.aJH.set(var13.dd());
      db.minecraft.k(var13.dd());
   }

   private int a(@Nullable aNr var1, Collection<aMR> var2, Uh var3, aNn var4) {
      if (var1 == null) {
         aNr var5 = var4.cSV;
         if (var5.Ga().isEmpty() && var4.cSW.isEmpty()) {
            return this.a(var2, var3, var4.cSX);
         }

         if (var5.Ga().isEmpty()) {
            return this.a(PP.a.aGI, var4.cSW.entrySet(), var5.getColumns(), new Tj(this, var3));
         }

         var1 = var5;
      }

      LinkedHashSet var10 = new LinkedHashSet<>(var1.Ga());
      if (var1.bGX()) {
         HashSet var6 = new HashSet<>(var4.cSV.Ga());

         for (aNr var8 : var4.cSW.values()) {
            var6.addAll(var8.Ga());
         }

         HashSet var11 = new HashSet();

         for (aNs var9 : var6) {
            if (var9.cTc == aNs.a.OPTION) {
               var11.add(var9.name);
            }
         }

         for (aMR var14 : var2) {
            if (!var11.contains(var14.fieldName)) {
               var10.add(new aNs(var14.fieldName, aNs.a.OPTION));
            }
         }
      }

      return this.a(PP.a.aGI, var10, var1.getColumns(), new Tl(this, var2, var4, var3));
   }

   private int a(Collection<aMR> var1, Uh var2, @Nullable Set<String> var3) {
      return this.a(PP.a.aGI, var1, 2, new Tp(this, var3, var2));
   }

   private void a(Qa var1, PP.a var2, aMR var3, boolean var4, Uh var5) {
      String var6 = this.a("option." + var3.fieldName + ".comment", null, var5);
      String[] var7;
      if (var6 == null) {
         var7 = var3.cRI;
      } else {
         var7 = var6.split("\\.\\s+");
      }

      String var8 = "§e'" + this.a(var3.fieldName, null, var5, var2, false) + "'";
      if (var3.bGQ()) {
         var8 = var8 + " §7(ambiguous)";
      }

      if (var7 != null && var7.length != 0) {
         String[] var9 = new String[var7.length + 1];
         var9[0] = var8;
         System.arraycopy(var7, 0, var9, 1, var7.length);
         var7 = var9;
      } else {
         var7 = new String[]{var8};
      }

      Tq var14 = new Tq(this, var3, var5, var2);
      if (var4) {
         AtomicReference var10 = new AtomicReference();
         Tb var11 = new Tb(this, var3, var10);
         if (var3.cRJ != null && var3.cRJ.length != 0) {
            this.a(var1, var2, var7, var3.cRJ, var14, var11);
         } else {
            this.a(var1, var2, var7, new String[]{""}, var14, var11);
            this.aJI.Tp().setDisabled(true);
         }

         Qg var12 = (Qg)this.aJI.Tp();
         var10.set(var12);
         var12.u(var3.bGO());
      } else {
         AtomicReference var15 = new AtomicReference();
         Tc var16 = new Tc(this, var3, var15);
         if (var3.cRJ == null) {
            this.b(var1, var2, var7, new String[]{"ON", "OFF"}, var14, var16);
         } else if (var3.cRJ.length == 0) {
            this.b(var1, var2, var7, new String[]{""}, var14, var16);
            this.aJI.Tp().setDisabled(true);
         } else {
            this.b(var1, var2, var7, var3.cRJ, var14, var16);
         }

         Qd var17 = (Qd)this.aJI.Tp();
         var15.set(var17);
         var17.s(var3.bGO());
         var17.c(new Td(this, var17, var16));
      }

      if (var3.bGQ()) {
         this.aJI.Tp().setDisabled(true);
      }
   }

   private <O> int a(PP.a var1, Collection<O> var2, int var3, SZ.a<O> var4) {
      byte var5 = 12;
      byte var6 = 43;
      byte var7 = 30;
      int var8 = var2.size();
      int var9 = (db.minecraft.UJ() - 12) / (var1.width + 1);
      int var10 = (db.minecraft.UK() - 73) / (var1.height + 1);
      int var11 = Math.max(var3, Math.min((int)Math.round((double)var8 / var10), var9));
      int var12 = -((var1.width + 1) / 2) * (var11 - 1);
      int var13 = var12;
      int var14 = 30;
      int var15 = 0;
      int var16 = 0;

      for (Object var18 : var2) {
         if (var4.a(new Qa(var13, var14).Tz().TC(), var1, var18)) {
            var13 += var1.width + 1;
            var15++;
            var16 = Math.max(var16, var14);
            if (var15 == var11) {
               var15 = 0;
               var13 = var12;
               var14 += var1.height + 1;
            }
         }
      }

      return var16 + var1.height;
   }

   private <V> void a(Qa var1, PP.a var2, @Nullable String[] var3, V[] var4, Um<V> var5, Ui<V> var6) {
      this.aJI.a(var1, var2, var4, var5, var6);
      if (var3 != null && var3.length != 0) {
         this.aJI.a(false, var3);
      }
   }

   private <V> void b(Qa var1, PP.a var2, @Nullable String[] var3, V[] var4, Um<V> var5, Ui<V> var6) {
      this.aJI.b(var1, var2, var4, var5, var6);
      if (var3 != null && var3.length != 0) {
         this.aJI.a(false, var3);
      }
   }

   private void a(Qa var1, PP.a var2, String var3, @Nullable String[] var4, Ui<String> var5) {
      this.aJI.a(var3, var1, var2, var5);
      if (var4 != null && var4.length != 0) {
         this.aJI.a(false, var4);
      }
   }

   private String a(String var1, @Nullable String var2, Uh var3, PP.a var4, boolean var5) {
      String var6 = this.a("option." + var1, var1, var3);
      String var7 = this.a("prefix." + var1, "", var3);
      String var8 = this.a("suffix." + var1, "", var3);
      String var9 = var2 == null ? "" : this.a("value." + var1 + "." + var2, null, var3);
      if (var9 == null) {
         var9 = this.a("value." + var1 + "." + var2 + "f", var2, var3);
      }

      if (!var9.trim().isEmpty()) {
         var9 = ": " + var7 + var9 + var8;
      }

      String var10 = var6 + var9;
      return !var5 ? var10 : this.i(var10, var4.width - 3);
   }

   private String i(String var1, int var2) {
      boolean var4 = true;
      int var5 = var1.lastIndexOf(":");
      if (var5 == -1) {
         var5 = var1.length() - 1;
      }

      StringBuilder var6 = new StringBuilder(var1);

      boolean var3;
      while (var5 > 0 & (var3 = db.minecraft.UO().cq(var6.toString()) >= var2)) {
         if (var4) {
            var4 = false;
            var6.setLength(0);
            var6.append(var1.replace(": ", ":").replaceAll("\\.+", "").replaceAll("\\s+", " "));
            var5 = var6.toString().lastIndexOf(":");
            if (var5 == -1) {
               var5 = var6.length() - 1;
            }
         } else {
            int var7 = var5--;
            char var8 = var6.charAt(var7);
            char var9 = var6.charAt(var5);
            if (!Character.isWhitespace(var9)) {
               char var10 = Character.toLowerCase(var8);
               if (var10 == 'a' || var10 == 'e' || var10 == 'i' || var10 == 'o' || var10 == 'u') {
                  var6.deleteCharAt(var7);
               }
            }
         }
      }

      if (var3) {
         List var11 = db.minecraft.UO().l(var1, var2 - 8);
         if (var11.size() > 1) {
            var6.setLength(0);
            var6.append((String)var11.get(0)).append("...");
         }
      }

      return var6.toString();
   }

   private String a(String var1, String var2, Uh var3) {
      String var4 = var3.translate(var1);
      return !var1.equals(var4) && var4 != null ? var4 : var2;
   }

   private interface a<O> {
      boolean a(Qa var1, PP.a var2, O var3);
   }
}
