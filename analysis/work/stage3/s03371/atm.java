package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class atm extends net.badlion.clientcommon.mods.render.bF {
   private transient boolean bYU;
   private transient int bYV = 0;
   private transient boolean bYW;
   @aBP
   private atm.a toggleSneakRenderMode = atm.a.CLASSIC;
   @aBP
   private final MutableBoolean useSeparateToggleButtons = new MutableBoolean(false);
   @aBP
   private final Xv.a toggleSneakKey = Xv.a.KEY_UNKNOWN;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final gm toggleKeybind = new gm();
   @aBP
   private String sneakingText = "Sneaking";
   @aBP
   private boolean warned;
   @aBP
   private final net.badlion.clientcommon.util.az inventorySneak = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final MutableBoolean indicator = new MutableBoolean(true);
   private final transient gp bYX = new gp("ToggleSneak");

   public atm() {
      super(LC.cW("ToggleSneak"), LC.cW("Toggle your sneak key"), false, Yv.PVP);
      this.setShowInModslist(false);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.toggleKeybind.b(this.toggleSneakKey);
         this.migratedKeys = true;
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("ToggleSneak"), LC.b("Toggle Sneak Key"), this.toggleKeybind, null));
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
      this.registerEvent(net.badlion.clientcommon.event.a.SNEAK_EVENT);
      super.init();
   }

   @Override
   protected boolean bcl() {
      return true;
   }

   @Override
   public void reset() {
      for (atm.a var4 : atm.a.values()) {
         var4.reset();
      }

      this.toggleSneakRenderMode = atm.a.CLASSIC;
      this.toggleKeybind.reset();
      this.sneakingText = LC.cW("Sneaking");
      this.warned = false;
      this.inventorySneak.setValue(false);
      this.indicator.setValue(true);
      this.useSeparateToggleButtons.setValue(false);
      super.reset();
      this.bfz();
   }

   @Override
   public f aDS() {
      return this.ccT == gb.TEXT ? super.aDS() : this.toggleSneakRenderMode.defaultBox;
   }

   @Override
   public boolean isEnabled() {
      return db.getInstance().getWrapper().getActiveModProfile().getToggleSprint().isEnabled() && super.isEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (!this.isEnabled()) {
         this.bYU = false;
         super.onEvent(var1);
      } else {
         if (var1 instanceof net.badlion.a.fp) {
            net.badlion.a.fp var2 = (net.badlion.a.fp)var1;
            WD var3 = db.minecraft.getGameSettings().agL();
            if (db.minecraft.US() == null && !db.minecraft.UP().XM()) {
               if (var2.isPressed()) {
                  if (var2.kO() == var3.getKeyCode() && !db.minecraft.UP().YL()) {
                     this.bYW = true;
                     this.bYV = 0;
                     if (!this.useSeparateToggleButtons.booleanValue()) {
                        this.bYU = !this.bYU;
                     }
                  } else if (this.useSeparateToggleButtons.booleanValue() && this.toggleKeybind.aa(var2.kO())) {
                     this.bYU = !this.bYU;
                     if (!this.bYU) {
                        var3.setPressed(false);
                     }
                  }
               } else if (var2.kO() == var3.getKeyCode()) {
                  this.bYW = false;
                  if (this.bco()) {
                     var2.setPressed(true);
                     var2.setCancelled(true);
                  }
               }
            }
         }

         if (var1 instanceof fq) {
            WD var4 = db.minecraft.getGameSettings().agL();
            if (this.bYW && db.minecraft.US() == null) {
               this.bYV = Math.min(20, ++this.bYV);
            } else if (!this.bcr()) {
               this.bYV = 0;
            }

            if (this.bcr()) {
               if (this.bYW) {
                  this.bYU = false;
               }

               if (this.bcr() && !db.minecraft.UP().lL()) {
                  this.bYV = 0;
               }
            }

            if (this.bco() && this.bcn()) {
               var4.setPressed(true);
            }

            if (db.minecraft.UP().YL() && this.bYU && db.minecraft.UP().lL()) {
               var4.setPressed(false);
               this.bYU = false;
            }
         }

         if (var1 instanceof fQ) {
            fQ var5 = (fQ)var1;
            if (this.bco() && this.bcn()) {
               var5.E(true);
            }
         }

         super.onEvent(var1);
      }
   }

   @Override
   public boolean apH() {
      return this.indicator.isTrue();
   }

   public String bcm() {
      return this.kq(this.sneakingText);
   }

   private String kq(String var1) {
      String var2 = LC.translate(var1);
      if (this.bcp()) {
         return LC.b("[{0} (Toggled)]", var2);
      } else if (this.bco()) {
         return LC.b("[{0} (Toggled)]", var2);
      } else {
         return this.bcr() && db.minecraft.UP().lL() ? LC.b("[{0} (Key Held)]", var2) : null;
      }
   }

   private boolean bcn() {
      return db.minecraft.US() == null || this.bcq();
   }

   public boolean bco() {
      return this.bYU;
   }

   private boolean bcp() {
      return db.getInstance().fD().isOpen() || this.ccN;
   }

   private boolean bcq() {
      return this.inventorySneak.booleanValue();
   }

   public boolean bcr() {
      return this.bYV >= 10;
   }

   public String bcs() {
      return this.sneakingText;
   }

   public void kr(String var1) {
      this.sneakingText = var1;
   }

   public gm getToggleKeybind() {
      return this.toggleKeybind;
   }

   public net.badlion.clientcommon.util.az bct() {
      return this.inventorySneak;
   }

   public boolean bcu() {
      return this.warned;
   }

   public void gh(boolean var1) {
      this.warned = var1;
   }

   public MutableBoolean bcv() {
      return this.indicator;
   }

   public void ks(String var1) {
      if (!this.sneakingText.equals(var1)) {
         this.ccN = true;
         String var4 = this.bYX.getPrefix();
         String var5 = this.textModeSettings.jO().getValue().formatString(var4, this.bcm());
         String var6 = this.textModeSettings.jO().getValue().formatString(var4, this.kq(var1));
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
         }

         this.box.setSize((int)Math.round(this.box.getWidth() + var7), this.box.getHeight());
         this.toggleSneakRenderMode.defaultBox.setSize(Math.round(var3 * 2.0F), this.toggleSneakRenderMode.defaultBox.getHeight());
         this.sneakingText = var1;
      }
   }

   public static enum a {
      CLASSIC(215, 17),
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
