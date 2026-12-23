package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class awd {
   private static final Logger LOGGER = LogManager.getLogger("MapManager");
   public static final int cjz = 48;
   private final ExecutorService cjA = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Map Manager Save Thread").build());
   private final EnumMap<XT, Cache<WT, awc>> cjB = new EnumMap<>(XT.class);
   private final ThreadLocal<ByteBuffer> cjC = ThreadLocal.withInitial(() -> ByteBuffer.allocate(9216));
   private final ThreadLocal<ByteBuffer> cjD = ThreadLocal.withInitial(() -> ByteBuffer.allocate(9216));
   private final net.badlion.a.awf cjE;

   public awd(net.badlion.a.awf var1) {
      this.cjE = var1;
   }

   public void a(XT var1, int var2, int var3, int[] var4) {
      Cache var5 = this.c(var1);
      var5.put(new WT(var2, var3), new awc(var4));
      if (this.cjE.bjT()) {
         this.cjA.execute(() -> {
            ByteBuffer var5x = this.cjC.get();
            ((Buffer)var5x).rewind();
            var5x.asIntBuffer().put(var4);
            Path var6 = this.cjE.d(var1, var2, var3);

            try (GZIPOutputStream var7 = new GZIPOutputStream(new BufferedOutputStream(Files.newOutputStream(var6)), var5x.capacity())) {
               var7.write(var5x.array(), 0, var5x.capacity());
            } catch (IOException var20) {
               LOGGER.warn("Failed to save map image ", var20);
            }
         });
      }
   }

   public Optional<awc> a(XT var1, int var2, int var3) {
      Cache var4 = this.c(var1);
      WT var5 = new WT(var2, var3);
      return Optional.ofNullable((awc)var4.getIfPresent(var5));
   }

   public Optional<awc> b(XT var1, int var2, int var3) {
      Optional var4 = this.a(var1, var2, var3);
      if (var4.isPresent()) {
         return var4;
      } else if (!this.cjE.bjT()) {
         return Optional.empty();
      } else {
         Optional var5 = this.c(var1, var2, var3);
         Cache var6 = this.c(var1);
         if (var5.isPresent()) {
            WT var7 = new WT(var2, var3);
            var6.put(var7, var5.get());
         }

         return var5;
      }
   }

   public void bjO() {
      this.cjB.clear();
   }

   @NotNull
   private Optional<awc> c(XT var1, int var2, int var3) {
      Path var4 = this.cjE.d(var1, var2, var3);
      if (!Files.exists(var4)) {
         return Optional.empty();
      } else {
         int[] var5 = new int[2304];
         ByteBuffer var6 = this.cjD.get();
         ((Buffer)var6).rewind();

         try (GZIPInputStream var7 = new GZIPInputStream(new BufferedInputStream(Files.newInputStream(var4)), var6.capacity())) {
            int var9 = var7.read(var6.array(), 0, var6.capacity());
            if (var9 != -1) {
               var6.asIntBuffer().get(var5);
               return Optional.of(new awc(var5));
            }
         } catch (IOException var25) {
            LOGGER.warn("Invalid cached map image {}, deleting it...", var4, var25);

            try {
               Files.delete(var4);
            } catch (IOException var21) {
               LOGGER.warn("Failed to delete invalid cached map image {}", var4);
            }
         }

         return Optional.empty();
      }
   }

   @NotNull
   private Cache<WT, awc> c(XT var1) {
      Cache var2;
      if (this.cjB.containsKey(var1)) {
         var2 = this.cjB.get(var1);
      } else {
         var2 = Caffeine.newBuilder().maximumSize(8192L).expireAfterAccess(5L, TimeUnit.MINUTES).build();
         this.cjB.put(var1, var2);
      }

      return var2;
   }
}
