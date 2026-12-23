package net.badlion.a;
import mc.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class oK extends yM {
   private final zu<?> Jb;
   private final Ah Jc;
   private final Ah Jd;
   private final Ah Je;
   private Ah Jf;
   private Ah Jg;
   private Ah Jh;
   private final asw currentLocation;
   private final boolean Ji = asw.isInTheRift();

   public oK() {
      this.currentLocation = asw.getCurrentLocation();
      this.c(new zu[]{new zt().bT("full-screen-anchor-corners").d(new zu[]{this.Jb = new Ab().bT("sba-bottom-info-bar-container")})});
      if (this.uK()) {
         this.Jb
            .d(
               (zu)((Ae)new Ae(gP.ym).bT("sba-bottom-info-bar-left-icon")).p(29.0F, 27.0F),
               this.Jf = (Ah)((Ah)new Ah(this.uE()).bT("sba-bottom-info-bar-left-text")).a(new Jm(new aCN(-65536), IR.a.NORMAL, true))
            );
      }

      if (!this.Ji) {
         this.Jb
            .d(
               (zu)((Ae)new Ae(gP.yn).bT("sba-bottom-info-bar-left-icon")).p(24.0F, 28.0F),
               this.Jg = (Ah)((Ah)new Ah(this.uF()).bT("sba-bottom-info-bar-left-text")).a(new Jm(new aCN(-13828352), IR.a.NORMAL, true))
            );
      }

      this.Jb
         .d(
            (zu)((Ae)new Ae(gP.yo).bT("sba-bottom-info-bar-left-icon")).p(26.0F, 32.0F),
            this.Jc = (Ah)((Ah)new Ah(this.uG()).bT("sba-bottom-info-bar-left-text")).a(new Jm(new aCN(-14366977), IR.a.NORMAL, true))
         );
      if (!this.Ji) {
         this.Jb
            .d(
               (zu)((Ae)new Ae(gP.yp).bT("sba-bottom-info-bar-left-icon")).p(24.0F, 24.0F),
               this.Jh = (Ah)((Ah)new Ah(this.uH()).bT("sba-bottom-info-bar-left-text")).a(new Jm(new aCN(-8192), IR.a.NORMAL, true))
            );
      }

      this.Jb
         .d(
            (zu)((Ae)new Ae(gP.yq).bT("sba-bottom-info-bar-left-icon")).p(34.0F, 34.0F),
            this.Jd = (Ah)((Ah)new Ah(this.uI()).bT("sba-bottom-info-bar-left-text")).a(new Jm(new aCN(-13828352), IR.a.NORMAL, true)),
            this.Je = (Ah)((Ah)new Ah(this.uJ()).bT("sba-bottom-info-bar-right-text")).a(new Jm(aCN.afV, IR.a.NORMAL, true))
         );
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private String uE() {
      int var1 = ais.bhe.aEw();
      int var2 = ais.bhe.aEy();
      int var3 = ais.bhe.aEx();
      return var1 + var2 + "/" + var3;
   }

   private String uF() {
      return String.valueOf(ais.bhe.aEz());
   }

   private String uG() {
      int var1 = ais.bhe.aEu();
      int var2 = ais.bhe.aEv();
      return var1 + "/" + var2;
   }

   private String uH() {
      double var1 = asr.baK();
      boolean var3 = asr.baL();
      return var3 ? LC.b("Piggy: {0}", var1) : LC.b("Purse: {0}", var1);
   }

   private String uI() {
      String var1 = null;
      if (asw.isGuesting()) {
         var1 = LC.b("Visiting");
      } else if (asw.isInDungeon()) {
         var1 = LC.b("Dungeons");
      } else {
         asw var2 = asw.getCurrentLocation();
         if (var2 != null) {
            var1 = var2.getScoreboardName();
         }
      }

      if (var1 == null) {
         var1 = LC.b("Unknown Location");
      }

      return var1;
   }

   private String uJ() {
      DateTimeFormatter var1 = DateTimeFormatter.ofPattern("EEE d MMM, yyyy HH:mm");
      LocalDateTime var2 = LocalDateTime.now();
      return var1.format(var2);
   }

   private boolean uK() {
      return this.currentLocation != null && this.currentLocation.getRiftArea() == asw.a.STILLGORE_CHATEAU ? true : !this.Ji;
   }

   @Override
   public void tick() {
      if (this.uK()) {
         this.Jf.ca(this.uE());
      }

      if (!this.Ji) {
         this.Jg.ca(this.uF());
         this.Jh.ca(this.uH());
      }

      this.Jc.ca(this.uG());
      this.Jd.ca(this.uI());
      this.Je.ca(this.uJ());

      for (zu var2 : this.Jb.getChildren()) {
         var2.oA();
         var2.Bl();
      }

      this.Jb.Bl();
      super.tick();
   }
}
