package net.badlion.a;
import mc.*;

import java.util.Locale;

public class awx implements aHf {
   @aBP
   private int effectId;
   @aBP
   private boolean enabled = true;
   @aBP
   private String displayName;
   @aBP
   private String customName;
   @aBP
   private final aCN nameColor = new aCN(-1, false);
   @aBP
   private final aCN timerColor = new aCN(-5592321, false);
   @aBP
   private int order = 99;
   private transient boolean subMenuOpen = false;

   public awx(Vj var1) {
      this.effectId = var1.getID();
      this.displayName = this.customName = db.minecraft.d(var1.getName());
   }

   public void reset() {
      this.nameColor.setColor(-1);
      this.nameColor.setEnabled(false);
      this.timerColor.setColor(-5592321);
      this.timerColor.setEnabled(false);
      this.order = 99;
   }

   public int ZX() {
      return this.effectId;
   }

   public void fO(String var1) {
      this.customName = var1;
   }

   public String bkE() {
      return this.customName;
   }

   public aCN bkF() {
      return !this.nameColor.isEnabled() ? db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfn() : this.nameColor;
   }

   public aCN bkG() {
      return this.nameColor;
   }

   public aCN bkH() {
      return !this.timerColor.isEnabled() ? db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfm() : this.timerColor;
   }

   public aCN bkI() {
      return this.timerColor;
   }

   public int getOrder() {
      return this.order;
   }

   public void hs(int var1) {
      this.order = var1;
   }

   @Override
   public boolean isEnabled() {
      return this.enabled;
   }

   @Override
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   @Override
   public String apv() {
      return this.displayName.toUpperCase(Locale.ROOT);
   }

   @Override
   public String aqI() {
      return this.displayName.toUpperCase(Locale.ROOT);
   }

   @Override
   public String getName() {
      return this.displayName;
   }

   @Override
   public void setName(String var1) {
      this.displayName = var1;
   }

   @Override
   public boolean aqJ() {
      return this.subMenuOpen;
   }

   @Override
   public void eH(boolean var1) {
      this.subMenuOpen = var1;
   }

   @Override
   public boolean aqK() {
      return false;
   }

   @Override
   public void eI(boolean var1) {
   }
}
