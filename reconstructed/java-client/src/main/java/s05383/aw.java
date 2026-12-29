package net.badlion.clientcommon.mods.render;
import mc.*;


import java.util.Arrays;
import java.util.Map;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(
   bpW = "3.6"
)
public class aw extends Ys {
   static org.apache.logging.log4j.Logger access$000() {
      return LOGGER;
   }

   static void a(Clip var0) {
      cbs = var0;
   }

   static Clip beq() {
      return cbs;
   }

   static boolean a(aw var0, boolean var1) {
      var0.cbt = var1;
      return var1;
   }

   static MutableDouble a(aw var0) {
      return var0.intensity;
   }

   static void b(float var0, FloatControl var1) {
      a(var0, var1);
   }

   static MutableDouble b(aw var0) {
      return var0.volume;
   }

   private static final Logger LOGGER = LogManager.getLogger(aw.class);
   public static final WJ cbr = net.badlion.a.db.jd.dY("minecraft:blc/damagetint/vignette.png");
   @Deprecated
   private static Clip cbs = null;
   @aBP
   private final MutableDouble intensity = new MutableDouble(1.0);
   @aBP
   private final MutableDouble threshold = new MutableDouble(30.0);
   @aBP
   private final MutableBoolean heartbeat = new MutableBoolean(false);
   @aBP
   private final MutableDouble volume = new MutableDouble(0.8F);
   private transient boolean cbt;

   public aw() {
      super(LC.cW("Damage Tint"), LC.cW("Tints your screen red when you are low on health"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(96, 96);
      this.names.addAll(Arrays.asList("Low HP Tint", "Health"));
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME_PRE);
      super.init();
   }

   @Override
   public void reset() {
      this.intensity.setValue(1.0);
      this.threshold.setValue(30.0);
      this.heartbeat.setValue(false);
      this.volume.setValue(2.0);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zl(LC.b("Health Threshold %"), this.threshold, 1.0F, 100.0F, 1.0F),
            new Zl(LC.b("Intensity"), LC.b("Intensity of the vignette"), new az(this), this.intensity.floatValue(), 0.6F, 1.0F, 0.1F)
         );
      var3.a(YJ.SOUND).a(new Zh(LC.b("Heartbeat"), this.heartbeat), new Zl(LC.b("Volume"), new aA(this), this.volume.floatValue(), 0.0F, 1.0F, 0.1F));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      UP var2 = net.badlion.a.db.minecraft.UP();
      if (var2 != null && (!var2.YN() || this.cbt) && !var2.isDead() && !var2.YO()) {
         float var3 = var2.Xs();
         float var4 = this.threshold.floatValue() / 100.0F * var2.YB();
         if (var3 <= var4 || this.cbt) {
            double var5 = net.badlion.clientcommon.util.cb.bCX();
            double var7 = net.badlion.clientcommon.util.cb.bCV();
            net.badlion.a.db.iW.adX();
            net.badlion.a.db.iW.dM(false);
            net.badlion.a.db.iW.adZ();
            net.badlion.a.db.iW.n(0, 769, 1, 0);
            net.badlion.a.db.minecraft.UM().q(cbr);
            net.badlion.a.db.iW.color(0.1F, this.intensity.floatValue(), this.intensity.floatValue(), 1.0F);
            Wf var9 = net.badlion.a.db.ja;
            var9.a(7, Wf.a.POSITION_TEX);
            var9.A(0.0, var5, -90.0).b(0.0, 1.0).endVertex();
            var9.A(var7, var5, -90.0).b(1.0, 1.0).endVertex();
            var9.A(var7, 0.0, -90.0).b(1.0, 0.0).endVertex();
            var9.A(0.0, 0.0, -90.0).b(0.0, 0.0).endVertex();
            var9.RH();
            net.badlion.a.db.iW.dM(true);
            net.badlion.a.db.iW.adY();
            net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            net.badlion.a.db.iW.n(770, 771, 1, 0);
            if (this.heartbeat.booleanValue() && cbs != null && !cbs.isActive()) {
               FloatControl var10 = (FloatControl)cbs.getControl(Type.MASTER_GAIN);
               a(this.volume.floatValue(), var10);
               cbs.setFramePosition(0);
               cbs.start();
            }
         }
      }
   }

   static void ber() {
      bep();
   }

   private static void bep() {
      cbs.stop();
      cbs.setFramePosition(0);
   }

   private static void a(float var0, FloatControl var1) {
      float var2 = var0 <= 0.0F ? var1.getMinimum() : Math.max(var1.getMinimum(), -20.0F);
      float var3 = var1.getMaximum();
      float var4 = (float)(var2 + (var3 - var2) * Math.log10(1.0F + 9.0F * var0) / XG.aPx);
      var4 = XG.v(var4, var2, var3);
      var1.setValue(var4);
   }

   static {
      net.badlion.a.db.jp.l(new ax());
   }
}
