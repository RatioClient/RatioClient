package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class arg extends aiQ {
   @aBP
   @aiM
   private MutableBoolean showTracker = new MutableBoolean(false);
   @aBP
   @aiM
   private arg.b priceType = arg.b.BAZAAR_SELL_OFFER;
   @aBP
   @aiM
   private MutableBoolean showProfit = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean showProfitPerHour = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean showBlocksPerSecond = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean showFortune = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean showYaw = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean showTime = new MutableBoolean(true);
   private transient Vg bSf;
   private final transient Ky apf = new KD(
      new KG()
         .b(
            new KI(
                  new KG(true)
                     .bw(2.0F)
                     .b(
                        new KG()
                           .b(new KJ().r(() -> LC.b("{0}Farming Tracker!", WY.BOLD)).c(WY.GOLD))
                           .b(
                              new KK(new KE(new KJ().r(() -> LC.b(" [RESET]")).c(WY.RED)).h(() -> LC.b("Click to reset the tracker!")).h(this::axI))
                                 .v(net.badlion.clientcommon.mods.render.bV::bfG)
                           )
                     )
                     .b(
                        new KK(
                              new KE(
                                    new KG()
                                       .b(new KJ().r(() -> LC.translate("Profit:")).c(WY.GRAY))
                                       .b(new KJ(" "))
                                       .b(new KK(new KJ().r(() -> String.format("$%,.0f", this.bSh)).c(WY.YELLOW)).v(() -> this.bSk))
                                       .b(
                                          new KK(
                                                new KE(new KJ("NO PROFIT INFO [HOVER]").c(WY.RED))
                                                   .h(
                                                      () -> LC.b(
                                                         "This needs to load the info from chat sack update messages or inventory changes!{0}Enable in Skyblock Menu > Settings > Personal > Chat Feedback > Sack Notifications",
                                                         "\n"
                                                      )
                                                   )
                                             )
                                             .v(() -> !this.bSk)
                                       )
                                 )
                                 .h(this::aYu)
                           )
                           .v(() -> this.showProfit.isFalse())
                     )
                     .b(
                        new KK(
                              new KG()
                                 .b(new KJ().r(() -> LC.translate("$/h:")).c(WY.GRAY))
                                 .b(new KJ(" "))
                                 .b(new KK(new KJ().r(() -> this.bSo).c(WY.YELLOW)).v(() -> this.bSk))
                                 .b(
                                    new KK(
                                          new KE(new KJ("NO PROFIT INFO [HOVER]").c(WY.RED))
                                             .h(
                                                () -> LC.b(
                                                   "This needs to load the info from chat sack update messages or inventory changes!{0}Enable in Skyblock Menu > Settings > Personal > Chat Feedback > Sack Notifications",
                                                   "\n"
                                                )
                                             )
                                       )
                                       .v(() -> !this.bSk)
                                 )
                           )
                           .v(() -> this.showProfitPerHour.isFalse())
                     )
                     .b(
                        new KK(new KG().b(new KJ().r(() -> LC.translate("Blocks/s:")).c(WY.GRAY)).b(new KJ(" ")).b(new KJ().r(() -> this.bSp).c(WY.YELLOW)))
                           .v(() -> this.showBlocksPerSecond.isFalse())
                     )
                     .b(
                        new KK(
                              new KG(KG.a.CENTER)
                                 .b(new KJ().r(() -> LC.translate("Fortune:")).c(WY.GRAY))
                                 .b(new KJ(" "))
                                 .b(
                                    new KK(
                                          new KG(KG.a.CENTER)
                                             .b(new KJ().r(() -> String.format("%,d", this.bSm)).c(WY.YELLOW))
                                             .b(new KJ("☘").c(WY.YELLOW))
                                             .b(new KJ(" + ").c(WY.GRAY))
                                             .b(new KJ().r(() -> String.format("%,d", this.bSn)).c(WY.YELLOW))
                                             .b(new KF().i(() -> this.bSf).j(1.3))
                                             .b(new KJ("☘").c(WY.YELLOW))
                                             .b(new KJ(" = ").c(WY.GRAY))
                                             .b(new KJ().r(() -> String.format("%,d", this.bSm + this.bSn)).c(WY.YELLOW))
                                             .b(new KJ("☘").c(WY.YELLOW))
                                       )
                                       .v(() -> !this.bSl)
                                 )
                                 .b(
                                    new KK(
                                          new KE(new KJ("NO INFO [HOVER]").c(WY.RED))
                                             .h(
                                                () -> LC.b(
                                                   "This needs to load the info from the Stats tablist widget!{0}Enable in Skyblock Menu > Settings > Tablist Widgets > Widgets in Garden > Left-click Stats Widget",
                                                   "\n"
                                                )
                                             )
                                       )
                                       .v(() -> this.bSl)
                                 )
                           )
                           .v(() -> this.showFortune.isFalse())
                     )
                     .b(
                        new KK(
                              new KG()
                                 .b(new KJ().r(() -> LC.translate("Yaw:")).c(WY.GRAY))
                                 .b(new KJ(" "))
                                 .b(new KJ().r(() -> String.format("%.3f", XG.cz(db.minecraft.UP().WG()))).c(WY.YELLOW))
                           )
                           .v(() -> this.showYaw.isFalse())
                     )
                     .b(
                        new KK(new KG().b(new KJ().r(() -> LC.translate("Time Tracked:")).c(WY.GRAY)).b(new KJ(" ")).b(new KJ().r(this::aYw).c(WY.AQUA)))
                           .v(() -> this.showTime.isFalse())
                     )
               )
               .bx(2.0F)
         )
         .bv(170.0F)
   );
   private transient long bJW;
   private transient long bSg;
   private transient double bSh;
   private final transient Map<String, Integer> bSi = new HashMap<>();
   private final transient Map<String, arg.a> bSj = new HashMap<>();
   private transient int bya;
   private transient boolean bSk;
   private transient boolean bSl;
   private transient int bSm;
   private transient int bSn;
   private transient String bSo = "$0";
   private transient String bSp = this.aYv();

   private String aYu() {
      StringBuilder var1 = new StringBuilder();
      this.bSj.forEach((var2, var3) -> {
         if (var3.c(this.priceType)) {
            if (var1.length() > 0) {
               var1.append("\n");
            }

            var1.append(WY.GRAY);
            var1.append("- ");
            var1.append(WY.WHITE);
            var1.append(var3.itemName);
            var1.append(WY.GRAY);
            var1.append(" x");
            var1.append(String.format("%,d", var3.count));
            var1.append(": ");
            var1.append(WY.GOLD);
            var1.append(String.format("$%,.0f", var3.b(this.priceType)));
         }
      });
      if (var1.length() > 0) {
         var1.append("\n");
         var1.append(WY.GRAY);
         var1.append("(");
         var1.append(this.priceType.getName());
         var1.append(")");
      }

      return var1.toString();
   }

   private String aYv() {
      if (this.bya == 0) {
         return WY.RED + "N/A";
      } else {
         double var1 = Math.min(20.0, this.bya / this.a(TimeUnit.SECONDS));
         return String.format("%.2f", var1);
      }
   }

   private String aYw() {
      return this.bJW == 0L ? WY.RED + "N/A" : asA.an(this.b(TimeUnit.MILLISECONDS));
   }

   private double a(TimeUnit var1) {
      return this.bJW == 0L ? 0.0 : (double)(System.currentTimeMillis() - this.bJW) / var1.toMillis(1L);
   }

   private long b(TimeUnit var1) {
      return this.bJW == 0L ? 0L : var1.convert(System.currentTimeMillis() - this.bJW, TimeUnit.MILLISECONDS);
   }

   public arg() {
      super("FarmingTracker", aiO.FARMING);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Farming Tracker"), this.showTracker, var1x -> var1.run()), this.aDV(), var1)
         .b(
            this.showTracker.isTrue(),
            new Ze<>(LC.b("Price Type"), this.priceType, arg.b.values(), var1x -> this.priceType = var1x, arg.b::getName),
            new Zh(LC.b("Show Profit"), this.showProfit),
            new Zh(LC.b("Show Profit Per Hour"), this.showProfitPerHour),
            new Zh(LC.b("Show Blocks Per Second"), this.showBlocksPerSecond),
            new Zh(LC.b("Show Fortune"), this.showFortune),
            new Zh(LC.b("Show Yaw"), this.showYaw),
            new Zh(LC.b("Show Time"), this.showTime)
         );
   }

   @aiG
   private void a(fC var1) {
      this.e(this.apf);
   }

   @aiG(
      aDR = true
   )
   private void e(fT var1) {
      if (this.bJW != 0L) {
         this.aYx();
         if (System.currentTimeMillis() - this.bSg > TimeUnit.MINUTES.toMillis(3L)) {
            this.axI();
         } else if (!this.isEnabled()) {
            this.axI();
         }
      }
   }

   private void aYx() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         HashMap var2 = new HashMap();

         for (Vg var4 : var1.YF().getContents()) {
            String var5 = asA.ad(var4);
            if (var5 != null) {
               var2.merge(var5, var4.getStackSize(), Integer::sum);
            }
         }

         for (Entry var8 : var2.entrySet()) {
            if (!Objects.equals(this.bSi.get(var8.getKey()), var8.getValue())) {
               int var11 = this.bSi.computeIfAbsent((String)var8.getKey(), var0 -> 0);
               this.bSi.put((String)var8.getKey(), (Integer)var8.getValue());
               this.z((String)var8.getKey(), (Integer)var8.getValue() - var11);
            }
         }

         ArrayList var7 = new ArrayList();

         for (Entry var12 : this.bSi.entrySet()) {
            if (!var2.containsKey(var12.getKey())) {
               this.z((String)var12.getKey(), -(Integer)var12.getValue());
               var7.add(var12.getKey());
            }
         }

         for (String var13 : var7) {
            this.bSi.remove(var13);
         }
      }
   }

   @aiK(
      aDT = 20
   )
   private void aNk() {
      this.bSl = false;
      ais.bhA.iA("Stats").ifPresent(var1x -> {
         var1x.iF("Farming Fortune").ifPresent(var1xx -> {
            try {
               this.bSm = Integer.parseInt(var1xx.replaceAll("\\D", ""));
               this.bSl = true;
            } catch (NumberFormatException var3) {
            }
         });
         var1x.entrySet().forEach(var1xx -> {
            if (var1xx.getKey().endsWith(" Fortune") && !var1xx.getKey().equals("Farming Fortune")) {
               try {
                  this.bSn = Integer.parseInt(var1xx.getValue().replaceAll("\\D", ""));
               } catch (NumberFormatException var4) {
               }

               String var2 = var1xx.getKey().replace(" Fortune", "");
               XS var3 = XS.getTypeByName(var2);
               if (var3 != null) {
                  this.bSf = var3.getCropItem();
               }
            }
         });
      });
      double var1 = this.bSh / Math.max(this.a(TimeUnit.HOURS), Double.MIN_VALUE);
      this.bSo = String.format("$%,.0f", var1);
      this.bSp = this.aYv();
      this.bSk = this.a(TimeUnit.MINUTES) >= 1.0 && this.bSh == 0.0;
   }

   @aiG
   private void a(fP var1) {
      this.z(var1.lK(), var1.lG());
   }

   private void z(String var1, int var2) {
      aoH var3 = ais.bhx.aFK().get(var1);
      if (var3 != null && this.bJW != 0L) {
         this.bSj.merge(var1, new arg.a(var3.BB().getDisplayName(), var1, var2), arg.a::a);
         this.bSh = this.bSj.values().stream().mapToDouble(var1x -> var1x.b(this.priceType)).sum();
      }
   }

   private void axI() {
      this.bJW = 0L;
      this.bSg = 0L;
      this.bSh = 0.0;
      this.bSj.clear();
      this.bSk = false;
      this.bya = 0;
      this.bSo = "$0";
      this.bSp = this.aYv();
   }

   public void d(XW var1) {
      XS var2 = var1.alK();
      if (var2 == XS.CACTUS) {
         this.f(var1);
      }
   }

   public void f(XW var1) {
      if (this.isEnabled()) {
         XS var2 = var1.alK();
         if (var2 != XS.NONE) {
            this.bya++;
            long var3 = System.currentTimeMillis();
            this.bSg = var3;
            if (this.bJW == 0L) {
               this.aYx();
               this.bJW = var3;
            }
         }
      }
   }

   @Override
   protected f aDX() {
      return new d(l.TOP_LEFT, 0.7F, 0.2F, 2.0F);
   }

   @Override
   public String aDP() {
      return LC.b("Farming Tracker");
   }

   @Override
   public void disable() {
      this.showTracker.setFalse();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled()
         && this.showTracker.getValue()
         && (asw.getCurrentLocation() == asw.THE_GARDEN && !asw.isGuesting() || db.getInstance().fD().isOpen());
   }

   private static class a {
      private final String itemName;
      private final String rA;
      public final int count;

      public a(String var1, String var2, int var3) {
         this.itemName = var1;
         this.rA = var2;
         this.count = var3;
      }

      public static arg.a a(arg.a var0, arg.a var1) {
         return new arg.a(var0.itemName, var0.rA, var0.count + var1.count);
      }

      public double b(arg.b var1) {
         switch (var1) {
            case BAZAAR_INSTA_SELL:
            case BAZAAR_SELL_OFFER:
               aoH var2 = ais.bhx.aFK().get(this.rA);
               if (var2 == null) {
                  return 0.0;
               }

               return var2.c(var1 == arg.b.BAZAAR_INSTA_SELL ? nY.BAZAAR_SELL : nY.BAZAAR_BUY) * this.count;
            case NPC_SELL:
               aoS var3 = ais.bhx.aGj().get(this.rA);
               if (var3 == null) {
                  return 0.0;
               }

               return var3.aSj() * this.count;
            default:
               return 0.0;
         }
      }

      public boolean c(arg.b var1) {
         return this.b(var1) != 0.0;
      }

      @Override
      public String toString() {
         return String.valueOf(this.count);
      }
   }

   private static enum b {
      BAZAAR_INSTA_SELL(LC.cW("Bazaar Insta-Sell")),
      BAZAAR_SELL_OFFER(LC.cW("Bazaar Sell Offer")),
      NPC_SELL(LC.cW("Npc Sell"));

      private final String name;

      private b(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }
}
