package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.UUID;

class atQ extends atR {
   atQ(String var1, UUID var2) {
      super(var1, var2);
   }

   @Override
   public UP ls() {
      return db.minecraft.UP();
   }

   @Override
   public Optional<Integer> bgY() {
      return Optional.of(17);
   }
}
