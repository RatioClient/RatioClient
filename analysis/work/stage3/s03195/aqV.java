package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aqV implements aHf {
   @aBP
   private MutableBoolean enabled = new MutableBoolean(true);
   @aBP
   private final aqW blessingType;
   private transient boolean subMenuOpen;

   public aqV(aqW var1) {
      this.blessingType = var1;
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public void reset() {
      this.enabled.setValue(true);
   }

   @Override
   public boolean isEnabled() {
      return this.enabled.booleanValue();
   }

   @Override
   public void setEnabled(boolean var1) {
      this.enabled.setValue(var1);
   }

   @Override
   public String apv() {
      return this.blessingType.getDisplayName();
   }

   @Override
   public String aqI() {
      return this.blessingType.getDisplayName();
   }

   @Override
   public String getName() {
      return this.blessingType.getDisplayName();
   }

   @Override
   public void setName(String var1) {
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
