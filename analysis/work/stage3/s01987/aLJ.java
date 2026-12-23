package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aLJ extends aMd {
   private static final Logger LOGGER = LogManager.getLogger(aLJ.class);
   final aMe<net.badlion.clientcommon.util.U> cOc = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOd = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOe = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOf = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOg = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOh = new aMe<>();
   final aMe<Map<String, net.badlion.clientcommon.util.U>> cOi = new aMe<>();
   final aMe<Map<String, net.badlion.clientcommon.util.U>> cOj = new aMe<>();
   final aMe<Map<String, net.badlion.clientcommon.util.U>> cOk = new aMe<>();
   final aMe<Map<Yf, net.badlion.clientcommon.util.U>> cOl = new aMe<>();
   final aMe<Map<XU, net.badlion.clientcommon.util.U>> cOm = new aMe<>();
   final aMe<Map<XU, net.badlion.clientcommon.util.U>> cOn = new aMe<>();
   final aMe<Map<XU, net.badlion.clientcommon.util.U>> cOo = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOp = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOq = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOr = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOs = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOt = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOu = new aMe<>();
   final aMe<net.badlion.clientcommon.util.U> cOv = new aMe<>();
   final aMe<List<String>> cOw = new aMe<>();
   final aMe<Integer> cOx = new aMe<>();
   final aMe<aLD.a> cOy = new aMe<aLD.a>().Y(aLD.a.VANILLA);
   final aMe<Map<String, List<aMf>>> cOz = new aMe<>();
   private final Map<aLJ.c, net.badlion.clientcommon.util.U> cOA = new ConcurrentHashMap<>();
   public aLJ.a cOB;

   @Override
   protected void bEC() {
      this.a("particle.water", this.cOc, aMp.cQq);
      this.a("particle.portal", this.cOd, aMp.cQq);
      this.a("fog.nether", this.cOe, aMp.cQq);
      this.a("fog.end", this.cOf, aMp.cQq);
      this.a("sky.end", this.cOg, aMp.cQq);
      this.a("lilypad", this.cOh, aMp.cQq);
      this.a("egg.shell.", this.cOj, aMp.c(aMp.cQq));
      this.a("egg.spots.", this.cOk, aMp.c(aMp.cQq));
      this.a("potion.", this.cOi, aMp.b(aMp.cQr, aMp.cQq));
      this.a("map.", this.cOl, this.a(aMp.q(Yf.aPR.toArray(new Yf[0])), aMp.cQq));
      this.a("sheep.", this.cOm, this.a(aMp.q(XU.values()), aMp.cQq));
      this.a("collar.", this.cOn, this.a(aMp.q(XU.values()), aMp.cQq));
      this.a("dye.", this.cOo, this.a(aMp.q(XU.values()), aMp.cQq));
      this.a("text.xpbar", this.cOp, aMp.cQq);
      this.a("text.boss", this.cOq, aMp.cQq);
      this.a("text.sign", this.cOr, aMp.cQq);
      this.a("screen.loading", this.cOs, aMp.cQq);
      this.a("screen.loading.bar", this.cOt, aMp.cQq);
      this.a("screen.loading.progress", this.cOv, aMp.cQq);
      this.a("screen.loading.outline", this.cOu, aMp.cQq);
      this.a("screen.loading.blend", this.cOw, aMp.a(aMp.cQr));
      this.a("xporb.time", this.cOx, aMp.cQo);
      this.a("palette.format", this.cOy, aMp.q(aLD.a.values()));
      this.a("palette.block.", this.cOz, aMp.c(aMp.a(aMp.cQw)));
   }

   private <K, V> aMo<Map<K, V>> a(aMo<K> var1, aMo<V> var2) {
      return new aLK(this, var1, var2);
   }

   private void bFL() {
      List var1 = this.cOw.get();
      if (var1 != null) {
         int var2 = var1.size();
         if (var2 == 2 || var2 == 4) {
            int var3 = aLJ.b.getBlendstateByName((String)var1.get(0));
            int var4 = aLJ.b.getBlendstateByName((String)var1.get(1));
            int var5 = var3;
            int var6 = var4;
            if (var2 == 4) {
               var5 = aLJ.b.getBlendstateByName((String)var1.get(2));
               var6 = aLJ.b.getBlendstateByName((String)var1.get(3));
            }

            if (var3 != -1 && var4 != -1 && var5 != -1 && var6 != -1) {
               this.cOB = new aLJ.a(var3, var4, var5, var6);
               return;
            }
         }
      }

      this.cOB = new aLJ.a();
   }

   private void bFM() {
      if (this.cOA.isEmpty()) {
         net.badlion.clientcommon.util.U var1 = this.cOs.get();
         net.badlion.clientcommon.util.U var2 = this.cOu.get();
         net.badlion.clientcommon.util.U var3 = this.cOt.get();
         net.badlion.clientcommon.util.U var4 = this.cOv.get();
         if (var1 != null) {
            this.cOA.put(aLJ.c.SCREEN, var1);
         }

         if (var2 != null) {
            this.cOA.put(aLJ.c.OUTLINE, var2);
         }

         if (var3 != null) {
            this.cOA.put(aLJ.c.BAR, var3);
         }

         if (var4 != null) {
            this.cOA.put(aLJ.c.PROGRESS, var4);
         }
      }
   }

   public void bFN() {
      if (this.cOB != null) {
         this.cOB.bFN();
      } else {
         this.bFL();
      }
   }

   public net.badlion.clientcommon.util.U a(aLJ.c var1) {
      if (this.cOA.isEmpty()) {
         this.bFM();
         return null;
      } else {
         return this.cOA.get(var1);
      }
   }

   public class a {
      private int cOF;
      private int cOG;
      private int cOH;
      private int cOI;
      private boolean bCt;

      public a() {
         this.bCt = false;
      }

      public a(int var2, int var3, int var4, int var5) {
         this.cOF = var2;
         this.cOG = var3;
         this.cOH = var4;
         this.cOI = var5;
         this.bCt = true;
      }

      public void bFN() {
         if (this.bCt) {
            db.iW.o(this.cOF, this.cOG, this.cOH, this.cOI);
         }
      }
   }

   public static enum b {
      CONSTANT_ALPHA(32771),
      CONSTANT_COLOR(32769),
      DST_ALPHA(772),
      DST_COLOR(774),
      ONE(1),
      ONE_MINUS_CONSTANT_ALPHA(32772),
      ONE_MINUS_CONSTANT_COLOR(32770),
      ONE_MINUS_DST_ALPHA(773),
      ONE_MINUS_DST_COLOR(775),
      ONE_MINUS_SRC_ALPHA(771),
      ONE_MINUS_SRC_COLOR(769),
      SRC_ALPHA(770),
      SRC_ALPHA_SATURATE(776),
      SRC_COLOR(768),
      ZERO(0);

      public final int value;

      private b(int var3) {
         this.value = var3;
      }

      public static int getBlendstateByName(String var0) {
         try {
            return valueOf(var0.toUpperCase(Locale.ROOT)).value;
         } catch (Exception var2) {
            aLJ.LOGGER.warn("Invalid blend mode in colors.properties " + var0);
            return -1;
         }
      }
   }

   public static enum c {
      SCREEN("screen"),
      OUTLINE("outline"),
      BAR("bar"),
      PROGRESS("progress");

      public String name;

      private c(String var3) {
         this.name = var3;
      }

      @Override
      public String toString() {
         return this.name;
      }
   }
}
