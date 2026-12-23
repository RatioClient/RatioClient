package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aiU extends aiP {
   @aBP
   @aiM
   private MutableBoolean anotherExampleSetting = new MutableBoolean(false);

   @Override
   public YN<?, ?> B(Runnable var1) {
      return null;
   }

   @aiG(
      aDQ = aiG.a.LOW,
      aDR = true
   )
   private void c(fT var1) {
   }

   @Override
   public boolean isEnabled() {
      return this.anotherExampleSetting.isTrue() && super.isEnabled();
   }
}
