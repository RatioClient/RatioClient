package net.badlion.a;
import mc.*;

import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.joml.Vector3f;

@aBN
public class abL extends Ys {
   private final MutableBoolean transparentPixels = new MutableBoolean(true);
   private final MutableBoolean showOthers = new MutableBoolean(true);
   private final MutableFloat renderDistance = new MutableFloat(4.0F);
   private final MutableBoolean showHead = new MutableBoolean(true);
   private final MutableBoolean showBody = new MutableBoolean(true);
   private final MutableBoolean showLeftArm = new MutableBoolean(true);
   private final MutableBoolean showRightArm = new MutableBoolean(true);
   private final MutableBoolean showLeftLeg = new MutableBoolean(true);
   private final MutableBoolean showRightLeg = new MutableBoolean(true);
   private final MutableBoolean fancyCompiling = new MutableBoolean(false);

   public abL() {
      super(LC.cW("3D Skins"), LC.cW("Compiles second skin layers to 3D models."), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(200, 200);
      this.forceAddMod = true;
      this.addModCredits(new Yu(LC.cW("Original concept by tr7zw")).a(Yu.a.GITHUB, "https://github.com/tr7zw"));
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Transparent Pixels"), LC.b("If transparent pixels of the overlay layer should be modeled as well"), this.transparentPixels),
            new Zh(LC.b("Show Others"), LC.b("If the 3D overlay should be rendered for other players"), this.showOthers),
            new Zh(
               LC.b("Fancy Compiling"),
               LC.b("Fast compiling only builds essential parts, while fancy replaces the entire skin overlay at the cost of reducing performance. "),
               this.fancyCompiling,
               new abM(this)
            ),
            new Zl(LC.b("Render Distance"), LC.b("Distance in chunks 3D overlays should be rendered from"), this.renderDistance, 0.5F, 16.0F, 0.1F)
         );
      var3.fg(LC.b("Parts"))
         .a(
            new Zh(LC.b("Head"), this.showHead),
            new Zh(LC.b("Body"), this.showBody),
            new Zh(LC.b("Left Arm"), this.showLeftArm),
            new Zh(LC.b("Right Arm"), this.showRightArm),
            new Zh(LC.b("Left Leg"), this.showLeftLeg),
            new Zh(LC.b("Right Leg"), this.showRightLeg)
         );
      return var3.r(this);
   }

   @Override
   public void reset() {
      this.transparentPixels.setValue(true);
      this.showOthers.setValue(true);
      this.renderDistance.setValue(4.0F);
      this.showHead.setValue(true);
      this.showBody.setValue(true);
      this.showLeftArm.setValue(true);
      this.showRightArm.setValue(true);
      this.showLeftLeg.setValue(true);
      this.showRightLeg.setValue(true);
      this.fancyCompiling.setValue(false);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      aAv var2 = db.getInstance().fc();
      if (var1.getEventType() == net.badlion.clientcommon.event.a.WORLD_SWITCH && ((fo)var1).kw() == db.minecraft.UP()) {
         var2.invalidateAll();
      }
   }

   @Override
   public String getForceReason() {
      return LC.b("This mod is not compatible with Shaders!");
   }

   public aAz asb() {
      return this.fancyCompiling.booleanValue() ? aAz.FANCY : aAz.FAST;
   }

   public boolean f(UP var1) {
      UP var2 = db.minecraft.UP();
      float var3 = this.renderDistance.floatValue() * 16.0F;
      Vector3f var4 = net.badlion.clientcommon.util.bi.N((float)var2.lO(), (float)var2.lP(), (float)var2.lQ());
      Vector3f var5 = net.badlion.clientcommon.util.bi.N((float)var1.lO(), (float)var1.lP(), (float)var1.lQ());
      return var4.distanceSquared(var5) <= var3 * var3;
   }

   public static boolean b(Wa.a var0) {
      abL var1 = db.getInstance().getActiveModProfile().getSkinsMod();
      switch (var0) {
         case BIPED_HEADWEAR:
            return var1.showHead.booleanValue();
         case PLAYER_BODY_WEAR:
            return var1.showBody.booleanValue();
         case PLAYER_LEFT_ARMWEAR:
            return var1.showLeftArm.booleanValue();
         case PLAYER_RIGHT_ARMWEAR:
            return var1.showRightArm.booleanValue();
         case PLAYER_LEFT_LEGWEAR:
            return var1.showLeftLeg.booleanValue();
         case PLAYER_RIGHT_LEGWEAR:
            return var1.showRightLeg.booleanValue();
         default:
            return false;
      }
   }

   public static boolean g(UP var0) {
      abL var1 = db.getInstance().getActiveModProfile().getSkinsMod();
      if (!var1.isEnabled()) {
         return false;
      } else {
         Pa var2 = db.jA;
         boolean var3 = var2 != null && var2.ei();
         boolean var4 = db.iV.isPresent() && db.iV.get().Wa();
         return !var3
            && !var4
            && !var0.zM()
            && (var1.showOthers.booleanValue() || var0.equals(db.minecraft.UP()))
            && var1.f(var0)
            && db.getInstance().fa().G(var0.WI()) == null;
      }
   }

   public static boolean asc() {
      abL var0 = db.getInstance().getActiveModProfile().getSkinsMod();
      return var0.isEnabled() && var0.asb() == aAz.FANCY;
   }
}
