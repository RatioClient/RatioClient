package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class th implements Function<aic.a, String> {
   public String apply(net.badlion.a.aic.a var1) {
      return this.b(var1);
   }
   private final sZ NY;
   th(sZ var1) {
      this.NY = var1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String b(aic.a var1) {
      switch (var1) {
         case MP4_CUSTOM_BITRATE:
         default:
            return LC.b("MP4 - Custom bitrate");
         case MP4_HIGH:
            return LC.b("MP4 - High quality");
         case MP4_MEDIUM:
            return LC.b("MP4 - Medium quality");
         case MP4_LOW:
            return LC.b("MP4 - Low quality");
         case MP4_LOSSLESS:
            return LC.b("MP4 - Lossless");
         case MOV_CUSTOM_BITRATE:
            return LC.b("MOV - Custom bitrate");
         case MOV_LOSSLESS:
            return LC.b("MOV - Lossless");
         case MKV_CUSTOM_BITRATE:
            return LC.b("MKV - Custom bitrate");
         case MKV_LOSSLESS:
            return LC.b("MKV - Lossless");
      }
   }
}
