package net.badlion.a;
import mc.*;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class azb {
   private final long handle;
   private final UUID mcUuid;
   private net.badlion.a.aze coF;
   private boolean coG;

   public azb(long var1, UUID var3) {
      this.handle = var1;
      this.mcUuid = var3;
   }

   public long getHandle() {
      return this.handle;
   }

   public UUID bnD() {
      return this.mcUuid;
   }

   public Optional<net.badlion.a.aze> bnE() {
      return this.coF == null ? Optional.empty() : Optional.of(this.coF);
   }

   public boolean bnF() {
      return this.coG && !this.bnh() && !this.bni();
   }

   public boolean bnh() {
      return this.bnG() ? net.badlion.a.aza.bnA().bnh() : this.bnE().map(net.badlion.a.aze::bnM).orElse(false);
   }

   public boolean bni() {
      return this.bnG() ? net.badlion.a.aza.bnA().bni() : this.bnE().map(net.badlion.a.aze::bnN).orElse(false);
   }

   public boolean bnG() {
      return Objects.equals(this.mcUuid, db.minecraft.lT().getPlayerUUID());
   }

   void a(net.badlion.a.aze var1) {
      this.coF = var1;
   }

   void gU(boolean var1) {
      this.coG = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         net.badlion.a.azb var2 = (net.badlion.a.azb)var1;
         return this.handle == var2.handle && Objects.equals(this.mcUuid, var2.mcUuid);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.handle, this.mcUuid);
   }
}
