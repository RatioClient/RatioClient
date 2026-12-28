package mc;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import io.netty.util.internal.ThreadLocalRandom;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.Yl;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.fR;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import paulscode.sound.SoundSystem;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemException;
import paulscode.sound.Source;
import paulscode.sound.codecs.CodecJOrbis;
import paulscode.sound.libraries.LibraryLWJGLOpenAL;

public class bpx {
   static bpx.a a(bpx var0, bpx.a var1) {
      var0.e = var1;
      return var1;
   }

   static boolean a(bpx var0, boolean var1) {
      var0.f = var1;
      return var1;
   }

   static avh a(bpx var0) {
      return var0.d;
   }

   static bpx.a b(bpx var0) {
      return var0.e;
   }

   static org.apache.logging.log4j.Logger g() {
      return b;
   }

   static org.apache.logging.log4j.Marker h() {
      return a;
   }


   private static final Marker a = MarkerManager.getMarker("SOUNDS");
   private static final Logger b = LogManager.getLogger();
   private final bpz c;
   private final avh d;
   private bpx.a e;
   private boolean f;
   private int g = 0;
   private final Map<String, bpj> h = HashBiMap.create();
   private final Map<bpj, String> i = ((BiMap)this.h).inverse();
   private Map<bpj, bpw> j = Maps.newHashMap();
   private final Multimap<bpg, String> k = HashMultimap.create();
   private final List<bpk> l = Lists.newArrayList();
   private final Map<bpj, Integer> m = Maps.newHashMap();
   private final Map<String, Integer> n = Maps.newHashMap();

   public bpx(bpz var1, avh var2) {
      this.c = var1;
      this.d = var2;

      try {
         SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
         SoundSystemConfig.setCodec("ogg", CodecJOrbis.class);
      } catch (SoundSystemException var4) {
         b.error(a, "Error linking with the LibraryJavaSound plug-in", var4);
      }
   }

   public void a() {
      this.b();
      this.i();
   }

   private synchronized void i() {
      if (!this.f) {
         try {
            new Thread(new bpx$1(this), "Sound Library Loader").start();
         } catch (RuntimeException var2) {
            b.error(a, "Error starting SoundSystem. Turning off sounds & music", var2);
            this.d.a(bpg.a, 0.0F);
            this.d.b();
         }
      }
   }

   private float a(bpg var1) {
      return var1 != null && var1 != bpg.a ? this.d.a(var1) : 1.0F;
   }

   public void a(bpg var1, float var2) {
      if (this.f) {
         if (var1 == bpg.a) {
            this.e.setMasterVolume(var2);
         } else {
            for (String var4 : this.k.get(var1)) {
               bpj var5 = this.h.get(var4);
               float var6 = this.a(var5, this.j.get(var5), var1);
               if (var6 <= 0.0F) {
                  this.b(var5);
               } else {
                  this.e.setVolume(var4, var6);
               }
            }
         }
      }
   }

   public void b() {
      if (this.f) {
         this.c();
         boolean var1 = false;
         if (ave.A().B) {
            try {
               var1 = this.e.switchLibrary(LibraryLWJGLOpenAL.class);
               if (var1) {
                  this.e.setMasterVolume(this.d.a(bpg.a));
               }
            } catch (SoundSystemException var3) {
               b.error("Unable to re-initialize sound library", var3);
            }
         }

         if (!var1) {
            this.f = false;
            this.e.cleanup();
         }
      }
   }

   public void c() {
      if (this.f) {
         for (String var2 : this.h.keySet()) {
            this.e.stop(var2);
         }

         this.h.clear();
         this.m.clear();
         this.l.clear();
         this.k.clear();
         this.j.clear();
         this.n.clear();
      }
   }

   public void d() {
      this.g++;

      for (bpk var2 : this.l) {
         var2.c();
         if (var2.k()) {
            this.b(var2);
         } else {
            String var3 = this.i.get(var2);
            this.e.setVolume(var3, this.a(var2, this.j.get(var2), this.c.a(var2.a()).d()));
            this.e.setPitch(var3, this.a(var2, this.j.get(var2)));
            this.e.setPosition(var3, var2.g(), var2.h(), var2.i());
         }
      }

      Iterator var9 = this.h.entrySet().iterator();

      while (var9.hasNext()) {
         Entry var10 = (Entry)var9.next();
         String var12 = (String)var10.getKey();
         bpj var4 = (bpj)var10.getValue();
         if (!this.e.playing(var12)) {
            int var5 = this.n.get(var12);
            if (var5 <= this.g) {
               int var6 = var4.d();
               if (var4.b() && var6 > 0) {
                  this.m.put(var4, this.g + var6);
               }

               var9.remove();
               b.debug(a, "Removed channel {} because it's not playing anymore", new Object[]{var12});
               this.e.removeSource(var12);
               this.n.remove(var12);
               this.j.remove(var4);

               try {
                  this.k.remove(this.c.a(var4.a()).d(), var12);
               } catch (RuntimeException var8) {
               }

               if (var4 instanceof bpk) {
                  this.l.remove(var4);
               }
            }
         }
      }

      Iterator var11 = this.m.entrySet().iterator();

      while (var11.hasNext()) {
         Entry var13 = (Entry)var11.next();
         if (this.g >= (Integer)var13.getValue()) {
            bpj var14 = (bpj)var13.getKey();
            if (var14 instanceof bpk) {
               ((bpk)var14).c();
            }

            this.c(var14);
            var11.remove();
         }
      }
   }

   public boolean a(bpj var1) {
      if (!this.f) {
         return false;
      } else {
         String var2 = this.i.get(var1);
         return var2 == null ? false : this.e.playing(var2) || this.n.containsKey(var2) && this.n.get(var2) <= this.g;
      }
   }

   public void b(bpj var1) {
      if (this.f) {
         String var2 = this.i.get(var1);
         if (var2 != null) {
            this.e.stop(var2);
         }
      }
   }

   public void c(bpj var1) {
      if (this.f) {
         if (this.e.getMasterVolume() <= 0.0F) {
            b.debug(a, "Skipped playing soundEvent: {}, master volume was zero", new Object[]{var1.a()});
         } else {
            bpy var2 = this.c.a(var1.a());
            if (var2 == null) {
               b.warn(a, "Unable to play unknown soundEvent: {}", new Object[]{var1.a()});
            } else {
               bpw var3 = var2.b();
               if (var3 == bpz.a) {
                  b.warn(a, "Unable to play empty soundEvent: {}", new Object[]{var2.c()});
               } else {
                  Yl var4 = db.getInstance().getActiveModProfile();
                  fR var5 = new fR(var1.a().a(), var1.g(), var1.h(), var1.i(), var1.e(), var1.f());
                  var4.passEvent(var5);
                  boolean var6 = var5.lR() != 1.0F && var4.getSoundsMod().isEnabled();
                  if (ais.bhy.hd(var1.a().a())) {
                     return;
                  }

                  if (!ais.bhC.a(var1.a().a(), (double)var1.g(), (double)var1.h(), (double)var1.i())) {
                     return;
                  }

                  float var7 = var1.e();
                  float var8 = 16.0F;
                  if (var7 > 1.0F) {
                     var8 *= var7;
                  }

                  bpg var9 = var2.d();
                  float var10 = !var6 ? this.a(var1, var3, var9) : var5.lR();
                  double var11 = this.a(var1, var3);
                  jy var13 = var3.a();
                  if (var10 == 0.0F) {
                     b.debug(a, "Skipped playing sound {}, volume was zero.", new Object[]{var13});
                  } else {
                     boolean var14 = var1.b() && var1.d() == 0;
                     String var15 = ns.a(ThreadLocalRandom.current()).toString();
                     if (var3.d()) {
                        this.e.newStreamingSource(false, var15, a(var13), var13.toString(), var14, var1.g(), var1.h(), var1.i(), var1.j().a(), var8);
                     } else {
                        this.e.newSource(false, var15, a(var13), var13.toString(), var14, var1.g(), var1.h(), var1.i(), var1.j().a(), var8);
                     }

                     b.debug(a, "Playing sound {} for event {} as channel {}", new Object[]{var3.a(), var2.c(), var15});
                     this.e.setPitch(var15, (float)var11);
                     this.e.setVolume(var15, var10);
                     this.e.play(var15);
                     this.n.put(var15, this.g + 20);
                     this.h.put(var15, var1);
                     this.j.put(var1, var3);
                     if (var9 != bpg.a) {
                        this.k.put(var9, var15);
                     }

                     if (var1 instanceof bpk) {
                        this.l.add((bpk)var1);
                     }
                  }
               }
            }
         }
      }
   }

   private float a(bpj var1, bpw var2) {
      return (float)ns.a(var1.f() * var2.b(), 0.5, 2.0);
   }

   private float a(bpj var1, bpw var2, bpg var3) {
      return (float)ns.a(var1.e() * var2.c(), 0.0, 1.0) * this.a(var3);
   }

   public void e() {
      for (String var2 : this.h.keySet()) {
         b.debug(a, "Pausing channel {}", new Object[]{var2});
         this.e.pause(var2);
      }
   }

   public void f() {
      for (String var2 : this.h.keySet()) {
         b.debug(a, "Resuming channel {}", new Object[]{var2});
         this.e.play(var2);
      }
   }

   public void a(bpj var1, int var2) {
      this.m.put(var1, this.g + var2);
   }

   private static URL a(jy var0) {
      String var1 = String.format("%s:%s:%s", "mcsounddomain", var0.b(), var0.a());
      bpx$2 var2 = new bpx$2(var0);

      try {
         return new URL((URL)null, var1, var2);
      } catch (MalformedURLException var4) {
         throw new Error("TODO: Sanely handle url exception! :D");
      }
   }

   public void a(wn var1, float var2) {
      if (this.f && var1 != null) {
         float var3 = var1.B + (var1.z - var1.B) * var2;
         float var4 = var1.A + (var1.y - var1.A) * var2;
         double var5 = var1.p + (var1.s - var1.p) * var2;
         double var7 = var1.q + (var1.t - var1.q) * var2 + var1.aS();
         double var9 = var1.r + (var1.u - var1.r) * var2;
         float var11 = ns.b((var4 + 90.0F) * (float) (Math.PI / 180.0));
         float var12 = ns.a((var4 + 90.0F) * (float) (Math.PI / 180.0));
         float var13 = ns.b(-var3 * (float) (Math.PI / 180.0));
         float var14 = ns.a(-var3 * (float) (Math.PI / 180.0));
         float var15 = ns.b((-var3 + 90.0F) * (float) (Math.PI / 180.0));
         float var16 = ns.a((-var3 + 90.0F) * (float) (Math.PI / 180.0));
         float var17 = var11 * var13;
         float var18 = var12 * var13;
         float var19 = var11 * var15;
         float var20 = var12 * var15;
         this.e.setListenerPosition((float)var5, (float)var7, (float)var9);
         this.e.setListenerOrientation(var17, var14, var18, var19, var16, var20);
      }
   }

   class a extends SoundSystem {
      private a() {
      }

      a(bpx$1 var1) {
         this();
      }

      public boolean playing(String var1) {
         synchronized (SoundSystemConfig.THREAD_SYNC) {
            if (this.soundLibrary == null) {
               return false;
            } else {
               Source var3 = (Source)this.soundLibrary.getSources().get(var1);
               return var3 == null ? false : var3.playing() || var3.paused() || var3.preLoad;
            }
         }
      }
   }
}
