package net.badlion.clientcommon.mods.render;
import mc.*;

import java.nio.FloatBuffer;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.abq;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;

public class aX extends Ys {
   private static final net.badlion.clientcommon.util.U cbR = new net.badlion.clientcommon.util.U(0, 0, 0, 0);
   @aBP
   protected aCN damageColor = new aCN(beT());

   public aX() {
      super(LC.cW("Hit Color"), LC.cW("Change damage color for entities"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(81, 48);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917160-Hit-Color-Mod");
      this.names.add("Damage Color");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zj(LC.b("Damage Animation Color"), this.damageColor).aoK());
      this.damageColor.init();
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.damageColor.awq();
      }

      super.onEvent(var1);
   }

   @Override
   public void reset() {
      this.damageColor.setColor(beT());
      this.damageColor.d(aCN.a.STATIC);
      super.reset();
   }

   public net.badlion.clientcommon.util.U beS() {
      abq var1 = net.badlion.a.db.getInstance().getActiveModProfile().getPackTweaks();
      if (var1.arw()) {
         return cbR;
      } else if (this.isEnabled()) {
         return this.damageColor.Ay();
      } else {
         int var2 = beT();
         return new net.badlion.clientcommon.util.U(
            net.badlion.clientcommon.util.W.getRed(var2),
            net.badlion.clientcommon.util.W.getGreen(var2),
            net.badlion.clientcommon.util.W.getBlue(var2),
            net.badlion.clientcommon.util.W.getAlpha(var2)
         );
      }
   }

   private static int beT() {
      aBS var0 = net.badlion.a.db.getInstance().fr();
      Yl var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile();
      return var0 != aBS.v1_7 && (var0 != aBS.v1_8 || var1 == null || !var1.getAnimations().isEnabled()) ? 1308557312 : 1727987712;
   }

   @aBP
   public static void loadColor(FloatBuffer var0) {
      net.badlion.clientcommon.util.U var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
      var0.put(var1.getRed() / 255.0F);
      var0.put(var1.getGreen() / 255.0F);
      var0.put(var1.getBlue() / 255.0F);
      var0.put(var1.getAlpha() / 255.0F);
   }

   @aBP
   public static void loadToOpenGL() {
      net.badlion.clientcommon.util.U var0 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
      net.badlion.a.db.iW.color(var0.getRed() / 255.0F, var0.getGreen() / 255.0F, var0.getBlue() / 255.0F, var0.getAlpha() / 255.0F);
   }
}
