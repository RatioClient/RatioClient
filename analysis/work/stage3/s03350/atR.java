package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

class atR {
   private final String name;
   private final UUID bXH;

   atR(String var1, UUID var2) {
      this.name = var1;
      this.bXH = var2;
   }

   public UP ls() {
      return db.minecraft.kA().q(this.bXH);
   }

   public Optional<Integer> bgY() {
      Wy var1 = db.minecraft.UP().YV();
      if (var1 != null) {
         Wx var2 = var1.dr(0);
         if (var2 != null) {
            String var3 = this.name;
            Ww var4 = var1.a(var3, var2);
            if (var4 != null) {
               return Optional.of(var4.getValue());
            }
         }
      }

      return Optional.empty();
   }

   public WJ bgZ() {
      List var1 = db.minecraft.UY().acT();
      return var1 == null ? db.jl.eN() : var1.stream().filter(var1x -> var1x.getId().equals(this.bXH)).findFirst().map(VH::acZ).orElse(db.jl.eN());
   }

   public String getName() {
      return this.name;
   }

   public UUID getId() {
      return this.bXH;
   }
}
