package net.badlion.a;
import mc.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.zip.Deflater;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class agc {
   private static final Logger LOGGER = LogManager.getLogger(agc.class);
   private final afR jC;
   private final BlockingQueue<ain> bdj = new ArrayBlockingQueue<>(1000);
   protected Set<String> bdk = new HashSet<>();
   private final Deflater bdl = new Deflater();
   protected final Object bdm = new Object();

   public agc(afR var1) {
      this.jC = var1;
   }

   public void a(afZ var1, byte[] var2) {
      if (var2 == null) {
         LOGGER.warn("Null packet bytes found for packet {}", var1);
      } else {
         try {
            if (var1.dv()) {
               return;
            }

            if (var1.du()) {
               return;
            }

            if (var1.dz()) {
               return;
            }

            if (var1.dx()) {
               String var3 = var1.dy();
               if (!var3.isEmpty()) {
                  this.bdk.add(var3);
               }
            }

            if (this.jC.compressionThreshold != 0) {
               ByteArrayOutputStream var7 = new ByteArrayOutputStream();
               net.badlion.a.aip.a(var7, var2.length);
               if (var2.length > this.jC.compressionThreshold) {
                  byte[] var4 = new byte[1024];
                  this.bdl.setInput(var2);
                  this.bdl.finish();

                  while (!this.bdl.finished()) {
                     int var5 = this.bdl.deflate(var4);
                     var7.write(var4, 0, var5);
                  }

                  this.bdl.reset();
               } else {
                  var7.write(var2);
               }

               var2 = var7.toByteArray();
            }

            if (var1.dt()) {
               this.jC.compressionThreshold = var1.getCompressionThreshold();
            }

            this.c(var2);
         } catch (IOException var6) {
            LOGGER.catching(var6);
         }
      }
   }

   private void c(byte[] var1) {
      if (this.jC.isRecording()) {
         ain var2 = new ain(System.currentTimeMillis() - this.jC.ayz(), var1);
         if (this.bdj.remainingCapacity() == 0) {
            this.m(true, false);
         }

         this.bdj.add(var2);
         this.m(false, false);
      }
   }

   protected void m(boolean var1, boolean var2) {
      if (this.bdj.remainingCapacity() <= 0 || var1) {
         ArrayList var3 = new ArrayList(1000);
         this.bdj.drainTo(var3);
         long var4 = System.currentTimeMillis();
         agW var6 = this.jC.bcp;
         UP var7;
         if (var6 != null && var6.beI == null && (var7 = db.minecraft.UP()) != null) {
            var6.beI = var7.WI();
            var6.selfName = var7.getName();
         }

         afR.bcf.submit(new agd(this, var3, var2, var4));
      }
   }

   public void azh() {
      this.bdk.clear();
   }
}
