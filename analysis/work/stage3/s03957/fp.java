package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fp extends Event {
   private final int qO;
   private boolean qU;
   private final boolean qV;
   private final boolean qW;
   private final boolean qX;

   public fp(int var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      super(net.badlion.clientcommon.event.a.KEY_PRESS);
      this.qO = var1;
      this.qU = var2;
      this.qV = var3;
      this.qW = var4;
      this.qX = var5;
   }

   public int kO() {
      return this.qO;
   }

   public void setPressed(boolean var1) {
      this.qU = var1;
   }

   public boolean isPressed() {
      return this.qU;
   }

   public boolean lc() {
      return this.qV;
   }

   public boolean ld() {
      return this.qW;
   }

   public boolean le() {
      return this.qX;
   }
}
