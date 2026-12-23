package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.primitives.Longs;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPOutputStream;
import net.badlion.a.UW;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.aBN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eP;
import net.badlion.clientcommon.util.ab;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class o extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(o.class);
   private final Cache<Long, o.c.a.aR> blb = Caffeine.newBuilder().expireAfterAccess(15L, TimeUnit.MINUTES).build();
   private final Cache<Integer, Long> blc = Caffeine.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
   private final Cache<Long, Boolean> bld = Caffeine.newBuilder().expireAfterWrite(2L, TimeUnit.MINUTES).build();
   private final Set<Long> ble = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private final Set<Object> blf = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private final Xl.b blg;
   private final Runnable blh;
   private volatile boolean bli = false;
   private final AtomicBoolean blj = new AtomicBoolean(false);

   public o() {
      this.blg = var1 -> {
         List var2 = this.gJ(var1.text);
         if (var2.isEmpty()) {
            return Collections.singletonList(var1);
         } else {
            ArrayList var3 = new ArrayList();

            for (int var4 = 0; var4 < var2.size(); var4++) {
               o.d var5 = (o.d)var2.get(var4);
               o.d var6 = var4 == 0 ? null : (o.d)var2.get(var4 - 1);
               o.d var7 = var4 == var2.size() - 1 ? null : (o.d)var2.get(var4 + 1);
               o.c.a.aR var8 = (o.c.a.aR)this.blb.getIfPresent(var5.itemId);
               var3.add(new Xl.a(var1.text.substring(var6 == null ? 0 : var6.endIndex + 1, var5.startIndex), var1.aNY));
               if (var8 != null) {
                  for (Xl.a var10 : var8.itemComponent) {
                     var3.add(var10);
                  }
               } else {
                  var3.add(new Xl.a(var1.text.substring(var5.startIndex, var5.endIndex + 1), var1.aNY));
               }

               int var11 = var7 == null ? var1.text.length() : var7.startIndex;
               if (var7 == null) {
                  var3.add(new Xl.a(var1.text.substring(var5.endIndex + 1, var11), var1.aNY));
               }
            }

            return var3;
         }
      };
      this.blh = new p(this);
   }

   private void a(Vg var1, o.e var2) {
      long var3 = System.currentTimeMillis();

      o.b var5;
      try {
         var5 = new o.b(var1);
      } catch (IOException var9) {
         LOGGER.throwing(var9);
         var2.aEY();
         return;
      }

      int var6 = Arrays.hashCode(var5.data);
      Long var7 = (Long)this.blc.getIfPresent(var6);
      if (var7 != null) {
         var2.c(-1L, var7);
      } else {
         Object var8 = var1.aaV();
         if (this.blf.add(var8)) {
            db.jp.l(() -> {
               try {
                  String var8x = db.iR.toJson(var5);
                  o.c var9x = null;
                  if (var9x == null) {
                     var9x = (o.c)db.iR.fromJson(db.getInstance().getWrapper().getHypixelData(var8x), o.c.class);
                  }

                  if (var9x.success && var9x.data != null && var9x.data.itemId != -1L) {
                     o.c.a.aR var10 = new o.c.a.aR();
                     var10.itemComponent = this.I(var1);
                     long var11 = var9x.data.itemId;
                     this.blb.put(var11, var10);
                     this.blc.put(var6, var11);
                     var2.c(System.currentTimeMillis() - var3, var11);
                     return;
                  }

                  LOGGER.warn("Item share failed {}", var8x);
                  var2.aEY();
               } finally {
                  this.blf.remove(var8);
               }
            });
         }
      }
   }

   private void E(long var1) {
      if (this.bld.getIfPresent(var1) == null) {
         if (this.ble.add(var1)) {
            db.jp.l(() -> {
               try {
                  o.a var3 = new o.a(var1);
                  String var4 = db.getInstance().getWrapper().getHypixelData(db.iR.toJson(var3));
                  o.c var5 = (o.c)db.iR.fromJson(var4, o.c.class);
                  if (!var5.success || var5.data == null || var5.data.itemInfo == null) {
                     LOGGER.info("Item lookup for id {} failed", var1);
                     this.bld.put(var1, Boolean.TRUE);
                     return;
                  }

                  try {
                     VN var6 = db.minecraft.Vp().f(new ByteArrayInputStream(var5.data.itemInfo.data));
                     Vg var7 = db.minecraft.UW().a(var6);
                     var7.e(var6);
                     var5.data.itemInfo.itemComponent = this.I(var7);
                  } catch (Exception var11) {
                     LOGGER.throwing(var11);
                  }

                  this.blb.put(var1, var5.data.itemInfo);
                  this.aEX();
               } finally {
                  this.ble.remove(var1);
               }
            });
         }
      }
   }

   @aiG
   private void a(eP var1) {
      if (!aiP.getSkyblockAddons().shareItemInfo.isFalse()) {
         Vg var2 = db.minecraft.UP().YD();
         if (!var2.isEmpty()) {
            String var3 = var1.kH();
            if (var3.contains("[item]")) {
               db.minecraft.UT().aft().ep(var3);
               var1.setCancelled(true);
               String var4 = var2.aaQ().ajp();
               this.a(var2, new q(this, var4, var3));
            }
         }
      }
   }

   @aiG
   private void e(eO var1) {
      String var2 = var1.kE().ajp();
      List var3 = this.gJ(var2);
      if (!var3.isEmpty()) {
         boolean var4 = true;

         for (o.d var6 : var3) {
            if (this.blb.getIfPresent(var6.itemId) == null) {
               this.E(var6.itemId);
               var4 = false;
            }
         }

         if (var4) {
            this.aEX();
         }
      }
   }

   private void aEX() {
      this.blj.set(true);
      if (!this.bli) {
         this.bli = true;
         this.blh.run();
      }
   }

   private List<o.d> gJ(String var1) {
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      while (true) {
         int var4 = var1.indexOf("[blcitem-");
         if (var4 == -1) {
            return var2;
         }

         int var5 = var1.indexOf("]", var4);
         if (var5 == -1) {
            int var6 = var1.length();
            var1 = var1.substring(var4 + "[blcitem-".length());
            var3 += var6 - var1.length();
         } else {
            String var11 = var1.substring(var4 + 1, var5);
            var11 = var11.substring("blcitem-".length());
            long var7 = -1L;

            try {
               var7 = Long.parseLong(var11);
            } catch (Exception var10) {
            }

            if (var7 != -1L) {
               var2.add(new o.d(var3 + var4, var3 + var5, var7));
            }

            int var9 = var1.length();
            var1 = var1.substring(var5 + 1);
            var3 += var9 - var1.length();
         }
      }
   }

   private Xl I(Vg var1) {
      Xl var2 = ab.a(WY.WHITE + "[", WY.WHITE);
      Xl var3 = ab.mp(var1.getDisplayName());
      var2.s(var3);
      var3.s(ab.a(WY.WHITE + "]", WY.WHITE));
      List var4 = var1.abb();
      if (!var4.isEmpty()) {
         Xl var5 = db.jd.dU("");

         for (int var6 = 0; var6 < var4.size(); var6++) {
            Xl var7 = (Xl)var4.get(var6);
            if (var6 != var4.size() - 1) {
               var7.s(ab.l('\n'));
            }

            var5.s(var7);
         }

         Xu var8 = var3.ajw();
         var8.c(UW.a.SHOW_TEXT, var5);
         var3.c(var8);
      }

      return var2;
   }

   @aBN
   public static class a {
      private final String type = "ITEM_CACHE_LOOKUP";
      private final byte[] data;

      public a(long var1) {
         this.data = Longs.toByteArray(var1);
      }
   }

   @aBN
   public static class b {
      private final String type = "ITEM_CACHE";
      private final byte[] data;

      public b(Vg var1) {
         VN var2 = var1.aaN();
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(new GZIPOutputStream(var3));
         var2.a("stack", var4);
         var4.close();
         var3.close();
         this.data = var3.toByteArray();
      }
   }

   @aBN
   public static class c {
      private boolean success;
      private o.c.a data = new o.c.a();

      @aBN
      public static class a {
         private long itemId = -1L;
         private o.c.a.aR itemInfo = new o.c.a.aR();

         @aBN
         public static class aR {
            private byte[] data;
            private transient Xl itemComponent;
         }
      }
   }

   private static class d {
      public final int startIndex;
      public final int endIndex;
      public final long itemId;

      public d(int var1, int var2, long var3) {
         this.startIndex = var1;
         this.endIndex = var2;
         this.itemId = var3;
      }
   }

   private interface e {
      void c(long var1, long var3);

      void aEY();
   }
}
