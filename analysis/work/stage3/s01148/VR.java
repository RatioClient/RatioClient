package net.badlion.a;
import mc.*;

public enum VR {
   NONE(-1),
   LINEAR(9729),
   EXP(2048),
   EXP2(2049);

   private final int capabilityId;

   private VR(int var3) {
      this.capabilityId = var3;
   }

   public int getCapabilityId() {
      return this.capabilityId;
   }

   public static VR fromCapabilityId(int var0) {
      switch (var0) {
         case 2048:
            return EXP;
         case 2049:
            return EXP2;
         case 9729:
            return LINEAR;
         default:
            throw new RuntimeException("Unexpected fog capability " + var0);
      }
   }
}
