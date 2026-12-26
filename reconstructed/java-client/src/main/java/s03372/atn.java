package net.badlion.a;
import mc.*;


import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class atn extends net.badlion.clientcommon.mods.render.bF {
   static boolean a(atn var0, boolean var1) {
      var0.bZd = var1;
      return var1;
   }

   static atn.a a(atn var0, atn.a var1) {
      var0.toggleSneakRenderMode = var1;
      return var1;
   }

   static MutableBoolean b(atn var0) {
      return var0.indicator;
   }

   static net.badlion.clientcommon.util.cx<Boolean> c(atn var0) {
      return var0.bZe;
   }

   static String a(atn var0, String var1) {
      var0.sprintingText = var1;
      return var1;
   }

   static MutableBoolean d(atn var0) {
      return var0.flyIndicator;
   }

   static String b(atn var0, String var1) {
      var0.flyingText = var1;
      return var1;
   }

   static boolean e(atn var0) {
      return var0.warned;
   }

   static boolean b(atn var0, boolean var1) {
      var0.warned = var1;
      return var1;
   }

   static MutableDouble f(atn var0) {
      return var0.flyModifier;
   }


   static atm a(atn var0) {
      return var0.getToggleSneak();
   }

   @aBP
   private final transient net.badlion.clientcommon.util.az flySpeed = new net.badlion.clientcommon.util.az(true);
   @aBP
   private boolean sprintingToggle;
   private transient int bYY = 0;
   private transient boolean bYZ;
   private final transient WJ bZa = db.jd.dY("blc/textures/gui/sprinting.png");
   private final transient WJ bZb = db.jd.dY("blc/textures/gui/sneaking.png");
   @aBP
   private final MutableBoolean useSeparateToggleButtons = new MutableBoolean(false);
   @aBP
   private final MutableBoolean useSeparateFlySpeedButton = new MutableBoolean(false);
   @aBP
   private final Xv.a toggleSprintKey = Xv.a.KEY_UNKNOWN;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final gm toggleKeybind = new gm();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   private final gm boostKeybind = new gm();
   @aBP
   private atn.a toggleSneakRenderMode = atn.a.CLASSIC;
   @aBP
   private String sprintingText = "Sprinting";
   @aBP
   private String flyingText = "Flying";
   @aBP
   private boolean warned;
   @aBP
   private final MutableBoolean indicator = new MutableBoolean(true);
   @aBP
   private MutableDouble flyModifier = new MutableDouble(4.0);
   @aBP
   private final MutableBoolean flyIndicator = new MutableBoolean(true);
   private final transient auh aUF = new auh(this);
   private transient boolean bZc;
   private transient boolean bZd = true;
   private final transient MutableInt stringRenderId = new MutableInt(-1);
   private final transient gp bYX = new gp("ToggleSprint");
   private final transient net.badlion.clientcommon.util.cx<Boolean> bZe = var1 -> {
      boolean var2 = this.indicator.isFalse() && this.flyIndicator.isFalse() && this.getToggleSneak().bcv().isFalse();
      if (var1 && !var2) {
         if (this.box == null) {
            this.box = this.defaultBox.clone();
            this.box.setIdentifier(this.getBoxId());
         }

         this.getActiveModProfile().registerBox(this.box);
      } else if (var2) {
         if (this.box instanceof i) {
            gy.a((i)this.box);
         }

         this.getActiveModProfile().unregisterBox(this.box);
      }
   };

   public atn() {
      super(LC.cW("ToggleSprint"), LC.cW("Toggle your sprint and sneak keys"), false, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991219-ToggleSprint-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
      this.h(new net.badlion.a.b(l.BOTTOM_CENTER, 0.6640625F, 0.76666665F, 220.0F, 17.0F, 1920, 1080));
      this.bC(360, 1);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.forceAddMod = true;
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.toggleKeybind.b(this.toggleSprintKey);
         this.migratedKeys = true;
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("ToggleSprint"), LC.b("Toggle Sprint Key"), this.toggleKeybind, null));
      var1.a(new gn(LC.b("ToggleSprint"), LC.b("Fly Boost Key"), this.boostKeybind, null));
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
      this.bcE();
      super.init();
   }

   @Override
   public void setEnabled(boolean var1) {
      this.bcE();
      super.setEnabled(var1);
   }

   @Override
   protected boolean bcl() {
      return true;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new net.badlion.clientcommon.mods.render.bF[]{this.getToggleSneak()});
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      YQ var6 = var3.fg(LC.b("Keybinds"));
      if (this.ccT == gb.GRAPHICS) {
         var5.a(
            new Zj(LC.b("Background Color"), this.graphicModeSettings.jg()).eA(true),
            new Zj(LC.b("Sprinting Text"), this.graphicModeSettings.ji(), new ato(this)),
            !this.getToggleSneak().isEnabled() ? null : new Zj(LC.b("Sneaking Text"), this.getToggleSneak().getGraphicModeSettings().ji(), new atw(this))
         );
      }

      var4.a(
         new Zh(LC.b("Enable ToggleSneak"), new MutableBoolean(this.getToggleSneak().isEnabled()), new atx(this)),
         new Ze<>(LC.b("Render Mode"), this.toggleSneakRenderMode, atn.a.values(), new atD(this)),
         db.eX() ? null : new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jp(), new atp(this)),
         db.eX() ? null : new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG(), new atq(this)),
         db.eX() ? null : new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new atr(this)),
         new Zr(LC.b("Sprinting Text"), this.sprintingText, new atz(this)).R(this.indicator).O(new aty(this)),
         new Zr(LC.b("Flying Text"), this.flyingText, new atB(this)).R(this.flyIndicator).O(new atA(this)),
         !this.getToggleSneak().isEnabled()
            ? null
            : new Zr(LC.b("Sneaking Text"), this.getToggleSneak().bcs(), new att(this)).R(this.getToggleSneak().bcv()).O(new ats(this)),
         !this.getToggleSneak().isEnabled()
            ? null
            : new Zh(
               LC.b("Inventory Sneak"),
               LC.b("Inventory sneaking may be considered an unfair advantage on some servers!"),
               this.getToggleSneak().bct(),
               new atu(this)
            ),
         new Zl(
            LC.b("Fly Speed"),
            LC.b("This speed is not applied while in spectator, use the vanilla mouse scroll feature to adjust speed while spectator"),
            new atC(this),
            this.flyModifier.floatValue(),
            1.0F,
            10.0F,
            1.0F
         ),
         new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo())
      );
      var6.a(
         new Zp(LC.b("Toggle Sprint Keybind"), LC.b("Uses the keybinds below for toggling sprint"), this.toggleKeybind).Q(this.useSeparateToggleButtons),
         new Zp(LC.b("Fly Boost Keybind"), LC.b("Fly faster depending on the Fly Boost setting while holding down this key"), this.boostKeybind)
            .Q(this.useSeparateFlySpeedButton),
         !this.getToggleSneak().isEnabled()
            ? null
            : new Zp(LC.b("Toggle Sneak Keybind"), LC.b("Uses the keybinds below for toggling sneak"), this.getToggleSneak().getToggleKeybind())
               .Q(this.useSeparateToggleButtons)
      );
      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void reset() {
      for (atn.a var4 : atn.a.values()) {
         var4.reset();
      }

      this.toggleSneakRenderMode = atn.a.CLASSIC;
      this.toggleKeybind.reset();
      this.boostKeybind.reset();
      this.sprintingText = LC.cW("Sprinting");
      this.flyingText = LC.cW("Flying");
      this.warned = false;
      this.indicator.setValue(true);
      this.flyIndicator.setValue(true);
      this.useSeparateToggleButtons.setValue(false);
      this.useSeparateFlySpeedButton.setValue(false);
      this.flyModifier = new MutableDouble(4.0);
      this.getToggleSneak().reset();
      super.reset();
      this.bfz();
   }

   @Override
   public f aDS() {
      return this.ccT == gb.TEXT ? super.aDS() : this.toggleSneakRenderMode.defaultBox;
   }

   private boolean bcw() {
      return this.bYZ;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq && this.flySpeed.isTrue()) {
         UP var2 = db.minecraft.UP();
         if (this.isEnabled()) {
            if (this.flyModifier.doubleValue() > 1.9 && this.bcx()) {
               this.bZc = true;
               if (var2.YN()) {
                  if (var2.YX() != 0.05F * this.flyModifier.doubleValue()) {
                     var2.ce((float)(0.05F * this.flyModifier.doubleValue()));
                  }
               } else if (var2.YX() != 0.05F) {
                  var2.ce(0.05F);
               }
            } else if (this.bZc) {
               this.bZc = false;
               var2.ce(0.05F);
            }
         } else if (this.bZc) {
            this.bZc = false;
            var2.ce(0.05F);
         }
      }

      if (!this.isEnabled()) {
         super.onEvent(var1);
      } else {
         if (var1 instanceof net.badlion.a.fp) {
            net.badlion.a.fp var4 = (net.badlion.a.fp)var1;
            WD var3 = db.minecraft.getGameSettings().agM();
            if (db.minecraft.US() == null && !db.minecraft.UP().XM()) {
               if (var4.isPressed()) {
                  if (var4.kO() == var3.getKeyCode()) {
                     if (!this.useSeparateToggleButtons.booleanValue()) {
                        this.sprintingToggle = !this.sprintingToggle;
                     } else if (!this.sprintingToggle) {
                        this.bYZ = true;
                        this.bYY = 0;
                     }
                  } else if (this.useSeparateToggleButtons.booleanValue() && this.toggleKeybind.aa(var4.kO())) {
                     this.sprintingToggle = !this.sprintingToggle;
                     if (!this.sprintingToggle) {
                        var3.setPressed(false);
                     }
                  }
               } else if (var4.kO() == var3.getKeyCode()) {
                  this.bYZ = false;
                  if (this.bcA()) {
                     var4.setPressed(true);
                     var4.setCancelled(true);
                  }
               }
            }
         }

         if (var1 instanceof fq) {
            WD var5 = db.minecraft.getGameSettings().agM();
            if (this.bcw() && db.minecraft.US() == null) {
               this.bYY = Math.min(20, ++this.bYY);
            } else if (!this.bcB()) {
               this.bYY = 0;
            }

            if (this.bcB()) {
               if (this.bcw()) {
                  this.sprintingToggle = false;
               }

               if (!db.minecraft.UP().YK() && !this.bcw()) {
                  this.bYY = 0;
               }
            }

            if (this.bcA()) {
               var5.setPressed(true);
            }
         }

         super.onEvent(var1);
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         if (this.flySpeed.isFalse() && db.minecraft.UP() != null) {
            db.minecraft.UP().ce(0.05F);
         }

         if (!this.getToggleSneak().bcv().isFalse() || !this.indicator.isFalse() || !this.flyIndicator.isFalse()) {
            switch (this.ccT) {
               case TEXT:
                  String var2;
                  if (this.bcp()) {
                     var2 = this.bZd ? this.bcm() : this.getToggleSneak().bcm();
                  } else {
                     var2 = this.getToggleSneak().bcm();
                     if (var2 == null) {
                        var2 = this.bcm();
                     }
                  }

                  if (var2 != null) {
                     this.bYX.setValue(var2);
                     this.a(var1, new gp[]{this.bYX});
                  }
                  break;
               case GRAPHICS:
                  this.aDY();
                  if (this.bcm() != null) {
                     this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                  }

                  if (this.toggleSneakRenderMode.equals(atn.a.CLASSIC)) {
                     this.bcy();
                  } else if (this.toggleSneakRenderMode.equals(atn.a.ICONS)) {
                     this.bcz();
                  }

                  this.aDZ();
            }
         }
      }
   }

   @Override
   public boolean apH() {
      return this.indicator.isTrue() || this.flyIndicator.isTrue();
   }

   private String bcm() {
      return this.X(this.bcC(), this.bcD());
   }

   private String X(String var1, String var2) {
      if ("Sprinting".equals(var1)) {
         var1 = LC.translate(var1);
      }

      if ("Flying".equals(var2)) {
         var2 = LC.translate(var2);
      }

      if (this.bcp()) {
         return LC.b("[{0} (Toggled)]", var1);
      } else if (db.minecraft.UP().YL() && this.flyIndicator.isTrue()) {
         double var3 = this.bcx() && this.flyModifier.doubleValue() > 1.9 ? this.flyModifier.doubleValue() : 1.0;
         return LC.b("[{0} ({1}x Boost)]", var2, String.valueOf(var3));
      } else if (this.indicator.isFalse()) {
         return null;
      } else if (this.bcA()) {
         return LC.b("[{0} (Toggled)]", var1);
      } else {
         if (this.bcB()) {
            if (db.minecraft.UP().YK()) {
               if (this.bcw()) {
                  return LC.b("[{0} (Key Held)]", var1);
               }

               if (db.minecraft.US() == null) {
                  return LC.b("[{0} (Vanilla)]", var1);
               }
            }
         } else if (db.minecraft.UP().YK()) {
            return LC.b("[{0} (Vanilla)]", var1);
         }

         return null;
      }
   }

   private boolean bcx() {
      Xv.a var1;
      if (this.useSeparateFlySpeedButton.isTrue()) {
         var1 = this.boostKeybind.mh();
      } else if (this.useSeparateToggleButtons.isTrue()) {
         var1 = this.toggleKeybind.mh();
      } else {
         var1 = db.jG.dL(db.minecraft.getGameSettings().agM().getKeyCode());
      }

      return db.jG.k(var1);
   }

   private void bcy() {
      boolean var1 = true;
      String var2;
      if (this.bcp()) {
         var2 = this.bZd ? this.bcm() : this.getToggleSneak().bcm();
         var1 = !this.bZd;
      } else {
         var2 = this.getToggleSneak().bcm();
         if (var2 == null) {
            var2 = this.bcm();
            var1 = false;
         }
      }

      if (var2 != null) {
         this.a(
            this.stringRenderId,
            net.badlion.clientcommon.util.ab.mp(var2),
            var1 ? this.getToggleSneak().getGraphicModeSettings().ji() : this.graphicModeSettings.ji()
         );
      }
   }

   private void bcz() {
      WJ var1 = null;
      atm var2 = this.getToggleSneak();
      net.badlion.clientcommon.util.aj var3 = var2.getGraphicModeSettings().ji();
      net.badlion.clientcommon.util.aj var4 = this.graphicModeSettings.ji();
      if (this.bcp()) {
         var1 = this.bZd ? this.bZa : this.bZb;
         this.a(
            15,
            new net.badlion.clientcommon.util.cq[]{
               new net.badlion.clientcommon.util.cq(this.stringRenderId, net.badlion.clientcommon.util.ab.mp(LC.b("[Toggled]")), 0.8F, this.bZd ? var4 : var3)
            }
         );
      } else {
         if (var2.bco()) {
            this.a(
               15,
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.stringRenderId, net.badlion.clientcommon.util.ab.mp(LC.b("[Toggled]")), 0.8F, var3)
               }
            );
            var1 = this.bZb;
         } else if (var2.bcr() && db.minecraft.UP().lL()) {
            this.a(
               15,
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.stringRenderId, net.badlion.clientcommon.util.ab.mp(LC.b("[Held]")), 0.8F, var3)
               }
            );
            var1 = this.bZb;
         }

         if (var1 == null) {
            if (this.bcA()) {
               var1 = this.bZa;
               this.a(
                  15,
                  new net.badlion.clientcommon.util.cq[]{
                     new net.badlion.clientcommon.util.cq(this.stringRenderId, net.badlion.clientcommon.util.ab.mp(LC.b("[Toggled]")), 0.8F, var4)
                  }
               );
            } else if (this.bcB()) {
               if (db.minecraft.UP().YK()) {
                  if (this.bcw()) {
                     this.a(
                        15,
                        new net.badlion.clientcommon.util.cq[]{
                           new net.badlion.clientcommon.util.cq(this.stringRenderId, net.badlion.clientcommon.util.ab.mp(LC.b("[Held]")), 0.8F, var4)
                        }
                     );
                  } else if (db.minecraft.US() == null) {
                     this.a(
                        15,
                        new net.badlion.clientcommon.util.cq[]{
                           new net.badlion.clientcommon.util.cq(this.stringRenderId, net.badlion.clientcommon.util.ab.mp(LC.b("[Vanilla]")), 0.8F, var4)
                        }
                     );
                  }

                  var1 = this.bZa;
               }
            } else if (db.minecraft.UP().YK()) {
               this.a(
                  15,
                  new net.badlion.clientcommon.util.cq[]{
                     new net.badlion.clientcommon.util.cq(this.stringRenderId, net.badlion.clientcommon.util.ab.mp(LC.b("[Vanilla]")), 0.8F, var4)
                  }
               );
               var1 = this.bZa;
            }
         }
      }

      if (var1 != null) {
         db.iW.adT();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.a(var1, 24, 2, 48, 48, 1.0);
      }
   }

   private boolean bcA() {
      return this.sprintingToggle;
   }

   private boolean bcp() {
      return db.getInstance().fD().isOpen() || this.ccN;
   }

   public boolean bcB() {
      return this.bYY >= 10;
   }

   public String bcC() {
      return this.sprintingText;
   }

   public String bcD() {
      return this.flyingText;
   }

   public void ks(String var1) {
      if (!this.sprintingText.equals(var1)) {
         this.ccN = true;
         String var4 = this.bYX.getPrefix();
         String var5 = this.textModeSettings.jO().getValue().formatString(var4, this.bcm());
         String var6 = this.textModeSettings.jO().getValue().formatString(var4, this.X(var1, this.bcD()));
         float var2;
         float var3;
         if (this.graphicModeSettings.iG().isTrue()) {
            var2 = db.badlionFontRenderer.a(var5, 10.0F, net.badlion.clientcommon.util.h.a.TITLE);
            var3 = db.badlionFontRenderer.a(var6, 10.0F, net.badlion.clientcommon.util.h.a.TITLE);
         } else {
            var2 = db.minecraft.UO().cq(var5);
            var3 = db.minecraft.UO().cq(var6);
         }

         this.ccN = false;
         double var7 = var3 - var2;
         var7 *= 2.0;
         if (this.box instanceof i) {
            gy.a((i)this.box);
         } else if (this.box == null) {
            this.box = this.aDS().clone();
         }

         this.box.setSize((int)Math.round(this.box.getWidth() + var7), this.box.getHeight());
         this.toggleSneakRenderMode.defaultBox.setSize(Math.round(var3 * 2.0F), this.toggleSneakRenderMode.defaultBox.getHeight());
         this.sprintingText = var1;
      }
   }

   private void bcE() {
      this.bZc = false;
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         var1.ce(0.05F);
      }
   }

   private atm getToggleSneak() {
      return db.getInstance().getActiveModProfile().getToggleSneak();
   }

   static enum a  {
      CLASSIC(220, 24),
      ICONS(92, 74);

      private final int width;
      private final int height;
      public final f defaultBox;

      private a(int var3, int var4) {
         this.width = var3;
         this.height = var4;
         this.defaultBox = new net.badlion.a.b(l.TOP_CENTER, 0.5F, 0.0F, var3, var4, 1920, 1080);
      }

      public void reset() {
         this.defaultBox.setSize(this.width, this.height);
      }
   }
}
