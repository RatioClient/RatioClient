package net.badlion.a;
import mc.*;

public abstract class yW implements yV {
   protected final long UV;
   protected final long UW;
   protected long UX = -1L;
   protected boolean finished = false;

   public yW(long var1) {
      this(var1, 0L);
   }

   public yW(long var1, long var3) {
      this.UV = var1;
      this.UW = var3;
   }

   @Override
   public void start() {
      this.finished = false;
      this.UX = System.currentTimeMillis();
   }

   @Override
   public boolean r(zu<?> var1) {
      return this.UX != -1L && this.Aq() >= this.getDuration();
   }

   @Override
   public void s(zu<?> var1) {
      this.finished = true;
   }

   @Override
   public boolean t(zu<?> var1) {
      return this.UX == -1L || this.finished;
   }

   @Override
   public boolean Ap() {
      return this.finished;
   }

   public long Aq() {
      return System.currentTimeMillis() - this.UX - this.UW;
   }

   public float Ar() {
      if (this.UX == -1L) {
         return 0.0F;
      } else {
         long var1 = this.Aq();
         if (var1 > 0L) {
            float var3 = (float)var1 / (float)this.getDuration();
            return XG.v(var3, 0.0F, 1.0F);
         } else {
            return 0.0F;
         }
      }
   }

   protected long getDuration() {
      dE var1 = db.getInstance().fu();
      double var2 = var1.hL().doubleValue();
      return (long)(this.UV / var2);
   }
}
