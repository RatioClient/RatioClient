package net.badlion.clientcommon.manager.buffer;
import mc.*;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;

public class g {
   private static final ExecutorService atd = Executors.newSingleThreadExecutor();
   private static int ate = 0;
   private final int id = ate++;
   private static final Logger LOGGER = LogManager.getLogger(g.class);
   private int asO = -1;
   public long size;
   private int asN;
   private Runnable asR;
   private final f<g.a> atf = new f<>();
   private final String owner;
   private long atg = 0L;

   public g(String var1, long var2, Runnable var4) {
      this.owner = var1;
      this.size = i(var2);
      g.a var5 = new g.a(0L, this.size);
      this.atf.a(var5.MF());
      this.asO = GL30.glGenVertexArrays();
      this.asN = GL15.glGenBuffers();
      GL30.glBindVertexArray(this.asO);
      GL15.glBindBuffer(34962, this.asN);
      if (var4 != null) {
         this.asR = var4;
         this.asR.run();
      }

      GL15.glBufferData(34962, this.size, 35044);
      GL30.glBindVertexArray(db.iW.aeI());
      db.getInstance().fp().gj().b(this.owner, this.size);
   }

   public g.a c(ByteBuffer var1) {
      int var2 = var1.remaining();
      if (var2 % 4 != 0) {
         LOGGER.warn("{} Allocating unaligned buffer: {}", this.id, var2);
      }

      g.a var3 = this.g(var2);
      GL15.glBindBuffer(34962, this.asN);
      GL15.glBufferSubData(34962, var3.ath, var1);
      GL15.glBindBuffer(34962, db.iW.aeJ());
      return var3;
   }

   public g.a d(ByteBuffer var1) {
      int var2 = var1.remaining();
      if (var2 % 4 != 0) {
         LOGGER.warn("{} Allocating unaligned buffer: {}", this.id, var2);
      }

      g.a var3 = this.g(var2);
      var3.e(var1);
      return var3;
   }

   private g.a g(long var1) {
      long var3 = 0L;
      g.a var5 = null;

      for (f.b var7 : this.atf) {
         g.a var8 = (g.a)var7.getItem();
         if (!var8.ME() && var8.getSize() >= var1 && (var5 == null || var8.getSize() < var3)) {
            var3 = var8.getSize();
            var5 = var8;
         }
      }

      if (var5 == null) {
         var5 = this.h(var1);
      }

      if (var5 == null) {
         throw new RuntimeException("Could not allocate memory despite ensuring capacity");
      } else if (var3 == var1) {
         var5.db(true);
         this.atg = this.atg + var5.getSize();
         return var5;
      } else {
         g.a var9 = var5.k(var1);
         var9.db(true);
         this.atf.b(var5.MF(), var9.MF());
         this.atg = this.atg + var9.getSize();
         return var9;
      }
   }

   public void a(g.a var1) {
      if (var1 != null) {
         var1.o(() -> this.b(var1));
      }
   }

   public void delete() {
      if (this.asN != -1) {
         GL15.glDeleteBuffers(this.asN);
         db.getInstance().fp().gj().c(this.owner, this.size);
         this.asN = -1;
      }

      if (this.asO != -1) {
         GL30.glDeleteVertexArrays(this.asO);
         this.asO = -1;
      }
   }

   private void b(g.a var1) {
      f.b var2 = var1.MF();
      g.a var3 = var2.ata == null ? null : (g.a)var2.ata.getItem();
      g.a var4 = var2.atb == null ? null : (g.a)var2.atb.getItem();
      this.atg = this.atg - var1.getSize();
      if (var3 != null && !var3.ME()) {
         var3.size = var3.size + var1.size;
         this.atf.b(var1.MF());
         if (var4 != null && !var4.ME()) {
            var3.size = var3.size + var4.size;
            this.atf.b(var4.MF());
         }
      } else if (var4 != null && !var4.ME()) {
         var1.size = var1.size + var4.size;
         var1.db(false);
         this.atf.b(var4.MF());
      } else {
         var1.db(false);
      }

      if (this.size / 4L > this.atg + 409600L) {
         this.h(-this.size / 2L);
      }
   }

   private g.a h(long var1) {
      long var3 = Math.max(i(409600L + this.size / 4L), i(var1));
      if (var1 >= 0L) {
         if ((this.atg + var1) * 2L < this.size) {
            var3 = 0L;
         }
      } else {
         var3 = var1;
      }

      this.size += var3;
      db.getInstance().fp().gj().b(this.owner, var3);
      int var5 = GL15.glGenBuffers();
      GL15.glBindBuffer(36663, var5);
      GL15.glBufferData(36663, this.size, 35044);
      GL15.glBindBuffer(36662, this.asN);
      ArrayList var6 = new ArrayList();
      long var7 = 0L;

      for (f.b var10 : this.atf) {
         g.a var11 = (g.a)var10.getItem();
         if (!var11.ME()) {
            var6.add(var11);
         } else {
            if (!var11.MG()) {
               GL31.glCopyBufferSubData(36662, 36663, var11.ath, var7, var11.size);
            }

            var11.j(var7);
            var7 += var11.size;
         }
      }

      GL15.glBindBuffer(36663, 0);
      GL15.glBindBuffer(36662, 0);
      GL15.glDeleteBuffers(this.asN);
      this.asN = var5;
      GL30.glBindVertexArray(this.asO);
      GL15.glBindBuffer(34962, this.asN);
      if (this.asR != null) {
         this.asR.run();
      }

      GL30.glBindVertexArray(db.iW.aeI());
      long var13 = this.size - var7;

      for (g.a var12 : var6) {
         this.atf.b(var12.MF());
      }

      g.a var15 = new g.a(var7, var13);
      this.atf.a(var15.MF());
      return var15;
   }

   private static long i(long var0) {
      long var2 = var0 % 4096L;
      if (var0 != 0L) {
         var0 += 4096L - var2;
      }

      return var0;
   }

   public int Mx() {
      return this.asN;
   }

   public int MC() {
      return this.asO;
   }

   public class a {
      private long ath;
      private long size;
      private boolean ati = false;
      private final f.b<g.a> atj;
      private volatile boolean atk = false;
      private final List<Runnable> atl = new ArrayList<>();

      public a(long var2, long var4) {
         this.ath = var2;
         this.size = var4;
         this.atj = new f.b<>(this);
      }

      public boolean ME() {
         return this.ati;
      }

      public long getAddress() {
         return this.ath;
      }

      private void j(long var1) {
         this.ath = var1;
      }

      public long getSize() {
         return this.size;
      }

      private void db(boolean var1) {
         this.ati = var1;
      }

      private f.b<g.a> MF() {
         return this.atj;
      }

      private g.a k(long var1) {
         long var3 = this.ath;
         this.ath += var1;
         this.size -= var1;
         return g.this.new a(var3, var1);
      }

      public void o(Runnable var1) {
         if (!this.atk) {
            var1.run();
         } else {
            this.atl.add(var1);
         }
      }

      public boolean MG() {
         return this.atk;
      }

      private void e(ByteBuffer var1) {
         this.atk = true;
         int var2 = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, var2);
         GL15.glBufferData(34962, var1.remaining(), 35046);
         ByteBuffer var3 = GL15.glMapBuffer(34962, 35001, null);
         g.atd.execute(() -> {
            var3.put(var1);
            db.jp.m(() -> {
               GL15.glBindBuffer(36662, var2);
               GL15.glUnmapBuffer(36662);
               GL15.glBindBuffer(36663, g.this.asN);
               GL31.glCopyBufferSubData(36662, 36663, 0L, this.ath, this.size);
               GL15.glDeleteBuffers(var2);
               this.atk = false;
               this.atl.forEach(Runnable::run);
               this.atl.clear();
            });
         });
      }
   }
}
