package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.axF;
import net.badlion.a.axG;
import net.badlion.a.dF;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.joml.Vector3f;

public class f extends aO<axG> {
   @aBP
   protected net.badlion.clientcommon.util.az itemHeld = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az itemSwitch = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az hitBox = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az inventory = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az blockHit = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az heartAnimation = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az damageAnimation = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az sneakingAnimation = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az eatAnimation = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az thrownItems = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az fishingRod = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az swordSwing = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az bowAnimation = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az alwaysSwing = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected net.badlion.clientcommon.util.az removeTitles = new net.badlion.clientcommon.util.az(false);
   @aBP
   protected net.badlion.clientcommon.util.az oldEnchantGlint = new net.badlion.clientcommon.util.az(true);
   @aBP
   @aBX(
      bpW = "3.7"
   )
   protected net.badlion.clientcommon.util.az leftHanded = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.7"
   )
   protected net.badlion.clientcommon.util.az noSmallArms = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private net.badlion.clientcommon.util.az noShake = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private net.badlion.clientcommon.util.az fixLiquidPlace = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "4.1"
   )
   private net.badlion.clientcommon.util.az movableTitles = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final transient net.badlion.clientcommon.util.az removeHitDelay = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "4.0"
   )
   private float shakeIntensity = 100.0F;
   private final transient float bZg = 0.06F;
   private transient float bZh = 1.62F;
   private transient float bZi = 1.62F;
   private transient long mC;
   private transient float afS = 0.0F;
   private final transient MutableFloat bZj = new MutableFloat();
   private final transient MutableFloat bZk = new MutableFloat();
   private final transient MutableFloat bZl = new MutableFloat();
   private final transient MutableFloat bZm = new MutableFloat();
   private final transient MutableFloat bZn = new MutableFloat();
   private final transient MutableFloat bZo = new MutableFloat();
   private transient boolean bZp = false;

   public f() {
      super(LC.cW("Animations"), LC.cW("Change animation properties"), true, Yv.POPULAR, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(75, 49);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931340-Animations-Mod");
      this.names.addAll(Arrays.asList("1.7", "Orange"));
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.addTitleBoxes();
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
      this.childMods.forEach(var1 -> var1.setEnabled(this.isMovableTitles()));
      this.setSupportsDisableInF3(false);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && this.sneakingAnimation.isTrue() && var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME) {
         this.bcF();
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      this.inventory
         .setValue(net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().getValue());
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Hitbox"), LC.b("Hitboxes from 1.7"), this.hitBox),
            new Zh(LC.b("No Shaking"), LC.b("Remove shaking from damage"), this.noShake, var1x -> this.refreshSettingsPage()),
            this.noShake.isFalse() && !this.bZp
               ? new Zl(
                  LC.b("Shaking Intensity %"),
                  LC.b("The percentage of the screen shake effect to apply, 100 being default, 0 being no shake."),
                  (var1x, var2x) -> this.shakeIntensity = var2x,
                  this.shakeIntensity,
                  0.0F,
                  200.0F,
                  1.0F
               )
               : null
         );
      aBS var4 = net.badlion.a.db.getInstance().fr();
      if (!var4.is1_19AndUp()) {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Inventory"), LC.b("Centered inventories from 1.7"), this.inventory, var0 -> {
            dF var1x = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            var1x.getCenteredPotionInventory().setValue(var0.getValue());
         }));
      }

      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Health Animation"), LC.b("Heart blinking animation from 1.7"), this.heartAnimation),
            new Zh(LC.b("Damage Animation"), LC.b("Hit tint on armor from 1.7"), this.damageAnimation)
         );
      if (!var4.is1_16AndUp()) {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Sneaking"), LC.b("Smooth sneaking from 1.7"), this.sneakingAnimation));
      }

      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Old Enchant Glint"), LC.b(""), this.oldEnchantGlint),
            new Zh(
               LC.b("1.8 Skins"),
               LC.b("Enables small arm skins for 1.8"),
               new MutableBoolean(!this.noSmallArms.getValue()),
               var1x -> this.noSmallArms.setValue(!var1x.getValue())
            )
         );
      if (var4.is1_8AndUp()) {
         var3.a(YJ.GENERAL)
            .a(
               new Zh(
                  LC.b("Titles"),
                  LC.b("Enables titles (large text at the center of the screen) that are normally not present on 1.7"),
                  new MutableBoolean(!this.removeTitles.getValue()),
                  var1x -> {
                     this.removeTitles.setValue(!var1x.getValue());
                     this.bdc();
                  }
               )
            );
      }

      var3.a(YJ.GENERAL)
         .a(
            new Zh(
               LC.b("Fix Ghost Liquid Blocks"),
               LC.b(
                  "Fixes water/lava blocks that appear on your client but aren't actually there on the server.\nHaving this option enabled might cause a slight delay between right clicking and the liquid actually being placed"
               ),
               this.fixLiquidPlace
            )
         );
      if (var4 == aBS.v1_8 || var4.is1_20AndUp()) {
         var3.fg(LC.b("Items"))
            .a(
               new Zh(LC.b("Item Hold"), LC.b("Item holding position (bows, swords, rods) from 1.7"), this.itemHeld),
               new Zh(LC.b("Item Switch"), LC.b("Item switching from 1.7"), this.itemSwitch),
               new Zh(LC.b("Block Hit"), LC.b("Block hitting animation for bows and swords from 1.7"), this.blockHit),
               new Zh(LC.b("Eating"), LC.b("Eat/drink animation from 1.7"), this.eatAnimation),
               new Zh(LC.b("Throwing"), LC.b("Thrown items (grounded/potions) from 1.7"), this.thrownItems),
               new Zh(LC.b("Fishing Rod"), LC.b("Fishing rod holding position from 1.7"), this.fishingRod),
               new Zh(LC.b("Sword Swing"), LC.b(""), this.swordSwing),
               new Zh(LC.b("Bow Animation"), LC.b(""), this.bowAnimation),
               new Zh(LC.b("Always Swing"), LC.b(""), this.alwaysSwing)
            );
      }

      if (var4 == aBS.v1_8) {
         var3.fg(LC.b("items"))
            .a(
               new Zh(LC.b("Left Hand"), LC.b(""), this.leftHanded),
               new Zh(
                  LC.b("Movable 1.8 Titles"),
                  LC.b("Allows you to change the position of the in game titles using the mod edit gui"),
                  this.movableTitles,
                  var1x -> this.childMods.forEach(var1xx -> var1xx.setEnabled(this.isMovableTitles()))
               )
            );
      }

      return var3.r(this);
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.childMods.forEach(var1x -> var1x.setEnabled(this.isMovableTitles()));
   }

   @Override
   public void reset() {
      this.itemHeld.setTrue();
      this.itemSwitch.setTrue();
      this.hitBox.setTrue();
      this.inventory.setTrue();
      this.blockHit.setTrue();
      this.heartAnimation.setTrue();
      this.damageAnimation.setTrue();
      this.sneakingAnimation.setTrue();
      this.eatAnimation.setTrue();
      this.thrownItems.setTrue();
      this.fishingRod.setTrue();
      this.swordSwing.setTrue();
      this.bowAnimation.setTrue();
      this.alwaysSwing.setTrue();
      this.removeTitles.setFalse();
      this.oldEnchantGlint.setTrue();
      this.leftHanded.setFalse();
      this.noSmallArms.setFalse();
      this.noShake.setFalse();
      this.fixLiquidPlace.setFalse();
      this.shakeIntensity = 100.0F;
      this.movableTitles.setValue(false);
      this.clearChildren();
      this.addTitleBoxes();
      this.bZj.setValue(0.0F);
      this.bZk.setValue(0.0F);
      this.bZl.setValue(0.0F);
      this.bZm.setValue(0.0F);
      this.bZn.setValue(0.0F);
      this.bZo.setValue(0.0F);
      super.reset();
   }

   @Override
   public net.badlion.a.h createDefaultBox() {
      return null;
   }

   public void dl(float var1) {
      if (!Float.isNaN(var1) && !Float.isInfinite(var1)) {
         this.bZi = var1;
      }
   }

   @Override
   public void handleForce(String var1, boolean var2) {
      super.handleForce(var1, var2);
      if ("shakeIntensity".equals(var1)) {
         this.bZp = !var2;
      }
   }

   public void bcF() {
      long var1 = System.nanoTime();
      float var3 = (float)(var1 - this.mC);
      this.mC = var1;
      float var4 = var3 / 1.0E9F * 20.0F;
      float var5 = this.bZi - this.bZh;
      int var6 = (int)(Math.abs(var5) / var5);
      float var7 = var4 * 0.06F;
      if (Math.abs(var5) < var7) {
         this.bZh = this.bZi;
      } else {
         this.bZh += var6 * var7;
      }
   }

   public float Zq() {
      return this.bZh;
   }

   @aBP
   public boolean hasLegacyHeartAnimation() {
      return this.isEnabled() && this.heartAnimation.isTrue();
   }

   public net.badlion.clientcommon.util.az bcG() {
      return this.blockHit;
   }

   public net.badlion.clientcommon.util.az bcH() {
      return this.bowAnimation;
   }

   public boolean hasLegacyDamageAnimation() {
      return this.isEnabled() && this.damageAnimation.isTrue();
   }

   public net.badlion.clientcommon.util.az bcI() {
      return this.damageAnimation;
   }

   public net.badlion.clientcommon.util.az bcJ() {
      return this.eatAnimation;
   }

   public net.badlion.clientcommon.util.az bcK() {
      return this.heartAnimation;
   }

   public net.badlion.clientcommon.util.az bcL() {
      return this.itemHeld;
   }

   public net.badlion.clientcommon.util.az bcM() {
      return this.sneakingAnimation;
   }

   public net.badlion.clientcommon.util.az bcN() {
      return this.thrownItems;
   }

   public net.badlion.clientcommon.util.az bcO() {
      return this.hitBox;
   }

   public net.badlion.clientcommon.util.az bcP() {
      return this.inventory;
   }

   public net.badlion.clientcommon.util.az bcQ() {
      return this.itemSwitch;
   }

   public net.badlion.clientcommon.util.az bcR() {
      return this.fishingRod;
   }

   public net.badlion.clientcommon.util.az bcS() {
      return this.swordSwing;
   }

   public net.badlion.clientcommon.util.az bcT() {
      return this.alwaysSwing;
   }

   public net.badlion.clientcommon.util.az bcU() {
      return this.removeTitles;
   }

   public boolean bcV() {
      return this.isEnabled() && this.oldEnchantGlint.isTrue();
   }

   public net.badlion.clientcommon.util.az bcW() {
      return this.oldEnchantGlint;
   }

   public net.badlion.clientcommon.util.az bcX() {
      return this.removeHitDelay;
   }

   public net.badlion.clientcommon.util.az bcY() {
      return this.fixLiquidPlace;
   }

   public net.badlion.clientcommon.util.az bcZ() {
      return this.leftHanded;
   }

   public net.badlion.clientcommon.util.az bda() {
      return this.noSmallArms;
   }

   public float bdb() {
      if (!this.isEnabled() || this.bZp) {
         return 1.0F;
      } else {
         return this.noShake.isTrue() ? 0.0F : this.shakeIntensity / 100.0F;
      }
   }

   public boolean isMovableTitles() {
      return net.badlion.a.db.getInstance().fr().is1_8() && this.isEnabled() && this.movableTitles.isTrue();
   }

   private void addTitleBoxes() {
      if (this.childMods.isEmpty()) {
         this.addChild(new axG(axF.TITLE));
         this.addChild(new axG(axF.SUBTITLE));
         if (this.isMovableTitles()) {
            this.childMods.forEach(var0 -> var0.setEnabled(true));
         }

         this.unlock();
      }
   }

   public void setTitle(axF var1, String var2, int var3) {
      if (var2 != null && var2.trim().isEmpty()) {
         var2 = null;
      }

      for (axG var5 : this.childMods) {
         if (var5.type == var1) {
            var5.setTitle(var2);
            var5.setAlpha(var3);
            break;
         }
      }
   }

   public void clearTitle(axF var1) {
      this.setTitle(var1, null, 0);
   }

   public void bdc() {
      for (axG var2 : this.childMods) {
         var2.setTitle(null);
         var2.setAlpha(0);
      }
   }

   public MutableFloat bdd() {
      return this.bZj;
   }

   public MutableFloat bde() {
      return this.bZk;
   }

   public MutableFloat bdf() {
      return this.bZl;
   }

   public MutableFloat bdg() {
      return this.bZm;
   }

   public MutableFloat bdh() {
      return this.bZn;
   }

   public MutableFloat bdi() {
      return this.bZo;
   }

   public static f bdj() {
      return net.badlion.a.db.getInstance().getActiveModProfile().getAnimations();
   }

   public static enum a {
      ITEM_HOLD(new Vector3f(-0.01F, -0.01F, -0.016F), new Vector3f(0.0F, 5.0F, 0.0F)),
      EATING(new Vector3f(-0.03F, -0.08F, 0.13F), new Vector3f(0.0F, 0.0F, 0.0F)),
      FISHING_ROD(new Vector3f(0.112F, 0.1F, -0.266F), new Vector3f(0.0F, 0.0F, 0.0F)),
      BOW_ANIMATION(new Vector3f(-0.05F, 0.044F, 0.018F), new Vector3f(0.0F, -5.0F, 0.0F));

      private final Vector3f position;
      private final Vector3f rotation;

      private a(Vector3f var3, Vector3f var4) {
         this.position = var3;
         this.rotation = var4;
      }

      public Vector3f getPosition() {
         return this.position;
      }

      public Vector3f getRotation() {
         return this.rotation;
      }
   }
}
