package net.badlion.clientcommon.mods.render;
import mc.*;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WG;
import net.badlion.a.WJ;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class aL extends Ys {
   private static WG cbz;
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final gm toggleKeybinding = new gm();
   @aBP
   @aBX(
      bpW = "3.13"
   )
   private final MutableDouble brightness = new MutableDouble(100.0);
   @aBP
   private boolean toggled;
   private transient WJ cbA;

   public aL() {
      super(LC.cW("Fullbright"), LC.cW("Make game brighter by raising gamma value"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(71, 81);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931780-Fullbright-Mod");
      this.names.add("Light");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      if (cbz == null) {
         cbz = net.badlion.a.db.minecraft.UM().aS(16, 16);
      }

      this.bex();
      this.cbA = net.badlion.a.db.minecraft.UM().a("fullbrightLightMap", cbz);
      this.offsetX = 1;
      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zp(LC.b("Toggle Key"), this.toggleKeybinding),
            new Zl(LC.b("Brightness"), new aM(this), this.brightness.floatValue(), 50.0F, 100.0F, 1.0F).ff("brightness")
         );
      return var3.r(this);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Fullbright"), LC.b("Toggle"), this.toggleKeybinding, new aN(this)));
   }

   @Override
   public void reset() {
      this.toggleKeybinding.reset();
      this.brightness.setValue(100.0);
      super.reset();
      this.toggled = this.isEnabled();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.toggled = var1;
   }

   @aBP
   public WJ getFullbrightLightmapTexture() {
      return this.cbA;
   }

   @aBP
   public boolean useFullbright() {
      return this.isEnabled() && this.toggled;
   }

   private void bex() {
      double var1 = this.brightness.doubleValue() / 100.0;
      Color var3 = Color.WHITE;
      var3 = new Color(
         Math.max((int)(var3.getRed() * var1), 0), Math.max((int)(var3.getGreen() * var1), 0), Math.max((int)(var3.getBlue() * var1), 0), var3.getAlpha()
      );
      BufferedImage var4 = new BufferedImage(16, 16, 1);
      Graphics2D var5 = var4.createGraphics();
      var5.setColor(Color.WHITE);
      var5.fillRect(0, 0, 16, 16);
      GradientPaint var6 = new GradientPaint(0.0F, 0.0F, var3, 16.0F, 16.0F, Color.WHITE);
      var5.setPaint(var6);
      var5.fillRect(0, 0, 13, 15);
      var5.setPaint(Color.WHITE);
      var5.fillRect(11, 12, 5, 5);
      int[] var7 = cbz.aio();
      System.arraycopy(net.badlion.clientcommon.hooks.o.getPixelData(var4), 0, var7, 0, 256);
      cbz.aip();
   }
}
