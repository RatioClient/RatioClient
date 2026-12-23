package net.badlion.clientcommon.mods.render;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aKv;
import net.badlion.a.ayT;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fJ;
import net.badlion.a.fM;
import net.badlion.a.fo;
import net.badlion.a.fq;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dj extends bF {
   private static final Logger LOGGER = LogManager.getLogger(dj.class);
   private final transient Map<Long, dj.b> bIO;
   private final transient Map<Long, dj.b> cfg;
   private final transient Cache<String, Map<Long, dj.b>> cfh;
   private transient long cfi;
   private transient boolean cfj;
   @aBP
   private final aCN textColor = new aCN(-1);
   @aBP
   private final MutableBoolean shortFormat = new MutableBoolean(false);
   @aBP
   private final MutableBoolean reversedOrder = new MutableBoolean(false);
   @aBP
   private final MutableBoolean reversedText = new MutableBoolean(false);

   public dj() {
      super(LC.cW("Timers"), LC.cW("Mod for displaying timers."), false, Yv.HYPIXEL);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013896500-Timers-Mod");
      this.bIO = Collections.synchronizedSortedMap(new TreeMap<>());
      this.cfg = new TreeMap<>();
      this.cfh = Caffeine.newBuilder().expireAfterWrite(15L, TimeUnit.MINUTES).build();
      this.cfi = 0L;
      this.iconDimension = new net.badlion.clientcommon.util.aU(76, 84);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 1.0F, 0.5F, 200.0F, 200.0F, 1920, 1080));
      this.cfg.put(1L, new dj.b(LC.cW("Iron Timer"), net.badlion.a.db.minecraft.UW().b(Vl.IRON_INGOT), true, 10L, -1L, null));
      this.cfg.put(2L, new dj.b(LC.cW("Gold Timer"), net.badlion.a.db.minecraft.UW().b(Vl.GOLD_INGOT), true, 20L, -1L, null));
      this.cfg.put(3L, new dj.b(LC.cW("Diamond Timer"), net.badlion.a.db.minecraft.UW().b(Vl.DIAMOND), true, 30L, -1L, null));
      this.cfg.put(4L, new dj.b(LC.cW("Emerald Timer"), net.badlion.a.db.minecraft.UW().b(Vl.EMERALD), true, 40L, -1L, null));
      this.cfg.put(5L, new dj.b(LC.cW("Obsidian Timer"), net.badlion.a.db.minecraft.UW().b(UX.OBSIDIAN), true, 1300L, -1L, null));
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cos);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      super.init();
   }

   @Override
   public void reset() {
      this.getGraphicModeSettings().iG().setValue(false);
      this.textColor.setColor(-1);
      this.textColor.setEnabled(true);
      this.textColor.d(aCN.a.STATIC);
      this.shortFormat.setValue(false);
      this.reversedOrder.setValue(false);
      this.reversedText.setValue(false);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      var4.a(
         new Zh(LC.b("Short Format"), this.shortFormat),
         new Zh(LC.b("Reversed Order"), this.reversedOrder),
         new Zh(LC.b("Reversed Text"), this.reversedText),
         net.badlion.a.db.eX() ? null : new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jp(), new dk(this)),
         net.badlion.a.db.eX() ? null : new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG()),
         net.badlion.a.db.eX() ? null : new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new dl(this))
      );
      var5.a(new Zj(LC.b("Text"), this.textColor));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fI || var1 instanceof fM || var1 instanceof fJ) {
         synchronized (this.bIO) {
            this.bIO.clear();
         }

         this.cfj = false;
         this.cfi = 0L;
      }

      if (var1 instanceof fo && ((fo)var1).kw().lb() && System.currentTimeMillis() - this.cfi > 1000L) {
         synchronized (this.bIO) {
            String var3 = this.bgz();
            if (var3 != null && !this.bIO.isEmpty()) {
               this.cfh.put(var3, new TreeMap<>(this.bIO));
            }

            this.bIO.clear();
         }

         net.badlion.a.db.getInstance().eY().bsL();
      }

      if (var1 instanceof fC && this.isEnabled()) {
         this.textColor.awq();
         boolean var26 = ((fC)var1).lw() || net.badlion.a.db.getInstance().fD().isOpen();
         boolean var28;
         synchronized (this.bIO) {
            var28 = this.bIO.isEmpty();
         }

         if (!var28 || var26) {
            this.aDY();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            float var30 = 2.0F * (float)this.getScaleY();
            net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            net.badlion.a.db.iW.adZ();
            boolean var5 = this.reversedText.isTrue();
            int var6 = this.reversedOrder.isTrue() ? -20 : 20;
            synchronized (this.bIO) {
               int var8 = this.reversedOrder.isTrue() ? ((var26 ? this.cfg : this.bIO).size() - 1) * 20 : 0;

               for (dj.b var10 : (var26 ? this.cfg : this.bIO).values()) {
                  this.a(var10.item, var5 ? 83 : 1, var8);
                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 1.0F);
                  net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 30.0F);
                  if (var10.getName() != null && this.shortFormat.isFalse()) {
                     int var11;
                     if (this.graphicModeSettings.iG().isTrue()) {
                        var11 = var5 ? (int)(75.0F - net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var30, var10.getName()) / var30) : 21;
                     } else {
                        var11 = var5 ? 75 - net.badlion.a.db.minecraft.UO().cq(var10.getName()) : 20;
                     }

                     this.a(var10.renderStringId, var11, var8 + 3, var10.getName(), this.textColor);
                  }

                  long var38 = var10.time != -1L ? (var10.currentTime + 19L) / 20L : (var10.currentTime + 999L) / 1000L;
                  String var13;
                  if (var10.time >= 1200L || var10.time == 1L && var10.millis > 60000L) {
                     long var14 = var38 / 60L;
                     long var16 = var38 % 60L;
                     var13 = (var14 < 10L ? "0" : "") + var14 + ":" + (var16 < 10L ? "0" : "") + var16;
                  } else {
                     var13 = String.valueOf(var38);
                  }

                  float var39;
                  if (this.graphicModeSettings.iG().isTrue()) {
                     var39 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var30, var13) / 2.0F / var30;
                  } else {
                     var39 = net.badlion.a.db.minecraft.UO().cq(var13) / 2.0F;
                  }

                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  net.badlion.clientcommon.util.aF.glScalef(0.7F, 0.7F, 1.0F);
                  float var15 = (var5 ? 131 : 14) - var39;
                  float var40 = (int)(var8 / 0.7F) + 15;
                  this.a(var10.renderTimeStringId, var15, var40, var13, this.textColor);
                  net.badlion.clientcommon.util.aF.glPopMatrix();
                  net.badlion.clientcommon.util.aF.glPopMatrix();
                  var8 += var6;
               }
            }

            net.badlion.clientcommon.util.aF.glPopMatrix();
            this.aDZ();
         }
      }

      if (var1 instanceof fq) {
         LinkedList var27 = new LinkedList();
         long var29 = System.currentTimeMillis();
         synchronized (this.bIO) {
            for (Entry var34 : this.bIO.entrySet()) {
               dj.b var36 = (dj.b)var34.getValue();
               if (var36.time != -1L) {
                  if (--var36.currentTime <= 0L) {
                     if (!var36.repeating) {
                        var27.add(var34.getKey());
                     } else {
                        var36.currentTime = var36.time;
                     }
                  }
               } else {
                  long var37 = var29 - var36.lastTick;
                  if ((var36.currentTime = var36.currentTime - var37) <= 0L) {
                     if (!var36.repeating) {
                        var27.add(var34.getKey());
                     } else {
                        var36.currentTime = var36.currentTime + var36.millis;
                     }
                  }
               }

               var36.lastTick = var29;
            }

            for (long var35 : var27) {
               this.bIO.remove(var35);
            }
         }
      }

      super.onEvent(var1);
   }

   public void kE(String var1) {
      int var2 = var1.indexOf("|");
      if (var2 != -1) {
         String var3 = var1.substring(0, var2);
         var1 = var1.substring(var2 + 1);

         dj.c var4;
         try {
            var4 = (dj.c)net.badlion.a.db.iR.fromJson(var1, dj.c.class);
         } catch (Exception var13) {
            LOGGER.warn("Failed to parse Timer request : " + var13.getMessage());
            return;
         }

         synchronized (this.bIO) {
            switch (var3) {
               case "REGISTER":
                  this.bIO.clear();
                  if (this.bgz() != null) {
                     this.cfh.invalidateAll();
                  }

                  if (!this.isEnabled() && !this.cfj) {
                     net.badlion.a.db.getInstance()
                        .fJ()
                        .a(new aHI().lM(LC.b("Timers")).lN(LC.b("This server supports timers. Turn on the Timers mod to see them.")).a(aHH.a.INFO).byS());
                     this.cfj = true;
                  }
                  break;
               case "CHANGE_WORLD":
                  this.cfi = System.currentTimeMillis();
                  break;
               case "ADD_TIMER":
                  this.bgx();

                  try {
                     this.bIO.put(var4.id, new dj.b(var4.name, net.badlion.a.db.minecraft.UW().h(var4.item), var4.repeating, var4.time, var4.millis, null));
                  } catch (Exception var11) {
                     LOGGER.warn("Failed to parse Timer item : " + var11.getMessage());
                  }
                  break;
               case "REMOVE_TIMER":
                  this.bgx();
                  this.bIO.remove(var4.id);
                  break;
               case "REMOVE_ALL_TIMERS":
                  this.bgx();
                  this.bIO.clear();
                  break;
               case "UPDATE_TIMER":
                  this.bgy();

                  try {
                     dj.b var15 = this.bIO.get(var4.id);
                     if (var15 != null) {
                        var15.name = var4.name;
                        var15.nameTranslateable = false;
                        var15.item = net.badlion.a.db.minecraft.UW().h(var4.item);
                        var15.repeating = var4.repeating;
                        var15.time = var4.time;
                        var15.currentTime = var4.currentTime;
                        var15.millis = var4.millis;
                     }
                  } catch (Exception var10) {
                     LOGGER.warn("Failed to parse Timer item : " + var10.getMessage());
                  }
                  break;
               case "SYNC_TIMERS":
                  this.bgy();
                  dj.b var8 = this.bIO.get(var4.id);
                  if (var8 != null) {
                     var8.currentTime = var4.time;
                  }
            }
         }
      }
   }

   private void bgx() {
      String var1 = this.bgz();
      if (var1 != null) {
         this.cfh.invalidate(var1);
      }
   }

   private void bgy() {
      String var1 = this.bgz();
      if (var1 != null) {
         Map var2 = (Map)this.cfh.getIfPresent(var1);
         if (var2 != null) {
            this.cfh.invalidate(var1);
            this.bIO.putAll(var2);
         }
      }
   }

   private String bgz() {
      aKv var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      aKv.b var2 = var1.atA() ? var1.bEb() : null;
      boolean var3 = var2 != null && var2.getServer() != null && var2.beL() != null && var2.bEk() != null && var2.bEk().equalsIgnoreCase("bedwars");
      return var3 ? var2.getServer() : null;
   }

   public static class a {
      @aBP
      long id;
      @aBP
      long time;
   }

   public static class b {
      @aBP
      public boolean nameTranslateable;
      @aBP
      private String name;
      @aBP
      private Vg item;
      @aBP
      private boolean repeating;
      @aBP
      private long time;
      @aBP
      private long millis;
      @aBP
      private long currentTime;
      @aBP
      private long lastTick;
      @aBP
      private final MutableInt renderStringId = new MutableInt(-1);
      @aBP
      private final MutableInt renderTimeStringId = new MutableInt(-1);

      private b(String var1, Vg var2, boolean var3, long var4, long var6) {
         this.name = var1;
         this.nameTranslateable = true;
         this.item = var2;
         this.repeating = var3;
         this.time = var4;
         this.millis = var6;
         this.currentTime = var4 != -1L ? var4 : var6;
         this.lastTick = System.currentTimeMillis();
      }

      public String getName() {
         return this.nameTranslateable && this.name != null ? LC.translate(this.name) : this.name;
      }
   }

   public static class c {
      @aBP
      long id;
      @aBP
      String name;
      @aBP
      Map<String, Object> item;
      @aBP
      boolean repeating;
      @aBP
      long time;
      @aBP
      long millis;
      @aBP
      long currentTime;
   }
}
