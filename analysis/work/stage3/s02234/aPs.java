package net.badlion.a;
import mc.*;

import com.google.common.base.Charsets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.buffer.ByteBufInputStream;
import mc.io.netty.buffer.Unpooled;
import mc.io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;

public class aPs implements VK {
   private static final ThreadPoolExecutor cVs = new ScheduledThreadPoolExecutor(
      10, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build()
   );
   private final bdg cTL = new bdg();
   private bdf cVt;
   private bpq.b cVu;
   private bpq.c cVv;
   private Map<String, String> cVw = new HashMap<>();
   private Map<String, BufferedImage> cVx = new HashMap<>();
   private bde cVy;
   private AtomicBoolean cVz = new AtomicBoolean(true);

   @Override
   public void init() {
      this.cVt = new bdf(ave.A());
      this.cVt.a();
      this.cVv = new bpq.c();

      try {
         this.cVu = new bpq.b(this.cVv);
         this.cVu.start();
      } catch (Exception var2) {
         LogManager.getLogger().warn("Unable to start LAN server detection: " + var2.getMessage());
      }
   }

   @Override
   public void cleanUp() {
      if (this.cVu != null) {
         this.cVu.interrupt();
         this.cVu = null;
      }

      for (Runnable var2 : new ArrayList<>(cVs.getQueue())) {
         cVs.remove(var2);
      }

      this.cTL.b();
      this.cVw.clear();
   }

   @Override
   public void update() {
      for (int var1 = 0; var1 < this.cVt.c(); var1++) {
         bde var2 = this.cVt.a(var1);
         if (var2.d() && !this.c(var2)) {
            this.cX(var1);
         }

         if (!var2.h) {
            var2.h = true;
            var2.e = -2L;
            cVs.submit(new aPt(this, var2));
         }

         String var3 = var2.c();
         if (var3 != null && !var3.equals(this.cVw.get(var2.b))) {
            this.cVw.put(var2.b, var3);
            this.a(var2, var3);
         }
      }

      if (this.cVv.a()) {
         for (bpq.a var6 : this.cVv.c()) {
            this.cVt.a(new bde("LAN Server", var6.b(), true));
         }

         this.cVv.b();
      }

      this.cTL.a();
   }

   @Override
   public void refresh() {
      for (int var1 = 0; var1 < this.cVt.c(); var1++) {
         bde var2 = this.cVt.a(var1);
         var2.h = false;
      }
   }

   @Override
   public Collection<VJ> adq() {
      if (this.cVt == null) {
         this.init();
      }

      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.cVt.c(); var2++) {
         bde var3 = this.cVt.a(var2);
         aPr var4 = new aPr(
            var3.a,
            var3.b,
            var3.d,
            var3.f,
            var3.g,
            this.cVx.get(var3.b),
            var3.c,
            var3.i,
            !var3.h || var3.e == -2L,
            var3.e,
            var3.bacEnabled,
            var3.bacCount,
            var3.d(),
            VJ.a.NORMAL,
            VJ.b.valueOf(var3.b().name())
         );
         var1.add(var4);
      }

      return var1;
   }

   @Override
   public Collection<VJ> adr() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.cVv.c().size(); var2++) {
         bpq.a var3 = (bpq.a)this.cVv.c().get(var2);
         bde var4 = new bde("LAN Server", var3.b(), true);
         aPr var5 = new aPr(
            var4.a,
            var4.b,
            var4.d,
            var4.f,
            var4.g,
            this.cVx.get(var4.b),
            var4.c,
            var4.i,
            !var4.h || var4.e == -2L,
            var4.e,
            var4.bacEnabled,
            var4.bacCount,
            var4.d(),
            VJ.a.NORMAL,
            VJ.b.valueOf(var4.b().name())
         );
         var1.add(var5);
      }

      return var1;
   }

   @Override
   public boolean ads() {
      boolean var1 = this.cVz.get();
      this.cVz.set(false);
      return var1;
   }

   @Override
   public void c(VJ var1) {
      if (this.cVy == null || !this.cVy.b.equals(var1.Vy())) {
         this.cVy = new bde(var1.getServerName(), var1.Vy(), false);
      }

      if (!this.cVy.h || var1.adp()) {
         if (!var1.adp()) {
            this.cVy.e = -2L;
            this.cVy.h = true;
         }

         cVs.submit(new aPu(this));
      }

      var1.ee(this.cVy.d);
      var1.o(this.cVy.e);
      var1.dH(!this.cVy.h || this.cVy.e == -2L);
      var1.eg(this.cVy.c);
      var1.i(this.cVx.get(this.cVy.b));
      var1.dI(this.cVy.bacEnabled);
      var1.cW(this.cVy.bacCount);
      var1.setVersion(this.cVy.f);
      String var2 = this.cVy.c();
      if (var2 != null && !var2.equals(this.cVw.get(this.cVy.b))) {
         this.cVw.put(this.cVy.b, var2);
         this.a(this.cVy, var2);
      }
   }

   @Override
   public VJ o(String var1, String var2) {
      return new aPr(var1, var2, "", 47, "1.8.9", null, "", "", false, -1L, false, 0, false, VJ.a.NORMAL, VJ.b.PROMPT);
   }

   @Override
   public void a(VJ var1, String var2, String var3, VJ.b var4) {
      for (int var5 = 0; var5 < this.adq().size(); var5++) {
         bde var6 = this.cVt.a(var5);
         if (var6.b.equals(var1.Vy())) {
            var6.a = var2;
            var6.b = var3;
            var6.a(bde.a.valueOf(var4.name()));
         }
      }

      this.cVt.b();
   }

   @Override
   public void c(String var1, String var2, boolean var3) {
      bde var4 = new bde(var1, var2, var3);
      this.cVt.a(var4);
      this.cVt.b();
   }

   private void a(bde var1, String var2) {
      ByteBuf var3 = Unpooled.copiedBuffer(var2, Charsets.UTF_8);
      BufferedImage var4 = null;

      try {
         ByteBuf var5 = Base64.decode(var3);

         try {
            var4 = bml.a(new ByteBufInputStream(var5));
            Validate.validState(var4.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
            Validate.validState(var4.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
         } finally {
            var5.release();
         }
      } catch (Throwable var15) {
         LogManager.getLogger().error("Invalid icon for server " + var1.a + " (" + var1.b + ")", var15);
         var1.a((String)null);
      } finally {
         var3.release();
      }

      this.cVx.put(var1.b, var4);
   }

   private boolean c(bde var1) {
      for (bpq.a var3 : this.cVv.c()) {
         if (var1.b == var3.b()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void cX(int var1) {
      this.cVt.b(var1);
      this.cVt.b();
   }

   @Override
   public void aT(int var1, int var2) {
      this.cVt.a(var1, var2);
      this.cVt.b();
   }

   @Override
   public BufferedImage ei(String var1) {
      return this.cVx.get(var1);
   }
}
