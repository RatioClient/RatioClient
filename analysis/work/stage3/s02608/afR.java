package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class afR {
   public static final String bce = "~~replay~~";
   private static final Logger LOGGER = LogManager.getLogger(afR.class);
   public static final ExecutorService bcf = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Save Thread").build());
   public static String bcg = "";
   public static volatile boolean bch;
   private aij bci = aij.NONE;
   protected boolean bcj;
   protected long bck;
   protected long bcl = -1L;
   protected int compressionThreshold;
   private final aga bcm;
   private final agc bcn;
   private final Lock bco;
   public agW bcp;
   protected Map<Integer, String> bcq;
   private int bcr;
   protected afQ bcs;
   protected ahV Nh;
   private aie bct;
   private ExecutorService bcu;
   private ExecutorService bcv;
   private Future<?> bcw;
   private age bcx;
   private aif bcy = new aif();
   private int bcz = -1;
   private String bcA;
   protected final Queue<Pair<Integer, afW>> bcB = new LinkedList<>();

   protected afR() {
      this.bco = new ReentrantLock();
      this.bcm = new aga(this);
      this.bcn = new agc(this);
   }

   public age ayj() {
      return this.bcx;
   }

   public aif ayk() {
      return this.bcy;
   }

   public void ayl() {
      Objects.requireNonNull(this.bcp, "Current replay file is null");
      this.bcx = this.bcp.aAH();
      this.bcy = this.bcp.b(this.bcx);
   }

   public void aym() {
      if (this.bct != null) {
         this.bct.aym();
      }
   }

   public void ayn() {
      if (this.bci == aij.PLAYBACK) {
         this.bcm.a(aig.PAUSE);
      }
   }

   public void ayo() {
      if (this.bci == aij.PLAYBACK) {
         this.bcm.a(aig.PLAY);
      }
   }

   public void cP(float var1) {
      if (this.bci == aij.PLAYBACK && var1 != 0.0F) {
         this.Nh.p(var1);
      }
   }

   public void fZ(String var1) {
      this.bcA = var1;
   }

   public void q(File var1) {
      LOGGER.info("Start playback called: status: {} file: {}", this.bci, var1.getAbsolutePath());
      LOGGER.info("Start playback called: saving: {} currentReplayFile: {}", this.bcj, this.bcp);
      if (this.bci == aij.NONE && !this.bcj && this.bcp == null) {
         this.bci = aij.PLAYBACK;
         this.dI();

         try {
            this.bcp = new agW(var1);
         } catch (IOException var3) {
            LOGGER.error("Failed to load replay file {}", var1, var3);
            return;
         }

         this.bcu = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Packet Replay Thread").build());
         this.bcv = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Player Replay Thread").build());
         this.bct = new aie(this);
         this.bcw = this.bcu.submit(this.bct);
      }
   }

   public void ayp() {
      LOGGER.info("End playback called: status: {}", this.bci);
      if (this.bci == aij.PLAYBACK) {
         this.bci = aij.NONE;
         this.bcw.cancel(true);
         this.bcu.shutdown();
         this.bcv.shutdown();

         try {
            this.bcu.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
            this.bcv.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
         } catch (InterruptedException var2) {
            throw new IllegalStateException("Interrupted while waiting for executor termination", var2);
         }

         this.bct = null;
         this.bcu = null;
         this.bcv = null;
         this.bcm.ayI();
         this.Nh.dR();
         this.Nh.a(null);
         this.bcA = null;
         if (this.bcp != null) {
            this.bcp.a(this.bcx.azi());
            this.bcp.j(this.bcx.azj());
            this.bcp.q(this.bcx.azk());
            this.bcp.a(this.bcy);
            this.bcp.aAF();
            this.bcp = null;
            this.bcx = null;
         }

         this.bcy = new aif();
         this.dJ();
      }
   }

   public void startRecording() {
      if (this.bci != aij.RECORDING && !this.bcj) {
         LOGGER.info("---------------------------");
         LOGGER.info("| Starting recording now! |");
         LOGGER.info("---------------------------");
         this.bci = aij.RECORDING;
         this.compressionThreshold = 0;
         long var1 = 0L;
         if (this.bcl != -1L) {
            var1 = System.currentTimeMillis() - this.bcl;
            this.bcl = -1L;
         }

         this.bck = db.getInstance().getWrapper().getActiveModProfile().getReplay().azZ() ? this.bck + var1 : System.currentTimeMillis();
         bcf.submit(new afS(this));
         if (this.dH()) {
            LOGGER.info("Generating login packets because the user is already in-game!");
            this.bck -= 100L;
            Lock var3 = this.bco;
            var3.lock();

            try {
               this.bcs.dE();
            } finally {
               var3.unlock();
            }
         }
      }
   }

   public void stopRecording() {
      if (this.bci == aij.RECORDING && this.bcp != null) {
         LOGGER.info("-------------------------");
         LOGGER.info("| Ending recording now! |");
         LOGGER.info("-------------------------");
         this.bci = aij.NONE;
         if (!db.getInstance().getWrapper().getActiveModProfile().getReplay().isPaused()) {
            this.bcj = true;
            this.bcn.m(true, true);
         } else {
            this.bcl = System.currentTimeMillis();
            this.bcy.aCi().add(this.bcl - this.bck);
         }
      } else if (this.bci.equals(aij.RECORDING)) {
         this.bci = aij.NONE;
         this.compressionThreshold = 0;
         this.bcn.azh();
      }
   }

   public boolean isRecording() {
      return this.bci == aij.RECORDING;
   }

   public void b(File var1, String var2) {
      if (this.bci == aij.RECORDING) {
         try {
            this.a(Files.readAllBytes(var1.toPath()), var2);
         } catch (IOException var4) {
         }
      }
   }

   public void a(byte[] var1, String var2) {
      if (this.bci == aij.RECORDING) {
         int var3 = ++this.bcr;
         bcf.submit(new afT(this, var2, var1, var3));
      }
   }

   public void b(byte[] var1) {
      if (this.bci.equals(aij.RECORDING)) {
         int var2 = ++this.bcr;
         bcf.submit(new afU(this, var1, var2));
      }
   }

   public void d(afZ var1) {
      this.a(var1, var1.ds());
   }

   public void e(afZ var1) {
      Lock var2 = this.bco;
      var2.lock();

      try {
         this.a(var1, var1.ds());
      } finally {
         var2.unlock();
      }
   }

   public void a(afZ var1, afZ var2) {
      Lock var3 = this.bco;
      var3.lock();

      try {
         this.a(var1, var1.ds());
         this.a(var2, var2.ds());
      } finally {
         var3.unlock();
      }
   }

   public void a(afZ var1, byte[] var2) {
      this.bcn.a(var1, var2);
   }

   public void b(afZ var1, byte[] var2) {
      Lock var3 = this.bco;
      var3.lock();

      try {
         this.a(var1, var2);
      } finally {
         var3.unlock();
      }
   }

   private agW ayq() {
      this.bcp = new agW();
      return this.bcp;
   }

   private agW r(File var1) {
      this.bcp = new agW(var1);
      return this.bcp;
   }

   public afQ ayr() {
      return this.bcs;
   }

   public Lock ays() {
      return this.bco;
   }

   public ahV wr() {
      return this.Nh;
   }

   public aga ayt() {
      return this.bcm;
   }

   public aij ayu() {
      return this.bci;
   }

   public boolean ayv() {
      return this.bci == aij.PLAYBACK && this.Nh.aBP();
   }

   public boolean ayw() {
      aga var1 = this.bcm;
      return var1 == null ? false : var1.ayV() == aig.FAST_FORWARD;
   }

   public void ayx() {
      if (this.bci == aij.RECORDING) {
         this.stopRecording();
      }
   }

   public final boolean B(String var1, String var2) {
      if (!this.ayv()) {
         return false;
      } else {
         agW var3 = this.bcp;
         if (var3 == null) {
            return false;
         } else if (var2.equals(this.bcA)) {
            return true;
         } else {
            InputStream var4 = null;

            boolean var5;
            try {
               var4 = var3.aAE().gi(var2);
               if (var4 != null) {
                  agB var14 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
                  if (var14.running) {
                     var14.cT(true);
                  } else {
                     this.ayn();
                  }

                  Vy var6 = db.minecraft.UZ();
                  File var7 = new File(var6.acI(), var2);
                  if (!var7.isFile()) {
                     var7 = File.createTempFile("badlion-pack", ".zip");
                     var7.deleteOnExit();
                     net.badlion.clientcommon.util.x.a(var4, var7);
                  }

                  var6.a(var7, new afV(this, var14));
                  this.bcA = var2;
                  return true;
               }

               var5 = false;
            } catch (Exception var12) {
               LOGGER.error("Could not apply resource pack", var12);
               return false;
            } finally {
               net.badlion.clientcommon.util.x.M(var4);
            }

            return var5;
         }
      }
   }

   public void a(aij var1) {
      this.bci = var1;
   }

   public int ayy() {
      return ++this.bcz;
   }

   public long ayz() {
      return this.bck;
   }

   public aie ayA() {
      return this.bct;
   }

   public void a(afZ var1) {
   }

   public abstract afZ a(ain var1, afW var2);

   public abstract boolean dH();

   public abstract void dI();

   public abstract void dJ();

   protected abstract void a(ConcurrentLinkedQueue<aih> var1);
}
