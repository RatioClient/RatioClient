package net.badlion.a;
import mc.*;

import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class abS extends Ys {
   private static long aVj;
   @aBP
   private final MutableDouble timeMultiplier = new MutableDouble(1.0);
   @aBP
   private final MutableBoolean timeFrozen = new MutableBoolean(false);
   @aBP
   private final MutableDouble time = new MutableDouble(0.0);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   private abS.a overWorldSkyType = abS.a.REGULAR;
   private transient abS.b aVk = abS.b.ALWAYS_DAY;
   private transient long aVl = 0L;

   public abS() {
      super(LC.cW("Time Changer"), LC.cW("Change the time of the day or speed of day cycle"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(90, 90);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931120-TimeChanger-Mod");
   }

   public boolean asg() {
      return this.timeFrozen.booleanValue();
   }

   public abS.a ash() {
      return this.overWorldSkyType;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
      if (this.time.getValue() > 22700.0) {
         this.time.setValue(22700.0 - this.time.getValue());
      }
   }

   @Override
   public void reset() {
      this.timeMultiplier.setValue(1.0);
      this.timeFrozen.setValue(false);
      this.time.setValue(0.0);
      this.overWorldSkyType = abS.a.REGULAR;
      this.aVk = abS.b.ALWAYS_DAY;
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.fg(LC.b("Settings"))
         .a(new alo(LC.b("General"), (MutableBoolean)null, null).b(new Ze<>(LC.b("Overworld Sky Type"), this.overWorldSkyType, abS.a.values(), var1x -> {
            this.overWorldSkyType = var1x;
            this.refreshSettingsPage();
         })).b(this.timeFrozen.isFalse() && this.overWorldSkyType == abS.a.REGULAR, new Zl(LC.b("Time Speed"), this.timeMultiplier, 0.0F, 20.0F, 0.1F)))
         .a(
            this.overWorldSkyType == abS.a.REGULAR,
            new alo(new Zh(LC.b("Freeze Time"), this.timeFrozen, this.refreshSettingsPageCallback()), "timechanger_freezetime", this::refreshSettingsPage)
               .b(this.timeFrozen.isTrue(), new Ze<>(LC.b("Time Preset"), this.aVk, abS.b.values(), var1x -> {
                  this.time.setValue(var1x.getTime());
                  this.aVk = var1x;
                  this.refreshSettingsPage();
               }), new Zl(LC.b("Day"), (var1x, var2x) -> {
                  if (this.isEnabled()) {
                     this.time.setValue(var2x);
                     this.aVl = (long)var2x;
                     db.minecraft.kA().r((long)var2x);
                  }
               }, this.time.floatValue(), -1300.0F, 22700.0F, 10.0F))
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && var1 instanceof fT && !this.gameInstance.Vs()) {
         if (!this.timeFrozen.booleanValue()) {
            Yc var2 = db.minecraft.kA();
            if (var2 != null) {
               this.aVl = (long)(this.aVl + this.timeMultiplier.doubleValue());
               var2.r(this.aVl);
            }
         }

         this.aVk = this.ei((int)this.time.getValue().doubleValue());
      }

      super.onEvent(var1);
   }

   public long a(long var1, long var3) {
      return this.timeFrozen.booleanValue() ? this.time.getValue().longValue() : var3;
   }

   private abS.b ei(int var1) {
      int var2 = Math.abs(abS.b.ALWAYS_DAY.time - var1);
      abS.b var3 = abS.b.ALWAYS_DAY;

      for (abS.b var7 : abS.b.values()) {
         int var8 = Math.abs(var7.time - var1);
         if (var8 < var2) {
            var3 = var7;
            var2 = var8;
         }
      }

      return var3;
   }

   public static void s(long var0) {
      aVj = var0;
   }

   public static long asi() {
      return aVj;
   }

   public static enum a {
      REGULAR(LC.cW("Default")),
      NETHER(LC.cW("Nether")),
      END(LC.cW("The End"));

      private final String niceName;

      private a(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }

   private static enum b {
      ALWAYS_DAY(0, LC.cW("Always Day")),
      ALWAYS_NIGHT(15000, LC.cW("Always Night")),
      ALWAYS_MIDNIGHT(18000, LC.cW("Always Midnight")),
      ALWAYS_SUNSET(13150, LC.cW("Always Sunset"));

      private final int time;
      private final String niceName;

      private b(int var3, String var4) {
         this.time = var3;
         this.niceName = var4;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }

      public int getTime() {
         return this.time;
      }
   }
}
