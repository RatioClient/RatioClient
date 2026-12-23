package net.badlion.a;
import mc.*;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public class azc {
   private final long handle;
   private final azC roomData;
   private final Set<net.badlion.a.azb> coH = new LinkedHashSet<>();

   public azc(long var1, @NotNull azC var3) {
      this.handle = var1;
      this.roomData = var3;
   }

   public long getHandle() {
      return this.handle;
   }

   public azC bnH() {
      return this.roomData;
   }

   public Set<net.badlion.a.azb> bnI() {
      return this.coH;
   }

   public Optional<net.badlion.a.azb> as(long var1) {
      return this.coH.stream().filter(var2 -> var2.getHandle() == var1).findFirst();
   }

   public boolean bnJ() {
      return this.roomData.bnJ();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         net.badlion.a.azc var2 = (net.badlion.a.azc)var1;
         return this.handle == var2.handle && Objects.equals(this.roomData, var2.roomData);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.handle, this.roomData);
   }
}
