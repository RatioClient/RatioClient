package net.badlion.a;
import mc.*;

import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class avQ extends net.badlion.clientcommon.mods.render.bF {
   private static final WJ ciU = db.jd.dY("blc/textures/map/background.png");
   private static final WJ ciV = db.jd.dY("blc/textures/map/background2.png");
   private static final WJ ciW = db.jd.dY("blc/textures/map/flat2.png");
   private static final WJ ciX = db.jd.dY("blc/textures/map/flat.png");
   public static final WJ ciY = db.jd.dY("blc/textures/map/dot.png");
   private static final WJ bdw = db.jd.dY("blc/textures/mod/icon/waypoints.png");
   private static final int ciZ = 768;
   private static WG cja;
   private static int[] cjb;
   private static WJ cjc;
   private transient awd cjd;
   private transient awk Fw;
   private static Set<String> cje;
   private transient double cjf;
   private transient double cjg;
   private transient boolean azE = false;
   private transient boolean cjh = false;
   private transient boolean cji = false;
   private final transient Set<WT> cjj = Sets.newSetFromMap(new ConcurrentHashMap());
   private final transient net.badlion.clientcommon.mods.render.cz.a[] cjk = new net.badlion.clientcommon.mods.render.cz.a[]{
      net.badlion.clientcommon.mods.render.cz.a.N,
      net.badlion.clientcommon.mods.render.cz.a.E,
      net.badlion.clientcommon.mods.render.cz.a.S,
      net.badlion.clientcommon.mods.render.cz.a.W
   };
   private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
   private final transient MutableInt cjl = new MutableInt(-1);
   private final transient MutableInt cjm = new MutableInt(-1);
   private final transient MutableInt cjn = new MutableInt(-1);
   private transient int cjo = -1;
   private transient long cjp = 0L;
   @aBP
   private aCN borderColor = new aCN(-1);
   @aBP
   private aCN directionColor = new aCN(-1);
   @aBP
   private aCN cursorColor = new aCN(-65536);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private aCN coordsColor = new aCN(-1);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private aCN biomeColor = new aCN(-1);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private aCN dayTimeColor = new aCN(-1);
   @aBP
   @Deprecated
   private final MutableBoolean directions = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private final MutableBoolean customBiomeColor = new MutableBoolean(true);
   @aBP
   private final MutableBoolean lockRotation = new MutableBoolean(false);
   @aBP
   private final MutableDouble cursorScale = new MutableDouble(1.0);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private final MutableDouble zoomScale = new MutableDouble(0.1);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private final MutableBoolean format24Hour = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private final MutableBoolean useOldMinimap = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private final MutableDouble waterOpacity = new MutableDouble(0.6F);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private final MutableDouble waterDepth = new MutableDouble(20.0);
   @aBP
   @Deprecated
   private final avQ.c selected = avQ.c.FLAT;
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private awa cursorType = awa.ARROW;
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private avQ.a displayType = avQ.a.ROUND;
   @aBP
   private final gm fullMapKeybind = new gm();
   @aBP
   private final awb fullMapSettings = new awb();
   private transient boolean cjq;
   private final transient net.badlion.clientcommon.util.cx<Boolean> cjr = var1 -> this.aqX();

   public avQ() {
      super(LC.cW("Minimap"), LC.cW("Display a minimap of the world around you"), false, Yv.POPULAR);
      this.iconDimension = new net.badlion.clientcommon.util.aU(88, 76);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931160-Minimap-Mod");
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 1.0F, 0.0F, 306.0F, 414.0F, 1920, 1080));
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      super.init();
      this.aqX();
      if (cja == null) {
         cja = db.minecraft.UM().aS(768, 768);
         cjb = cja.aio();
         Arrays.fill(cjb, 0);
         cja.aip();
         cjc = db.minecraft.UM().a("blc_minimap", cja);
      }

      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.PLAYER_DEATH);
      this.bjz();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            db.eX() ? null : new Zh(LC.b("Badlion Font"), LC.b("Toggles Badlion font."), this.graphicModeSettings.iG()),
            db.eX() ? null : new Zh(LC.b("Vanilla Font"), LC.b("Toggles Vanilla font."), this.graphicModeSettings.jq(), new avR(this)),
            new Zh(
               LC.b("Custom Biome Color"),
               LC.b("Toggles current biome display using the biome's color or the custom color picked by the user."),
               this.customBiomeColor
            ),
            new Zh(LC.b("Lock Rotation"), LC.b("Locks the minimap rotation, rotating your cursor instead."), this.lockRotation),
            new Zh(LC.b("24 Hour Format"), this.format24Hour)
         );
      var3.a(YJ.GENERAL)
         .a(
            new Ze<>(LC.b("Display Mode"), this.displayType, avQ.a.values(), new avS(this)),
            new Ze<>(LC.b("Cursor Type"), this.cursorType, awa.values(), new avT(this)),
            new Zl(LC.b("Map Zoom"), this.zoomScale, -0.12F, 1.0F, 0.01F)
         );
      if (this.cursorType != awa.CROSS) {
         var3.a(YJ.GENERAL).a(new Zl(LC.b("Cursor Size"), this.cursorScale, 0.5F, 5.0F, 0.1F));
      }

      var3.a(YJ.COLOR)
         .a(
            new Zs(LC.b("Background"), this.graphicModeSettings.jg()).aoK(),
            new Zs(LC.b("Border"), this.borderColor).aoK(),
            new Zs(LC.b("Directions"), this.directionColor).aoK(),
            new Zs(LC.b("Cursor"), this.cursorColor).aoK(),
            new Zs(LC.b("Coordinates"), this.coordsColor, this.cjr).aoK(),
            new Zs(LC.b("Biome"), this.biomeColor, this.cjr).aoK(),
            new Zs(LC.b("Day and Time"), this.dayTimeColor, this.cjr).aoK()
         );
      if (this.cjq) {
         var3.fg(LC.b("Full Map"))
            .a(
               new Zp(LC.b("Open Keybind"), this.fullMapKeybind),
               new Zl(LC.b("Cursor Scale"), this.fullMapSettings.bjJ(), 0.5F, 5.0F, 0.1F),
               new Zj(LC.b("Cursor Color"), this.fullMapSettings.bjI()).aoK(),
               new Zj(LC.b("Grid Color"), this.fullMapSettings.bjK()).aoK(),
               new Zl(LC.b("Grid Width"), this.fullMapSettings.bjL(), 1.0F, 5.0F, 1.0F),
               new Ze<>(LC.b("Cursor Type"), this.fullMapSettings.bjM(), awa.values(), new avU(this))
            );
      }

      var3.a(YJ.ADVANCED).a(new Zh(LC.b("Use Old Minimap"), this.useOldMinimap, new avV(this)));
      if (!this.useOldMinimap.isTrue()) {
         var3.a(YJ.ADVANCED)
            .a(
               new Zl(LC.b("Water Opacity"), new avW(this), this.waterOpacity.floatValue(), 0.1F, 1.0F, 0.01F),
               new Zl(LC.b("Water Max Depth"), new avX(this), this.waterDepth.floatValue(), 1.0F, 100.0F, 1.0F)
            );
      }

      return var3.r(this);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Show Full Map"), LC.b("Open the Full Map"), this.fullMapKeybind, var1x -> {
         if (!this.cjq || !this.isEnabled()) {
            return false;
         } else if (var1x && db.minecraft.US() == null) {
            this.Fw.reset();
            db.getInstance().fI().a(new mp(this.Fw), true);
            return true;
         } else {
            return false;
         }
      }));
   }

   @Override
   public void reset() {
      this.offsetX = 0;
      this.offsetY = 0;
      this.borderColor = new aCN(-13289665);
      this.directionColor = new aCN(-1);
      this.cursorColor = new aCN(-65536);
      this.coordsColor = new aCN(-1);
      this.biomeColor = new aCN(-1);
      this.dayTimeColor = new aCN(-1);
      this.cursorScale.setValue(1.0);
      this.zoomScale.setValue(0.1);
      this.displayType = avQ.a.ROUND;
      this.cursorType = awa.ARROW;
      this.customBiomeColor.setValue(true);
      this.lockRotation.setValue(false);
      this.format24Hour.setValue(false);
      this.useOldMinimap.setValue(false);
      this.waterOpacity.setValue(0.6F);
      this.waterDepth.setValue(20.0);
      this.fullMapKeybind.reset();
      this.fullMapKeybind.reset();
      this.fullMapSettings.bjJ().setValue(1.0);
      this.fullMapSettings.bjI().setColor(-65536);
      this.fullMapSettings.bjK().setColor(-16777216);
      this.fullMapSettings.bjL().setValue(1.0);
      this.fullMapSettings.b(awa.ARROW);
      super.reset();
      this.aqX();
   }

   public void e(int[] var1, int var2, int var3) {
      if (this.isEnabled() && this.cjd != null) {
         for (int var4 = 0; var4 < var1.length; var4++) {
            var1[var4] = net.badlion.clientcommon.util.W.in(var1[var4]);
         }

         this.cjd.a(db.minecraft.kA().ani(), var2, var3, var1);
         this.Fw.bjY().bF(var2, var3);
         this.cjh = true;
      }
   }

   public void bjz() {
      Yc var1 = db.minecraft.kA();
      if (var1 != null) {
         net.badlion.a.awf var2;
         if (db.minecraft.Vt()) {
            var2 = new net.badlion.a.awf(db.minecraft.VK());
            this.cjq = true;
         } else {
            var2 = new net.badlion.a.awf("$ServerMapWorld$");
            this.cjq = false;
         }

         this.cjd = new awd(var2);
         this.Fw = new awk(this);
         this.Fw.d(var1.ani());
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (!this.isEnabled()) {
         super.onEvent(var1);
      } else {
         if (var1 instanceof fC) {
            this.borderColor.awq();
            this.directionColor.awq();
            this.cursorColor.awq();
            this.coordsColor.awq();
            this.biomeColor.awq();
         }

         UP var2 = db.minecraft.UP();
         Yc var3 = db.minecraft.kA();
         if (var3 != null) {
            if (var1 instanceof fq) {
               if (this.cjd != null && cjb != null && var2 != null) {
                  boolean var4 = var2.kA().m(db.minecraft.Vr().T((int)var2.lO(), 0, (int)var2.lQ())).isLoaded();
                  if (var4) {
                     int var5 = (int)this.cjf >> 4;
                     int var6 = (int)this.cjg >> 4;
                     this.cjf = var2.lO();
                     this.cjg = var2.lQ();
                     short var7 = 768;
                     int var8 = (int)this.cjf >> 4;
                     int var9 = (int)this.cjg >> 4;
                     if (this.t(var2)) {
                        int var10 = (int)var2.lP();
                        if (this.cjo == -1) {
                           this.cjo = var10;
                        } else {
                           int var11 = this.cjo - var10;
                           if (var11 < 0) {
                              var11 *= -1;
                           }

                           if (var11 >= 16 || var10 >= 128 && this.cjo < 128) {
                              this.cjo = var10;
                              this.cji = true;
                           }
                        }
                     }

                     if (this.cji) {
                        long var32 = System.currentTimeMillis();
                        if (var32 - this.cjp > 3000L) {
                           this.azE = true;
                           this.cji = false;
                           this.cjp = var32;
                        }
                     }

                     if (this.azE) {
                        this.cjj.clear();
                        this.cjd.bjO();
                     } else {
                        while (!this.cjj.isEmpty()) {
                           WT var33 = this.cjj.iterator().next();
                           this.cjj.remove(var33);
                           var3.be(var33.aNq, var33.aNr);
                        }
                     }

                     if (this.azE || this.cjh || var5 != var8 || var6 != var9) {
                        Arrays.fill(cjb, 0);
                        XT var34 = var3.ani();

                        for (int var36 = 0; var36 < 15; var36++) {
                           for (int var12 = 0; var12 < 15; var12++) {
                              int var13 = ((int)this.cjf >> 4) - 8 + var36;
                              int var14 = ((int)this.cjg >> 4) - 8 + var12;
                              Optional var15 = this.cjd.a(var34, var13, var14);
                              if (!this.azE && var15.isPresent()) {
                                 this.a((awc)var15.get(), var36 * 48, var12 * 48 * var7);
                              } else {
                                 var3.be(var13, var14);
                                 var15 = this.cjd.a(var34, var13, var14);
                                 if (var15.isPresent()) {
                                    this.a((awc)var15.get(), var36 * 48, var12 * 48 * var7);
                                 }
                              }
                           }
                        }

                        cja.aip();
                        this.azE = false;
                        this.cjh = false;
                     }
                  }
               }
            } else if (var1 instanceof fC) {
               this.aDY();
               byte var25 = 0;
               byte var26 = 0;
               float var27 = (float)(this.cjf - (((int)this.cjf >> 4) - 8 << 4));
               float var28 = (float)(this.cjg - (((int)this.cjg >> 4) - 8 << 4));
               int var29 = 144;
               float var31 = 0.00390625F;
               float var35 = 0.00390625F;
               byte var37 = 9;
               db.iW.aes();
               db.iW.adT();
               db.iW.adZ();
               net.badlion.clientcommon.util.W.a(this.graphicModeSettings.jg().Ay());
               db.minecraft.UM().q(this.displayType == avQ.a.ROUND ? ciU : ciV);
               db.iY.b(var25, var26, 0.0F, 0.0F, var29 * 2 + var37 * 2, var29 * 2 + var37 * 2, var29 * 2 + var37 * 2, var29 * 2 + var37 * 2);
               net.badlion.clientcommon.util.W.aeq();
               db.iW.s(var25 + var29 + var37, var26 + var29 + var37, 0.0F);
               if (this.lockRotation.isFalse()) {
                  db.iW.A(180.0F - var2.WG(), 0.0F, 0.0F, 1.0F);
               }

               db.iW.s(-var27, -var28, 0.0F);
               this.b(var27, var28, var31, var35, var29);
               db.iW.aet();
               ArrayList var38 = new ArrayList();
               axJ var39 = db.getInstance().getWrapper().getActiveModProfile().getWaypoints();
               if (var39.isEnabled() && !var39.isForceDisabled()) {
                  var39.blE().forEach(var1x -> {
                     if (var1x.isEnabled()) {
                        for (axR var3x : var1x.bmu()) {
                           if (var3x.g(var1x).bmh().isTrue() && var3x.h(var1x)) {
                              var38.add(new avQ.b(var3x.getX(), var3x.lg(), var3x.g(var1x).bmi().Ay(), var3x.g(var1x).bmj()));
                           }
                        }
                     }
                  });
               }

               aeR var40 = db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers();
               if (var40.isEnabled() && var40.awx().isTrue()) {
                  synchronized (aeR.baL) {
                     for (aeP var17 : aeR.baL) {
                        var38.add(new avQ.b(var17.getX(), var17.lg(), var17.Ay(), var40.awy()));
                     }
                  }
               }

               if (var38.size() > 0) {
                  db.iW.aes();
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  db.iW.adT();
                  db.iW.adZ();
                  db.iW.s(var25 + var29 + var37, var26 + var29 + var37, 0.0F);
                  if (this.lockRotation.isFalse()) {
                     db.iW.A(180.0F - var2.WG(), 0.0F, 0.0F, 1.0F);
                  }

                  db.iW.s(-var27, -var28, 0.0F);
                  float var43 = 1.0F - this.zoomScale.floatValue();
                  switch (this.displayType) {
                     case ROUND:
                        var43 *= 0.62F;
                        break;
                     case SQUARE:
                        var43 *= 0.43F;
                  }

                  for (avQ.b var50 : var38) {
                     float var18 = (float)(var50.x - this.cjf) * (1.0F / var43) + var27;
                     float var19 = (float)(var50.z - this.cjg) * (1.0F / var43) + var28;
                     double var20 = Math.sqrt(Math.pow(Math.abs(var18 - var27), 2.0) + Math.pow(Math.abs(var19 - var28), 2.0));
                     if (!(var20 > var29)) {
                        net.badlion.clientcommon.util.W.a(var50.color);
                        switch (var50.cej) {
                           case DOT:
                              db.minecraft.UM().q(ciY);
                              db.iY.b((int)var18 - 2, (int)var19 - 2, 0.0F, 0.0F, 52, 52, 4, 4, 52.0F, 52.0F);
                              break;
                           case SMALL_DOT:
                              db.minecraft.UM().q(ciY);
                              db.iY.b((int)var18 - 1, (int)var19 - 1, 0.0F, 0.0F, 52, 52, 2, 2, 52.0F, 52.0F);
                              break;
                           case ICON:
                              db.minecraft.UM().q(bdw);
                              db.iY.b((int)var18 - 2, (int)var19 - 8, 0.0F, 0.0F, 100, 131, 5, 7, 100.0F, 131.0F);
                        }
                     }
                  }

                  db.iW.aet();
               }

               if (this.cursorColor.isEnabled()) {
                  switch (this.cursorType) {
                     case CROSS:
                        int var44 = Math.max((int)Math.round(this.cursorScale.doubleValue()), 1);
                        float[] var48 = new float[]{
                           var25 + var37 + var29,
                           var26 + var37,
                           var25 + var37 + var29,
                           var26 + var37 + var29 * 2,
                           var25 + var37,
                           var26 + var37 + var29,
                           var25 + var37 + var29 * 2,
                           var26 + var37 + var29
                        };
                        if (this.cursorColor.brj()) {
                           net.badlion.clientcommon.util.ap.a(var48, var44, this.cursorColor);
                        } else {
                           net.badlion.clientcommon.util.ap.a(var48, var44, this.cursorColor.Ay(), true, false, false);
                        }
                        break;
                     case DOT:
                        net.badlion.clientcommon.util.W.a(this.cursorColor.Ay());
                        int var51 = (int)(2.0 * this.cursorScale.doubleValue() / 2.0 * 2.0 * 3.0);
                        db.minecraft.UM().q(ciY);
                        db.iY.b(var25 + var37 + var29 - var51 / 2, var26 + var37 + var29 - var51 / 2, 0.0F, 0.0F, 52, 52, var51, var51, 52.0F, 52.0F);
                  }
               }

               if (this.borderColor.isEnabled()) {
                  db.iW.aes();
                  db.iW.adT();
                  db.iW.adZ();
                  net.badlion.clientcommon.util.W.a(this.borderColor.Ay());
                  db.minecraft.UM().q(this.displayType == avQ.a.ROUND ? ciX : ciW);
                  db.iY.b(var25, var26, 0.0F, 0.0F, var29 * 2 + var37 * 2, var29 * 2 + var37 * 2, var29 * 2 + var37 * 2, var29 * 2 + var37 * 2);
                  net.badlion.clientcommon.util.W.aeq();
                  db.iW.aet();
               }

               if (this.directionColor.isEnabled()) {
                  float var45;
                  if (this.lockRotation.isFalse()) {
                     var45 = 180.0F - var2.WG() - 90.0F;
                  } else {
                     var45 = -90.0F;
                  }

                  int var49 = 0;
                  var29 -= 15;

                  for (net.badlion.clientcommon.mods.render.cz.a var56 : this.cjk) {
                     float var21 = (float)(XG.cos(Math.toRadians(var45)) * var29) + 15.0F;
                     float var22 = (float)(XG.sin(Math.toRadians(var45)) * var29) + 15.0F;
                     if (!this.graphicModeSettings.iG().isTrue()) {
                        boolean var23 = db.jn.Mm();
                        net.badlion.clientcommon.util.aF.glPushMatrix(!var23);
                        net.badlion.clientcommon.util.aF.glTranslatef(var25 + var29 + var21, var26 + var29 + var22, 0.0F, !var23);
                        net.badlion.clientcommon.util.aF.glScalef(3.0F, 3.0F, 1.0F);
                        if (var23) {
                           db.jn.a(this.bFY[var49++], var56.name(), 0, 0, this.directionColor, true);
                        } else {
                           db.minecraft.UO().c(var56.name(), 0.0F, 0.0F, this.directionColor.brc(), true);
                        }

                        net.badlion.clientcommon.util.aF.glScalef(0.33333334F, 0.33333334F, 1.0F);
                        net.badlion.clientcommon.util.aF.glPopMatrix(!var23);
                     } else {
                        db.iW.aes();
                        db.iW.s(var25 + var29 + var21, var26 + var29 + var22 - 9.0F, 0.0F);
                        db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 33.0F, var56.name(), this.directionColor, true);
                        db.iW.aet();
                     }

                     var45 += 90.0F;
                  }

                  var29 += 15;
               }

               if ((this.cursorType == awa.ARROW || this.cursorType == awa.HEAD) && this.cursorColor.isEnabled()) {
                  db.iW.aeq();
                  db.iW.aes();
                  double var46 = this.cursorScale.getValue();
                  if (this.cursorType == awa.HEAD) {
                     var46 = Math.min(var46, 4.0);
                  }

                  double var53 = (var46 + 0.5) * 3.0;
                  db.iW.s(var25 + var29 + var37, var26 + var29 + var37, 0.0F);
                  db.iW.y(var53, var53, 0.0);
                  if (this.lockRotation.isTrue()) {
                     db.iW.A(180.0F + var2.WG(), 0.0F, 0.0F, 1.0F);
                  }

                  db.iW.s(-var27, -var28, 0.0F);
                  db.iW.aen();
                  if (this.cursorType == awa.ARROW) {
                     this.i(var27, var28);
                  } else if (this.cursorType == awa.HEAD) {
                     this.b(var2, (float)(var27 - var53 / 2.0), (float)(var28 - var53 / 2.0), (float)var53);
                  }

                  db.iW.aem();
                  db.iW.aet();
               }

               if (this.biomeColor.isEnabled() || this.coordsColor.isEnabled() || this.dayTimeColor.isEnabled()) {
                  this.an(var25, var26, var29);
               }

               this.aDZ();
            }

            super.onEvent(var1);
         }
      }
   }

   public void b(UP var1, float var2, float var3, float var4) {
      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var5 = 64.0F;
      float var6 = db.getInstance().fr().equals(aBS.v1_7) ? 32.0F : 64.0F;
      UUID var7 = var1.WI();
      WJ var8 = db.getInstance().fo().Q(var7);
      if (var8 == null) {
         var8 = net.badlion.clientcommon.util.b.cCe;
      }

      db.minecraft.UM().q(var8);
      float var9 = 8.0F / var5;
      float var10 = 8.0F / var6;
      float var11 = 16.0F / var5;
      float var12 = 16.0F / var6;
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var2, var3 + var4, 0.0).b(var9, var12).endVertex();
      db.ja.A(var2 + var4, var3 + var4, 0.0).b(var11, var12).endVertex();
      db.ja.A(var2 + var4, var3, 0.0).b(var11, var10).endVertex();
      db.ja.A(var2, var3, 0.0).b(var9, var10).endVertex();
      if (db.minecraft.getGameSettings().ahE().contains(UU.HAT)) {
         var9 = 40.0F / var5;
         var10 = 8.0F / var6;
         var11 = 48.0F / var5;
         var12 = 16.0F / var6;
         db.ja.A(var2, var3 + var4, 0.0).b(var9, var12).endVertex();
         db.ja.A(var2 + var4, var3 + var4, 0.0).b(var11, var12).endVertex();
         db.ja.A(var2 + var4, var3, 0.0).b(var11, var10).endVertex();
         db.ja.A(var2, var3, 0.0).b(var9, var10).endVertex();
      }

      db.ja.RH();
   }

   private void a(@NotNull awc var1, int var2, int var3) {
      int var4 = var2 + var3;
      int[] var5 = var1.bjN();

      for (int var6 = 0; var6 < var5.length; var6++) {
         if (var6 != 0 && var6 % 48 == 0) {
            var4 += 720;
         }

         int var7 = var5[var6];
         if (db.getInstance().fr().ordinal() >= aBS.v1_21_2.ordinal()) {
            var7 = net.badlion.clientcommon.util.W.iq(var7);
         } else if (db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal()) {
            var7 = net.badlion.clientcommon.util.W.io(var7);
         } else {
            var7 = net.badlion.clientcommon.util.W.iq(var7);
         }

         cjb[var4] = var7;
         var4++;
      }
   }

   private void i(double var1, double var3) {
      net.badlion.clientcommon.util.U var5 = this.cursorColor.Ay();
      float var6 = var5.getRed() / 255.0F;
      float var7 = var5.getGreen() / 255.0F;
      float var8 = var5.getBlue() / 255.0F;
      float var9 = var5.getAlpha() / 255.0F;
      db.ja.a(4, Wf.a.POSITION_COLOR);

      for (int var10 = 1; var10 >= 0; var10--) {
         float var11 = var10 == 0 ? var6 : var6 * 0.5F;
         float var12 = var10 == 0 ? var7 : var7 * 0.5F;
         float var13 = var10 == 0 ? var8 : var8 * 0.5F;
         float var14 = var10 == 0 ? var9 : var9 * 0.5F;
         db.ja.A(var1, var3 - 2.0 - var10, 0.0).B(var11, var12, var13, var14).endVertex();
         db.ja.A(var1 - 1.0 - var10 * 0.5F, var3 + 1.0 + var10 * 0.5F, 0.0).B(var11, var12, var13, var14).endVertex();
         db.ja.A(var1 + 1.0 + var10 * 0.5F, var3 + 1.0 + var10 * 0.5F, 0.0).B(var11, var12, var13, var14).endVertex();
      }

      db.ja.RH();
   }

   private void b(double var1, double var3, double var5, double var7, int var9) {
      db.minecraft.UM().q(cjc);
      double var10 = 0.35 * (1.0 - this.zoomScale.doubleValue());
      switch (this.displayType) {
         case ROUND:
            db.ja.a(6, Wf.a.POSITION_TEX);
            db.ja.A(var1, var3, 0.0).b(var5 * var1, var7 * var3).endVertex();

            for (short var16 = 360; var16 >= 0; var16 -= 10) {
               float var17 = (float)(XG.dV(var16) * var10 + var5 * var1);
               float var18 = (float)(XG.dU(var16) * var10 + var7 * var3);
               db.ja.A((float)(XG.dV(var16) * var9) + var1, (float)(XG.dU(var16) * var9) + var3, 0.0).b(var17, var18).endVertex();
            }

            db.ja.RH();
            break;
         case SQUARE:
            int var12 = this.getX();
            int var13 = this.getY();
            int var14 = (int)(this.getScaleX() * this.ayg());
            net.badlion.clientcommon.util.cc.V(var12, var13, var14, var14);
            var9 = (int)(var9 * 1.45);
            db.ja.a(7, Wf.a.POSITION_TEX);
            db.ja.A(var1 - var9, var3 - var9, 0.0).b(var5 * var1 - var10, var7 * var3 - var10).endVertex();
            db.ja.A(var1 - var9, var3 + var9, 0.0).b(var5 * var1 - var10, var7 * var3 + var10).endVertex();
            db.ja.A(var1 + var9, var3 + var9, 0.0).b(var5 * var1 + var10, var7 * var3 + var10).endVertex();
            db.ja.A(var1 + var9, var3 - var9, 0.0).b(var5 * var1 + var10, var7 * var3 - var10).endVertex();
            db.ja.RH();
            net.badlion.clientcommon.util.cc.bCY();
      }
   }

   private void an(int var1, int var2, int var3) {
      UP var4 = db.minecraft.UP();
      String var5 = String.valueOf((int)var4.lO());
      String var6 = String.valueOf((int)var4.getMinY());
      String var7 = String.valueOf((int)var4.lQ());
      long var8 = db.minecraft.UP().kA().anc();
      int var10 = (int)(var8 / 24000L);
      int var11 = ((int)Math.floor((int)((var8 - var10 * 24000L) / 1000L)) + 6) % 24;
      int var12 = (int)(var8 % 1000L / 1000.0 * 60.0);
      String var13;
      if (this.format24Hour.booleanValue()) {
         var13 = String.format("%02d", var11) + ":" + String.format("%02d", var12);
      } else {
         int var14 = var11 % 12;
         if (var14 == 0) {
            var14 = 12;
         }

         var13 = String.format("%02d", var14) + ":" + String.format("%02d", var12);
         if (var11 >= 12) {
            var13 = var13 + " PM";
         } else {
            var13 = var13 + " AM";
         }
      }

      String var26 = var5 + ", " + var6 + ", " + var7;
      String var15 = var4.kA().R((int)var4.lO(), (int)var4.lP(), (int)var4.lQ());
      String var16 = var4.kA().S((int)var4.lO(), (int)var4.lP(), (int)var4.lQ());
      String var17 = LC.b("Day {0}, {1}", var10, var13);
      boolean var18 = this.coordsColor.isEnabled();
      boolean var19 = this.biomeColor.isEnabled();
      boolean var20 = this.dayTimeColor.isEnabled();
      if (!this.graphicModeSettings.iG().isTrue()) {
         boolean var21 = db.jn.Mm();
         net.badlion.clientcommon.util.aF.glPushMatrix(!var21);
         int var22 = this.bjA();
         int var23 = var22 == 3 ? 5 : (var22 == 1 ? 23 : 14);
         net.badlion.clientcommon.util.aF.glScalef(1.5F, 1.5F, 0.0F);
         boolean var24 = this.getGraphicModeSettings().jp().booleanValue();
         if (var18) {
            this.a(
               -26,
               var23,
               false,
               var24,
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.cjl, net.badlion.clientcommon.util.ab.mp(var26), this.coordsColor)
               }
            );
         }

         if (var19) {
            if (var18) {
               var23 += 10;
            }

            this.a(
               -26,
               var23,
               false,
               var24,
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.cjm, net.badlion.clientcommon.util.ab.mp(var15), this.kT(var16))
               }
            );
         }

         if (var20) {
            if (var19 || var18) {
               var23 += 10;
            }

            this.a(
               -26,
               var23,
               false,
               var24,
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.cjn, net.badlion.clientcommon.util.ab.mp(var17), this.dayTimeColor)
               }
            );
         }

         net.badlion.clientcommon.util.aF.glPopMatrix(!var21);
      } else {
         float var27 = 33.0F;
         db.iW.aes();
         db.iW.s(var1 + var3 + 2, var2 + var3 + 165, 0.0F);
         if (var18) {
            float var28 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 33.0F, var26);
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, -(var28 / 2.0F), 0.0F, 33.0F, var26, this.coordsColor, true);
         }

         db.iW.aet();
         db.iW.aes();
         if (var19) {
            db.iW.s(var1 + var3 + 2, var2 + var3 + 165 + (var18 ? 33 : 0), 0.0F);
            float var29 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 33.0F, var15);
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, -(var29 / 2.0F), 0.0F, 33.0F, var15, this.kT(var16), true);
         }

         db.iW.aet();
         db.iW.aes();
         if (var20) {
            int var30 = 165 + (var19 ? 33 : 0) + (var18 ? 33 : 0);
            db.iW.s(var1 + var3 + 2, var2 + var3 + var30, 0.0F);
            float var31 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 33.0F, var17);
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, -(var31 / 2.0F), 0.0F, 33.0F, var17, this.dayTimeColor, true);
         }

         db.iW.aet();
      }
   }

   private int bjA() {
      int var1 = 0;
      var1 += this.coordsColor.isEnabled() ? 1 : 0;
      var1 += this.biomeColor.isEnabled() ? 1 : 0;
      return var1 + (this.dayTimeColor.isEnabled() ? 1 : 0);
   }

   private void aqX() {
      int var1 = 306;
      int var2 = this.bjA();
      var1 += 36 * var2;
      double var3 = this.getScaleX();
      this.aDS().setSize(306.0F, var1);
      f var5 = this.mz();
      if (var5 != null) {
         if (var5 instanceof i) {
            gy.a((i)var5);
            var5 = this.mz();
         }

         var5.setSize((float)(306.0 * var3), (float)(var1 * var3));
      }
   }

   public void bjB() {
      if (this.cjd != null) {
         this.cjd.bjO();
      }
   }

   private aCN kT(String var1) {
      aCN var2 = this.biomeColor;
      if (this.customBiomeColor.isTrue()) {
         WY var3 = net.badlion.clientcommon.util.A.mm(var1);
         if (var3 != null) {
            var2 = var3.getModColor();
         }
      }

      var2.dL(this.biomeColor.getAlpha());
      return var2;
   }

   public static int a(List<Integer> var0, float var1, int var2) {
      if (var0.isEmpty()) {
         return -1;
      } else if (var0.size() == 1) {
         return 0xFF000000 | (Integer)var0.get(0);
      } else {
         float var3 = (1.0F - var1) / (var0.size() - 1);
         int var4 = 0;
         int var5 = 0;
         int var6 = 0;
         int var7 = 0;

         for (int var9 : var0) {
            float var10 = var7 == var2 ? var1 : var3;
            var4 = (int)(var4 + ((var9 & 0xFF0000) >> 16 & 0xFF) * var10);
            var5 = (int)(var5 + ((var9 & 0xFF00) >> 8 & 0xFF) * var10);
            var6 = (int)(var6 + (var9 & 0xFF) * var10);
            var7++;
         }

         return 0xFF000000 | var4 << 16 | var5 << 8 | var6;
      }
   }

   public static int m(int var0, float var1) {
      int var2 = Math.min(255, (int)(((var0 & 0xFF0000) >> 16 & 0xFF) / var1));
      int var3 = Math.min(255, (int)(((var0 & 0xFF00) >> 8 & 0xFF) / var1));
      int var4 = Math.min(255, (int)((var0 & 0xFF) / var1));
      return 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   public static int n(int var0, float var1) {
      int var2 = (int)(((var0 & 0xFF0000) >> 16 & 0xFF) * var1);
      int var3 = (int)(((var0 & 0xFF00) >> 8 & 0xFF) * var1);
      int var4 = (int)((var0 & 0xFF) * var1);
      return 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   public MutableBoolean bjC() {
      return this.useOldMinimap;
   }

   public void bE(int var1, int var2) {
      this.cjj.add(new WT(var1, var2));
   }

   public MutableDouble getWaterOpacity() {
      return this.waterOpacity;
   }

   public MutableDouble bjD() {
      return this.waterDepth;
   }

   public boolean t(UP var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 == null) {
         return false;
      } else {
         String var3 = var2.S((int)var1.lO(), (int)var1.lP(), (int)var1.lQ()).toUpperCase(Locale.ROOT).replace(" ", "_");
         return bjG().contains(var3.toLowerCase(Locale.ROOT).replace(" ", "_"));
      }
   }

   public awb bjE() {
      return this.fullMapSettings;
   }

   public awd bjF() {
      return this.cjd;
   }

   private static Set<String> bjG() {
      if (cje == null) {
         cje = new HashSet<>();
         cje.add("hell");
         cje.add("nether");
         cje.add("nether_wastes");
         cje.add("soul_sand_valley");
         cje.add("crimson_forest");
         cje.add("warped_forest");
         cje.add("basalt_deltas");
      }

      return cje;
   }

   static enum a {
      ROUND,
      SQUARE;
   }

   private static class b {
      private final double x;
      private final double z;
      private final net.badlion.clientcommon.util.U color;
      private final aBR cej;

      public b(double var1, double var3, net.badlion.clientcommon.util.U var5, aBR var6) {
         this.x = var1;
         this.z = var3;
         this.color = var5;
         this.cej = var6;
      }
   }

   static enum c {
      FLAT,
      FANCY,
      DOTS;

      @Override
      public String toString() {
         return this.name().charAt(0) + this.name().substring(1).toLowerCase(Locale.ROOT);
      }
   }
}
