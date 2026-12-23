package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.NotNull;

public class fn extends Event {
   private final int qT;
   private final int hn;
   private final int ho;
   @NotNull
   private final Vg stack;

   public fn(int var1, int var2, int var3, @NotNull Vg var4) {
      super(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
      this.qT = var1;
      this.hn = var2;
      this.ho = var3;
      this.stack = var4;
   }

   public fn(int var1) {
      this(var1, 0, 0, Vm.aLl);
   }

   public int kX() {
      return this.qT;
   }

   public int kY() {
      return this.hn;
   }

   public int kZ() {
      return this.ho;
   }

   @NotNull
   public Vg la() {
      return this.stack;
   }
}
