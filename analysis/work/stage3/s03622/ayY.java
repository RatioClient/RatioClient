package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import net.badlion.odin.settings.AudioDeviceList.AudioDevice;

@aBN
public class ayY {
   private final String name;

   public ayY(String var1) {
      this.name = var1;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public Optional<AudioDevice> aI(List<AudioDevice> var1) {
      if (this.equals(azi.coU)) {
         Optional var2 = var1.stream().filter(AudioDevice::isDefaultDevice).findFirst();
         if (!var2.isPresent()) {
            var2 = var1.stream().findFirst();
         }

         return var2;
      } else {
         return var1.stream().filter(var1x -> this.getName().equals(var1x.getDeviceName())).findFirst();
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ayY var2 = (ayY)var1;
         return this.name.equals(var2.name);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.name);
   }
}
