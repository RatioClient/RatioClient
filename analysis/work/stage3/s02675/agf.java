package net.badlion.a;
import mc.*;

import com.google.common.io.Files;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.imageio.ImageIO;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class agf extends net.badlion.clientcommon.mods.render.bF {
   public static final String bdv = LC.cW("ReplayMod");
   private static final WJ bdw = db.jd.dY("blc/textures/slideout/replay/world-marker.png");
   private static final WJ bdx = db.jd.dY("blc/textures/slideout/replay/recording.png");
   private static final WJ bdy = db.jd.dY("blc/textures/slideout/replay/recording-paused.png");
   public static final Logger LOGGER = LogManager.getLogger(agf.class);
   public static final agD bdz = new agD();
   private final transient agx bdA = new agx();
   private final transient agB Np;
   private static final List<gn> bdB = new LinkedList<>();
   public static HashMap<tx, List<net.badlion.clientcommon.util.co<Yq>>> bdC = new HashMap<>();
   public static boolean bdD;
   @aBP
   private MutableBoolean showWhenRecording = new MutableBoolean(true);
   @aBP
   private MutableBoolean rememberHiddenPlayers = new MutableBoolean(true);
   @aBP
   private MutableBoolean autoStartRecording = new MutableBoolean(false);
   @aBP
   private MutableBoolean showPath = new MutableBoolean(true);
   @aBP
   private MutableBoolean showPathDirection = new MutableBoolean(true);
   @aBP
   private MutableBoolean dontShowVideoRendered = new MutableBoolean(false);
   @aBP
   private MutableBoolean showNameTags = new MutableBoolean(true);
   @aBP
   private aCN recordingIconColor = new aCN(-16777216);
   @aBP
   private aic.a videoEncoderPreset = aic.a.MP4_HIGH;
   @aBP
   private MutableInt videoHeight = new MutableInt(-1);
   @aBP
   private MutableInt videoWidth = new MutableInt(-1);
   @aBP
   private MutableInt videoBitrate = new MutableInt(10000);
   @aBP
   private MutableInt videoFrameRate = new MutableInt(60);
   @aBP
   private String videoOutputDir = new File(db.minecraft.UE(), "replay_videos/").getAbsolutePath();
   @aBP
   private MutableBoolean useCustomCommand = new MutableBoolean(false);
   @aBP
   private MutableBoolean forceChunkLoading = new MutableBoolean(false);
   @aBP
   private String customCommand = "Enter custom command";
   @aBP
   private Xv.a startStopRecordingKeybind = Xv.a.KEY_P;
   @aBP
   private Xv.a eventMarkerKeybind = Xv.a.KEY_M;
   @aBP
   private Xv.a thumbnailKeybind = Xv.a.KEY_N;
   @aBP
   private Xv.a clearKeyframesKeybind = Xv.a.KEY_C;
   @aBP
   private Xv.a openKeyframePresetsKeybind = Xv.a.KEY_X;
   @aBP
   private Xv.a pauseKeybind = Xv.a.KEY_P;
   @aBP
   private Xv.a playerOverviewKeybind = Xv.a.KEY_B;
   @aBP
   private Xv.a quickModeKeybind = Xv.a.KEY_Q;
   @aBP
   private Xv.a settingsKeybind = Xv.a.KEY_UNKNOWN;
   @aBP
   private Xv.a resetCameraTiltKeybind = Xv.a.KEY_K;
   @aBP
   private Xv.a rollClockwiseKeybind = Xv.a.KEY_L;
   @aBP
   private Xv.a rollCounterclockwiseKeybind = Xv.a.KEY_J;
   @aBP
   private Xv.a timelineSyncKeybind = Xv.a.KEY_V;
   @aBP
   private Xv.a lightingToggleKeybind = Xv.a.KEY_Z;
   @aBP
   private Xv.a pathToggleKeybind = Xv.a.KEY_H;
   @aBP
   private Xv.a pathDirectionToggleKeybind = Xv.a.KEY_I;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private gm startStopRecordingKeybinding = new gm(Xv.a.KEY_P, false, false, false);
   @aBP
   private gm eventMarkerKeybinding = new gm(Xv.a.KEY_M, false, false, false);
   @aBP
   private gm thumbnailKeybinding = new gm(Xv.a.KEY_N, false, false, false);
   @aBP
   private gm clearKeyframesKeybinding = new gm(Xv.a.KEY_C, false, false, false);
   @aBP
   private gm openKeyframePresetsKeybinding = new gm(Xv.a.KEY_X, false, false, false);
   @aBP
   private gm pauseKeybinding = new gm(Xv.a.KEY_P, false, false, false);
   @aBP
   private gm playerOverviewKeybinding = new gm(Xv.a.KEY_B, false, false, false);
   @aBP
   private gm quickModeKeybinding = new gm(Xv.a.KEY_Q, false, false, false);
   @aBP
   private gm settingsKeybinding = new gm();
   @aBP
   private gm effectsKeyBinding = new gm(Xv.a.KEY_SEMICOLON, false, false, false);
   @aBP
   private gm resetCameraTiltKeybinding = new gm(Xv.a.KEY_K, false, false, false);
   @aBP
   private gm rollClockwiseKeybinding = new gm(Xv.a.KEY_L, false, false, false);
   @aBP
   private gm rollCounterclockwiseKeybinding = new gm(Xv.a.KEY_J, false, false, false);
   @aBP
   private gm timelineSyncKeybinding = new gm(Xv.a.KEY_V, false, false, false);
   @aBP
   private gm lightingToggleKeybinding = new gm(Xv.a.KEY_Z, false, false, false);
   @aBP
   private gm pathToggleKeybinding = new gm(Xv.a.KEY_H, false, false, false);
   @aBP
   private gm pathDirectionToggleKeybinding = new gm(Xv.a.KEY_I, false, false, false);
   @aBP
   private gm pauseRecordingKeybind = new gm(Xv.a.KEY_N, false, false, false);
   @aBP
   private gm deleteKeyframesKeybind = new gm(Xv.a.KEY_DELETE, false, false, false);
   private final transient List<gm> bdE = new ArrayList<>();
   private transient boolean cx;
   private transient boolean bdF;

   public agf() {
      super(LC.cW("Replay"), LC.cW("Allows you to record your game from a third-person perspective"), false, Yv.POPULAR);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013916260-Replay-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(104, 59);
      this.names.add("Camera");
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0203F, 0.0861F, 60.0F, 34.0F, 1920, 1080));
      this.Np = new agB(new net.badlion.a.aid());
      this.forceAddMod = true;
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.startStopRecordingKeybinding.b(this.startStopRecordingKeybind);
         this.eventMarkerKeybinding.b(this.eventMarkerKeybind);
         this.thumbnailKeybinding.b(this.thumbnailKeybind);
         this.clearKeyframesKeybinding.b(this.clearKeyframesKeybind);
         this.openKeyframePresetsKeybinding.b(this.openKeyframePresetsKeybind);
         this.pauseKeybinding.b(this.pauseKeybind);
         this.playerOverviewKeybinding.b(this.playerOverviewKeybind);
         this.quickModeKeybinding.b(this.quickModeKeybind);
         this.settingsKeybinding.b(this.settingsKeybind);
         this.resetCameraTiltKeybinding.b(this.resetCameraTiltKeybind);
         this.rollClockwiseKeybinding.b(this.rollClockwiseKeybind);
         this.rollCounterclockwiseKeybinding.b(this.rollCounterclockwiseKeybind);
         this.timelineSyncKeybinding.b(this.timelineSyncKeybind);
         this.lightingToggleKeybinding.b(this.lightingToggleKeybind);
         this.pathToggleKeybinding.b(this.pathToggleKeybind);
         this.pathDirectionToggleKeybinding.b(this.pathDirectionToggleKeybind);
         this.migratedKeys = true;
      }

      this.startStopRecordingKeybinding.c(Xv.a.KEY_P);
      this.eventMarkerKeybinding.c(Xv.a.KEY_M);
      this.thumbnailKeybinding.c(Xv.a.KEY_N);
      this.clearKeyframesKeybinding.c(Xv.a.KEY_C);
      this.openKeyframePresetsKeybinding.c(Xv.a.KEY_X);
      this.pauseKeybinding.c(Xv.a.KEY_P);
      this.playerOverviewKeybinding.c(Xv.a.KEY_B);
      this.quickModeKeybinding.c(Xv.a.KEY_Q);
      this.resetCameraTiltKeybinding.c(Xv.a.KEY_K);
      this.rollClockwiseKeybinding.c(Xv.a.KEY_L);
      this.rollCounterclockwiseKeybinding.c(Xv.a.KEY_J);
      this.timelineSyncKeybinding.c(Xv.a.KEY_V);
      this.lightingToggleKeybinding.c(Xv.a.KEY_Z);
      this.pathToggleKeybinding.c(Xv.a.KEY_H);
      this.pathDirectionToggleKeybinding.c(Xv.a.KEY_I);
      this.effectsKeyBinding.c(Xv.a.KEY_SEMICOLON);
      this.pauseRecordingKeybind.c(Xv.a.KEY_N);
      this.deleteKeyframesKeybind.c(Xv.a.KEY_DELETE);
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Replay"), LC.b("Start / Stop Recording"), this.startStopRecordingKeybinding, new agg(this)));
      var1.a(new gn(LC.b("ReplayMod"), LC.b("Pause Recording"), this.pauseRecordingKeybind, new agm(this)));
      var1.a(new gn(LC.b("ReplayMod"), LC.b("Delete Keyframes"), this.deleteKeyframesKeybind, new net.badlion.a.agn(this)));
   }

   public agB azn() {
      return this.Np;
   }

   public net.badlion.a.aid azo() {
      return this.Np.azo();
   }

   public void x(long var1) {
      if (this.Np.running) {
         this.Np.stop();
      } else {
         this.Np.y(var1);
      }
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      bdC.clear();
      ArrayList var2 = new ArrayList(5);
      ArrayList var3 = new ArrayList(5);
      ArrayList var4 = new ArrayList(4);
      this.a(var2, var1.getTimeChanger());
      this.a(var2, var1.getWeatherChanger());
      this.a(var2, var1.getPackTweaks());
      this.a(var2, var1.getClearGlass());
      this.a(var2, var1.getFullbright());
      bdC.put(tx.ENVIRONMENT, var2);
      this.a(var3, var1.getBedColorChanger());
      this.a(var3, var1.getHeightLimitBlockOverlay());
      this.a(var3, var1.getHitboxes());
      this.a(var3, var1.getParticles());
      this.a(var3, var1.getColorSaturation());
      this.a(var3, var1.getChunkBorders());
      bdC.put(tx.VISUAL, var3);
      this.a(var4, var1.getNameTags());
      this.a(var4, var1.getEnchantGlint());
      this.a(var4, var1.getHitColor());
      this.a(var4, var1.getItemPhysic());
      bdC.put(tx.PLAYER, var4);
      if (db.getInstance().fC() != null && db.getInstance().fC().ayv()) {
         this.azq();
      }

      this.bdE
         .addAll(
            Arrays.asList(
               this.startStopRecordingKeybinding,
               this.eventMarkerKeybinding,
               this.thumbnailKeybinding,
               this.clearKeyframesKeybinding,
               this.openKeyframePresetsKeybinding,
               this.pauseKeybinding,
               this.playerOverviewKeybinding,
               this.quickModeKeybinding,
               this.resetCameraTiltKeybinding,
               this.rollClockwiseKeybinding,
               this.rollCounterclockwiseKeybinding,
               this.timelineSyncKeybinding,
               this.lightingToggleKeybinding,
               this.pathToggleKeybinding,
               this.pathDirectionToggleKeybinding,
               this.effectsKeyBinding,
               this.deleteKeyframesKeybind
            )
         );

      for (gm var6 : this.bdE) {
         if (var6 != this.startStopRecordingKeybinding) {
            var6.H(true);
         }
      }

      super.init();
   }

   @Override
   public void reset() {
      this.showWhenRecording.setValue(true);
      this.rememberHiddenPlayers.setValue(true);
      this.autoStartRecording.setValue(false);
      this.showPath.setValue(true);
      this.showPathDirection.setValue(true);
      this.dontShowVideoRendered.setValue(false);
      this.showNameTags.setValue(true);
      this.recordingIconColor.setColor(-16777216);
      this.azp();

      for (gm var2 : this.bdE) {
         var2.reset();
      }

      this.pauseRecordingKeybind.reset();
      super.reset();
   }

   public void azp() {
      this.videoEncoderPreset = aic.a.MP4_HIGH;
      this.videoHeight.setValue(db.minecraft.UI());
      this.videoWidth.setValue(db.minecraft.UH());
      this.videoBitrate.setValue(10000);
      this.videoFrameRate.setValue(60.0);
      this.videoOutputDir = new File(db.minecraft.UE(), "replay_videos/").getAbsolutePath();
      this.useCustomCommand.setValue(false);
      this.gd("");
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zp(LC.b("Start / Stop Recording"), this.startStopRecordingKeybinding),
            new Zp(LC.b("Pause Recording"), this.pauseRecordingKeybind),
            new Zh(LC.b("Auto Recording Start"), LC.b("Start recording every time you join a server."), this.autoStartRecording),
            new Zh(LC.b("Show Recording Icon"), LC.b("Show the in-game camera icon when recording."), this.showWhenRecording),
            new Zh(LC.b("Remember Hidden Players"), this.rememberHiddenPlayers),
            new Zh(LC.b("Don't Show \"Video Rendered\" Dialog"), this.dontShowVideoRendered),
            new Zh(LC.b("Show Name Tags"), this.showNameTags)
         );
      var3.a(YJ.COLOR).a(new Zj(LC.b("Recording Icon"), this.recordingIconColor).aoK());
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      afR var2 = db.getInstance().fC();
      if (var2.ayv() && var2.dH()) {
         for (List var4 : bdC.values()) {
            for (net.badlion.clientcommon.util.co var6 : var4) {
               Yq var7 = (Yq)var6.get();
               if (var7 != null && var7.isEnabled() && !var7.isForceDisabled() && var7.isEventRegistered(var1.getEventType())) {
                  dt.w("mod-" + var7.getDescriptor() + "_replay");

                  for (aiG.a var11 : aiG.a.VALUES) {
                     var7.onEvent(var1, var11);
                  }

                  dt.x("mod-" + var7.getDescriptor() + "_replay");
               }
            }
         }
      }

      if (var1 instanceof fY) {
         if (this.showPath.isTrue() && !this.azn().running) {
            this.azs();
         }

         ahU var12 = var2.wr().aBO();
         if (var12 != null && var2.ayu() == aij.PLAYBACK) {
            var12.aBG();
         }
      } else if (var1 instanceof fC) {
         this.recordingIconColor.awq();
         if ((db.getInstance().fC().isRecording() || this.isPaused()) && this.showWhenRecording.isTrue() || ((fC)var1).lw()) {
            this.aDY();
            db.iW.adT();
            db.iW.adZ();
            db.iW.aem();
            db.jl.a(this.isPaused() ? bdy : bdx);
            db.iW.dg(7425);
            gI.a(0.0F, 0.0F, 0.0F, 0.0F, 60.0F, 34.0F, this.recordingIconColor);
            db.iW.dg(7424);
            this.aDZ();
         }
      } else if (var1 instanceof fT) {
         if (!db.minecraft.Vs() && var2.isRecording()) {
            var2.ayr().tick();
         }

         ahU var13 = var2.wr().aBO();
         if (var13 != null && var2.ayu() == aij.PLAYBACK) {
            var13.tick();
         }

         afX.a(db.minecraft);
      }
   }

   public void azq() {
      this.azr();
      gn var1 = new gn(LC.b("ReplayMod"), LC.b("Roll Counterclockwise"), this.rollCounterclockwiseKeybinding, new ago(this));
      db.jI.a(var1);
      bdB.add(var1);
      gn var2 = new gn(LC.b("ReplayMod"), LC.b("Roll Clockwise"), this.rollClockwiseKeybinding, new agp(this));
      db.jI.a(var2);
      bdB.add(var2);
      gn var3 = new gn(LC.b("ReplayMod"), LC.b("Reset Camera Tilt"), this.resetCameraTiltKeybinding, new agq(this));
      db.jI.a(var3);
      bdB.add(var3);
      gn var4 = new gn(LC.b("ReplayMod"), LC.b("Capture Thumbnail"), this.thumbnailKeybinding, new agr(this));
      db.jI.a(var4);
      bdB.add(var4);
      gn var5 = new gn(LC.b("ReplayMod"), LC.b("Replay Mod Settings"), this.settingsKeybinding, new ags(this));
      db.jI.a(var5);
      bdB.add(var5);
      gn var6 = new gn(LC.b("ReplayMod"), LC.b("Replay Effects Menu"), this.effectsKeyBinding, new agt(this));
      db.jI.a(var6);
      bdB.add(var6);
      gn var7 = new gn(LC.b("ReplayMod"), LC.b("Toggle Lighting"), this.lightingToggleKeybinding, new agh(this));
      db.jI.a(var7);
      bdB.add(var7);
      gn var8 = new gn(LC.b("ReplayMod"), LC.b("Play/Pause Replay"), this.pauseKeybinding, new agi(this));
      db.jI.a(var8);
      bdB.add(var8);
      gn var9 = new gn(LC.b("ReplayMod"), LC.b("Toggle Path Preview"), this.pathToggleKeybinding, new agj(this));
      db.jI.a(var9);
      bdB.add(var9);
      gn var10 = new gn(LC.b("ReplayMod"), LC.b("Toggle Path Directions"), this.pathDirectionToggleKeybinding, new agk(this));
      db.jI.a(var10);
      bdB.add(var10);
      gn var11 = new gn(LC.b("ReplayMod"), LC.cW("Synchronize Timeline"), this.timelineSyncKeybinding, null);
      db.jI.a(var11);
      bdB.add(var11);
   }

   public void azr() {
      if (!bdB.isEmpty()) {
         db.jI.e(bdB);
         bdB.clear();
      }
   }

   private void azs() {
      age var1 = db.getInstance().fC().ayj();
      if (var1 != null) {
         agC var2 = var1.azl();
         ahE var3 = var2.aAo();
         if (!var3.aAX().isEmpty()) {
            Vw var4 = db.minecraft.getRenderManager();
            Wf var5 = db.ja;
            double var6 = var4.acs();
            double var8 = var4.act();
            double var10 = var4.acu();
            db.iW.aen();
            db.iW.adZ();
            GL11.glLineWidth(3.0F);
            GL11.glEnable(2848);
            var5.a(1, Wf.a.POSITION_COLOR);
            ahD var12 = null;

            for (ahD var14 : var3.aAX()) {
               if (var12 != null) {
                  int var15 = var12.d(agD.bdZ).orElse(0);
                  int var16 = var14.d(agD.bdZ).orElse(0);
                  if (var15 != var16) {
                     var12 = var14;
                     continue;
                  }

                  double var17 = 0.0;
                  double var19 = 0.0;
                  double var21 = 0.0;

                  for (int var23 = 0; var23 <= 20; var23++) {
                     float var24 = (float)var12.getTime() + (float)(var14.getTime() - var12.getTime()) * (var23 / 20.0F);
                     var2.a((long)var24, this.bdA);
                     double var25 = this.bdA.bdK.bdI.x - var6;
                     double var27 = this.bdA.bdK.bdI.y - var8;
                     double var29 = this.bdA.bdK.bdI.z - var10;
                     if (var23 > 0) {
                        var5.A(var17, var19, var21);
                        var5.B(1.0F, 0.0F, 0.0F, 0.6F).endVertex();
                        var5.A(var25, var27, var29);
                        var5.B(1.0F, 0.0F, 0.0F, 0.6F).endVertex();
                     }

                     if (this.showPathDirection.isTrue() && var23 > 0 && var23 % 2 == 0) {
                        Vector3d var31 = new Vector3d(var25 - var17, var27 - var19, var29 - var21);
                        Vector3d var32 = var31.normalize(new Vector3d());
                        Vector3d var33 = var32.cross(var25, var27 - 1.65, var29, new Vector3d()).normalize();
                        Vector3d var34 = new Vector3d(var25 - var31.x() / 2.0, var27 - var31.y() / 2.0, var29 - var31.z() / 2.0);
                        Vector3d var35 = var34.sub(var32.mul(0.25));
                        Vector3d var36 = var35.add(var33.mul(0.15));
                        Vector3d var37 = var35.sub(var33.mul(0.15));
                        var5.A(var34.x, var34.y, var34.z).B(1.0F, 0.0F, 0.0F, 0.6F).endVertex();
                        var5.A(var37.x, var37.y, var37.z).B(1.0F, 0.0F, 0.0F, 0.6F).endVertex();
                        var5.A(var34.x, var34.y, var34.z).B(1.0F, 0.0F, 0.0F, 0.6F).endVertex();
                        var5.A(var36.x, var36.y, var36.z).B(1.0F, 0.0F, 0.0F, 0.6F).endVertex();
                     }

                     var17 = var25;
                     var19 = var27;
                     var21 = var29;
                  }
               }

               var12 = var14;
               if (this.showPathDirection.isTrue()
                  && var14.<Vector3d>d(agD.bdV) != null
                  && var14.d(agD.bdV).isPresent()
                  && var14.<agu>d(agD.bdW) != null
                  && var14.d(agD.bdW).isPresent()) {
                  float var40 = var14.d(agD.bdW).get().aAc();
                  float var42 = var14.d(agD.bdW).get().aAd();
                  Vector3dc var44 = XG.M(var42, var40);
                  double var18 = var14.d(agD.bdV).get().x - var6;
                  double var20 = var14.d(agD.bdV).get().y - var8;
                  double var22 = var14.d(agD.bdV).get().z - var10;
                  var5.A(var18, var20, var22);
                  var5.B(0.0F, 0.0F, 1.0F, 0.6F).endVertex();
                  var5.A(var18 + var44.x(), var20 + var44.y(), var22 + var44.z());
                  var5.B(0.0F, 0.0F, 1.0F, 0.6F).endVertex();
               }
            }

            var5.RH();
            db.iW.aem();
            GL11.glLineWidth(1.0F);
            db.iW.adZ();

            for (ahD var39 : var3.aAX()) {
               Set var41 = var39.aAV();
               if (var41.contains(agD.bdW) && var41.contains(agD.bdV)) {
                  Vector3d var43 = var39.d(agD.bdV).get();
                  db.iW.aes();
                  db.iW.z(var43.x - var6, var43.y - var8, var43.z - var10);
                  db.iW.A(-var4.getPlayerViewY(), 0.0F, 1.0F, 0.0F);
                  db.iW.A(var4.getPlayerViewX(), 1.0F, 0.0F, 0.0F);
                  db.iW.A(180.0F, 0.0F, 0.0F, 1.0F);
                  db.iW.r(0.027777778F, 0.027777778F, 0.027777778F);
                  db.jl.a(bdw);
                  db.iY.c(-9, -9, 0.0F, 0.0F, 18, 18, 18.0F, 18.0F);
                  db.iW.aet();
               }
            }

            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            GL11.glDisable(2848);
         }
      }
   }

   private void azt() {
      boolean var1 = db.minecraft.getGameSettings().isHideGUI();

      try {
         int var2 = db.minecraft.UH();
         int var3 = db.minecraft.UI();
         db.minecraft.getGameSettings().dY(true);
         db.iW.aes();
         db.iW.clear(16640);
         VV var4 = db.minecraft.Vv();
         var4.dL(true);
         db.iW.aem();
         db.minecraft.Va().ch(db.minecraft.UR().ake());
         var4.LN();
         db.iW.aet();
         db.iW.aes();
         var4.aV(var2, var3);
         db.iW.aet();
         File var5 = Files.createTempDir();

         BufferedImage var6;
         try {
            bdD = true;
            db.minecraft.Vw().a(var5, "replay_mod_tmp_screen", var2, var3, var4, false);
            var6 = ImageIO.read(new File(new File(var5, "screenshots"), "replay_mod_tmp_screen"));
         } finally {
            var5.delete();
            bdD = false;
         }

         int var7 = var6.getWidth();
         int var8 = var6.getHeight();
         double var9 = Math.max((double)var2 / var7, (double)var3 / var8);
         int var11 = Math.min(Math.max(0, (int)(var2 / var9)), var7);
         int var12 = Math.min(Math.max(0, (int)(var3 / var9)), var8);
         int var13 = (var7 - var11) / 2;
         int var14 = (var8 - var12) / 2;
         BufferedImage var15 = new BufferedImage(1280, 720, 5);
         Graphics2D var16 = var15.createGraphics();
         var16.drawImage(var6, 0, 0, 1280, 720, var13, var14, var13 + var11, var14 + var12, null);
         var16.dispose();
         db.getInstance().fC().bcp.aAD().j(var15);
         db.getInstance().fJ().a(new aHI().lM(LC.b("Screenshot")).lN(LC.b("Thumbnail has been successfully saved")).a(aHH.a.SUCCESS).aC(3000L).byS());
      } catch (Throwable var25) {
         LOGGER.warn("Failed to save thumbnail : " + var25.getMessage(), var25);
         db.getInstance().fJ().a(new aHI().lM(LC.b("Screenshot")).lN(LC.b("Thumbnail could not be saved")).a(aHH.a.ERROR).aC(3000L).byS());
      } finally {
         db.minecraft.getGameSettings().dY(var1);
      }
   }

   private void a(List var1, Yq var2) {
      var1.add(new agl(this, var2));
   }

   public MutableBoolean azu() {
      return this.rememberHiddenPlayers;
   }

   public MutableBoolean azv() {
      return this.autoStartRecording;
   }

   public MutableBoolean azw() {
      return this.dontShowVideoRendered;
   }

   public MutableBoolean azx() {
      return this.showNameTags;
   }

   public MutableBoolean azy() {
      return this.useCustomCommand;
   }

   public MutableBoolean azz() {
      return this.forceChunkLoading;
   }

   public String azA() {
      return this.customCommand;
   }

   public void gd(String var1) {
      this.customCommand = var1;
   }

   public aic.a azB() {
      return this.videoEncoderPreset;
   }

   public void c(aic.a var1) {
      this.videoEncoderPreset = var1;
   }

   public MutableInt azC() {
      if (this.videoHeight.getValue() == -1) {
         this.videoHeight.setValue(db.minecraft.UI());
      }

      this.videoHeight.setValue(this.videoHeight.getValue() - this.videoHeight.getValue() % 2);
      return this.videoHeight;
   }

   public MutableInt azD() {
      if (this.videoWidth.getValue() == -1) {
         this.videoWidth.setValue(db.minecraft.UH());
      }

      this.videoWidth.setValue(this.videoWidth.getValue() - this.videoWidth.getValue() % 2);
      return this.videoWidth;
   }

   public MutableInt azE() {
      return this.videoBitrate;
   }

   public MutableInt azF() {
      return this.videoFrameRate;
   }

   public String azG() {
      return this.videoOutputDir;
   }

   public void ge(String var1) {
      this.videoOutputDir = var1;
   }

   public gm azH() {
      return this.eventMarkerKeybinding;
   }

   public gm azI() {
      return this.thumbnailKeybinding;
   }

   public gm azJ() {
      return this.clearKeyframesKeybinding;
   }

   public gm azK() {
      return this.openKeyframePresetsKeybinding;
   }

   public gm azL() {
      return this.pauseKeybinding;
   }

   public gm azM() {
      return this.playerOverviewKeybinding;
   }

   public gm azN() {
      return this.quickModeKeybinding;
   }

   public gm azO() {
      return this.settingsKeybinding;
   }

   public gm azP() {
      return this.effectsKeyBinding;
   }

   public gm azQ() {
      return this.resetCameraTiltKeybinding;
   }

   public gm azR() {
      return this.rollClockwiseKeybinding;
   }

   public gm azS() {
      return this.rollCounterclockwiseKeybinding;
   }

   public gm azT() {
      return this.timelineSyncKeybinding;
   }

   public gm azU() {
      return this.lightingToggleKeybinding;
   }

   public gm azV() {
      return this.pathToggleKeybinding;
   }

   public gm azW() {
      return this.pathDirectionToggleKeybinding;
   }

   public gm azX() {
      return this.deleteKeyframesKeybind;
   }

   @aBP
   public static boolean shouldRenderNameTags() {
      if (!db.getInstance().getWrapper().getActiveModProfile().getReplay().isEnabled()) {
         return true;
      } else {
         return db.getInstance().fC().ayv() ? db.getInstance().getWrapper().getActiveModProfile().getReplay().showNameTags.isTrue() : true;
      }
   }

   public static boolean D(Object var0) {
      return var0 instanceof ahX && !((ahX)var0).dK();
   }

   @Override
   public boolean isForceDisabled() {
      return super.isForceDisabled();
   }

   public boolean azY() {
      afR var1 = db.getInstance().fC();
      if (!this.isEnabled() || var1.ayv()) {
         return false;
      } else if (!this.isPaused() && !var1.isRecording()) {
         return false;
      } else {
         this.bdF = this.cx;
         this.cx = !this.bdF;
         if (var1.isRecording() && this.cx && db.minecraft.kA() != null) {
            var1.stopRecording();
         } else {
            var1.startRecording();
         }

         return true;
      }
   }

   public boolean isPaused() {
      return this.cx;
   }

   public boolean azZ() {
      return this.bdF;
   }

   public static boolean aAa() {
      Yl var0 = db.getInstance().getActiveModProfile();
      if (var0 == null) {
         return false;
      } else {
         agf var1 = var0.getReplay();
         agB var2 = var1.azn();
         if (!var2.bdL.isRecording()) {
            return false;
         } else {
            return var1.azz().isTrue() ? true : var2.frames == 0;
         }
      }
   }
}
