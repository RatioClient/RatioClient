package net.badlion.clientcommon.mods.render.mousestrokes;
import mc.*;


import java.util.ArrayList;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.mods.render.aY;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.dq;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBX(
   bpW = "3.6"
)
public class MouseStrokes extends aO<net.badlion.clientcommon.mods.render.mousestrokes.a> {
   static net.badlion.a.f a(MouseStrokes var0) {
      return var0.box;
   }

   static net.badlion.a.f a(MouseStrokes var0, net.badlion.a.f var1) {
      var0.ckM = var1;
      return var1;
   }

   static net.badlion.a.f b(MouseStrokes var0, net.badlion.a.f var1) {
      var0.box = var1;
      return var1;
   }

   static net.badlion.a.f b(MouseStrokes var0) {
      return var0.box;
   }

   static MouseStrokes.DotType a(MouseStrokes var0, MouseStrokes.DotType var1) {
      var0.dotType = var1;
      return var1;
   }

   static dO c(MouseStrokes var0) {
      return var0.graphicModeSettings;
   }

   @aBP
   private final MutableDouble sensitivity = new MutableDouble(7.0);
   @aBP
   private final aCN color = new aCN(-1);
   @aBP
   private final MutableDouble scale = new MutableDouble(4.0);
   @aBP
   private final MutableBoolean cps = new MutableBoolean(false);
   @aBP
   private final aCN cpsClickColor = new aCN(-2130706433);
   @aBP
   private final MutableBoolean middleDot = new MutableBoolean(true);
   @aBP
   private final aCN middleDotColor = new aCN(-65536);
   @aBP
   private dO graphicModeSettings = new dO();
   @aBP
   private MouseStrokes.DotType dotType = MouseStrokes.DotType.DOT;
   private transient net.badlion.a.f ckM = null;
   private final transient cx<MutableBoolean> Pk = new c(this);

   public MouseStrokes() {
      super(LC.cW("Mouse Strokes"), LC.cW("Display your mouse movement on screen"), false, Yv.PVP);
      this.iconDimension = new aU(128, 128);
   }

   @Override
   public void init() {
      if (this.childMods.isEmpty()) {
         this.addChild(new net.badlion.clientcommon.mods.render.mousestrokes.a(MouseStrokes.Type.TRACKER));
         this.addChild(new net.badlion.clientcommon.mods.render.mousestrokes.a(MouseStrokes.Type.LMB));
         this.addChild(new net.badlion.clientcommon.mods.render.mousestrokes.a(MouseStrokes.Type.RMB));
      }

      this.childMods.stream().filter(var0 -> var0.mz() == null).findAny().ifPresent(var1 -> {
         this.box = null;
         Yl var2 = db.getInstance().getWrapper().getActiveModProfile();
         net.badlion.a.f var3 = var2.getBoxForName(this.getName());
         var2.removeBox(var3);
         this.box = this.createDefaultBox();
         if (this.box != null) {
            this.box.setIdentifier(this.getName());
         }
      });
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
   }

   @Override
   public void reset() {
      this.dotType = MouseStrokes.DotType.DOT;
      this.sensitivity.setValue(7.0);
      this.color.setColor(-1);
      this.color.d(aCN.a.STATIC);
      this.scale.setValue(4.0);
      this.cps.setValue(false);
      this.cpsClickColor.setColor(-2130706433);
      this.cpsClickColor.d(aCN.a.STATIC);
      this.middleDot.setValue(true);
      this.middleDotColor.setColor(-65536);
      this.middleDotColor.d(aCN.a.STATIC);
      this.graphicModeSettings = db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
      super.reset();
   }

   @Override
   public h createDefaultBox() {
      ArrayList var1 = new ArrayList();
      float var2 = this.cps.booleanValue() ? 120.0F : 90.0F;
      i var3 = new i(0.0F, 0.0F, 1.0F, 90.0F / var2);
      bF var4 = this.childMods.get(0);
      var3.setIdentifier(var4.getBoxId());
      var4.g(var3);
      var1.add(var3);
      var4.a(aY.LEFT);
      var4.a(dq.TOP);
      if (this.cps.booleanValue()) {
         i var5 = new i(0.0F, 91.0F / var2, 0.495F, 29.0F / var2);
         bF var6 = this.childMods.get(1);
         var5.setIdentifier(var6.getBoxId());
         var6.g(var5);
         var1.add(var5);
         var6.a(aY.LEFT);
         var6.a(dq.TOP);
         i var7 = new i(0.505F, 91.0F / var2, 0.495F, 29.0F / var2);
         bF var8 = this.childMods.get(2);
         var7.setIdentifier(var8.getBoxId());
         var8.g(var7);
         var1.add(var7);
         var8.a(aY.LEFT);
         var8.a(dq.TOP);
      }

      l var9 = l.TOP_RIGHT;
      float var10 = 0.8430913F;
      float var11 = 0.0055555557F;
      if (this.ckM != null) {
         var9 = this.ckM.getQuadrant();
         var10 = this.ckM.getXPercentage();
         var11 = this.ckM.getYPercentage();
         this.ckM = null;
      }

      h var12 = new h(var1, var9, var10, var11, 130.0F, (int)var2, 1920, 1080);
      var12.setIdentifier(this.getBoxId());
      var12.setEditable(false);
      return var12;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Mouse Buttons"), this.cps, this.Pk),
            new Zh(LC.b("Draw Middle Dot"), this.middleDot),
            db.eX() ? null : new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jp()),
            db.eX() ? null : new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG()),
            db.eX() ? null : new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new e(this)),
            new Ze<>(LC.b("Dot Type"), this.dotType, MouseStrokes.DotType.values(), new f(this)),
            new Zl(LC.b("Sensitivity"), this.sensitivity, 1.0F, 30.0F, 0.1F),
            new Zl(LC.b("Scale"), this.scale, 1.0F, 8.0F, 0.1F),
            new Zl(LC.b("Border Width"), new d(this), this.graphicModeSettings.jt(), 1.0F, 10.0F, 1.0F),
            new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo(), var1x -> {
               for (net.badlion.clientcommon.mods.render.mousestrokes.a var3x : this.childMods) {
                  var3x.getGraphicModeSettings().jo().setValue(var1x.booleanValue());
               }
            })
         );
      var3.a(YJ.COLOR)
         .a(
            new Zs(LC.b("Background"), this.graphicModeSettings.jg()).aoL(),
            new Zs(LC.b("Border"), this.graphicModeSettings.jh()).aoL(),
            new Zj(LC.b("Dot"), this.color),
            new Zj(LC.b("Middle Dot"), this.middleDotColor),
            new Zj(LC.b("Text"), this.graphicModeSettings.ji()),
            new Zj(LC.b("Mouse Button Click"), this.cpsClickColor)
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.color.awq();
         this.cpsClickColor.awq();
         this.middleDotColor.awq();
      }

      super.onEvent(var1);
   }

   public MouseStrokes.DotType bku() {
      return this.dotType;
   }

   protected MutableDouble bkv() {
      return this.sensitivity;
   }

   protected aCN bkw() {
      return this.color;
   }

   protected float getScale() {
      return this.scale.floatValue();
   }

   protected boolean bkx() {
      return this.cps.booleanValue();
   }

   protected aCN bky() {
      return this.cpsClickColor;
   }

   protected boolean bkz() {
      return this.middleDot.booleanValue();
   }

   protected aCN bkA() {
      return this.middleDotColor;
   }

   protected dO getGraphicModeSettings() {
      return this.graphicModeSettings;
   }

   @aBP
   public static enum DotType {
      DOT(LC.cW("Dot")),
      SNAKE(LC.cW("Snake"));

      String niceName;

      private DotType(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }

   @aBP
   public static enum Type {
      TRACKER,
      LMB,
      RMB;
   }
}
