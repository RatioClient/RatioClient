package net.badlion.a;
import mc.*;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.function.Supplier;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class adW {
   private static final Logger LOGGER = LogManager.getLogger(adW.class);
   private final adV aXz;
   private final Yc qA;

   public adW(adV var1) {
      this.aXz = var1;
      this.qA = db.minecraft.kA();
   }

   public adV auV() {
      return this.aXz;
   }

   public double c(Vector3dc var1) {
      return this.aXz.c(var1);
   }

   public int auW() {
      int var1 = db.minecraft.getGameSettings().agq();
      adU var2 = db.getInstance().getActiveModProfile().getDistantHorizons();
      int var3 = Math.max(0, ((int)Math.sqrt(this.aXz.auS()) - 64 - (var1 << 4)) / (var2.auI() >> 1));
      if (var3 == 0) {
         return 1;
      } else {
         int var4 = 32 - Integer.numberOfLeadingZeros(var3 - 1);
         int var5 = 33 - Integer.numberOfLeadingZeros(var4 - 1);
         int var6 = 1 << var5;
         return Math.min(var6, 64);
      }
   }

   public void a(adZ var1, aeG var2) {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();

      try (
         DeflaterOutputStream var4 = new DeflaterOutputStream(var3, new Deflater(1));
         BufferedOutputStream var6 = new BufferedOutputStream(var4, 4096);
         DataOutputStream var8 = new DataOutputStream(var6);
      ) {
         var1.a(var8);
      } catch (IOException var62) {
         throw new RuntimeException(var62);
      }

      var2.a(this.qA.ani().getId(), this.aXz.auT(), this.aXz.auU(), var1.getScale(), var3.toByteArray());
   }

   public aex a(int var1, boolean var2, aeG var3, Supplier<Boolean> var4, adV var5) {
      adZ var6 = this.a(var1, var3);
      return var6 != null && !var4.get() ? var6.a(var2, var5) : null;
   }

   public aex a(int var1, boolean var2, boolean var3, aen var4, aeG var5, int var6, Supplier<Boolean> var7, adV var8) {
      adZ var9 = var2 ? null : this.a(var1, var5);
      if (var9 == null || (Boolean)var7.get()) {
         if (var4.ani() != this.qA.ani()) {
            throw new IllegalStateException();
         }

         List var10 = new aeq(var7).a(this, var0 -> adT.aXs.execute(() -> {
            try {
               var0.run();
            } catch (Exception var2x) {
               LOGGER.error("Error generating distant chunk mesh", var2x);
            }
         }), var4, Math.max(1, var1 - 5), var6);
         if (var10 != null) {
            for (adZ var12 : var10) {
               this.a(var12, var5);
            }

            var9 = var10.stream().filter(var1x -> var1x.getScale() == var1).findFirst().orElse(null);
         }
      }

      return var9 != null && !var7.get() ? var9.a(var3, var8) : null;
   }

   private adZ a(int var1, aeG var2) {
      try {
         byte[] var3 = var2.s(this.qA.ani().getId(), this.aXz.auT(), this.aXz.auU(), var1);
         if (var3 == null) {
            return null;
         } else {
            DataInputStream var4 = new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var3)), 4096));
            return adZ.c(var4);
         }
      } catch (IOException var5) {
         return null;
      }
   }

   public int a(aeG var1) {
      return var1.t(this.qA.ani().getId(), this.aXz.auT(), this.aXz.auU(), this.auW());
   }

   public Yc kA() {
      return this.qA;
   }
}
