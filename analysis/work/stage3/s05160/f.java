package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.regex.Pattern;
import net.badlion.a.UP;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fq;

public class f extends aiP {
   private int bjR;
   private int bjS;
   private int bjT;
   private int bjU;
   private int bjV;
   private int bjW;
   private boolean bjX;
   private Integer bjY;
   private int bjZ;
   private long bka;
   private int bkb = -1;
   private int bkc = 0;
   @aiG
   private final ajZ.a bkd = new ajZ.a().aHW().a(ake.STARTS_WITH, "Used ").a(() -> this.bjX).a((var1, var2) -> {
      String var3 = var1.qE.ajo();
      if (var3.endsWith("Mana)")) {
         String[] var4 = var1.qE.ajo().split(Pattern.quote("! ("));
         if (var4.length >= 2) {
            try {
               this.fg(this.aEu() - Integer.parseInt(var4[1].split(Pattern.quote(" Mana)"))[0]));
            } catch (NumberFormatException var6) {
            }
         }
      }
   });

   public f() {
      this.bjR = 0;
      this.bjS = 100;
      this.bjT = 100;
      this.bjV = 100;
      this.bjW = 0;
      this.bjX = false;
      this.bjY = null;
      this.bka = 0L;
   }

   @aBP
   public boolean shouldRenderFoodAndArmorBars() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return !var1.isEnabled() || !asw.isOnSkyblock() || !var1.hideFoodAndArmorBars.isTrue();
   }

   @aBP
   public boolean shouldRenderHealthBar() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var1.hideVanillaHealthBarInRift.isTrue() && asw.isInTheRift()) {
         asw var2 = asw.getCurrentLocation();
         if (var2 != asw.OUBLIETTE && var2 != asw.STILLGORE_CHATEAU && var2 != asw.FAIRYLOSPHER_TOWER && asw.isInTheRift()) {
            return false;
         }
      }

      return !var1.isEnabled() || !asw.isOnSkyblock() || !var1.hideVanillaHealthBar.isTrue();
   }

   @aBP
   public boolean shouldRenderExperienceBar() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return !var1.isEnabled() || !asw.isInTheRift() || !var1.hideExperienceBarInRift.isTrue();
   }

   @aiG
   private void a(fq var1) {
      long var2 = System.currentTimeMillis();
      if (this.bjY != null && var2 - this.bka > 3000L) {
         this.bjY = null;
      }

      UP var4 = db.minecraft.UP();
      if (var4 != null) {
         this.bjT = Math.round(this.bjV * (var4.Xs() / var4.YB()));
      }
   }

   @aiK(
      aDT = 20
   )
   private void aEt() {
      if (this.bjX) {
         this.bjR = this.bjR + this.bjS / 50;
         if (this.bjR > this.bjS) {
            this.bjR = this.bjS;
         }
      }

      if (this.bjT != this.bjZ) {
         this.bjY = this.bjT - this.bjZ;
         this.bka = System.currentTimeMillis();
         this.bjZ = this.bjT;
      }
   }

   public int aEu() {
      return this.bjR;
   }

   public void fg(int var1) {
      this.bjR = var1;
   }

   public int aEv() {
      return this.bjS;
   }

   public void fh(int var1) {
      this.bjS = var1;
   }

   public int aEw() {
      return this.bjT;
   }

   public int aEx() {
      return this.bjV;
   }

   public void fi(int var1) {
      this.bjV = var1;
   }

   public void fj(int var1) {
      int var2 = var1 - this.bjT;
      if (var2 >= 5) {
         this.bjU = var2;
      } else {
         this.bjU = 0;
      }
   }

   public int aEy() {
      return this.bjU;
   }

   public int aEz() {
      return this.bjW;
   }

   public void fk(int var1) {
      this.bjW = var1;
   }

   boolean aEA() {
      return this.bjX;
   }

   public void ff(boolean var1) {
      this.bjX = var1;
   }

   public Integer aEB() {
      return this.bjY;
   }

   public int aEC() {
      return this.bkb;
   }

   public void fl(int var1) {
      this.bkb = var1;
   }

   public int aED() {
      return this.bkc;
   }

   public void fm(int var1) {
      this.bkc = var1;
   }
}
