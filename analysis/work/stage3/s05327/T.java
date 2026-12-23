package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Nd;
import net.badlion.a.OP;
import net.badlion.a.OQ;
import net.badlion.a.WF;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.ayT;
import net.badlion.a.fT;
import net.badlion.a.fZ;
import net.badlion.a.qk;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class T extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(T.class);
   public static final String caM;
   @aBP
   private float saturation = 1.0F;
   private static float caN;
   @aBP
   private final MutableBoolean grayScale = new MutableBoolean(false);
   @aBP
   private final MutableBoolean oldColorSaturation = new MutableBoolean(false);
   private transient OP Vx;
   private transient int alI;
   private transient int resolution;
   private transient int caO;
   private transient int caP;
   private transient boolean lF = true;
   private transient Nd lC;
   private transient OQ VE;

   public T() {
      super(LC.cW("Color Saturation"), LC.cW("Change the saturation of your game"), false, Yv.VISUAL);
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cou);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER_LAST);
      if (net.badlion.a.db.iW.aeC()) {
         this.Vx = new OP("blc/shaders/a/cs.glsl", "blc/shaders/a/csf.glsl");
         if (this.Vx.getProgram() == -1) {
            this.lF = false;
         } else {
            this.VE = new OQ();
            this.SJ();
            int var1 = net.badlion.a.db.minecraft.UH();
            int var2 = net.badlion.a.db.minecraft.UI();
            this.lC = net.badlion.a.db.jm.ax(var1, var2);
            GL30.glBindFramebuffer(36160, net.badlion.a.db.minecraft.VY());
         }
      } else {
         this.lF = false;
         this.oldColorSaturation.setValue(this.isEnabled());
      }

      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      if (this.lF) {
         var4.a(new Zh(LC.b("Old Color Saturation"), LC.b("Use new for better FPS!"), this.oldColorSaturation, new U(this)));
      }

      if (!this.oldColorSaturation.isTrue()) {
         var4.a(new Zh(LC.b("Gray Scale"), this.grayScale));
      }

      var4.a(new Zl(LC.b("Saturation"), new V(this), this.saturation, -1.0F, 5.0F, 0.02F));
      if (WF.aic()) {
         var4.fh(LC.b("Fast Render option must be disabled for this feature to work."));
      }

      return var3.r(this);
   }

   @Override
   public void reset() {
      this.saturation = 1.0F;
      this.grayScale.setValue(false);
      if (this.lF) {
         this.oldColorSaturation.setValue(false);
      }

      super.reset();
   }

   private void SJ() {
      this.alI = GL20.glGetUniformLocation(this.Vx.getProgram(), "image");
      this.resolution = GL20.glGetUniformLocation(this.Vx.getProgram(), "resolution");
      this.caO = GL20.glGetUniformLocation(this.Vx.getProgram(), "saturation");
      this.caP = GL20.glGetUniformLocation(this.Vx.getProgram(), "grayScale");
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT && this.oldColorSaturation.isTrue() && net.badlion.clientcommon.util.E.isRunning()) {
         this.gk(false);
      }

      if (var1 instanceof fZ && this.oldColorSaturation.isFalse() && net.badlion.a.db.minecraft.Vv().isEnabled() && this.lF) {
         this.render();
      }

      super.onEvent(var1);
   }

   public void render() {
      int var1 = net.badlion.a.db.minecraft.UH();
      int var2 = net.badlion.a.db.minecraft.UI();
      if (this.lC.getWidth() != var1 || this.lC.getHeight() != var2) {
         net.badlion.a.db.jm.c(this.lC);
         net.badlion.a.db.iW.df(this.lC.cd(0).getId());
         this.lC = net.badlion.a.db.jm.ax(var1, var2);
      }

      GL30.glBindFramebuffer(36008, net.badlion.a.db.minecraft.Vv().getId());
      GL30.glBindFramebuffer(36009, this.lC.getId());
      GL11.glClear(16640);
      GL30.glBlitFramebuffer(0, 0, var1, var2, 0, 0, var1, var2, 16384, 9728);
      GL30.glBindFramebuffer(36160, net.badlion.a.db.minecraft.Vv().getId());
      this.Vx.enable();
      GL20.glUniform1i(this.alI, 0);
      GL20.glUniform2f(this.resolution, net.badlion.a.db.minecraft.UH(), net.badlion.a.db.minecraft.UI());
      GL20.glUniform1f(this.caO, this.saturation);
      GL20.glUniform1i(this.caP, this.grayScale.getValue() ? 1 : 0);
      net.badlion.a.db.iW.aes();
      net.badlion.a.db.iW.aej();
      net.badlion.a.db.iW.adZ();
      net.badlion.a.db.iW.adT();
      net.badlion.a.db.iW.cw(this.lC.cd(0).getId());
      this.VE.RH();
      net.badlion.a.db.iW.aei();
      net.badlion.a.db.iW.aet();
      this.Vx.disable();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (!this.lF) {
         this.oldColorSaturation.setValue(var1);
      }

      if (var1 && !net.badlion.a.db.minecraft.Vv().isEnabled()) {
         net.badlion.a.db.getInstance()
            .fI()
            .a(new qk(LC.b("Shader Mod"), LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work."), LC.b("Ok"), null, null), true);
         super.setEnabled(false);
      }

      this.gk(true);
   }

   public void bdQ() {
      if (this.isEnabled() && this.oldColorSaturation.isTrue()) {
         this.bdR();
      }
   }

   private void bdR() {
      net.badlion.clientcommon.util.E.bdQ();
      this.gk(true);
   }

   public void gk(boolean var1) {
      if (var1 || caN != this.saturation) {
         float var2 = this.isEnabled() && this.oldColorSaturation.isTrue() ? this.saturation : 1.0F;
         if (net.badlion.clientcommon.util.E.a(caM, "Saturation", var2)) {
            caN = var2;
            LOGGER.info("[GameSaturation] Uniforms updated to : " + var2);
         }

         net.badlion.clientcommon.util.E.a(caM, "Enabled", this.oldColorSaturation.isTrue() && this.isEnabled() ? 1.0F : 0.0F);
      }
   }

   public void bdS() {
      caN = -1.0F;
   }

   public MutableBoolean bdT() {
      return this.oldColorSaturation;
   }

   static {
      if (net.badlion.a.db.getInstance().fr().is1_21_6AndUp()) {
         caM = "minecraft:blc_blur_v2.0-1.21.6/3";
      } else if (net.badlion.a.db.getInstance().fr().is1_21_2AndUp()) {
         caM = "program/blc_saturation-new";
      } else {
         caM = "blc_saturation";
      }
   }
}
