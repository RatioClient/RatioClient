package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class agB implements agA, agy, agz {
   private static final Logger LOGGER = LogManager.getLogger(agB.class);
   public net.badlion.a.aid bdL;
   public boolean running = false;
   public boolean cx = false;
   public boolean bdM = true;
   public long time;
   public long bdN;
   public long startTime;
   public long mC;
   public long bdO;
   public boolean bdP;
   public boolean bdQ;
   public boolean bdR;
   public int frames;
   public int bdS;
   private long bdT;
   public int error = 0;

   public agB(net.badlion.a.aid var1) {
      this.bdL = var1;
   }

   public net.badlion.a.aid azo() {
      return this.bdL;
   }

   @Override
   public void a(agu var1) {
      if (this.running) {
         ahU var2 = this.aAh();
         if (var2 != null) {
            var2.aBH().d(var1.aAd(), var1.aAc());
            ahU.cS(var1.aAe());
            ahU.cT(db.minecraft.getGameSettings().ahm());
         }
      }
   }

   @Override
   public void c(Vector3d var1) {
      if (this.running) {
         ahU var2 = this.aAh();
         if (var2 != null) {
            UP var3 = db.minecraft.UP();
            double var4 = var3.bU(1.0F).y() - var3.lP();
            var2.aBH().n(var1.x, var1.y - var4, var1.z);
            this.eV(-1);
         }
      }
   }

   @Override
   public void eV(int var1) {
      if (this.running) {
         afR var2 = db.getInstance().fC();
         if (var1 == -1) {
            var2.wr().aBN();
         } else {
            var2.wr().eX(var1);
         }
      }
   }

   @Override
   public void setTime(long var1) {
      if (this.running) {
         afR var3 = db.getInstance().fC();
         if (var3.ayt().ayU()) {
            if (this.mC == 0L) {
               this.mC = var1;
            }

            long var4 = this.z(var1);
            long var6 = this.z(this.mC);

            for (int var8 = 0; var8 < (var4 - var6) / 50L; var8++) {
               db.minecraft.tick();
            }

            var3.ayt().w(var1 - this.mC);
            this.mC = var1;

            try {
               var3.ayt().ayM();
            } catch (Exception var9) {
               LOGGER.error("Error Manually polling packets", var9);
            }
         }
      } else {
         this.mC = var1;
      }
   }

   public void y(long var1) {
      if (this.running) {
         this.running = false;
      } else {
         agC var3 = db.getInstance().fC().ayj().azl();
         this.time = var3.aAp();
         this.bdN = var3.getEndTime();
         var1 = this.z(var1 + 50L);
         if (var1 < this.bdN - 100L && var1 > this.time) {
            this.time = var1;
         }

         if (this.time != this.bdN) {
            this.v(this.time);
            this.running = true;
            this.cx = false;
            this.bdM = true;
            this.bdR = true;
            this.mC = 0L;
            this.bdT = -1L;
         }
      }
   }

   public void a(aic var1) {
      if (this.running) {
         this.running = false;
      } else {
         agC var2 = db.getInstance().fC().ayj().azl();
         this.bdS = var1.bdS;
         this.time = this.z(var2.aAp());
         this.bdN = this.z(var2.getEndTime() + 50L);
         this.frames = 0;
         if (this.time != this.bdN) {
            this.bdL.b(var1);
            this.v(this.time);
            this.running = true;
            this.cx = false;
            this.bdM = false;
            this.bdR = true;
            this.bdP = true;
            this.bdQ = false;
            this.mC = 0L;
            this.bdT = -1L;
            this.error = 0;
         }
      }
   }

   private void v(long var1) {
      afR var3 = db.getInstance().fC();
      agC var4 = var3.ayj().azl();
      this.mC = -1L;
      var4.a(var1, this);
      if (this.mC == -1L) {
         ahD var5 = var4.a(var4.aAn(), 0);
         if (var5 != null) {
            this.mC = var5.d(agD.bdX).get().intValue();
         } else {
            this.mC = var1;
         }
      }

      var3.ayt().v(this.mC);
   }

   public void aAf() {
      this.cx = !this.cx;
      if (this.cx) {
         this.bdO = System.currentTimeMillis();
      } else {
         this.startTime = this.startTime + (System.currentTimeMillis() - this.bdO);
      }
   }

   public void cT(boolean var1) {
      this.cx = var1;
      if (this.cx) {
         this.bdO = System.currentTimeMillis();
      } else {
         this.startTime = this.startTime + (System.currentTimeMillis() - this.bdO);
      }
   }

   public void bl(int var1, int var2) {
      if (this.running && this.frames > 0) {
         int var3 = this.bdL.aBW();
         int var4 = this.bdL.aBX();
         if (var3 != var1 || var4 != var2) {
            this.error = 1;
            this.stop();
         }
      }
   }

   public void stop() {
      if (this.running) {
         this.bdT = -1L;
         this.running = false;
         this.bdM = false;
         db.getInstance().fC().ayt().ayL();
         ahU.aBD();
         ahU.aBF();
         if (!this.bdM) {
            this.bdL.stopRecording();
            dh var1 = db.getInstance().getWrapper();
            if (var1.getActiveModProfile().getReplay().azw().isTrue()) {
               db.getInstance().fI().o(sv.class);
            }
         }
      }
   }

   public void aAg() {
      this.bdP = true;
      this.bdQ = false;
      this.frames++;
   }

   public void render() {
      if (this.running && (!this.running || this.bdM || !this.cx)) {
         afR var1 = db.getInstance().fC();
         if (var1.ayt().isPaused()) {
            if (db.minecraft.US() != null && db.minecraft.US().afJ() == Wk.REPLAY_LOADING) {
               db.minecraft.k(null);
               return;
            }

            var1.ayt().ayK();
            this.startTime = System.currentTimeMillis();
            if (!this.bdM) {
               db.getInstance().fI().a(sv.class, true);
            }

            this.bdR = false;
         } else if (this.bdR) {
            return;
         }

         this.d(var1);
      }
   }

   private void d(afR var1) {
      if (var1.ayj() != null && var1.ayj().azl() != null) {
         long var2 = this.getTime();
         if (this.bdT != -1L) {
            ahC var4 = var1.ayj().azl().b(this.bdT, var2);
            if (var4 != null) {
               var4.c(var1.ayj());
               this.bdN = var1.ayj().azl().getEndTime();
            }
         }

         this.bdT = var2;
         if (var2 >= this.bdN) {
            this.stop();
         } else {
            if (this.bdM) {
               var1.ayj().azl().a(var2, this);
            } else if (this.bdP) {
               var1.ayj().azl().a(var2, this);
               this.bdP = false;
            }

            for (agS var5 : agV.aAC()) {
               var5.applyEffect(var2);
            }

            if (!agf.aAa() || db.minecraft.VR()) {
               if (this.bdL.isRecording() && this.aAm() && this.bdL.aCb()) {
                  this.aAg();
               }
            }
         }
      } else {
         LOGGER.warn("Could not apply timeline because the replay data did not initialize it!");
      }
   }

   private ahU aAh() {
      return db.getInstance().fC().wr().aBO();
   }

   public long getTime() {
      if (this.bdM) {
         return this.bdR ? this.time : this.time + (System.currentTimeMillis() - this.startTime);
      } else {
         int var1 = this.frames;
         return var1 < 0 ? this.time : this.time + (long)(var1 * (1000.0 / this.bdS));
      }
   }

   public int aAi() {
      return !this.running ? -1 : (int)((float)this.mC * 20.0F / 1000.0F);
   }

   public float lY() {
      return !this.running ? 0.0F : (float)(this.mC * 20L) / 1000.0F % 1.0F;
   }

   private long z(long var1) {
      return var1 / 50L * 50L;
   }

   public int aAj() {
      return (int)((float)(this.bdN - this.time) / 1000.0F * this.bdS);
   }

   public long aAk() {
      long var1 = System.currentTimeMillis() - this.startTime;
      if (this.cx) {
         var1 -= System.currentTimeMillis() - this.bdO;
      }

      return var1;
   }

   public long aAl() {
      long var1 = this.aAk();
      return (long)((double)var1 / this.frames * this.aAj()) - var1;
   }

   public boolean aAm() {
      return this.bdQ && !this.cx;
   }
}
