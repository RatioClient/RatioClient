package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.Vw;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zk;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class b extends Ys {
   @aBP
   private final net.badlion.clientcommon.util.az animalHitBoxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az itemDropHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az monsterHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az playerHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az projectileHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az itemFrameHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az hideStuckArrows = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az fireballHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az witherskullHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az arrowHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az fireworkrocketHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az snowballHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az xporbHitboxesEnabled = new net.badlion.clientcommon.util.az(true);
   @aBX(
      bpW = "3.5"
   )
   @aBP
   private final net.badlion.clientcommon.util.az player1_7HitboxesEnabled = new net.badlion.clientcommon.util.az(false);
   @aBP
   private aCN mainHitboxColor = new aCN(-1);
   @aBP
   private aCN animalHitboxColor = new aCN(-1);
   @aBP
   private aCN itemDropHitboxColor = new aCN(-1);
   @aBP
   private aCN itemFrameHitboxColor = new aCN(-1);
   @aBP
   private aCN monsterHitboxColor = new aCN(-1);
   @aBP
   private aCN playerHitboxColor = new aCN(-1);
   @aBP
   private aCN projectileHitboxColor = new aCN(-1);
   @aBP
   private aCN fireballHitboxColor = new aCN(-1);
   @aBP
   private aCN snowballHitboxColor = new aCN(-1);
   @aBP
   private aCN witherskullHitboxColor = new aCN(-1);
   @aBP
   private aCN arrowHitboxColor = new aCN(-1);
   @aBP
   private aCN fireworkrocketHitboxColor = new aCN(-1);
   @aBP
   private aCN xporbHitboxColor = new aCN(-1);
   @aBP
   private MutableFloat mainHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat projectileHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat fireballHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat snowballHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat witherSkullHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat arrowHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat animalHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat itemDropHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat monsterHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat playerHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat fireworkHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat xpOrbHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableFloat itemFrameHitboxSize = new MutableFloat(2.0F);
   @aBP
   private MutableBoolean requireMaxDistanceForRendering = new MutableBoolean(false);
   @aBP
   private MutableFloat maxDistanceForRendering = new MutableFloat(50.0F);
   protected static Set<Double> arrows = new HashSet<>();

   public b() {
      super(LC.cW("Hitboxes"), LC.cW("Display hitboxes on various entities in-game"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(111, 78);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013896380-Hitboxes-Mod");
      this.names.add("Lines");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.offsetX = -2;
      super.init();
   }

   @Override
   public void reset() {
      this.animalHitBoxesEnabled.setValue(true);
      this.itemDropHitboxesEnabled.setValue(true);
      this.monsterHitboxesEnabled.setValue(true);
      this.playerHitboxesEnabled.setValue(true);
      this.player1_7HitboxesEnabled.setValue(false);
      this.projectileHitboxesEnabled.setValue(true);
      this.itemFrameHitboxesEnabled.setValue(true);
      this.hideStuckArrows.setValue(false);
      this.fireballHitboxesEnabled.setValue(true);
      this.witherskullHitboxesEnabled.setValue(true);
      this.arrowHitboxesEnabled.setValue(true);
      this.fireworkrocketHitboxesEnabled.setValue(true);
      this.snowballHitboxesEnabled.setValue(true);
      this.xporbHitboxesEnabled.setValue(true);
      this.fireballHitboxColor = new aCN(-1);
      this.snowballHitboxColor = new aCN(-1);
      this.witherskullHitboxColor = new aCN(-1);
      this.arrowHitboxColor = new aCN(-1);
      this.fireworkrocketHitboxColor = new aCN(-1);
      this.xporbHitboxColor = new aCN(-1);
      this.mainHitboxColor = new aCN(-1);
      this.animalHitboxColor = new aCN(-1);
      this.itemDropHitboxColor = new aCN(-1);
      this.itemFrameHitboxColor = new aCN(-1);
      this.monsterHitboxColor = new aCN(-1);
      this.playerHitboxColor = new aCN(-1);
      this.projectileHitboxColor = new aCN(-1);
      this.xporbHitboxColor = new aCN(-1);
      this.mainHitboxSize = new MutableFloat(2.0F);
      this.projectileHitboxSize = new MutableFloat(2.0F);
      this.fireballHitboxSize = new MutableFloat(2.0F);
      this.snowballHitboxSize = new MutableFloat(2.0F);
      this.witherSkullHitboxSize = new MutableFloat(2.0F);
      this.arrowHitboxSize = new MutableFloat(2.0F);
      this.animalHitboxSize = new MutableFloat(2.0F);
      this.itemDropHitboxSize = new MutableFloat(2.0F);
      this.monsterHitboxSize = new MutableFloat(2.0F);
      this.playerHitboxSize = new MutableFloat(2.0F);
      this.fireworkHitboxSize = new MutableFloat(2.0F);
      this.xpOrbHitboxSize = new MutableFloat(2.0F);
      this.itemFrameHitboxSize = new MutableFloat(2.0F);
      this.requireMaxDistanceForRendering.setValue(false);
      this.maxDistanceForRendering = new MutableFloat(50.0F);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      if (net.badlion.a.db.getInstance().fr() == aBS.v1_7 && this.isPlayerHitboxesEnabled()) {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Vanilla F5 Hitbox"), this.player1_7HitboxesEnabled));
      }

      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Hide Stuck Arrows"), this.hideStuckArrows),
            new Zj(LC.b("Main Hitbox Color"), this.mainHitboxColor).aoK(),
            new Zl(LC.b("Main Hitbox Size"), this.mainHitboxSize, 1.0F, 10.0F, 0.1F),
            new Zh(LC.b("Require Max Showable Distance"), this.requireMaxDistanceForRendering, this.refreshSettingsPageCallback())
         );
      if (this.requireMaxDistanceForRendering.booleanValue()) {
         var3.a(YJ.GENERAL).a(new Zl(LC.b("Max Showable Hitbox Distance"), this.maxDistanceForRendering, 1.0F, 300.0F, 1.0F));
      }

      YQ var4 = var3.fg(LC.b("Entities"));
      String var5 = LC.b("Use slider for hitbox thickness");
      this.addEntry(var4, LC.b("Projectile Hitbox"), var5, this.projectileHitboxesEnabled, this.projectileHitboxColor, this.projectileHitboxSize);
      this.addEntry(var4, LC.b("Arrow Hitbox"), var5, this.arrowHitboxesEnabled, this.arrowHitboxColor, this.arrowHitboxSize);
      this.addEntry(var4, LC.b("Players Hitbox"), var5, this.playerHitboxesEnabled, this.playerHitboxColor, this.playerHitboxSize);
      this.addEntry(var4, LC.b("Passive Hitbox"), var5, this.animalHitBoxesEnabled, this.animalHitboxColor, this.animalHitboxSize);
      this.addEntry(var4, LC.b("Monsters Hitbox"), var5, this.monsterHitboxesEnabled, this.monsterHitboxColor, this.monsterHitboxSize);
      this.addEntry(var4, LC.b("Fireballs Hitbox"), var5, this.fireballHitboxesEnabled, this.fireballHitboxColor, this.fireballHitboxSize);
      this.addEntry(var4, LC.b("Snowballs Hitbox"), var5, this.snowballHitboxesEnabled, this.snowballHitboxColor, this.snowballHitboxSize);
      this.addEntry(var4, LC.b("Wither Skulls Hitbox"), var5, this.witherskullHitboxesEnabled, this.witherskullHitboxColor, this.witherSkullHitboxSize);
      this.addEntry(var4, LC.b("Item Drops Hitbox"), var5, this.itemDropHitboxesEnabled, this.itemDropHitboxColor, this.itemDropHitboxSize);
      this.addEntry(var4, LC.b("Fireworks Hitbox"), var5, this.fireworkrocketHitboxesEnabled, this.fireworkrocketHitboxColor, this.fireworkHitboxSize);
      this.addEntry(var4, LC.b("XP Orbs Hitbox"), var5, this.xporbHitboxesEnabled, this.xporbHitboxColor, this.xpOrbHitboxSize);
      this.addEntry(var4, LC.b("Item Frames Hitbox"), var5, this.itemFrameHitboxesEnabled, this.itemFrameHitboxColor, this.itemFrameHitboxSize);
      this.mainHitboxColor.init();
      this.animalHitboxColor.init();
      this.itemDropHitboxColor.init();
      this.itemFrameHitboxColor.init();
      this.monsterHitboxColor.init();
      this.playerHitboxColor.init();
      this.projectileHitboxColor.init();
      this.fireballHitboxColor.init();
      this.snowballHitboxColor.init();
      this.witherskullHitboxColor.init();
      this.arrowHitboxColor.init();
      this.fireworkrocketHitboxColor.init();
      this.xporbHitboxColor.init();
      return var3.r(this);
   }

   private YQ addEntry(YQ var1, String var2, String var3, net.badlion.clientcommon.util.az var4, aCN var5, MutableFloat var6) {
      var1.a(new Zk(var2, var3, var6, 1.0F, 10.0F, 0.1F).C(var5).P(var4));
      return var1;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.mainHitboxColor.awq();
         this.animalHitboxColor.awq();
         this.itemDropHitboxColor.awq();
         this.itemFrameHitboxColor.awq();
         this.monsterHitboxColor.awq();
         this.playerHitboxColor.awq();
         this.projectileHitboxColor.awq();
         this.fireballHitboxColor.awq();
         this.snowballHitboxColor.awq();
         this.witherskullHitboxColor.awq();
         this.arrowHitboxColor.awq();
         this.fireworkrocketHitboxColor.awq();
         this.xporbHitboxColor.awq();
      }

      super.onEvent(var1);
   }

   public static double getDistanceToEntity(UI var0) {
      Vw var1 = net.badlion.a.db.minecraft.getRenderManager();
      double var2 = var0.lO() - var1.acs();
      double var4 = var0.lP() - var1.act();
      double var6 = var0.lQ() - var1.acu();
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   public boolean isAnimalHitBoxesEnabled() {
      return this.animalHitBoxesEnabled.booleanValue();
   }

   public boolean isItemDropHitboxesEnabled() {
      return this.itemDropHitboxesEnabled.booleanValue();
   }

   public boolean isMonsterHitboxesEnabled() {
      return this.monsterHitboxesEnabled.booleanValue();
   }

   public boolean isPlayerHitboxesEnabled() {
      return this.playerHitboxesEnabled.booleanValue();
   }

   public boolean isPlayer1_7HitboxesEnabled() {
      return this.player1_7HitboxesEnabled.booleanValue();
   }

   public boolean isProjectileHitboxesEnabled() {
      return this.projectileHitboxesEnabled.booleanValue();
   }

   public boolean isItemFrameHitboxesEnabled() {
      return this.itemFrameHitboxesEnabled.booleanValue();
   }

   public boolean isHideStuckArrows() {
      return this.hideStuckArrows.booleanValue();
   }

   public boolean isFireballHitboxesEnabled() {
      return this.fireballHitboxesEnabled.booleanValue();
   }

   public boolean isWitherskullHitboxesEnabled() {
      return this.witherskullHitboxesEnabled.booleanValue();
   }

   public boolean isArrowHitboxesEnabled() {
      return this.arrowHitboxesEnabled.booleanValue();
   }

   public boolean isFireworkrocketHitboxesEnabled() {
      return this.fireworkrocketHitboxesEnabled.booleanValue();
   }

   public boolean isSnowballHitboxesEnabled() {
      return this.snowballHitboxesEnabled.booleanValue();
   }

   public boolean isXporbHitboxesEnabled() {
      return this.xporbHitboxesEnabled.booleanValue();
   }

   public aCN getMainHitboxColor() {
      return this.mainHitboxColor;
   }

   public aCN getAnimalHitboxColor() {
      return this.animalHitboxColor;
   }

   public aCN getItemDropHitboxColor() {
      return this.itemDropHitboxColor;
   }

   public aCN getItemFrameHitboxColor() {
      return this.itemFrameHitboxColor;
   }

   public aCN getMonsterHitboxColor() {
      return this.monsterHitboxColor;
   }

   public aCN getPlayerHitboxColor() {
      return this.playerHitboxColor;
   }

   public aCN getProjectileHitboxColor() {
      return this.projectileHitboxColor;
   }

   public aCN getFireballHitboxColor() {
      return this.fireballHitboxColor;
   }

   public aCN getSnowballHitboxColor() {
      return this.snowballHitboxColor;
   }

   public aCN getWitherskullHitboxColor() {
      return this.witherskullHitboxColor;
   }

   public aCN getArrowHitboxColor() {
      return this.arrowHitboxColor;
   }

   public aCN getFireworkrocketHitboxColor() {
      return this.fireworkrocketHitboxColor;
   }

   public aCN getXporbHitboxColor() {
      return this.xporbHitboxColor;
   }

   public MutableFloat getMainHitboxSize() {
      return this.mainHitboxSize;
   }

   public MutableFloat getProjectileHitboxSize() {
      return this.projectileHitboxSize;
   }

   public MutableFloat getFireballHitboxSize() {
      return this.fireballHitboxSize;
   }

   public MutableFloat getSnowballHitboxSize() {
      return this.snowballHitboxSize;
   }

   public MutableFloat getWitherSkullHitboxSize() {
      return this.witherSkullHitboxSize;
   }

   public MutableFloat getArrowHitboxSize() {
      return this.arrowHitboxSize;
   }

   public MutableFloat getAnimalHitboxSize() {
      return this.animalHitboxSize;
   }

   public MutableFloat getItemDropHitboxSize() {
      return this.itemDropHitboxSize;
   }

   public MutableFloat getMonsterHitboxSize() {
      return this.monsterHitboxSize;
   }

   public MutableFloat getPlayerHitboxSize() {
      return this.playerHitboxSize;
   }

   public MutableFloat getFireworkHitboxSize() {
      return this.fireworkHitboxSize;
   }

   public MutableFloat getXpOrbHitboxSize() {
      return this.xpOrbHitboxSize;
   }

   public MutableFloat getItemFrameHitboxSize() {
      return this.itemFrameHitboxSize;
   }

   public MutableBoolean getRequireMaxDistanceForRendering() {
      return this.requireMaxDistanceForRendering;
   }

   public MutableFloat getMaxDistanceForRendering() {
      return this.maxDistanceForRendering;
   }
}
