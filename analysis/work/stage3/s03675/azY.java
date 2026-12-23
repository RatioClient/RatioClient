package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class azY {
   private static final Logger LOGGER = LogManager.getLogger(azY.class);
   private final ScheduledExecutorService cpE;
   private final aAe cpF;
   private final aAa cpG;
   private boolean menuOpened = false;
   private final List<Integer> cpH = new ArrayList<>();
   private final List<Integer> cpI = new ArrayList<>();
   private volatile ScheduledFuture<?> cpJ;

   public azY() {
      this.cpE = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryBuilder().setNameFormat("badlion-trace-profiler").build());
      this.cpF = new aAe();
      this.cpG = new aAa();
   }

   private void a(Collection<Thread> var1, long var2) {
      db.jp.m(this::boJ);

      for (Thread var5 : var1) {
         String var6 = var5.getName();
         StackTraceElement[] var7 = var5.getStackTrace();
         this.cpF.lp(var6).a(var7, var2);
      }
   }

   public void boJ() {
      this.menuOpened = this.menuOpened | db.minecraft.US() != null;
      int var1 = db.minecraft.kA() == null ? 0 : db.minecraft.kA().getEntities().size();
      this.cpH.add(var1);
      this.cpI.add(db.minecraft.VU());
   }

   public int boK() {
      int var1 = 0;

      for (int var3 : this.cpH) {
         var1 += var3;
      }

      return this.cpH.isEmpty() ? 0 : var1 / this.cpH.size();
   }

   public int boL() {
      int var1 = 0;

      for (int var3 : this.cpI) {
         var1 += var3;
      }

      return this.cpH.isEmpty() ? 0 : var1 / this.cpI.size();
   }

   public CompletableFuture<Boolean> a(long var1, TimeUnit var3) {
      return this.a(var1, -1L, var3);
   }

   public CompletableFuture<Boolean> a(long var1, long var3, TimeUnit var5) {
      return this.a(var1, var3, var5, Collections.singletonList(db.jk));
   }

   public CompletableFuture<Boolean> a(long var1, long var3, TimeUnit var5, Collection<Thread> var6) {
      if (this.cpJ != null) {
         LOGGER.warn("Tried to start profiler while running!");
         return CompletableFuture.completedFuture(false);
      } else {
         this.cpF.reset();
         this.menuOpened = false;
         this.cpH.clear();
         this.cpI.clear();
         this.cpJ = this.cpE.scheduleAtFixedRate(() -> this.a(var6, var1), 0L, var1, var5);
         CompletableFuture var7 = new CompletableFuture();
         if (var3 > 0L) {
            this.cpE.schedule(() -> {
               this.stop();
               var7.complete(true);
            }, var3, var5);
         }

         LOGGER.info(String.format("Started trace profiler - interval: %d duration: %d unit: %s", var1, var3, var5));
         return var7;
      }
   }

   public void stop() {
      if (this.cpJ == null) {
         LOGGER.warn("Tried to stop profiler while not running!");
      } else {
         this.cpJ.cancel(false);
         this.cpJ = null;
         LOGGER.info("Stopped trace profiler");
         this.cpG.a(this.cpF);
      }
   }

   public aAe boM() {
      return this.cpF;
   }

   public boolean boN() {
      return this.menuOpened;
   }
}
