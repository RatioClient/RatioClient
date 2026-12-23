package net.badlion.a;
import mc.*;

import net.badlion.odin.settings.OdinCaptureType;

public enum ayW {
   PUSH_TO_TALK(LC.cW("Push to Talk")),
   ALWAYS_ON(LC.cW("Always On")),
   VOICE_ACTIVITY(LC.cW("Voice Activity"));

   private final String display;

   private ayW(String var3) {
      this.display = var3;
   }

   @Override
   public String toString() {
      return LC.translate(this.display);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public OdinCaptureType toOdin() {
      switch (this) {
         case PUSH_TO_TALK:
            return OdinCaptureType.PUSH_TO_TALK;
         case ALWAYS_ON:
            return OdinCaptureType.ALWAYS_ON;
         case VOICE_ACTIVITY:
            return OdinCaptureType.VOICE_ACTIVATION;
         default:
            return null;
      }
   }
}
