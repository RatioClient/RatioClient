package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.AtomicDouble;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Inflater;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class aga {
   private static final Logger LOGGER = LogManager.getLogger(aga.class);
   public final ReentrantLock bcJ = new ReentrantLock(true);
   protected final Object bcK = new Object();
   private final afR jC;
   private final ConcurrentLinkedQueue<aih> bcL = new ConcurrentLinkedQueue<>();
   private afW bcM = afW.LOGIN;
   private final Inflater bcN = new Inflater();
   private boolean reading = false;
   private boolean bcO = false;
   private UI bcP;
   private Vector3d bcQ;
   private float bcR;
   private float bcS;
   private final AtomicLong bcT = new AtomicLong();
   private final AtomicLong bcU = new AtomicLong();
   private final AtomicLong bcV = new AtomicLong();
   private final AtomicDouble bcW = new AtomicDouble(1.0);
   private long bcX;
   private long bcY;
   private final AtomicReference<aig> bcZ = new AtomicReference<>(aig.END);
   private boolean bda = false;
   private final ConcurrentLinkedQueue<aii> bdb = new ConcurrentLinkedQueue<>();
   private final AtomicBoolean bdc = new AtomicBoolean(false);
   private final AtomicBoolean bdd = new AtomicBoolean(false);
   private String bde = "";
   private float bdf;
   private long bdg = -1L;
   private boolean bdh;

   public aga(afR var1) {
      this.jC = var1;
   }

   public long ayG() {
      return this.ayU() ? this.bcY + this.bcX : this.bcT.get();
   }

   public float ayH() {
      return this.bcW.floatValue();
   }

   public void ayI() {
      this.bcO = false;
      this.jC.compressionThreshold = 0;
      this.bcM = afW.LOGIN;
      this.bcL.clear();
      this.bdb.clear();
      this.bdc.set(false);
      this.bdd.set(false);
      this.a(aig.END);
      LOGGER.debug("fullReset() complete.");
   }

   public void ayJ() {
      this.bcO = false;
      this.jC.compressionThreshold = 0;
      this.bcM = afW.LOGIN;
      this.bcL.clear();
      this.bdb.clear();
      this.bdc.set(false);
      this.bdd.set(false);
      this.bcU.set(0L);
      this.bcT.set(0L);
      if (this.jC.bcp != null) {
         this.jC.bcp.aAE().ayJ();
      }

      this.jC.wr().dS();
      LOGGER.debug("resetPacketReader() complete.");
   }

   public void v(long var1) {
      LOGGER.info("GoToTimestamp called, waiting for lock. timestamp: {}", var1);
      if (this.bcZ.get() != aig.REWIND && this.bcZ.get() != aig.FAST_FORWARD) {
         if (!this.ayU()) {
            try {
               if (db.minecraft.kA() != null && db.minecraft.UP() != null) {
                  this.bcJ.lock();
                  this.bda = this.bcZ.get() == aig.PAUSE;
                  db.getInstance().fC().fZ(null);
                  if (var1 < this.bcT.get()) {
                     LOGGER.info("GoToTimestamp rewind to: {}", var1);
                     ahX var3 = this.jC.wr().aBO().aBH();
                     if (var3.dP()) {
                        this.bcP = db.minecraft.Vj();
                     } else {
                        this.bcQ = var3.dM();
                        this.bcR = var3.getPitch();
                        this.bcS = var3.getYaw();
                     }

                     this.jC.wr().aBN();
                     this.ayJ();
                     this.bdh = true;
                  }

                  LOGGER.info("GoToTimestamp fast-forward to: {}", var1);
                  this.bdf = this.ayH();
                  this.bcV.set(var1);
                  this.a(aig.FAST_FORWARD);
                  this.cP(20.0F);
                  return;
               }
            } finally {
               this.bcJ.unlock();
            }
         }
      }
   }

   public void ayK() {
      this.bcX = 0L;
      this.bcY = this.bcT.get();
      this.a(aig.MANUAL_ADVANCE);
   }

   public void ayL() {
      this.a(aig.PAUSE);
   }

   public void w(long var1) {
      this.bcX += var1;
   }

   public void ayM() {
      for (aih var2 : this.ayN()) {
         this.jC.wr().b(var2.aCj());
      }

      for (aii var4 : this.ayO()) {
         db.getInstance().fH().LR().b(var4.aCk());
      }
   }

   private List<aih> ayN() {
      if (!this.ayU()) {
         return Collections.emptyList();
      } else {
         this.l(this.bcL.isEmpty(), true);
         ArrayList var1 = new ArrayList();

         while (this.ayU()) {
            aih var2 = this.bcL.peek();
            if (var2 == null || var2.getTimestamp() > this.bcY + this.bcX) {
               break;
            }

            this.bcT.set(var2.getTimestamp());
            this.bdd.set(true);
            var1.add(this.bcL.poll());
         }

         return var1;
      }
   }

   private List<aii> ayO() {
      if (!this.ayU()) {
         return Collections.emptyList();
      } else {
         this.ayS();
         ArrayList var1 = new ArrayList();

         while (this.ayU()) {
            aii var2 = this.bdb.peek();
            if (var2 == null || var2.getTimestamp() > this.bcY + this.bcX) {
               break;
            }

            var1.add(this.bdb.poll());
         }

         return var1;
      }
   }

   public aih ayP() {
      this.l(this.bcL.isEmpty(), this.bcZ.get() != aig.FAST_FORWARD);
      aih var1 = this.bcL.poll();
      boolean var2 = false;
      if (var1 != null) {
         if (var1.aCj().dA() && this.bdh) {
            LOGGER.info("Skipping pos look");
            var2 = true;
            this.bdh = false;
         }

         long var3 = var1.getTimestamp();
         aig var5 = this.bcZ.get();
         boolean var6 = var5 == aig.PLAY || var5 == aig.FAST_FORWARD;
         if (var6) {
            long var7 = Math.round((var3 - this.bcT.get()) / this.bcW.get());
            long var9 = System.currentTimeMillis() - this.bcU.get();
            long var11 = var7 - var9;
            if (var11 > 0L) {
               var11 = Math.min(1000L, var11);
               Thread.sleep(var11);
            }
         }

         if (var5 == aig.FAST_FORWARD && var3 >= this.bcV.get() && (!this.bda || !this.bdh)) {
            LOGGER.info("FF finished, timestamp for packet is after the target!");
            if (this.bda) {
               this.a(aig.PAUSE);
            } else {
               this.a(aig.PLAY);
            }

            this.cP(this.bdf);
            db.jp.b(() -> {
               sA var0 = db.getInstance().fI().r(sA.class);
               if (var0 != null) {
                  var0.f(null);
               }
            }, 100L);
         }

         this.bcU.set(System.currentTimeMillis());
         this.bcT.set(var3);
         if (var5 != aig.PAUSE) {
            this.bdd.set(true);
         }

         if (var1.aCj().dB() || var1.aCj().dC()) {
            ahV var13 = db.getInstance().fC().wr();
            UI var8 = var13.aBR();
            if (var8 != null) {
               this.bde = var8.WI().toString();
               var13.aBN();
            } else {
               this.bde = "";
               if (var1.aCj().dB()) {
                  Yc var14 = db.minecraft.kA();
                  if (var14 != null) {
                     var13.fa(false);
                  }
               }
            }
         }
      }

      if (var2) {
         if (db.getInstance().fr().is1_19AndUp()) {
            db.minecraft.q(() -> db.minecraft.k(null));
         }

         return this.ayP();
      } else {
         return var1;
      }
   }

   public aii ayQ() {
      this.ayS();
      aii var1 = this.bdb.peek();
      if (var1 == null) {
         return null;
      } else {
         long var2 = var1.getTimestamp();
         if (this.bcZ.get() == aig.FAST_FORWARD) {
            if (var2 >= this.bcV.get()) {
               return null;
            }

            if (var2 >= this.bcT.get()) {
               return null;
            }
         } else {
            long var4 = Math.round((var2 - this.bcT.get()) / this.bcW.get());
            long var6 = System.currentTimeMillis() - this.bcU.get();
            long var8 = var4 - var6;
            if (var8 > 0L) {
               return null;
            }
         }

         this.bdb.remove();
         return var1;
      }
   }

   private void l(boolean var1, boolean var2) {
      if (this.bcL.size() <= 500 && !this.reading && (!this.jC.bcp.aAE().aAQ() || var1)) {
         this.reading = true;
         if (!var1 && var2) {
            afR.bcf.submit(new agb(this));
         } else {
            synchronized (this.bcK) {
               this.ayR();
            }
         }
      }
   }

   private void ayR() {
      if (!this.bcO && this.bcM == afW.LOGIN) {
         this.bcO = true;
         this.jC.a(this.bcL);
         this.bcM = db.getInstance().fr().is1_20_2AndUp() ? afW.CONFIGURATION : afW.PLAY;
         LOGGER.info("Added Login Success packet.");
      }

      for (int var1 = 0; var1 < 1000; var1++) {
         try {
            ain var2 = this.jC.bcp.aAE().aAI();
            if (var2 == null || var2.getPacketData().length == 0) {
               break;
            }

            if (this.jC.compressionThreshold != 0) {
               byte[] var3 = var2.getPacketData();
               int var4 = var3[0] << 24 | var3[1] << 16 | var3[2] << 8 | var3[3];
               if (var4 > this.jC.compressionThreshold) {
                  this.bcN.setInput(var3);
                  byte[] var5 = new byte[var4];
                  this.bcN.inflate(var5);
                  this.bcN.reset();
                  var2.d(var5);
               }
            }

            afZ var7 = this.jC.a(var2, this.bcM);
            if (!var7.dw()) {
               if (var7.dv() || var7.ayF()) {
                  this.bcM = afW.PLAY;
               }

               if (var7.ayE()) {
                  this.bcM = afW.CONFIGURATION;
               }

               if (var7.dt()) {
                  this.jC.compressionThreshold = var7.getCompressionThreshold();
               }

               this.bcL.add(new aih(var2.getTime(), var7));
            }
         } catch (Exception var6) {
            LOGGER.error("Error reading packet!", var6);
            this.bcL.add(new aih(-1L, null));
         }
      }

      this.reading = false;
   }

   private void ayS() {
      if (!this.bdc.get()) {
         if (!this.jC.ayk().aCh().isEmpty()) {
            this.bdc.set(true);
            this.bdb.addAll(this.jC.ayk().aCh());
         }
      }
   }

   public boolean isPaused() {
      return this.bcZ.get() == aig.PAUSE || this.bcZ.get() == aig.END;
   }

   public boolean ayT() {
      return this.bcZ.get() == aig.END && db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().azo().isRecording();
   }

   public boolean ayU() {
      return this.bcZ.get() == aig.MANUAL_ADVANCE;
   }

   public void cP(float var1) {
      var1 = Math.max(0.1F, var1);
      LOGGER.info("Changing playback speed to: " + var1);
      this.bcW.set(var1);
      this.jC.cP(var1);
   }

   public aig ayV() {
      return this.bcZ.get();
   }

   public void a(aig var1) {
      aig var2 = this.bcZ.getAndSet(var1);
      if (var1 == aig.FAST_FORWARD) {
         this.bdg = -1L;
      }

      boolean var3 = var2 == aig.PAUSE || var2 == aig.END;
      boolean var4 = var1 == aig.PAUSE || var1 == aig.END;
      if (this.jC.ayA() != null && (var3 || var2 == aig.MANUAL_ADVANCE) && !var4 && var1 != aig.MANUAL_ADVANCE) {
         synchronized (this.jC.ayA()) {
            this.jC.ayA().notify();
         }
      }

      if (var4) {
         this.bdd.set(false);
      }

      LOGGER.info("Setting playback state from {} to {}", var2, var1);
   }

   public boolean ayW() {
      if (this.bcZ.get() != aig.FAST_FORWARD) {
         return false;
      } else {
         long var1 = this.bcT.get();
         if (this.bdg == -1L) {
            this.bdg = var1;
            return false;
         } else {
            boolean var3 = var1 - this.bdg > 50L;
            if (var3) {
               this.bdg += 50L;
            }

            return var3;
         }
      }
   }

   public UI ayX() {
      return this.bcP;
   }

   public Vector3d ayY() {
      return this.bcQ;
   }

   public void ayZ() {
      this.bcP = null;
      this.bcQ = null;
   }

   public float aza() {
      return this.bcR;
   }

   public float azb() {
      return this.bcS;
   }

   public boolean azc() {
      return this.bdd.get();
   }

   public String azd() {
      return this.bde;
   }

   public void ga(String var1) {
      this.bde = var1;
   }

   public ConcurrentLinkedQueue<aih> aze() {
      return this.bcL;
   }
}
