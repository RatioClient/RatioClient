package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import com.google.gson.JsonObject;
import net.badlion.a.KD;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.KK;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.aoH;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.ct;

public class ag extends ait {
   private static final aCN bJs = new aCN(aCN.a.CHROMA);
   private static final long bJt = 30000L;
   private final transient KF[] bJu = new KF[]{new KF(), new KF(), new KF(), new KF()};
   private final transient KJ bJv;
   private final transient KJ bJw;
   private final transient KJ bJx;
   private final transient KJ bJy;
   private final transient KJ bJz;
   private final transient KJ bJA;
   private final transient KJ bJB;
   private final transient KJ bJC;
   private final transient KJ bJD;
   private final transient KJ bJE;
   private final transient KJ bJF;
   private final transient KJ bJG;
   private final transient KJ bJH;
   private final transient KJ bJI;
   private final transient KJ bJJ;
   private final transient KJ bJK;
   private final transient KK bJL;
   private final transient KK bJM;
   private final transient KK bJN;
   private final transient KK bJO;
   private final transient KK bJP;
   private final transient KK bJQ;
   private final transient KK bJR;
   private final transient KK bJS;
   private final transient Ky bHD;
   private transient boolean bJT;
   private transient long bJU;
   private transient long bJV;
   private transient long bJW;
   @aBP
   private ag.b stats;
   private final transient ag.a bJX;

   public ag() {
      super("ScathaDisplay", "", true);
      this.bHD = new KD(
         new KI(
               new KG(true, KG.a.CENTER)
                  .b(new KG(KG.a.CENTER).b(this.bJu[0].j(2.0).cV(true)).b(new KI(new KJ("Scatha Stats!").c(WY.GOLD).l(1.5)).by(4.0F)))
                  .b(this.bJL = new KK(new KI(new KG().b(new KJ("Cooldown: ").c(WY.RED)).b(this.bJK = new KJ("32s").c(WY.AQUA)))))
                  .b(this.bJM = new KK(new KG().b(new KJ("Scathas since last pet drop: ").c(WY.GRAY)).b(this.bJF = new KJ("0").c(WY.WHITE))))
                  .b(this.bJN = new KK(new KG().b(new KJ("Time since last Scatha: ").c(WY.GRAY)).b(this.bJI = new KJ("NA!"))))
                  .b(this.bJO = new KK(new KG().b(new KJ("Time Scatha farming: ").c(WY.GRAY)).b(this.bJJ = new KJ("NA!"))))
                  .b(this.bJP = new KK(this.bJy = new KJ("No Scatha for " + WY.WHITE + "0" + WY.GRAY + " spawns").c(WY.GRAY)))
                  .b(
                     this.bJQ = new KK(
                        new KI(
                              new KG()
                                 .b(new KF(Vl.CLOCK))
                                 .b(new KJ(" Day ").c(WY.GRAY))
                                 .b(this.bJG = new KJ("0.00"))
                                 .b(new KJ("   "))
                                 .b(new KF(Vl.COMPASS))
                                 .b(new KJ(" "))
                                 .b(this.bJH = new KJ("0%"))
                                 .b(new KJ(" to wall").c(WY.GRAY))
                           )
                           .bB(2.0F)
                     )
                  )
                  .b(
                     this.bJR = new KK(
                        new KG.b(
                           KG.a.START,
                           new KI(
                                 new KG()
                                    .b(
                                       new KG(true, KG.a.START)
                                          .b(new KJ(""))
                                          .b(new KJ("Worms").c(WY.YELLOW))
                                          .b(new KJ("Scathas").c(WY.YELLOW))
                                          .b(new KJ("Total").A(bJs))
                                    )
                                    .b(
                                       new KG(true, KG.a.CENTER)
                                          .b(new KJ("Total").c(WY.BLUE))
                                          .b(this.bJz = new KJ("0"))
                                          .b(this.bJB = new KJ("0"))
                                          .b(this.bJD = new KJ("0"))
                                    )
                                    .b(
                                       new KI(
                                             new KG(true, KG.a.CENTER)
                                                .b(new KJ("Session").c(WY.AQUA))
                                                .b(this.bJA = new KJ("0").c(WY.GRAY))
                                                .b(this.bJC = new KJ("0").c(WY.GRAY))
                                                .b(this.bJE = new KJ("0").c(WY.GRAY))
                                          )
                                          .by(8.0F)
                                    )
                              )
                              .bB(2.0F)
                        )
                     )
                  )
                  .b(
                     this.bJS = new KK(
                        new KG(KG.a.CENTER)
                           .b(this.bJu[1].cV(true).j(1.25))
                           .b(new KI(this.bJv = new KJ("0").c(asF.RARE.getColorCode())).by(2.0F).bz(8.0F))
                           .b(this.bJu[2].cV(true).j(1.25))
                           .b(new KI(this.bJw = new KJ("0").c(asF.EPIC.getColorCode())).by(2.0F).bz(8.0F))
                           .b(this.bJu[3].cV(true).j(1.25))
                           .b(new KI(this.bJx = new KJ("0").c(asF.LEGENDARY.getColorCode())).by(2.0F))
                     )
                  )
            )
            .bx(4.0F)
      );
      this.stats = new ag.b(null);
      this.bJX = new ag.a(null);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.d(net.badlion.a.l.MIDDLE_LEFT, 0.68F, 0.5F, 2.0F));
      ais.bgW.a("scathadisplay-init", var1 -> var1.allProfiles.forEach(var1x -> {
         if (var1x.selected) {
            if (var1x.thePlayer.has("bestiary") && var1x.thePlayer.getAsJsonObject("bestiary").has("kills")) {
               JsonObject var2 = var1x.thePlayer.getAsJsonObject("bestiary").getAsJsonObject("kills");
               int var3 = 0;
               if (var2.has("worm_5")) {
                  int var4 = var2.get("worm_5").getAsInt();
                  this.stats.wormTotalCount = var4;
                  var3 += var4;
               }

               if (var2.has("scatha_10")) {
                  int var5 = var2.get("scatha_10").getAsInt();
                  this.stats.scathaTotalCount = var5;
                  var3 += var5;
               }

               if (var3 != 0) {
                  this.stats.totalCount = var3;
               }
            }
         }
      }));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         this.e(this.bHD);
      }

      if (var1 instanceof fT && this.isEnabled()) {
         this.aTw();
      }

      super.onEvent(var1);
   }

   private void aTw() {
      boolean var1 = db.getInstance().fD().isOpen();
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!this.bJT) {
         aoH var3 = ais.bhx.aFK().get("SCATHA;4");
         if (var3 != null) {
            this.bJT = true;

            for (KF var7 : this.bJu) {
               var7.d(var3.BB());
            }
         }
      }

      this.bJG.cL(String.format("%.2f", Z.aUy().getA()));
      long var9 = System.currentTimeMillis();
      if (var9 - this.bJU < 30000L) {
         this.bJL.cY(var2.scathaCounterCooldown.isFalse());
         this.bJK.cL(ct.formatTime(30000L - (var9 - this.bJU)));
      } else if (var1) {
         this.bJL.cY(var2.scathaCounterCooldown.isFalse());
         this.bJK.cL(ct.formatTime(21000L));
      } else {
         this.bJL.cY(true);
      }

      this.bJD.cL(String.format("%,d", this.stats.totalCount));
      this.bJE.cL(String.format("%,d", this.bJX.sessionCount));
      this.bJz.cL(String.format("%,d", this.stats.wormTotalCount));
      this.bJA.cL(String.format("%,d", this.bJX.wormSessionCount));
      this.bJB.cL(String.format("%,d", this.stats.scathaTotalCount));
      this.bJC.cL(String.format("%,d", this.bJX.scathaSessionCount));
      this.bJF.cL(String.format("%,d", this.stats.sinceLastPetCount));
      if (this.stats.streak <= 0) {
         this.bJy.cL(String.format("No Scatha for%s %,d %sspawns", WY.WHITE, -this.stats.streak, WY.GRAY));
      } else {
         this.bJy.cL(String.format("Scatha streak:%s %,d", WY.WHITE, this.stats.streak));
      }

      this.bJv.cL(String.format("%,d", this.stats.rarePetCount));
      this.bJw.cL(String.format("%,d", this.stats.epicPetCount));
      this.bJx.cL(String.format("%,d", this.stats.legendaryPetCount));
      if (this.bJV == 0L) {
         this.bJI.cL("NA");
      } else {
         this.bJI.cL(ct.formatTime(var9 - this.bJV));
      }

      if (this.bJW == 0L) {
         this.bJJ.cL("NA");
      } else {
         this.bJJ.cL(ct.formatTime(var9 - this.bJW));
      }

      UP var10 = db.minecraft.UP();
      if (var10 != null) {
         int var11 = (Math.round(var10.WG() / 90.0F) % 4 + 4) % 4;
         double var12 = 0.0;
         switch (var11) {
            case 0:
               var12 = (var10.lQ() - 203.0) / 620.0;
               break;
            case 1:
               var12 = (823.0 - var10.lO()) / 620.0;
               break;
            case 2:
               var12 = (823.0 - var10.lQ()) / 620.0;
               break;
            case 3:
               var12 = (var10.lO() - 203.0) / 620.0;
         }

         this.bJH.cL((int)Math.floor(XG.E(var12, 0.0, 1.0) * 100.0) + "%");
      }

      this.bJM.cY(var2.scathaCounterSinceLastPet.isFalse());
      this.bJN.cY(var2.scathaCounterSinceLastScatha.isFalse());
      this.bJO.cY(var2.scathaCounterTimeFarming.isFalse());
      this.bJP.cY(var2.scathaCounterScathaStreak.isFalse());
      this.bJQ.cY(var2.scathaCounterTimeAndWall.isFalse());
      this.bJR.cY(var2.scathaCounterSpawnsTable.isFalse());
      this.bJS.cY(var2.scathaCounterPetsCounter.isFalse());
   }

   public void aUF() {
      long var1 = System.currentTimeMillis();
      this.bJU = var1;
      if (this.bJW == 0L) {
         this.bJW = var1;
      }
   }

   public void fQ(boolean var1) {
      this.bJX.sessionCount++;
      this.stats.totalCount++;
      if (var1) {
         this.bJV = System.currentTimeMillis();
         this.stats.scathaTotalCount++;
         this.bJX.scathaSessionCount++;
         this.stats.sinceLastPetCount++;
         if (this.stats.streak <= 0) {
            this.stats.streak = 1;
         } else {
            this.stats.streak++;
         }
      } else {
         this.stats.wormTotalCount++;
         this.bJX.wormSessionCount++;
         if (this.stats.streak > 0) {
            this.stats.streak = -1;
         } else {
            this.stats.streak--;
         }
      }
   }

   public void c(asF var1) {
      this.stats.sinceLastPetCount = 0;
      if (var1 == asF.RARE) {
         this.stats.rarePetCount++;
      } else if (var1 == asF.EPIC) {
         this.stats.epicPetCount++;
      } else if (var1 == asF.LEGENDARY) {
         this.stats.legendaryPetCount++;
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      boolean var2 = db.getInstance().fD().isOpen();
      return var1.isEnabled() && var1.showScathaCounterHud.isTrue() && (asw.isOnSkyblock() && asw.getCurrentIsland() == asw.b.CRYSTAL_HOLLOWS || var2);
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showScathaCounterHud.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Scatha Tracker");
   }

   static {
      bJs.setColor(-16777216);
   }

   @aBN
   private static class a {
      public int wormSessionCount;
      public int scathaSessionCount;
      public int sessionCount;

      private a() {
      }
   }

   @aBN
   private static class b {
      public int rarePetCount;
      public int epicPetCount;
      public int legendaryPetCount;
      public int streak;
      public int wormTotalCount;
      public int scathaTotalCount;
      public int totalCount;
      public int sinceLastPetCount;

      private b() {
      }
   }
}
