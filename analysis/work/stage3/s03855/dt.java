package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dt {
   private static final Logger LOGGER = LogManager.getLogger(dt.class);
   private static boolean mp = false;
   private static boolean enabled = false;
   private static boolean mq;
   private static boolean mr;
   private static boolean ms;
   public static boolean mt;
   private static long mu;
   private static dt.b mv = new dt.b("base", null);
   private static dt.b mw = null;
   private static long mx = 30000L;
   private static long my = -1L;
   private static int runCount = 0;

   public static boolean isEnabled() {
      return enabled && db.minecraft.isMainThread();
   }

   public static void w(String var0) {
      if (enabled && db.minecraft.isMainThread()) {
         if (mw == null) {
            mw = mv;
         }

         dt.b var1 = mw.gu().get(var0);
         if (var1 == null) {
            var1 = new dt.b(var0, mw);
            mw.gu().put(var0, var1);
         }

         mw = var1;
         var1.start();
      }
   }

   public static void x(String var0) {
      if (enabled && db.minecraft.isMainThread()) {
         mw.end();
         if (mw.gv() != null) {
            mw = mw.gv();
         }
      }
   }

   public static void y(String var0) {
      x(null);
      w(var0);
   }

   public static void gm() {
      if (mp) {
         mp = false;
         enabled = true;
         mu = System.currentTimeMillis();
      }

      if (enabled) {
         mv.start();
      }
   }

   public static void gn() {
      if (enabled) {
         mv.end();
         if (System.currentTimeMillis() - mu > mx) {
            if (mq) {
               db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Profiler Test Complete")).a(aHH.a.INFO).byS());
            }

            mw.gt();
            dt.b var0 = mw;
            mw = null;
            mv = new dt.b("base", null);
            enabled = false;
            if (!ms) {
               return;
            }

            String var1 = db.iR.toJson(var0);
            aGC var2 = new aGC(
               var1,
               aGD.TIMINGS,
               db.getInstance().getWrapper().getBlcVersion(),
               db.minecraft.getVersionName(),
               Launch.OPTIFINE_LOADED,
               Launch.OPTIFINE_VERSION,
               ""
            );
            String var3 = db.iR.toJson(var2);
            db.getInstance().getWrapper().crashData(var3);
         }
      }
   }

   public static Map<String, String> go() {
      dt.b var0 = mv.gu().get("render");
      if (var0 == null) {
         return null;
      } else {
         dt.b var1 = var0.gu().get("entityrenderer");
         if (var1 == null) {
            return null;
         } else {
            dt.b var2 = var1.gu().get("render-world");
            if (var2 == null) {
               return null;
            } else {
               dt.b var3 = var2.gu().get("ingame-gui");
               if (var3 == null) {
                  return null;
               } else {
                  String var4 = "event-" + net.badlion.clientcommon.event.a.RENDER_GAME.getDescriptor();
                  dt.b var5 = var3.gu().get(var4);
                  if (var5 == null) {
                     return null;
                  } else {
                     Map var6 = var5.gu();
                     HashMap var7 = new HashMap(var6.size());

                     for (Entry var9 : var6.entrySet()) {
                        String var10 = (String)var9.getKey();
                        String var11 = var10.substring(4);
                        var7.put(var11, ((dt.b)var9.getValue()).mK);
                     }

                     return var7;
                  }
               }
            }
         }
      }
   }

   public static void enable() {
      a(false, TimeUnit.SECONDS.toMillis(60L), false, true);
   }

   public static void a(boolean var0, long var1, boolean var3, boolean var4) {
      boolean var5 = mr && enabled;
      if ((mp || enabled) && !var5) {
         db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Profiler already running, wait 1 minute and try again.")).a(aHH.a.ERROR).byS());
      } else {
         Runnable var6 = () -> {
            long var6x = System.currentTimeMillis();
            if (my == -1L || var6x - my >= TimeUnit.HOURS.toMillis(1L)) {
               my = var6x;
               runCount = 0;
            }

            if (runCount == 5) {
               if (!var0) {
                  db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Rate limit reached. Try again in an hour.")).a(aHH.a.ERROR).byS());
               }
            } else {
               runCount++;
               if (var5) {
                  mx = 0L;
                  gn();
                  mt = true;
               } else {
                  mt = false;
               }

               mp = true;
               ms = var4;
               mx = var1;
               mr = var3;
               mq = !var0;
            }
         };
         if (var0) {
            var6.run();
            return;
         }

         db.getInstance()
            .fI()
            .d(
               new qk(
                  LC.b("Badlion Profiler"),
                  LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"),
                  LC.b("Ok"),
                  LC.b("Cancel"),
                  var1x -> {
                     if (var1x) {
                        var6.run();
                     }
                  }
               )
            );
      }
   }

   public static class a {
      private String name;
      private String last;
      private List<dt.a> mz;

      public a(dt.b var1) {
         this.name = var1.name;
         this.last = var1.last;
         if (var1.mz != null && !var1.mz.isEmpty()) {
            this.mz = new ArrayList<>();

            for (dt.b var3 : var1.mz) {
               this.mz.add(new dt.a(var3));
            }
         }
      }
   }

   public static class b {
      private transient dt.b mA;
      private transient long mu;
      private transient dt.c mB = new dt.c(10000, null);
      private transient long mC;
      private transient long mD;
      private transient long mE = Long.MAX_VALUE;
      private transient long mF;
      private transient Map<String, dt.b> mG;
      private String name;
      private String last;
      private String mH;
      private String mI;
      private String mJ;
      private String mK;
      private long mL;
      private List<dt.b> mz;
      private List<dt.a> mM;

      public b(String var1, dt.b var2) {
         this.name = var1;
         this.mA = var2;
      }

      public void start() {
         this.mu = System.nanoTime();
         this.mL++;
      }

      public void end() {
         this.mC = System.nanoTime() - this.mu;
         if (this.mC < this.mE) {
            this.mE = this.mC;
         }

         this.mF = this.mF + this.mC;
         this.mB.add(this.mC);
         if (this.mC > this.mD) {
            this.mD = this.mC;
            if (this.equals(dt.mv)) {
               dt.mw.gt();
               dt.a var1 = new dt.a(dt.mw);
               if (dt.ms) {
                  dt.LOGGER.info("BLC PROFILER: MAX ROOT TIME: " + this.mH);
                  dt.LOGGER.info(db.iR.toJson(var1));
               }

               if (this.mM == null) {
                  this.mM = new ArrayList<>();
               }

               this.mM.add(var1);
            }
         }
      }

      private void gt() {
         this.last = String.format(Locale.ROOT, "%.4fms", (float)this.mC / 1000000.0F);
         this.mH = String.format(Locale.ROOT, "%.4fms", (float)this.mD / 1000000.0F);
         this.mI = String.format(Locale.ROOT, "%.4fms", (float)this.mE / 1000000.0F);
         this.mJ = String.format(Locale.ROOT, "%.4fms", (float)this.mF / 1000000.0F);
         this.mK = String.format(Locale.ROOT, "%.4fms", (float)this.mB.getAverage() / 1000000.0F);
         if (this.mG != null) {
            this.mz = new ArrayList<>();
            this.mz.addAll(this.gu().values());
            Collections.sort(this.mz, new dv(this));

            for (dt.b var2 : this.mz) {
               var2.gt();
            }
         }
      }

      private Map<String, dt.b> gu() {
         if (this.mG == null) {
            this.mG = new HashMap<>();
         }

         return this.mG;
      }

      public dt.b gv() {
         return this.mA;
      }
   }

   public static class c {
      private int size;
      private long mO = 0L;
      private int index = 0;

      private c(int var1) {
         this.size = var1;
      }

      public void add(long var1) {
         this.mO += var1;
         if (this.index >= this.size) {
            this.mO = this.mO - this.getAverage();
         } else {
            this.index++;
         }
      }

      public long getAverage() {
         return this.index == 0 ? 0L : this.mO / this.index;
      }
   }
}
