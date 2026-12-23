package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amC extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(amC.class);
   private static final String bxM = "blc/skyblock/CropMilestones.json";
   private static final Pattern bxN = Pattern.compile(" (?<crop>[\\w ]+) (?<level>\\d+): (?<percent>\\d+(?:.\\d+)?)%");
   private static Map<XS, Integer[]> bxO = new HashMap<>();
   private final Map<String, Map<XS, amC.b>> bxP = new HashMap<>();
   private XS bxQ = null;
   private boolean bxR = true;
   private int bxS = 0;
   private String bxT = null;
   private boolean bxU;

   private static void aNj() {
      try {
         InputStream var0 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/CropMilestones.json");

         try (BufferedReader var1 = net.badlion.clientcommon.util.x.j(var0)) {
            bxO = (Map<XS, Integer[]>)db.iR.fromJson(var1, new amD().getType());
         }
      } catch (Exception var14) {
         LOGGER.error("An error occurred while trying to load all crop milestones!", var14);
      }
   }

   @aiG
   private void a(fK var1) {
      this.b(var1);
   }

   @aiG
   private void a(net.badlion.a.fb var1) {
      this.bxR = true;
   }

   @aiK(
      aDT = 20
   )
   private void aNk() {
      this.aNm().ifPresent(amC.b::aNu);
   }

   @aiG
   private void e(fT var1) {
      if (asw.getCurrentLocation() == asw.THE_GARDEN) {
         this.aNl();
         this.aNo();
      }
   }

   public void d(XW var1) {
      XS var2 = var1.alK();
      if (var2 == XS.CACTUS) {
         this.e(var1);
      }
   }

   public void e(XW var1) {
      XS var2 = var1.alK();
      if (var2 != XS.NONE) {
         if (this.bxQ == var2) {
            Optional var3 = this.aNm();
            var3.ifPresent(var0 -> var0.bya++);
         } else {
            this.bxU = true;
            this.bxQ = var2;
         }
      }
   }

   public void axI() {
      Optional var1 = this.aNn();
      if (var1.isPresent()) {
         Map var2 = (Map)var1.get();

         for (Entry var4 : var2.entrySet()) {
            amC.b var5 = (amC.b)var4.getValue();
            var5.P(var5.bxY + var5.bxZ);
         }

         this.bxQ = null;
      }
   }

   private void aNl() {
      if (this.bxR && asw.getProfileName() != null) {
         UP var1 = db.minecraft.UP();
         if (var1 != null) {
            Va var2 = var1.Zb();
            if (var2 instanceof UZ) {
               String var3 = WY.getTextWithoutFormattingCodes(((UZ)var2).ZQ());
               if (var3 != null && var3.startsWith("Crop Milestones")) {
                  this.bxR = false;
                  if (this.aNn().isPresent()) {
                     this.aNn().get().clear();
                  }

                  for (Vg var5 : var2.getContents()) {
                     if (var5 != null && !var5.isEmpty()) {
                        String var6 = WY.getTextWithoutFormattingCodes(var5.getDisplayName());
                        String[] var7 = var6.split(" ");
                        if (var7.length > 1) {
                           String var8 = var7[0];
                           if (var7.length == 3) {
                              var8 = var8 + " " + var7[1];
                           }

                           XS var9 = XS.getTypeByName(var8);
                           if (var9 != XS.NONE) {
                              for (String var11 : var5.dB(false)) {
                                 String var12 = WY.getTextWithoutFormattingCodes(var11);
                                 if (var12.startsWith("Total: ")) {
                                    try {
                                       String var13 = var12.replace("Total: ", "").replace(",", "");
                                       long var14 = Long.parseLong(var13);
                                       Optional var16 = this.a(var9);
                                       var16.ifPresent(var2x -> var2x.P(var14));
                                    } catch (Exception var17) {
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  this.bxQ = null;
               }
            }
         }
      }
   }

   private void b(fK var1) {
      Optional var2 = this.aNn();
      if (var2.isPresent()) {
         Map var3 = (Map)var2.get();
         if (!var3.isEmpty()) {
            Vg var4 = var1.lA();
            Vg var5 = var1.lB();
            Vg var6 = db.minecraft.UP().YD();
            boolean var7 = false;
            String var8 = asA.ag(var6);
            if (var8 != null) {
               String var9 = asA.ag(var4);
               if (!var5.isEmpty() && !var6.isEmpty() && var8.equals(var9)) {
                  String var10 = asA.ag(var5);
                  if (var10 != null) {
                     if (!var10.equals(this.bxT)) {
                        this.bxT = var10;
                        var7 = true;
                     }

                     int var11 = P(var5);
                     if (var11 != -1) {
                        if (this.bxS != var11) {
                           if (!var7) {
                              Optional var12 = this.aNm();
                              var12.ifPresent(var2x -> {
                                 if (this.bxU) {
                                    var2x.aNt();
                                    this.bxU = false;
                                 }

                                 var2x.O(var11 - this.bxS);
                              });
                           }

                           this.bxS = var11;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public Optional<amC.b> aNm() {
      return this.bxQ == null ? Optional.empty() : this.a(this.bxQ);
   }

   private Optional<amC.b> a(XS var1) {
      Optional var2 = this.aNn();
      if (!var2.isPresent()) {
         return Optional.empty();
      } else {
         Map var3 = (Map)var2.get();
         amC.b var4 = (amC.b)var3.get(var1);
         if (var4 == null) {
            var3.put(var1, var4 = new amC.b());
         }

         return Optional.of(var4);
      }
   }

   private Optional<Map<XS, amC.b>> aNn() {
      String var1 = asw.getProfileName();
      if (var1 == null) {
         return Optional.empty();
      } else {
         Map var2 = this.bxP.computeIfAbsent(var1, var0 -> new HashMap<>());
         return Optional.of(var2);
      }
   }

   public static int a(XS var0, int var1) {
      Integer[] var2 = bxO.get(var0);
      if (var2 == null) {
         return 0;
      } else {
         int var3 = var1 - 1;
         return var3 >= 0 && var3 < var2.length ? var2[var3] : 0;
      }
   }

   public static int a(XS var0, long var1) {
      Integer[] var3 = bxO.get(var0);
      if (var3 != null && var3.length != 0) {
         if (var1 >= var3[var3.length - 1].intValue()) {
            return -1;
         } else {
            for (int var4 = 0; var4 < var3.length; var4++) {
               int var5 = var3[var4];
               if (var5 > var1) {
                  return var4;
               }
            }

            return 0;
         }
      } else {
         return 0;
      }
   }

   private void aNo() {
      Optional var1 = this.aNn();
      if (var1.isPresent()) {
         Map var2 = (Map)var1.get();

         for (amC.a var5 : this.aNp()) {
            amC.b var6 = (amC.b)var2.get(var5.bxV);
            if (var6 != null && var6.bye == 0L) {
               long var7 = var5.aNr();
               long var9 = var5.aNs();
               var6.P(XG.a(var6.bxY, var7, var9));
            }
         }
      }
   }

   private Optional<amC.a> b(XS var1) {
      return this.aNp().stream().filter(var1x -> var1x.bxV == var1).findAny();
   }

   private List<amC.a> aNp() {
      ArrayList var1 = new ArrayList();
      Optional var2 = ais.bhA.iA("Crop Milestones");
      if (!var2.isPresent()) {
         return var1;
      } else {
         apl var3 = (apl)var2.get();

         for (String var5 : var3.aSK()) {
            try {
               Matcher var6 = bxN.matcher(var5);
               if (var6.matches()) {
                  String var7 = var6.group("crop");
                  String var8 = var6.group("level");
                  String var9 = var6.group("percent");
                  double var10 = Double.parseDouble(var9) / 100.0;
                  XS var12 = XS.getTypeByName(var7);
                  if (var12 != XS.NONE) {
                     int var13 = Integer.parseInt(var8);
                     int var14 = var13 == 0 ? 0 : a(var12, var13);
                     int var15 = a(var12, var13 + 1);
                     int var16 = var15 - var14;
                     long var17 = (long)(var14 + var16 * var10);
                     long var19 = (long)(var14 + var16 * (var10 + 0.001));
                     var1.add(new amC.a(var12, var17, var19));
                  }
               }
            } catch (NumberFormatException var21) {
            }
         }

         return var1;
      }
   }

   public static int P(Vg var0) {
      Optional var1 = var0.aaO();
      if (!var1.isPresent()) {
         return -1;
      } else {
         VN var2 = (VN)var1.get();
         return !var2.ej("farmed_cultivating") ? -1 : var2.ek("farmed_cultivating");
      }
   }

   public Optional<XS> aNq() {
      return Optional.ofNullable(this.bxQ);
   }

   @Override
   public boolean isEnabled() {
      boolean var1 = super.isEnabled() && asw.getCurrentLocation() == asw.THE_GARDEN && !asw.isGuesting();
      if (!var1) {
         this.axI();
      }

      return var1;
   }

   static {
      aNj();
   }

   public static class a {
      private final XS bxV;
      private final long bxW;
      private final long bxX;

      public a(XS var1, long var2, long var4) {
         this.bxV = var1;
         this.bxW = var2;
         this.bxX = var4;
      }

      public XS alK() {
         return this.bxV;
      }

      public long aNr() {
         return this.bxW;
      }

      public long aNs() {
         return this.bxX;
      }
   }

   public static class b {
      private transient long bxY = 0L;
      private transient long bxZ = 0L;
      private transient int bya = 0;
      private transient double byb = 0.0;
      private transient double byc = 0.0;
      private transient int byd = 0;
      private transient long bye = 0L;
      private transient long byf = 0L;

      public void aNt() {
         this.bye = System.currentTimeMillis();
      }

      public void aNu() {
         if (this.bye != 0L && this.byf - this.bye > 1000L) {
            long var1 = this.bxY + this.bxZ;
            int var3 = amC.a(ais.biv.bxQ, var1);
            int var4 = amC.a(ais.biv.bxQ, var3 + 1);
            double var5 = (System.currentTimeMillis() - this.bye) / 1000.0;
            double var7 = var5 / 60.0;
            this.byb = var5 == 0.0 ? 0.0 : this.bya / var5;
            double var9 = this.bxZ / var5;
            this.byc = this.bxZ / var7;
            this.byd = (int)((var4 - var1) / var9);
         }
      }

      public void O(long var1) {
         this.byf = System.currentTimeMillis();
         this.bxZ += var1;
         Optional var3 = ais.biv.b(ais.biv.bxQ);
         if (var3.isPresent()) {
            amC.a var4 = (amC.a)var3.get();
            if (ais.biv.bxQ == var4.bxV) {
               long var5 = this.bxY + this.bxZ;
               long var7 = var4.aNr();
               long var9 = var4.aNs();
               long var11 = 0L;
               if (var5 < var7) {
                  var11 = var7 - var5;
               } else if (var5 > var9) {
                  var11 = -(var5 - var9);
               }

               if (System.currentTimeMillis() - this.bye < 5000L) {
                  this.bxY += var11;
               } else {
                  this.bxZ += var11;
               }
            }
         }
      }

      public void P(long var1) {
         this.bxY = var1;
         this.bxZ = 0L;
         this.bya = 0;
         this.bye = 0L;
         this.byf = 0L;
      }

      public double aNv() {
         return Math.min(20.0, this.byb);
      }

      public boolean aNw() {
         return this.byf - this.bye > 1000L;
      }

      public long aNx() {
         return this.bxZ;
      }

      public long aNy() {
         return this.bxY + this.bxZ;
      }

      public int aNz() {
         return this.byd;
      }

      public double aNA() {
         return this.byc;
      }
   }
}
