package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import net.badlion.a.cM;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class bho {
   private static final Logger a = LogManager.getLogger();
   private static final ThreadFactory b = new ThreadFactoryBuilder().setNameFormat("Chunk Batcher %d").setDaemon(true).build();
   private final List<bhp> c = Lists.newArrayList();
   private final BlockingQueue<bhn> d = Queues.newArrayBlockingQueue(100);
   private final BlockingQueue<bfg> e = Queues.newArrayBlockingQueue(5);
   private final bfe f = new bfe();
   private final bfz g = new bfz();
   protected final Queue<ListenableFutureTask<?>> h = Queues.newArrayDeque();
   private bhp i;
   private final List<bfg> listPausedBuilders = Lists.newArrayList();

   static BlockingQueue<bhn> a(bho var0) {
      return var0.d;
   }

   public bho() {
      for (int var1 = 0; var1 < 2; var1++) {
         bhp var2 = new bhp(this);
         Thread var3 = b.newThread(var2);
         var3.start();
         this.c.add(var2);
      }

      try {
         for (int var5 = 0; var5 < 5; var5++) {
            this.e.add(new bfg());
         }

         this.i = new bhp(this, new bfg());
      } catch (OutOfMemoryError var4) {
         if (db.getInstance().fC().ayv()) {
            db.getInstance().fC().ayp();
            ave.A().a(new axo());
         }
      }
   }

   public String a() {
      return String.format("pC: %03d, pU: %1d, aB: %1d", this.d.size(), this.h.size(), this.e.size());
   }

   public boolean a(long var1) {
      boolean var3 = false;

      long var8;
      do {
         boolean var4 = false;
         synchronized (this.h) {
            if (!this.h.isEmpty()) {
               this.h.poll().run();
               var4 = true;
               var3 = true;
            }
         }

         if (var1 == 0L || !var4) {
            break;
         }

         var8 = var1 - System.nanoTime();
      } while (var8 >= 0L);

      return var3;
   }

   public boolean a(bht var1) {
      var1.c().lock();

      boolean var2;
      try {
         bhn var3 = var1.d();
         var3.a(new bho$1(this, var3));
         boolean var4 = this.d.offer(var3);
         if (!var4) {
            var3.e();
         }

         var2 = var4;
      } finally {
         var1.c().unlock();
      }

      return var2;
   }

   public boolean b(bht var1) {
      var1.c().lock();

      boolean var2;
      try {
         bhn var3 = var1.d();

         try {
            this.i.a(var3);
         } catch (InterruptedException var8) {
         }

         var2 = true;
      } finally {
         var1.c().unlock();
      }

      return var2;
   }

   public void b() {
      this.e();

      while (this.a(0L)) {
      }

      ArrayList var1 = Lists.newArrayList();

      while (var1.size() != 5) {
         try {
            var1.add(this.c());
         } catch (InterruptedException var3) {
         }
      }

      this.e.addAll(var1);
   }

   public void a(bfg var1) {
      this.e.add(var1);
   }

   public bfg c() throws InterruptedException {
      return this.e.take();
   }

   public bhn d() throws InterruptedException {
      return this.d.take();
   }

   public boolean c(bht var1) {
      var1.c().lock();

      boolean var4;
      try {
         bhn var3 = var1.e();
         if (var3 != null) {
            var3.a(new bho$2(this, var3));
            return this.d.offer(var3);
         }

         boolean var2 = true;
         var4 = var2;
      } finally {
         var1.c().unlock();
      }

      return var4;
   }

   public ListenableFuture<Object> a(adf var1, bfd var2, bht var3, bhq var4) {
      if (ave.A().aJ()) {
         if (bqs.f()) {
            this.a(var2, var3.b(var1.ordinal()));
         } else {
            this.a(var2, ((bhs)var3).a(var1, var4), var3);
         }

         var2.c(0.0, 0.0, 0.0);
         return Futures.immediateFuture(null);
      } else {
         ListenableFutureTask var5 = ListenableFutureTask.create(new bho$3(this, var1, var2, var3, var4), null);
         synchronized (this.h) {
            this.h.add(var5);
            return var5;
         }
      }
   }

   protected void a(bfd var1, int var2, bht var3) {
      GL11.glNewList(var2, 4864);
      bfl.E();
      var3.f();
      this.f.a(var1);
      bfl.F();
      GL11.glEndList();
   }

   protected void a(bfd var1, bmt var2) {
      if (var1 instanceof cM && !cM.eQ()) {
         int[] var3 = ((cM)var1).faceVertexCount;
         var2.faceVertexCount = Arrays.copyOf(var3, var3.length);
      }

      this.g.a(var2);
      this.g.a(var1);
   }

   public void e() {
      while (!this.d.isEmpty()) {
         bhn var1 = this.d.poll();
         if (var1 != null) {
            var1.e();
         }
      }
   }

   public boolean hasChunkUpdates() {
      return this.d.isEmpty() && this.h.isEmpty();
   }

   public void pauseChunkUpdates() {
      while (this.listPausedBuilders.size() != 5) {
         try {
            this.a(Long.MAX_VALUE);
            bfg var1 = this.e.poll(100L, TimeUnit.MILLISECONDS);
            if (var1 != null) {
               this.listPausedBuilders.add(var1);
            }
         } catch (InterruptedException var2) {
         }
      }
   }

   public void resumeChunkUpdates() {
      this.e.addAll(this.listPausedBuilders);
      this.listPausedBuilders.clear();
   }
}
