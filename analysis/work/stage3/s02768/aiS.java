package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aiS extends aiP {
   @aBP
   @aiR
   private final aiU subFeature = new aiU();
   @aBP
   @aiM
   private MutableBoolean exampleEnabled = new MutableBoolean(false);
   @aBP
   @aiM
   private aCN testColor = new aCN(-65536);
   @aBP
   @aiM
   private KG.a exampleEnum = KG.a.CENTER;
   @aiG
   private final transient ajZ.a biV = new ajZ.a().b(Pattern.compile("\\+([\\d,]+) Coins!")).a((var1, var2) -> {
      try {
         this.fd(Integer.parseInt(var2.group(1).replace(",", "")));
      } catch (NumberFormatException var4) {
      }
   });

   public aiS() {
      super(aiO.FARMING);
   }

   @Override
   public List<YN<?, ?>> E(Runnable var1) {
      return Lists.newArrayList();
   }

   @aiM
   private void aEb() {
   }

   @aiG
   private void a(fT var1) {
   }

   @aiG(
      aDQ = aiG.a.HIGH
   )
   private void b(fT var1) {
   }

   @aiG(
      aDR = true
   )
   private void a(fR var1) {
   }

   private void fd(int var1) {
   }

   @Override
   public boolean isEnabled() {
      return this.exampleEnabled.isTrue() && super.isEnabled();
   }
}
