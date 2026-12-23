package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class afD implements aHf {
   @aBP
   private MutableBoolean enabled = new MutableBoolean(true);
   @aBP
   private afG pvpStatisticType;
   private transient boolean subMenuOpen;

   public afD(afG var1) {
      if (var1 != null) {
         this.pvpStatisticType = var1;
      }
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public void reset() {
      this.enabled.setValue(true);
      this.axI();
   }

   public abstract void l(int var1, float var2);

   protected abstract void axI();

   public abstract float axJ();

   public abstract String a(abo.b var1, boolean var2);

   public boolean axK() {
      return false;
   }

   public afG axL() {
      return this.pvpStatisticType;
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
      return this.pvpStatisticType.toString();
   }

   @Override
   public String aqI() {
      return this.pvpStatisticType.toString();
   }

   @Override
   public String getName() {
      return this.pvpStatisticType.toString();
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
