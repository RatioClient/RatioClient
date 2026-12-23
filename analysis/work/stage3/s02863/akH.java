package net.badlion.a;
import mc.*;

@aBN
public class akH {
   private long shortestTime = 0L;
   private long longestTime = 0L;
   private transient long started;
   private transient long finished;
   private transient long timeFailed;
   private transient boolean failed;
   private transient boolean newRecord;

   public long aJN() {
      return this.shortestTime;
   }

   public long aJO() {
      return this.longestTime;
   }

   public long getStarted() {
      return this.started;
   }

   public void L(long var1) {
      this.started = var1;
   }

   public boolean isStarted() {
      return this.started > 0L;
   }

   public long aJP() {
      if (!this.isStarted()) {
         return 0L;
      } else if (this.isFinished()) {
         return this.aJR();
      } else {
         return this.aJS() ? this.aJT() : System.currentTimeMillis() - this.started;
      }
   }

   public long aJQ() {
      return this.finished;
   }

   public void a(akI var1, long var2) {
      this.finished = var2;
      if (var2 > 0L && db.getInstance().getActiveModProfile().getSkyblockAddons().enableDungeonTimers.isTrue()) {
         long var4 = this.aJR();
         boolean var6 = this.shortestTime == 0L;
         if (!var6 && var4 >= this.shortestTime) {
            if (var4 > this.longestTime) {
               this.longestTime = var4;
            }
         } else {
            if (!var6 && this.longestTime <= 0L) {
               this.longestTime = this.shortestTime;
            }

            this.shortestTime = var4;
            this.newRecord = true;
            UP var7 = db.minecraft.UP();
            if (!var6 && db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonTimersNewBestMessage.isTrue() && var7 != null) {
               Xl var8 = net.badlion.clientcommon.util.ab.a(
                  net.badlion.clientcommon.util.ab.b("[BLC] ", WY.BLUE, 2),
                  net.badlion.clientcommon.util.ab.mr(
                     "§3" + LC.b("Reached new best time for {0}: {1}", "§b§l" + var1.getName() + "§3", "§f§l" + aqL.formatTime(this.shortestTime))
                  )
               );
               var7.f(var8);
               var7.b("note.pling", 1.0F, 0.5F);
            }
         }
      }
   }

   public boolean isFinished() {
      return this.finished > 0L;
   }

   public long aJR() {
      return this.finished - this.started;
   }

   public boolean aJS() {
      return this.failed;
   }

   public void fp(boolean var1) {
      this.failed = var1;
      this.timeFailed = var1 ? System.currentTimeMillis() : 0L;
   }

   public long aJT() {
      return this.isStarted() ? this.timeFailed - this.started : 0L;
   }

   public boolean aJU() {
      return this.newRecord;
   }

   public boolean isActive() {
      return this.isStarted() && !this.aJS() && !this.isFinished();
   }

   public void d(akI var1) {
      this.started = 0L;
      this.a(var1, 0L);
      this.fp(false);
      this.newRecord = false;
   }
}
