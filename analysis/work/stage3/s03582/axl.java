package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class axl extends net.badlion.a.axh {
   @aBP
   private final aCN rtaColor = new aCN(-11011336);
   @aBP
   private final aCN igtColor = new aCN(-382);
   @aBP
   private final MutableBoolean prefixes = new MutableBoolean(true);
   private final transient net.badlion.clientcommon.util.bU clE = new net.badlion.clientcommon.util.bU(4);
   private transient long mC = -1L;
   private transient long time;

   public axl() {
      super("Timer", l.TOP_RIGHT, 1910, 10, 149, 43);
   }

   @Override
   protected void a(alo<?> var1) {
      var1.b(
         new Zj(LC.b("Real Time Text"), this.rtaColor).eA(true),
         new Zj(LC.b("In-Game Time Text"), this.igtColor).eA(true),
         new Zh(LC.b("Show Prefixes"), this.prefixes)
      );
   }

   @Override
   public void reset() {
      super.reset();
      this.rtaColor.setColor(-11011336);
      this.igtColor.setColor(-382);
      this.prefixes.setTrue();
   }

   @Override
   protected void eF(boolean var1) {
      if (this.blf().isRunning()) {
         if (db.minecraft.Vs() || db.minecraft.kA() == null || db.minecraft.UP() == null) {
            this.mC = -1L;
         } else if (this.mC == -1L) {
            this.mC = System.currentTimeMillis();
         } else {
            long var2 = System.currentTimeMillis();
            this.time = this.time + (var2 - this.mC);
            this.mC = var2;
         }
      }

      byte var8 = 2;
      byte var3 = 2;
      long var4 = this.bll();
      long var6 = this.blm();
      if (!this.blf().isRunning() && this.blf().blc() == -1L) {
         var6 = -1L;
         var4 = -1L;
      }

      if (this.rtaColor.isEnabled()) {
         if (this.prefixes.isTrue()) {
            this.a(this.clE.iC(0), var8, var3, "RTA:", this.rtaColor);
            var8 += 24;
         }

         this.a(this.clE.iC(1), var8, var3, this.formatTime(var4), this.rtaColor);
         var8 = 2;
         var3 += 10;
      }

      if (this.igtColor.isEnabled()) {
         if (this.prefixes.isTrue()) {
            this.a(this.clE.iC(2), var8, var3, "IGT:", this.igtColor);
            var8 += 24;
         }

         this.a(this.clE.iC(3), var8, var3, this.formatTime(var6), this.igtColor);
         var3 += 10;
      }

      this.clC = this.prefixes.isTrue() ? 149 : 100;
      this.clD = var3 * 2;
   }

   public void blk() {
      this.mC = -1L;
      this.time = 0L;
   }

   public String formatTime(long var1) {
      if (var1 == -1L) {
         return "xx:xx.xxx";
      } else {
         long var3 = var1 / 60000L % 60L;
         long var5 = var1 / 1000L % 60L;
         long var7 = var1 % 1000L;
         return String.format("%02d:%02d.%03d", var3, var5, var7);
      }
   }

   public long bll() {
      return this.blf().blc() != -1L ? this.blf().blc() : System.currentTimeMillis() - this.blf().blb();
   }

   public long blm() {
      return this.time;
   }
}
