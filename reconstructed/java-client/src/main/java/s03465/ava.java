package net.badlion.a;
import java.util.LinkedList;
import mc.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.keystrokes.animations.KeystrokesAnimationConfig;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class ava extends net.badlion.clientcommon.mods.render.aO<net.badlion.a.avo> {
   static LinkedList a(ava var0) {
      return var0.childMods;
   }

   static boolean b(ava var0) {
      return var0.cis;
   }

   static LinkedList c(ava var0) {
      return var0.childMods;
   }

   static ava.a a(ava var0, ava.a var1) {
      var0.selectedCPSMode = var1;
      return var1;
   }

   static LinkedList<avo> d(ava var0) {
      return var0.childMods;
   }

   static ava.b a(ava var0, ava.b var1) {
      var0.selectedDirectionIndicator = var1;
      return var1;
   }

   @aBP
   public int childCounter;
   @aBP
   private aCN keystrokeBackgroundColor = new aCN(Integer.MIN_VALUE);
   @aBP
   private aCN keystrokeColorClicked = new aCN(1728053247);
   @aBP
   private aCN fontColor = new aCN(-1);
   @aBP
   private aCN fontColorClicked = new aCN(-12084809);
   @aBP
   private final aCN outlineColor = new aCN(-14737633, false);
   @aBP
   private final MutableDouble fadeTime = new MutableDouble(100.0);
   @aBP
   private final MutableDouble spacebarThickness = new MutableDouble(2.0);
   @aBP
   private net.badlion.a.ava.b selectedDirectionIndicator = net.badlion.a.ava.b.WASD;
   @aBP
   private net.badlion.a.ava.a selectedCPSMode = net.badlion.a.ava.a.SMALL;
   @aBP
   private boolean convertedKeycodes = false;
   @aBP
   protected dO graphicModeSettings = new dO();
   @aBP
   private KeystrokesAnimationConfig animationConfig = new KeystrokesAnimationConfig();
   private static final int cir = 20;
   private transient boolean firstLoaded = false;
   private transient boolean cis = false;
   private transient boolean cit = false;
   private final transient Map<String, MutableInt> cae;
   private transient AO<?> ciu;

   public ava() {
      super(LC.cW("Keystrokes"), LC.cW("Display your key presses on screen"), false, Yv.POPULAR, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(114, 61);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931200-KeyStrokes-Mod");
      this.names.addAll(Arrays.asList("WASD", "Keyboard"));
      this.cae = new HashMap<>();
      int var1 = this.outlineColor.brc();
      int var2 = this.graphicModeSettings.jh().brc();
      if (var1 != -14737633 && var2 == -1) {
         this.graphicModeSettings.jh().setColor(var1);
      }

      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_KEY_PRESS);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
      if (this.childMods == null || this.childMods.size() == 0) {
         this.biQ();
      }

      if (this.graphicModeSettings.js().getValue() > 1.3F) {
         this.graphicModeSettings.js().setValue(1.3F);
      }

      for (net.badlion.a.avo var2 : this.childMods) {
         if (var2.getGraphicModeSettings().js().getValue() > 1.3F) {
            var2.getGraphicModeSettings().js().setValue(1.3F);
         }
      }

      if (!this.convertedKeycodes) {
         this.bjd();
      }

      super.init();
      this.convertedKeycodes = true;
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            this.keystrokeBackgroundColor.awq();
            this.keystrokeColorClicked.awq();
            this.fontColor.awq();
            this.fontColorClicked.awq();
            this.animationConfig.color.awq();
            this.animationConfig.startColor.awq();
            this.animationConfig.centerColor.awq();
            this.animationConfig.endColor.awq();
         }

         if (var1 instanceof fq && this.firstLoaded) {
            this.lock();
            db.getInstance()
               .fJ()
               .a(
                  new aHI()
                     .lM(LC.b("Keystrokes Update!"))
                     .lN(LC.b("We have upgraded Keystrokes Mod and had to reset some of your settings for new awesome features."))
                     .a(aHH.a.WARNING)
                     .aC(10000L)
                     .byS()
               );
            this.firstLoaded = false;
         }

         if (var1 instanceof fc) {
            if (!this.cis) {
               return;
            }

            this.hn(((fc)var1).kO());
            this.gH(false);
         }

         if (var1 instanceof net.badlion.a.fa) {
            if (!this.cis) {
               return;
            }

            this.hn(((net.badlion.a.fa)var1).kM() - 100);
            this.gH(false);
         }
      }

      if (var1 instanceof fC) {
         if (this.childMods.size() >= 20) {
            if (this.ciu != null) {
               this.ciu.setLabel(LC.b("Can't add more keystrokes!"));
            }
         } else if (this.ciu != null) {
            this.ciu.setLabel(this.cis ? LC.b("Listening...") : LC.b("Add new key"));
         }
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      YQ var6 = var3.fg(LC.b("Edit Keystrokes"));
      var6.K(new FC(this, var2, this.childMods, new net.badlion.a.avb(this), new avd(this)));
      if (this.isEnabled()) {
         String var7 = LC.b("Add new key");
         var6.b(var7, this.ciu = new AO<AO<AO<?>>>(var7).bT("mod-option-button").f(new net.badlion.a.avh(this)));
      }

      var4.a(
         db.eX() ? null : new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jp(), new avk(this)),
         new Ze<>(LC.b("Global CPS Mode"), this.selectedCPSMode, net.badlion.a.ava.a.values(), new avl(this)),
         new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo()),
         new Zl(LC.b("Space Thickness"), this.spacebarThickness, 1.0F, 20.0F, 1.0F),
         new Zl(LC.b("Fade Delay"), this.fadeTime, 0.0F, 1000.0F, 1.0F),
         new Zl(LC.b("Border Width"), new net.badlion.a.avi(this), this.graphicModeSettings.jt(), 1.0F, 10.0F, 1.0F),
         new Zl(LC.b("Text Size"), new net.badlion.a.avj(this), this.graphicModeSettings.js().getValue(), 0.2F, 1.5F, 0.1F)
      );
      var5.a(
         new Zs(LC.b("Background"), this.keystrokeBackgroundColor).aoL(),
         new Zs(LC.b("Brackets Mode"), this.graphicModeSettings.jj()),
         new Zs(LC.b("Background Clicked"), this.keystrokeColorClicked).aoL(),
         new Zs(LC.b("Font"), this.fontColor),
         new Zs(LC.b("Font Clicked"), this.fontColorClicked),
         new Zs(LC.b("Border"), this.graphicModeSettings.jh()).aoL()
      );
      var3.a(YJ.ADVANCED)
         .a(
            db.eX() ? null : new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG()),
            db.eX() ? null : new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new net.badlion.a.avn(this)),
            new Zh(LC.b("Lock Keys"), this.locked, new net.badlion.a.avm(this)),
            new Ze<>(LC.b("Direction"), this.selectedDirectionIndicator, net.badlion.a.ava.b.values(), new avc(this))
         );
      var3.fg(LC.b("Animations"))
         .a(
            new Zh(LC.b("Animate"), this.animationConfig.animate),
            new Ze<>(
               LC.b("Animation Type"),
               this.animationConfig.animationType,
               net.badlion.clientcommon.mods.render.keystrokes.animations.b.values(),
               var1x -> this.animationConfig.animationType = var1x,
               net.badlion.clientcommon.mods.render.keystrokes.animations.b::getName
            ),
            new Ze<>(LC.b("Timer Type"), this.animationConfig.timerType, avI.values(), var1x -> this.animationConfig.timerType = var1x, avI::getName),
            new Ze<>(
               LC.b("Animation"),
               this.animationConfig.animation,
               net.badlion.clientcommon.mods.render.keystrokes.animations.c.values(),
               var1x -> this.animationConfig.animation = var1x,
               net.badlion.clientcommon.mods.render.keystrokes.animations.c::getName
            ),
            new Zj(LC.b("Color"), this.animationConfig.color),
            new alo(
                  new Zh(LC.b("Animate color"), this.animationConfig.animateColor, this.refreshSettingsPageCallback()),
                  this.animationConfig.animateColor,
                  this::refreshSettingsPage
               )
               .b(
                  new Zj(LC.b("Animation Start Color"), LC.b("Color when animation is starting."), this.animationConfig.startColor),
                  new Zj(LC.b("Animation Center Color"), LC.b("Mid point color."), this.animationConfig.centerColor),
                  new Zj(LC.b("Animation End Color"), LC.b("Color when the animation is ending."), this.animationConfig.endColor)
               ),
            new Zl(LC.b("Animation Duration"), this.animationConfig.duration, 0.1F, 1.0F, 0.01F),
            new Ze<>(
               LC.b("Timing Function"),
               this.animationConfig.timingFunction,
               net.badlion.clientcommon.mods.render.keystrokes.animations.a.values(),
               var1x -> this.animationConfig.timingFunction = var1x,
               net.badlion.clientcommon.mods.render.keystrokes.animations.a::getName
            )
         );
      return var3.r(this);
   }

   private void hn(int var1) {
      if (this.childMods.size() != 20) {
         for (net.badlion.a.avo var3 : this.childMods) {
            if (var3.bjq() == var1) {
               return;
            }
         }

         boolean var6 = this.isLocked();
         if (var6) {
            this.unlock();
         }

         net.badlion.a.avo.a var7 = ho(var1);
         net.badlion.a.avo var4 = new net.badlion.a.avo(var1, var7);
         net.badlion.a.b var5 = new net.badlion.a.b(l.TOP_RIGHT, 1.0F, 0.5F, var7.sizeX, var7.sizeY, db.minecraft.UH(), db.minecraft.UI());
         var4.g(var5);
         var5.setIdentifier(var4.getBoxId());
         this.addChild(var4);
         var4.setEnabled(this.isEnabled());
         this.refreshSettingsPage();
      }
   }

   @Override
   public void reset() {
      this.keystrokeBackgroundColor = new aCN(Integer.MIN_VALUE);
      this.keystrokeColorClicked = new aCN(1728053247);
      this.fontColor = new aCN(-1);
      this.fontColorClicked = new aCN(-12084809);
      this.spacebarThickness.setValue(2.0);
      this.graphicModeSettings.iG().setValue(false);
      this.fadeTime.setValue(100.0);
      this.selectedCPSMode = net.badlion.a.ava.a.SMALL;
      this.selectedDirectionIndicator = net.badlion.a.ava.b.WASD;
      this.animationConfig = new KeystrokesAnimationConfig();
      this.graphicModeSettings = db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
      this.clearChildren();
      this.biQ();
      super.reset();
      this.registerChildren();
      this.refreshSettingsPage();
   }

   @Override
   public h createDefaultBox() {
      ArrayList var1 = new ArrayList();
      if (!this.childMods.isEmpty()) {
         i var2 = new i(0.34375F, 0.0F, 0.3125F, 0.2469F);
         net.badlion.clientcommon.mods.render.bF var3 = this.childMods.get(0);
         var2.setIdentifier(var3.getBoxId());
         var3.g(var2);
         var1.add(var2);
      }

      if (this.childMods.size() > 1) {
         i var4 = new i(0.0F, 0.2716F, 0.3125F, 0.2469F);
         net.badlion.clientcommon.mods.render.bF var11 = this.childMods.get(1);
         var4.setIdentifier(var11.getBoxId());
         var11.g(var4);
         var1.add(var4);
      }

      if (this.childMods.size() > 2) {
         i var5 = new i(0.34375F, 0.2716F, 0.3125F, 0.2469F);
         net.badlion.clientcommon.mods.render.bF var12 = this.childMods.get(2);
         var5.setIdentifier(var12.getBoxId());
         var12.g(var5);
         var1.add(var5);
      }

      if (this.childMods.size() > 3) {
         i var6 = new i(0.6875F, 0.2716F, 0.3125F, 0.2469F);
         net.badlion.clientcommon.mods.render.bF var13 = this.childMods.get(3);
         var6.setIdentifier(var13.getBoxId());
         var13.g(var6);
         var1.add(var6);
      }

      if (this.childMods.size() > 4) {
         i var7 = new i(0.0F, 0.5432F, 0.484375F, 0.2469F);
         net.badlion.clientcommon.mods.render.bF var14 = this.childMods.get(4);
         var7.setIdentifier(var14.getBoxId());
         var14.g(var7);
         var1.add(var7);
      }

      if (this.childMods.size() > 5) {
         i var8 = new i(0.515625F, 0.5432F, 0.484375F, 0.2469F);
         net.badlion.clientcommon.mods.render.bF var15 = this.childMods.get(5);
         var8.setIdentifier(var15.getBoxId());
         var15.g(var8);
         var1.add(var8);
      }

      if (this.childMods.size() > 6) {
         i var9 = new i(0.0F, 0.8148F, 1.0F, 0.18518518F);
         net.badlion.clientcommon.mods.render.bF var16 = this.childMods.get(6);
         var9.setIdentifier(var16.getBoxId());
         var16.g(var9);
         var1.add(var9);
      }

      h var10 = new h(var1, l.TOP_RIGHT, 0.9953125F, 0.0055555557F, 130.0F, 162.0F, 1920, 1080);
      var10.setIdentifier(this.getBoxId());
      var10.setEditable(false);
      return var10;
   }

   public void gH(boolean var1) {
      this.cis = var1;
      yQ.bc(var1);
   }

   private void biQ() {
      WD var1 = db.minecraft.getGameSettings().agG();
      WD var2 = db.minecraft.getGameSettings().agH();
      WD var3 = db.minecraft.getGameSettings().agI();
      WD var4 = db.minecraft.getGameSettings().agJ();
      WD var5 = db.minecraft.getGameSettings().agR();
      WD var6 = db.minecraft.getGameSettings().agP();
      WD var7 = db.minecraft.getGameSettings().agK();
      net.badlion.a.avo var8 = new net.badlion.a.avo(var1.getKeyCode(), net.badlion.a.avo.a.REGULAR);
      net.badlion.a.avo var9 = new net.badlion.a.avo(var2.getKeyCode(), net.badlion.a.avo.a.REGULAR);
      net.badlion.a.avo var10 = new net.badlion.a.avo(var3.getKeyCode(), net.badlion.a.avo.a.REGULAR);
      net.badlion.a.avo var11 = new net.badlion.a.avo(var4.getKeyCode(), net.badlion.a.avo.a.REGULAR);
      net.badlion.a.avo var12 = new net.badlion.a.avo(var5.getKeyCode(), net.badlion.a.avo.a.MOUSE);
      net.badlion.a.avo var13 = new net.badlion.a.avo(var6.getKeyCode(), net.badlion.a.avo.a.MOUSE);
      net.badlion.a.avo var14 = new net.badlion.a.avo(var7.getKeyCode(), net.badlion.a.avo.a.SPACEBAR);
      this.childMods.add(var8);
      this.childMods.add(var9);
      this.childMods.add(var10);
      this.childMods.add(var11);
      this.childMods.add(var12);
      this.childMods.add(var13);
      this.childMods.add(var14);

      for (net.badlion.a.avo var16 : this.childMods) {
         var16.init();
         var16.setEnabled(true);
      }
   }

   public void biR() {
      for (net.badlion.a.avo var2 : this.childMods) {
         if (var2.getDisplayName().equals("SNEAK") || var2.bjq() == db.minecraft.getGameSettings().agL().getKeyCode()) {
            var2.setName(net.badlion.a.avo.getKeyName(var2.bjq()));
            double var3 = var2.getScaleX();
            double var5 = var2.getScaleY();
            net.badlion.a.avo.a var7 = ho(var2.bjq());
            var2.a(var7);
            var2.h(var7.defaultBox);
            var2.h(var3, var5);
         }
      }
   }

   public static net.badlion.a.avo.a ho(int var0) {
      int var1 = net.badlion.a.avo.getKeyName(var0).length();
      if (var0 < 0) {
         return net.badlion.a.avo.a.MOUSE;
      } else if (var0 < 2 && db.getInstance().fr().is1_14()) {
         return net.badlion.a.avo.a.MOUSE;
      } else if (net.badlion.a.avo.getKeyName(var0).equalsIgnoreCase("space")) {
         return net.badlion.a.avo.a.SPACEBAR;
      } else if (var0 == db.jG.j(Xv.a.KEY_LSHIFT) || var0 == db.jG.j(Xv.a.KEY_RSHIFT) || var0 == db.minecraft.getGameSettings().agL().getKeyCode()) {
         return net.badlion.a.avo.a.SHIFT;
      } else if (var0 == db.jG.j(Xv.a.KEY_LCONTROL) || var0 == db.jG.j(Xv.a.KEY_RCONTROL)) {
         return net.badlion.a.avo.a.CTRL;
      } else if (var1 > 2) {
         switch (var1) {
            case 3:
               return net.badlion.a.avo.a.THREE;
            case 4:
               return net.badlion.a.avo.a.FOUR;
            case 5:
               return net.badlion.a.avo.a.FIVE;
            case 6:
               return net.badlion.a.avo.a.SIX;
            default:
               return net.badlion.a.avo.a.SPECIAL;
         }
      } else {
         return net.badlion.a.avo.a.REGULAR;
      }
   }

   public MutableDouble biS() {
      return this.fadeTime;
   }

   public aCN biT() {
      return this.keystrokeBackgroundColor;
   }

   public aCN biU() {
      return this.keystrokeColorClicked;
   }

   public aCN biV() {
      return this.fontColor;
   }

   public aCN biW() {
      return this.fontColorClicked;
   }

   public aCN Jd() {
      return this.graphicModeSettings.jh();
   }

   public net.badlion.a.ava.b biX() {
      return this.selectedDirectionIndicator;
   }

   public net.badlion.a.ava.a biY() {
      return this.selectedCPSMode;
   }

   public MutableDouble biZ() {
      return this.spacebarThickness;
   }

   public Map<String, MutableInt> bja() {
      return this.cae;
   }

   public boolean bjb() {
      return !this.convertedKeycodes && this.cit;
   }

   public KeystrokesAnimationConfig bjc() {
      return this.animationConfig;
   }

   public void bjd() {
      if (this.childMods.size() >= 4) {
         net.badlion.a.avo var1 = this.childMods.get(1);
         net.badlion.a.avo var2 = this.childMods.get(3);
         if (var1.bjl() == 30 || var2.bjl() == 32) {
            this.cit = true;
         }
      }
   }

   public static enum a {
      LARGE,
      SMALL,
      NONE;

      @Override
      public String toString() {
         String var1 = this.name().toLowerCase(Locale.ROOT);
         return var1.substring(0, 1).toUpperCase(Locale.ROOT) + var1.substring(1);
      }
   }

   public static enum b {
      WASD(LC.cW("WASD")),
      ARROW_KEYS(LC.cW("Arrow Keys"));

      private final String niceName;

      private b(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }
}
