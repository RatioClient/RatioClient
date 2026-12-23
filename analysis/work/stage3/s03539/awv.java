package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class awv implements aHf {
   @aBP
   private MutableBoolean enabled = new MutableBoolean(false);
   @aBP
   private MutableFloat particleScale = new MutableFloat(0.1F);
   @aBP
   private aCN particleColor = new aCN(-1);
   @aBP
   private aww particleType;
   private transient boolean subMenuOpen;

   public awv(aww var1) {
      this.particleType = var1;
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public MutableFloat bkB() {
      return this.particleScale;
   }

   public aCN bkC() {
      return this.particleColor;
   }

   public aww bkD() {
      return this.particleType;
   }

   public void reset() {
      this.enabled.setValue(false);
      this.particleScale.setValue(0.1F);
      this.particleColor.setColor(-1);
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
      return this.particleType.getDisplayName();
   }

   @Override
   public String aqI() {
      return this.particleType.getDisplayName();
   }

   @Override
   public String getName() {
      return this.particleType.getDisplayName();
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
