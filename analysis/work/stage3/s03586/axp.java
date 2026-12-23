package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.NotNull;

public abstract class axp {
   private final axf clI;
   private final String name;
   private final Set<net.badlion.clientcommon.event.a> clJ;
   private long clK = -1L;

   public axp(axf var1, String var2, @NotNull net.badlion.clientcommon.event.a... var3) {
      this.clI = var1;
      this.name = var2;
      this.clJ = new HashSet<>(Arrays.asList(var3));
   }

   protected abstract void f(Event var1);

   public final void onEvent(Event var1) {
      if (!this.isCompleted()) {
         this.f(var1);
      }
   }

   protected void complete() {
      this.clK = System.currentTimeMillis() - this.clI.blb();
   }

   public void reset() {
      this.clK = -1L;
   }

   public boolean isCompleted() {
      return this.clK != -1L;
   }

   public long bln() {
      return this.clK;
   }

   public String getName() {
      return this.name;
   }

   public Set<net.badlion.clientcommon.event.a> blo() {
      return this.clJ;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         net.badlion.a.axp var2 = (net.badlion.a.axp)var1;
         return Objects.equals(this.name, var2.name);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.name);
   }
}
