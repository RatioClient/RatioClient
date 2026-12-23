package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class awt extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(awt.class);
   public static final String caM;
   private static float anz;
   private static float anA;
   private static float anB;
   @aBP
   private final MutableDouble blurS = new MutableDouble(0.7);
   @aBP
   @Deprecated
   private final MutableBoolean oldBlur = new MutableBoolean(false);
   @aBP
   private awt.a blurType = awt.a.NEW;
   private transient OP ckr;
   private transient OP cks;
   private transient Nd lC;
   private transient Nd ckt;
   private transient boolean cku = false;
   private transient FloatBuffer ckv;
   private transient FloatBuffer ckw;
   private transient FloatBuffer ckx;
   private transient FloatBuffer cky;
   private transient FloatBuffer ckz;
   private transient FloatBuffer ckA;
   private transient awq ckB;
   private transient boolean lF = true;
   private transient OQ VE;
   private transient boolean ckC;
   private transient int ckD;

   public awt() {
      super(LC.cW("Motion Blur"), LC.cW("Enable motion blur on your game"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(70, 58);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360014273359-Motion-Blur-Mod");
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cou);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER_LAST);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_ENTITY_PRE);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_ENTITY_POST);
      if (db.iW.aeC()) {
         this.ckr = new OP("blc/shaders/a/mv.glsl", "blc/shaders/a/mf.glsl");
         this.cks = new OP("blc/shaders/a/mbslv.glsl", "blc/shaders/a/mbslf.glsl");
         if (this.ckr.getProgram() == -1 || this.cks.getProgram() == -1) {
            this.lF = false;
         }

         if (this.lF) {
            this.VE = new OQ();
            this.ckr.dp("resolution");
            this.ckr.dp("framebufferTexture");
            this.ckr.dp("blur");
            this.cks.dp("gcolor");
            this.cks.dp("depthtex0");
            this.cks.dp("resolution");
            this.cks.dp("gbufferProjectionInverse");
            this.cks.dp("gbufferPreviousProjection");
            this.cks.dp("gbufferModelViewInverse");
            this.cks.dp("gbufferPreviousModelView");
            this.cks.dp("strength");
            this.ckC = db.getInstance().ft() && db.getInstance().fr().is1_17AndUp();
         }
      } else {
         this.lF = false;
      }

      super.init();
   }

   @Override
   public void reset() {
      this.blurS.setValue(0.7);
      this.oldBlur.setValue(false);
      this.a(awt.a.NEW);
      net.badlion.clientcommon.util.E.bAE();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Ze<>(LC.b("Blur Type"), this.bkq(), awt.a.values(), var1x -> {
         if (!this.lF && var1x.modernGL) {
            this.a(var1x);
            this.refreshSettingsPage();
         } else if (WF.aif() && !var1x.shaderCompatible) {
            this.refreshSettingsPage();
            db.getInstance().fJ().a(new aHI().lM(LC.b("Warning")).lN(LC.b("{0} does not support shaders!", var1x.fancyName)).a(aHH.a.WARNING).aC(3000L).byS());
         } else {
            this.a(var1x);
            this.gk(true);
            this.bkn();
            this.bko();
            this.cku = false;
            if (WF.aic()) {
               this.refreshSettingsPage();
            }
         }
      }), new Zl(LC.b("Blur Amount (Percent)"), (var1x, var2x) -> this.blurS.setValue(var2x / 100.0F), this.blurS.floatValue() * 100.0F, 0.0F, 100.0F, 1.0F));
      if (!this.lF && this.blurType.modernGL) {
         String var4 = LC.b("This machine does not support {0}", this.blurType);
         var3.a(YJ.GENERAL).b(var4, new FH(var2, var4, new zt()));
      }

      if (WF.aic() && this.blurType != awt.a.ACCUMULATION) {
         String var5 = LC.b("Fast Render option must be disabled for this feature to work.");
         var3.a(YJ.GENERAL).b(var5, new FH(var2, var5, new zt()));
      }

      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT && this.bkr()) {
         net.badlion.clientcommon.util.E.bAB();
         if (this.isEnabled() && net.badlion.clientcommon.util.E.isRunning()) {
            this.gk(false);
         }
      }

      if (this.lF && var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_ENTITY_PRE && this.bkq() == awt.a.ACCUMULATION && !WF.aif()) {
         this.bkj().bkc();
      }

      if (this.lF && var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_ENTITY_POST && this.bkq() == awt.a.ACCUMULATION && !WF.aif()) {
         this.bkj().dA(this.blurS.getValue().floatValue());
      }

      if (db.minecraft.Vv().isEnabled()) {
         if (var1 instanceof fZ && this.bkq() == awt.a.NEW && this.lF) {
            this.bkk();
         }

         if (var1 instanceof fY && this.bkq() == awt.a.BSL && this.lF) {
            this.bkl();
         }
      }

      super.onEvent(var1);
   }

   private awq bkj() {
      if (this.ckB == null) {
         this.ckB = new awq();
      }

      return this.ckB;
   }

   private void bkk() {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      boolean var3 = true;
      if (this.lC == null) {
         this.lC = db.jm.a(var1, var2, new awu(this));
      }

      if (this.lC.getWidth() != var1 || this.lC.getHeight() != var2) {
         this.lC.as(var1, var2);
         var3 = false;
      }

      db.minecraft.Vv().dL(true);
      db.iW.aes();
      db.iW.aej();
      db.iW.adZ();
      db.iW.adT();
      db.iW.i(516, 0.0F);
      db.iW.o(770, 771, 770, 771);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (var3) {
         this.ckr.enable();
         GL20.glUniform2f(this.ckr.dq("resolution"), var1, var2);
         GL20.glUniform1i(this.ckr.dq("framebufferTexture"), 0);
         GL20.glUniform1f(this.ckr.dq("blur"), this.blurS.floatValue());
         db.iW.cw(this.lC.cd(0).getId());
         this.VE.RH();
         this.ckr.disable();
      }

      db.iW.b(true, true, true, true);
      GL30.glBindFramebuffer(36008, db.minecraft.Vv().getId());
      GL30.glBindFramebuffer(36009, this.lC.getId());
      GL30.glBlitFramebuffer(0, 0, var1, var2, 0, 0, var1, var2, 16384, 9728);
      GL30.glBindFramebuffer(36160, db.minecraft.Vv().getId());
      db.iW.aet();
      db.iW.i(516, 0.1F);
      db.iW.aei();
      db.iW.o(770, 771, 1, 0);
   }

   private void bkl() {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      boolean var3 = true;
      int var4 = db.minecraft.getGameSettings().ahf();
      if (this.ckD != var4) {
         this.ckD = var4;
         var3 = false;
      }

      if (!this.cku) {
         this.bkm();
         this.cku = true;
      }

      if (this.ckt == null) {
         this.ckt = db.jm.a(var1, var2, Nc.c.MC_DEPTH);
      }

      if (this.ckt.getWidth() != var1 || this.ckt.getHeight() != var2) {
         this.ckt.as(var1, var2);
         var3 = false;
      }

      if (var3) {
         GL30.glBindFramebuffer(36008, db.minecraft.Vv().getId());
         GL30.glBindFramebuffer(36009, this.ckt.getId());
         db.iW.clear(16640);
         GL30.glBlitFramebuffer(0, 0, var1, var2, 0, 0, var1, var2, 16640, 9728);
         GL30.glBindFramebuffer(36160, db.minecraft.Vv().getId());
         db.iW.clear(16384);
      }

      ((Buffer)this.ckv).clear();
      ((Buffer)this.ckw).clear();
      ((Buffer)this.ckx).clear();
      ((Buffer)this.cky).clear();
      ((Buffer)this.ckw.put(this.ckz)).rewind();
      ((Buffer)this.cky.put(this.ckA)).rewind();
      ((Buffer)this.ckz).clear();
      ((Buffer)this.ckA).clear();
      ((Buffer)net.badlion.clientcommon.util.aF.getMatrix(5889).get(this.ckz)).rewind();
      ((Buffer)net.badlion.clientcommon.util.aF.getMatrix(5888).get(this.ckA)).rewind();
      Matrix4f var5 = net.badlion.clientcommon.util.bi.e(this.ckz).invert();
      Matrix4f var6 = net.badlion.clientcommon.util.bi.e(this.ckA).invert();
      ((Buffer)var5.get(this.ckv)).rewind();
      ((Buffer)var6.get(this.ckx)).rewind();
      ((Buffer)this.ckz).rewind();
      ((Buffer)this.ckA).rewind();
      db.iW.aes();
      db.iW.aej();
      db.iW.adZ();
      db.iW.adT();
      db.iW.i(516, 0.0F);
      db.iW.adX();
      db.iW.dM(false);
      if (var3) {
         this.cks.enable();
         db.iW.cw(this.ckt.cd(0).getId());
         db.iW.dh(33985);
         db.iW.cw(this.ckt.cd(1).getId());
         db.iW.dh(33984);
         GL20.glUniform1i(this.cks.dq("gcolor"), 0);
         GL20.glUniform1i(this.cks.dq("depthtex0"), 1);
         GL20.glUniform2f(this.cks.dq("resolution"), var1, var2);
         db.jh.glUniformMatrix4(this.cks.dq("gbufferProjectionInverse"), false, this.ckv);
         db.jh.glUniformMatrix4(this.cks.dq("gbufferPreviousProjection"), false, this.ckw);
         db.jh.glUniformMatrix4(this.cks.dq("gbufferModelViewInverse"), false, this.ckx);
         db.jh.glUniformMatrix4(this.cks.dq("gbufferPreviousModelView"), false, this.cky);
         GL20.glUniform1f(this.cks.dq("strength"), this.blurS.floatValue());
         this.VE.RH();
         this.cks.disable();
      }

      db.iW.dh(33985);
      net.badlion.clientcommon.util.aF.bindLightmap();
      db.iW.dh(33984);
      db.iW.aei();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.aet();
   }

   private void bkm() {
      this.ckv = BufferUtils.createFloatBuffer(16);
      this.ckw = BufferUtils.createFloatBuffer(16);
      this.ckx = BufferUtils.createFloatBuffer(16);
      this.cky = BufferUtils.createFloatBuffer(16);
      this.ckz = BufferUtils.createFloatBuffer(16);
      this.ckA = BufferUtils.createFloatBuffer(16);
   }

   private void bkn() {
      this.ckv = null;
      this.ckw = null;
      this.ckx = null;
      this.cky = null;
      this.ckz = null;
      this.ckA = null;
   }

   private void bko() {
      this.lC = null;
      this.ckt = null;
   }

   public MutableBoolean bkp() {
      return this.oldBlur;
   }

   public awt.a bkq() {
      if (WF.aif() && !this.blurType.shaderCompatible) {
         this.a(awt.a.NEW);
      }

      return this.blurType;
   }

   public void a(awt.a var1) {
      this.blurType = var1;
   }

   public boolean bkr() {
      return this.bkq() == awt.a.LEGACY || this.bkq() == awt.a.OLD;
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (var1 && !db.minecraft.Vv().isEnabled()) {
         db.getInstance()
            .fI()
            .a(new qk(LC.b("Shader Mod"), LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work."), LC.b("Ok"), null, null), true);
         super.setEnabled(false);
      }

      this.gk(true);
   }

   public void bdS() {
      anB = -1.0F;
      anA = -1.0F;
      anz = -1.0F;
   }

   public void bdQ() {
      if (this.isEnabled() && this.oldBlur.isTrue()) {
         this.bdR();
      }
   }

   private void bdR() {
      net.badlion.clientcommon.util.E.bdQ();
      this.gk(true);
   }

   public void gk(boolean var1) {
      float var2 = this.blurS.floatValue();
      boolean var3 = this.bkq() == awt.a.LEGACY;
      if (var2 >= 1.0F) {
         var2 -= 0.01F;
      }

      float var4 = var3 ? var2 : 1.0F - var2;
      float var5 = var3 ? 1.0F : 0.0F;
      float var6 = this.isEnabled() ? 1.0F : 0.0F;
      if (var1 || anz != var4 || anA != var5 || anB != var6) {
         if (net.badlion.clientcommon.util.E.a(caM, "Phosphor", var4, var5, var6)) {
            anz = var4;
            anA = var5;
            anB = var6;
            LOGGER.info("[MotionBlur] Uniforms updated to : " + var4 + " " + var5 + " " + var6);
         }

         net.badlion.clientcommon.util.E.a(caM, "Enabled", this.bkr() && this.isEnabled() ? 1.0F : 0.0F);
      }
   }

   static {
      if (db.getInstance().fr().is1_21_6AndUp()) {
         caM = "minecraft:blc_blur_v2.0-1.21.6/0";
      } else if (db.getInstance().fr().is1_21_5AndUp()) {
         caM = "minecraft:blc_blur_v2.0-new/0";
      } else if (db.getInstance().fr().is1_21_2AndUp()) {
         caM = "program/blc_motionblur-new";
      } else {
         caM = "blc_motionblur";
      }
   }

   private static enum a {
      LEGACY(LC.cW("BLC 2.0 Blur"), false, false),
      OLD(LC.cW("BLC 3.0 Blur"), false, false),
      NEW(LC.cW("Badlion Blur"), false, true),
      BSL(LC.cW("BSL Blur"), true, true),
      ACCUMULATION(LC.cW("Accumulation Blur"), true, true);

      private final String fancyName;
      private final boolean shaderCompatible;
      private final boolean modernGL;

      private a(String var3, boolean var4, boolean var5) {
         this.fancyName = var3;
         this.shaderCompatible = var4;
         this.modernGL = var5;
      }

      @Override
      public String toString() {
         return LC.translate(this.fancyName);
      }
   }
}
