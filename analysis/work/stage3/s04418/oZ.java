package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class oZ extends yM {
   private static final Logger LOGGER = LogManager.getLogger(oZ.class);
   private final Map<oY, ph> JA = new HashMap<>();
   private final EN<?> BI;
   private final Es<?> FJ;
   private Ab<?> JB;
   private zu<?> JC;
   private In JD;
   private Ah<?> JE;
   private II JF;
   private aIZ JG;
   private int JH = 0;
   private oY JI = oY.PLAYER;
   private boolean JJ;

   public oZ() {
      this.uP();
      this.FJ = new oR(true);
      this.FJ.d(new zu[]{new zt().bT("lite-center-insider-menu-container").d(new zu[]{this.JB = this.rd()})});
      this.FJ.a(aHj.SKYBLOCK_STATS);
      this.uQ();
      this.uR();
      zt var1;
      this.FJ.st().y(var1 = new zt().bT("skyblock-center-igm-filter-tab-btn-editgui-anchor2"));
      zu var2 = mx.ai(false);
      if (var2 != null) {
         this.aO(false);
         var1.y(var2);
      }

      var1.d(new zu[]{((AO)new AO(LC.b("Edit GUI")).f(() -> db.getInstance().fI().l(lB.qS()))).bT("skyblock-center-igm-filter-tab-btn-editgui")});
      this.BI = this.FJ.sk();
      this.BI.B(var0 -> {});
      this.p(this.FJ);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.FJ.st().Bl();
      this.zy().bg(false);
      this.zy().bf(true);
      this.aT(false);
      this.aO(false);
      this.aM(true);
      this.aL(true);
      this.a(new yX(zc.CENTER, 100L));
      this.uX();
   }

   private void uP() {
      for (oY var4 : oY.values()) {
         try {
            ph var5 = var4.getProviderClass().getDeclaredConstructor(oZ.class).newInstance(this);
            this.JA.put(var4, var5);
         } catch (Exception var6) {
         }
      }
   }

   private void uQ() {
      if (this.FJ.st().isRegistered()) {
         Iterator var1 = this.FJ.st().getChildren().iterator();

         while (var1.hasNext()) {
            zu var2 = (zu)var1.next();
            var2.rE();
            var1.remove();
         }
      }
   }

   private void uR() {
      for (oY var4 : oY.values()) {
         if (!var4.getFancyName().isEmpty()) {
            this.a(var4);
         }
      }
   }

   private void a(oY var1) {
      IH var2;
      this.FJ.st().y(var2 = new IH("center-igm-filter-tab", (String)null, var1.getFancyName()).s(() -> this.JI == var1).f(() -> {
         if (!this.JJ) {
            this.JA.get(this.JI).uY();
            this.JI = var1;
            this.uT();
         }
      }));
      var2.bT("skyblock-center-igm-filter-tab-btn");
   }

   private Ab<?> rd() {
      return new Ab<Ab<Ab<?>>>()
         .bT("sba-stats-menu-3d-player-wrapper")
         .d(
            new zu[]{
               this.JC = ((Ab)new Ab().bT("sba-stats-menu-main-container")).l(this.JA.get(oY.LOADING).a(null)),
               ((Ae)new Ae(gP.xR).bT("sba-stats-menu-3d-player-bg"))
                  .d(
                     new zu[]{
                        new EI(LC.b("Search For Player")).ck(db.minecraft.lT().getUsername()).A(this::bj).bT("sba-stats-menu-profile-input"),
                        this.JD = new In(Vm.cT(4), db.minecraft.lT().getPlayerUUID(), db.minecraft.lT().getUsername()).bT("sba-stats-menu-3d-player-item"),
                        this.JE = new Ah<Ah<Ah<?>>>(WY.GREEN + LC.b("Net Worth:") + " " + WY.GOLD + "...")
                           .bT("sba-stats-menu-3d-viewer-subtitle")
                           .d(
                              new zu[]{
                                 this.JF = new II(LC.b("Using Average Prices: {0}", "...") + "\n" + LC.b("Using Lowest Bin: {0}", "..."), "sba-profile-viewer")
                              }
                           )
                     }
                  )
            }
         );
   }

   public void uS() {
      this.JC.Bl();
   }

   public static Class<? extends yM> rb() {
      return oZ.class;
   }

   @Override
   protected void open() {
      if (db.getInstance().fu().hz().isTrue()) {
         db.getInstance().fI().a(oK.class, false);
      }

      super.open();
   }

   @Override
   public void close(boolean var1) {
      this.JA.get(this.JI).uY();
      super.close(var1);
      db.getInstance().fI().o(oK.class);
   }

   private void uT() {
      this.c(null, null);
   }

   private void c(UUID var1, String var2) {
      if (this.JG != null) {
         aIR var3 = this.uW();

         for (zu var5 : this.JC.getChildren()) {
            var5.rE();
         }

         this.JC.Bi();
         ph var10 = this.JA.get(this.JI);
         if (var10 != null) {
            this.JC.l(var10.a(var3));
            if (var1 != null && var2 != null) {
               this.JJ = false;
               var10.uY();
               Vg[] var11 = Vm.cT(4);
               if (var3.inventoryStats.armor != null && var3.inventoryStats.armor.bzC() != null && var3.inventoryStats.armor.bzC().ej("i")) {
                  VO var6 = var3.inventoryStats.armor.bzC().n("i", 10);
                  int var7 = 0;

                  for (int var8 = var6.adA(); var7 < var8 && var7 <= 3; var7++) {
                     VN var9 = var6.cY(var7);
                     var11[3 - var7] = oG.a(var9);
                  }
               }

               this.JD.f(var1, var2);
               this.JD.a(var11);
               this.JE.ca(WY.GREEN + LC.b("Net Worth:") + " " + WY.GOLD + net.badlion.clientcommon.util.bv.ax(var3.generalStats.skyhelperSkyhelperNetworth));
               this.JF
                  .cA(
                     LC.b("Using Skyhelper Prices: {0}", net.badlion.clientcommon.util.bv.ax(var3.generalStats.skyhelperSkyhelperNetworth))
                        + "\n"
                        + LC.b("Using Average Prices: {0}", net.badlion.clientcommon.util.bv.ax(var3.generalStats.skyhelperAverageNetworth))
                        + "\n"
                        + LC.b("Using Lowest Bin: {0}", net.badlion.clientcommon.util.bv.ax(var3.generalStats.skyhelperLowestBinNetworth))
                  );
            }

            this.JB.Bl();
         }
      }
   }

   private void uU() {
      this.JJ = true;

      for (zu var2 : this.JC.getChildren()) {
         var2.rE();
      }

      this.JC.Bi();
      this.JC.l(this.JA.get(oY.LOADING).a(null));
      this.JC.Bl();
      this.JD.a(Vm.cT(4));
      this.JE.ca(WY.GREEN + LC.b("Net Worth:") + " " + WY.GOLD + "...");
      this.JF.cA(LC.b("Using Average Prices: {0}", "...") + "\n" + LC.b("Using Lowest Bin: {0}", "..."));
      this.JB.Bl();
   }

   private void uV() {
      this.JJ = false;

      for (zu var2 : this.JC.getChildren()) {
         var2.rE();
      }

      this.JC.Bi();
      this.JC.l(this.JA.get(oY.NO_STATS_FOUND).a(null));
      this.JC.Bl();
   }

   private aIR uW() {
      List var1 = this.JG.data.profiles;
      if (this.JH >= var1.size()) {
         this.JH = 0;
      }

      return (aIR)var1.get(this.JH);
   }

   private void uX() {
      this.d(db.minecraft.lT().getPlayerUUID(), db.minecraft.lT().getUsername());
   }

   private void bj(String var1) {
      this.d(null, var1);
   }

   private void d(UUID var1, String var2) {
      if (!this.JJ) {
         this.uU();
         db.jp.l(() -> {
            UUID var3 = var1;
            if (var1 == null) {
               Optional var4 = net.badlion.clientcommon.util.bq.mz(var2);
               if (var4.isPresent()) {
                  var3 = (UUID)((Pair)var4.get()).getB();
               }
            }

            if (var3 == null) {
               db.minecraft.q(() -> {
                  LOGGER.debug("Failed fetching UUID for name: " + var2);
                  this.uV();
               });
            } else {
               LOGGER.debug("Checking Skyblock profile for player: " + var3);
               aIY var9 = new aIY();
               var9.uuid = var3;
               String var5 = db.iR.toJson(var9);
               LOGGER.debug("Checking Skyblock profile request : '" + var5 + "'");
               String var6 = db.getInstance().getWrapper().getHypixelData(var5);
               LOGGER.debug("Checking Skyblock profile response: '" + var6 + "' for: " + var2);
               aIZ var7 = (aIZ)db.iR.fromJson(var6, aIZ.class);
               if (!var7.success) {
                  db.minecraft.q(() -> {
                     LOGGER.warn("Failed to fetch Skyblock profile info: " + var6);
                     this.uV();
                  });
               } else {
                  UUID var8 = var3;
                  db.minecraft.q(() -> {
                     this.JG = var7;
                     this.JH = 0;
                     this.c(var8, var2);
                  });
               }
            }
         });
      }
   }
}
