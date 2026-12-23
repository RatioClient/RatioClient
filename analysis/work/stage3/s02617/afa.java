package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.UUID;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class afa extends Ys {
   private static final aCN baT = new aCN(1073741824);
   @aBP
   private final MutableBoolean showInF5 = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showInF1 = new MutableBoolean(false);
   @aBP
   private final MutableBoolean textShadow = new MutableBoolean(false);
   @aBP
   private final MutableBoolean badlionFont = new MutableBoolean(false);
   @aBP
   private final MutableBoolean badlionUnicode = new MutableBoolean(false);
   @aBP
   private final aCN backgroundColor = new aCN(1073741824);
   @aBP
   private final aCN personalTextColor = new aCN(-1, false);
   @aBP
   private final gm toggleNameTagsKeybind = new gm();
   @aBP
   @aBX(
      bpW = "3.13"
   )
   private final gm togglePlayerNameTagsKeybind = new gm();
   @aBP
   private final MutableBoolean nameTagIcons = new MutableBoolean(true);
   @aBP
   private final MutableBoolean insiderMessages = new MutableBoolean(true);
   @aBP
   private final MutableBoolean nameTagBorders = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   private final MutableBoolean roundedCorners = new MutableBoolean(false);
   @aBX(
      bpW = "4.5"
   )
   @aBP
   private final net.badlion.clientcommon.util.az skillTiers = new net.badlion.clientcommon.util.az(false);
   @aBX(
      bpW = "4.5"
   )
   @aBP
   private final MutableBoolean showOwnSkillTier = new MutableBoolean(false);
   @aBX(
      bpW = "4.5"
   )
   @aBP
   private final aCN skillTierColor = new aCN(-5592406);
   @aBX(
      bpW = "4.5"
   )
   @aBP
   private final MutableBoolean mcTiersDisplay = new MutableBoolean(false);
   @aBX(
      bpW = "4.5"
   )
   @aBP
   private net.badlion.a.afh skillTierGamemode = net.badlion.a.afh.DIAPOT;
   @aBX(
      bpW = "4.5"
   )
   @aBP
   private final MutableBoolean autoSkillTierMode = new MutableBoolean(true);
   @aBX(
      bpW = "4.5"
   )
   @aBP
   private final MutableBoolean autoSkillTierModeFallback = new MutableBoolean(true);
   private static final net.badlion.clientcommon.util.cx<aCN> baU = new net.badlion.a.afb();
   private transient boolean baV;
   private transient boolean baW;

   public afa() {
      super(LC.cW("Name Tags"), LC.cW("Change how Name Tags are displayed in the world."), true, Yv.POPULAR, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(94, 122);
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      super.init();
      this.skillTiers.a(false, LC.b("Temporarily disabled"));
      if (this.backgroundColor.getAlpha() > 0.25F) {
         this.awC();
         this.backgroundColor.d(aCN.a.STATIC);
      }
   }

   @Override
   public void reset() {
      this.showInF5.setValue(false);
      this.showInF1.setValue(false);
      this.textShadow.setValue(false);
      this.badlionFont.setValue(false);
      this.badlionUnicode.setValue(false);
      this.backgroundColor.setColor(1073741824);
      this.backgroundColor.d(aCN.a.STATIC);
      this.personalTextColor.setColor(-1);
      this.personalTextColor.setEnabled(false);
      this.personalTextColor.d(aCN.a.STATIC);
      this.toggleNameTagsKeybind.reset();
      this.nameTagIcons.setValue(true);
      this.insiderMessages.setValue(true);
      this.nameTagBorders.setValue(true);
      this.baV = false;
      this.togglePlayerNameTagsKeybind.reset();
      this.baW = false;
      this.roundedCorners.setValue(false);
      this.skillTiers.setFalse();
      this.showOwnSkillTier.setFalse();
      this.skillTierColor.setColor(-5592406);
      this.mcTiersDisplay.setFalse();
      this.skillTierGamemode = net.badlion.a.afh.DIAPOT;
      this.autoSkillTierMode.setTrue();
      this.autoSkillTierModeFallback.setTrue();
      super.reset();
   }

   @Override
   public void setEnabled(boolean var1) {
      this.baV = false;
      this.baW = false;
      super.setEnabled(var1);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Name Tags"), LC.b("Toggle Show Name Tags"), this.toggleNameTagsKeybind, new afc(this)));
      var1.a(new gn(LC.b("Name Tags"), LC.b("Toggle Show Name Tags"), this.togglePlayerNameTagsKeybind, new afd(this)));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Show Name Tag in F5"), LC.b("Turn on/off seeing your own name tag while in 2nd or 3rd person perspective."), this.showInF5),
            new Zh(LC.b("Show Name Tags in F1"), LC.b("Turn on/off seeing name tags while the HUD is disabled."), this.showInF1),
            new Zh(
               LC.b("Text Shadow"),
               LC.b("Turn on/off text shadow for name tags. Enabling this setting may decrease FPS if there are a lot of name tags visible."),
               this.textShadow,
               new afe(this)
            ),
            new Zh(LC.b("Badlion Font"), this.badlionFont, new aff(this)),
            new Zp(LC.b("Toggle All Name Tags"), LC.b("Set the keybind to turn on/off visibility for all name tags."), this.toggleNameTagsKeybind),
            new Zp(LC.b("Toggle Player Name Tags"), LC.b("Set the keybind to turn on/off visibility for player name tags."), this.togglePlayerNameTagsKeybind)
               .ff("togglePlayerNameTagsKeybind"),
            new Zh(LC.b("Rounded Corners"), this.roundedCorners)
         );
      var3.a(YJ.COLOR)
         .a(
            new Zs(LC.b("Background Color"), LC.b("Change the background opacity. This can't be greater than the vanilla opacity"), this.backgroundColor, baU)
               .aoK(),
            new Zs(LC.b("Personal Tag Text Color"), LC.b("Change the text color of your own tag. Note: only you can see this change."), this.personalTextColor)
               .aoK()
         );
      var3.a(YJ.COSMETIC)
         .a(
            new Zh(LC.b("Show Name Tag Icons"), LC.b("Turn on/off insider and B:C user name tag icons."), this.nameTagIcons),
            new Zh(
               LC.b("Show Premium Custom Messages"), LC.b("Turn on/off custom messages that appear above an premium user's name tag."), this.insiderMessages
            ),
            new Zh(LC.b("Show Name Tag Borders"), LC.b("Turn on/off insider name tag borders."), this.nameTagBorders)
         );
      var3.a(YJ.ADVANCED)
         .a(
            new Zh(
               LC.b("Badlion Font Unicode"),
               LC.b("When using Badlion font with a custom server resource pack, it will replace some characters."),
               this.badlionUnicode
            )
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fY) {
         if (this.backgroundColor.getAlpha() > 0.25F) {
            this.awC();
         }

         this.backgroundColor.awq();
         this.personalTextColor.awq();
      }
   }

   private void awC() {
      int var1 = this.backgroundColor.brc();
      var1 = var1 & 16777215 | 1073741824;
      this.backgroundColor.setColor(var1);
   }

   public MutableBoolean awD() {
      return this.showInF5;
   }

   public boolean awE() {
      return this.isEnabled() && this.showInF5.booleanValue();
   }

   public MutableBoolean awF() {
      return this.showInF1;
   }

   public boolean awG() {
      return this.isEnabled() && this.showInF1.booleanValue();
   }

   public MutableBoolean jp() {
      return this.textShadow;
   }

   public boolean awH() {
      return this.isEnabled() && this.textShadow.booleanValue();
   }

   public MutableBoolean awI() {
      return this.badlionFont;
   }

   @aBP
   public boolean isBadlionFont() {
      return this.isEnabled() && this.badlionFont.booleanValue();
   }

   public aCN Ic() {
      return this.isEnabled() ? this.backgroundColor : baT;
   }

   public aCN awJ() {
      return this.personalTextColor;
   }

   public MutableBoolean awK() {
      return this.nameTagIcons;
   }

   public boolean awL() {
      return !this.isEnabled() || this.nameTagIcons.booleanValue();
   }

   public MutableBoolean awM() {
      return this.insiderMessages;
   }

   public boolean awN() {
      return !this.isEnabled() || this.insiderMessages.booleanValue();
   }

   public MutableBoolean awO() {
      return this.nameTagBorders;
   }

   public boolean awP() {
      return !this.isEnabled() || this.nameTagBorders.booleanValue();
   }

   public boolean awQ() {
      return this.isEnabled() && this.roundedCorners.getValue();
   }

   public boolean o(UI var1) {
      boolean var2 = db.minecraft.getGameSettings().isHideGUI();
      if (var1 != null && db.getInstance().getActiveModProfile().getSkyblockAddons().highlightStarredMobs.U(var1)) {
         return true;
      } else {
         return !this.isEnabled() ? var2 : this.baV || var2 && !this.showInF1.booleanValue() || var1 != null && this.baW && asy.aa(var1);
      }
   }

   public Pair<String, String> i(UP var1) {
      if (this.isEnabled() && this.skillTiers.isTrue()) {
         if (var1.WI().equals(db.minecraft.lT().getPlayerUUID()) && !this.showOwnSkillTier.isTrue()) {
            return null;
         } else {
            net.badlion.a.afh var2 = this.autoSkillTierMode.isTrue() ? this.awR() : this.skillTierGamemode;
            if (var2 == null) {
               return null;
            } else {
               afg var3 = db.getInstance().fH().LV().a(var1.WI(), var2);
               if (var3 != null) {
                  String var4 = this.mcTiersDisplay.isTrue() ? var3.getMcTiersDisplay() : var3.getSkillTierDisplay();
                  return this.skillTierColor.isEnabled() ? Pair.of(var2.getDisplayName() + " | ", var4) : Pair.of("", var4);
               } else {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private net.badlion.a.afh awR() {
      aKv.b var1 = db.getInstance().getActiveModProfile().getHypixelDetector().bEb();
      if (var1 == null) {
         return this.skillTierGamemode;
      } else {
         String var2 = var1.bEk();
         switch (var2) {
            case "SKYWARS":
               return net.badlion.a.afh.SKYWARS;
            case "BEDWARS":
               return net.badlion.a.afh.BEDWARS;
            default:
               var2 = var1.getMode();
               if (var2.startsWith("DUELS_SUMO")) {
                  return net.badlion.a.afh.SUMO;
               } else if (var2.startsWith("DUELS_BRIDGE")) {
                  return net.badlion.a.afh.BRIDGE;
               } else if (var2.startsWith("DUELS_SW")) {
                  return net.badlion.a.afh.SKYWARS;
               } else {
                  return this.autoSkillTierModeFallback.isTrue() ? this.skillTierGamemode : null;
               }
         }
      }
   }

   public aCN awS() {
      return this.skillTierColor;
   }

   public MutableBoolean awT() {
      return this.badlionUnicode;
   }

   public static String getSelfName() {
      String var0 = null;
      if (db.getInstance().fC().ayv()) {
         age var1 = db.getInstance().fC().ayj();
         if (var1 != null) {
            aio var2 = var1.azi();
            if (var2 != null && var2.getSelfName() != null) {
               var0 = var2.getSelfName();
            }
         }

         if (var0 == null) {
            var0 = db.minecraft.lT().getUsername();
         }
      } else {
         var0 = db.minecraft.UP().getName();
      }

      return WY.stripColorCodesIncludingInvalid(afn.nickManager.apply(var0));
   }

   public static UUID awU() {
      if (db.getInstance().fC().ayv()) {
         age var0 = db.getInstance().fC().ayj();
         if (var0 != null) {
            aio var1 = var0.azi();
            if (var1 != null && var1.awU() != null) {
               return var1.awU();
            }
         }

         return db.minecraft.lT().getPlayerUUID();
      } else {
         return db.minecraft.UP().WI();
      }
   }

   public static afa awV() {
      return db.getInstance().getActiveModProfile().getNameTags();
   }
}
