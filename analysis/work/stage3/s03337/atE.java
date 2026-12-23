package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class atE extends net.badlion.clientcommon.mods.render.aO<atO> {
   @aBP
   private atE.a armorMode = atE.a.BOTH;
   @aBP
   private net.badlion.a.aui armorOrientation = net.badlion.a.aui.VERTICAL;
   @aBP
   private auj durabilityTextPosition = auj.RIGHT;
   @aBP
   private aCN colorItemName = new aCN(-1);
   @aBP
   private aCN colorSixtyPercent = new aCN(-1);
   @aBP
   private aCN colorFortyPercent = new aCN(-256);
   @aBP
   private aCN colorTenPercent = new aCN(-52480);
   @aBP
   private aCN colorZeroPercent = new aCN(-65536);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private aCN vanillaBgColor = new aCN(-16777216);
   @aBP
   private final net.badlion.clientcommon.util.az fancyFont = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az hideDurabilityForUnbreakables = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az showMaxDurability = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az showPercentage = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az handPiece = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az bootPiece = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az leggingPiece = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az chestPiece = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az helmetPiece = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az offHandPiece = new net.badlion.clientcommon.util.az(false);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   private final net.badlion.clientcommon.util.az vanillaBackground = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final MutableBoolean showItemName = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showTotalInInv = new MutableBoolean(false);
   @aBP
   private dO graphicModeSettings = new dO().B(false);
   private final transient net.badlion.clientcommon.mods.render.aO.a<atO> cfn = new atF(this);

   public atE() {
      super(LC.cW("Armor Status"), LC.cW("Display your armor durability"), false, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991339-Armor-Status-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(104, 88);
      this.names.addAll(Arrays.asList("Armour Status", "Equipment"));
      this.forceAddMod = true;
   }

   @Override
   public LinkedList<atO> getDefaultChildren() {
      LinkedList var1 = new LinkedList();
      var1.add(new atO(atE.b.HAND));
      var1.add(new atO(atE.b.FEET));
      var1.add(new atO(atE.b.LEGGINGS));
      var1.add(new atO(atE.b.CHEST));
      var1.add(new atO(atE.b.HELMET));
      var1.add(new atO(atE.b.OFFHAND));
      return var1;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      if (this.childMods.size() != 6) {
         Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
         List var2 = var1.getAllMods();
         if (this.locked.booleanValue()) {
            var1.unregisterBox(this.box);
         }

         for (net.badlion.clientcommon.mods.render.bF var4 : this.childMods) {
            var1.unregisterBox(var4.mz());
            var2.remove(var4);
         }

         this.registeredChildren = false;
         this.childMods = null;
         this.registerChildren();
         db.jZ = db.jZ + "AM: C<6, C=" + this.childMods.size();
      }

      if (this.handPiece == null) {
         db.jZ = db.jZ + "AM: HP = NULL";
      }

      if (this.bootPiece == null) {
         db.jZ = db.jZ + "AM: BP = NULL";
      }

      if (this.leggingPiece == null) {
         db.jZ = db.jZ + "AM: LP = NULL";
      }

      if (this.chestPiece == null) {
         db.jZ = db.jZ + "AM: CP = NULL";
      }

      if (this.helmetPiece == null) {
         db.jZ = db.jZ + "AM: HLP = NULL";
      }

      if (this.offHandPiece == null) {
         db.jZ = db.jZ + "AM: OFH = NULL";
      }

      if (!db.getInstance().fr().is1_12AndUp()) {
         this.childMods.get(5).gu(false);
         this.offHandPiece.Z(false);
      } else {
         this.childMods.get(5).gu(true);
      }

      this.childMods.get(0).a(this.handPiece);
      this.childMods.get(1).a(this.bootPiece);
      this.childMods.get(2).a(this.leggingPiece);
      this.childMods.get(3).a(this.chestPiece);
      this.childMods.get(4).a(this.helmetPiece);
      this.childMods.get(5).a(this.offHandPiece);
      this.childMods.get(0).a(atE.b.HAND);
      this.childMods.get(1).a(atE.b.FEET);
      this.childMods.get(2).a(atE.b.LEGGINGS);
      this.childMods.get(3).a(atE.b.CHEST);
      this.childMods.get(4).a(atE.b.HELMET);
      this.childMods.get(5).a(atE.b.OFFHAND);
      super.init();
      if (this.firstLoaded) {
         this.firstLoaded = false;
         this.reset();
      }
   }

   @Override
   public void reset() {
      this.graphicModeSettings = db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
      this.graphicModeSettings.jg().setEnabled(false);
      this.vanillaBackground.setValue(false);
      this.armorMode = atE.a.BOTH;
      this.armorOrientation = net.badlion.a.aui.VERTICAL;
      this.durabilityTextPosition = auj.RIGHT;
      this.fancyFont.setValue(false);
      this.hideDurabilityForUnbreakables.setValue(false);
      this.showMaxDurability.setValue(false);
      this.showPercentage.setValue(false);
      this.handPiece.setFalse();
      this.bootPiece.setFalse();
      this.leggingPiece.setFalse();
      this.chestPiece.setFalse();
      this.helmetPiece.setFalse();
      this.offHandPiece.setFalse();
      if (this.isEnabled()) {
         for (atO var2 : this.childMods) {
            var2.setEnabled(true);
         }
      }

      this.colorItemName = new aCN(-1);
      this.colorSixtyPercent = new aCN(-1);
      this.colorFortyPercent = new aCN(-256);
      this.colorTenPercent = new aCN(-52480);
      this.colorZeroPercent = new aCN(-65536);
      this.vanillaBgColor = new aCN(-16777216);
      this.showItemName.setFalse();
      this.showTotalInInv.setFalse();
      super.reset();
      if (!db.getInstance().fr().is1_12AndUp()) {
         this.childMods.get(5).setEnabled(false);
         this.offHandPiece.Z(false);
      } else {
         this.childMods.get(5).gu(true);
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      atG var4 = new atG(this);
      var3.a(YJ.GENERAL)
         .a(
            new Ze<>(LC.b("Display Mode"), this.armorMode, atE.a.values(), new atK(this)),
            new Ze<>(LC.b("Display Orientation"), this.armorOrientation, net.badlion.a.aui.values(), new atL(this)),
            new Ze<>(LC.b("Durability Position"), this.durabilityTextPosition, auj.values(), new atM(this)),
            new Zh(LC.b("Locked Mode"), this.locked, new atH(this)),
            new Zh(LC.b("Max Durability"), this.showMaxDurability, var4),
            new Zh(LC.b("Percentage"), this.showPercentage, new atI(this)),
            new Zh(LC.b("Item Names"), this.showItemName, new atJ(this)),
            new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo(), var1x -> {
               for (atO var3x : this.childMods) {
                  var3x.getGraphicModeSettings().jo().setValue(var1x.booleanValue());
               }
            })
         );
      var3.a(YJ.COLOR)
         .a(
            new Zj(LC.b("Background"), this.graphicModeSettings.jg()).eA(true).aoL(),
            new Zj(LC.b("Item Name"), this.colorItemName).eA(true),
            new Zj(LC.b("Durability"), this.colorSixtyPercent).eA(true),
            new Zj(LC.b("40% Damage"), this.colorFortyPercent).eA(true),
            new Zj(LC.b("10% Damage"), this.colorTenPercent).eA(true),
            new Zj(LC.b("0% Damage"), this.colorZeroPercent).eA(true),
            new Zj(LC.b("Vanilla Background Color"), this.vanillaBgColor).eA(true).aoL()
         );
      FC var5 = new FC(this, var2, this.childMods, null, null);
      var5.E(new atN(this));
      var3.fg(LC.b("Items")).b(LC.b("Customization Options"), var5);
      var3.a(YJ.ADVANCED)
         .a(
            new Zh(LC.b("Show Total Inventory Item Count"), this.showTotalInInv),
            new Zh(LC.b("Hide durability for unbreakable item"), this.hideDurabilityForUnbreakables, var4),
            new Zh(LC.b("Vanilla Background"), this.vanillaBackground),
            db.eX() ? null : new Zh(LC.b("Badlion Font"), this.getGraphicModeSettings().iG())
         );
      return var3.r(this);
   }

   public void bgA() {
      boolean var1 = this.isLocked() && this.box != null && this.box instanceof h;
      float var2 = 0.0F;
      float var3 = 0.0F;
      if (var1) {
         var2 = this.box.getX();
         var3 = this.box.getY();
         this.unlock();
      }

      for (atO var5 : this.childMods) {
         if (var5.isEnabled()) {
            f var6 = var5.aDS();
            f var7 = var5.mz();
            if (var6 != null && var7 != null) {
               double var8 = (double)var7.getWidth() / var6.getWidth();
               double var10 = (double)var7.getHeight() / var6.getHeight();
               var5.bak();
               if (var7 instanceof i) {
                  gy.a((i)var7);
                  var7 = var5.mz();
               }

               var7.setSize((int)Math.round(var6.getWidth() * var8), (int)Math.round(var6.getHeight() * var10));
            }
         }
      }

      if (var1) {
         this.locked.setValue(true);
         this.bgB();
         this.lock(this.cfn);
         if (this.box != null) {
            db.getInstance().fD().mV().a(this.box, var2, var3);
         }
      }
   }

   public void bgB() {
      if (this.locked.booleanValue()) {
         Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
         if (this.box != null) {
            var1.unregisterBox(this.box);
            var1.removeBox(this.box);
         } else {
            for (net.badlion.clientcommon.mods.render.bF var3 : this.childMods) {
               if (var3.isEnabled()) {
                  if (var3.mz() instanceof i) {
                     gy.a((i)var3.mz());
                  }

                  var1.unregisterBox(var3.mz());
                  var1.removeBox(var3.mz());
                  var3.g(null);
               }
            }
         }

         h var8 = this.createDefaultBox();
         if (var8 != null) {
            this.box = var8;
            var1.registerBox(this.box);
         }
      } else if (this.box != null) {
         Yl var7 = db.getInstance().getWrapper().getActiveModProfile();
         var7.unregisterBox(this.box);
         var7.removeBox(this.box);

         for (net.badlion.clientcommon.mods.render.bF var10 : this.childMods) {
            f var4 = var10.mz();
            l var5 = l.fromDisplay(var4.getX(), var4.getY());
            net.badlion.a.b var6 = new net.badlion.a.b(
               var5,
               var5.getRelativeX(var4.getX(), var4.getWidth()),
               var5.getRelativeY(var4.getY(), var4.getHeight()),
               var4.getWidth(),
               var4.getHeight(),
               db.minecraft.UH(),
               db.minecraft.UI()
            );
            var6.setIdentifier(var10.getBoxId());
            var10.g(var6);
            var7.registerBox(var6);
         }

         this.box = null;
      }
   }

   @Override
   public h createDefaultBox() {
      if (this.isEnabled()) {
         float var1 = 0.0F;
         float var2 = 0.0F;
         ArrayList var3 = new ArrayList();

         for (net.badlion.clientcommon.mods.render.bF var5 : this.childMods) {
            if (var5.isEnabled()) {
               var3.add(var5);
               var1 = var5.aDS().getWidth() * 3.0F;
               var2 = var5.aDS().getHeight() * 3.0F;
            }
         }

         ArrayList var11 = new ArrayList();
         float var12 = 1.0F / var3.size();
         float var6 = 0.0F;
         boolean var7 = this.armorOrientation == net.badlion.a.aui.VERTICAL;

         for (ListIterator var8 = var3.listIterator(var3.size()); var8.hasPrevious(); var6 += var12) {
            net.badlion.clientcommon.mods.render.bF var9 = (net.badlion.clientcommon.mods.render.bF)var8.previous();
            i var10 = new i(var7 ? 0.0F : var6, var7 ? var6 : 0.0F, var7 ? 1.0F : var12, var7 ? var12 : 1.0F);
            var10.setIdentifier(var9.getBoxId());
            var11.add(var10);
            var9.g(var10);
         }

         h var13 = new h(var11, l.MIDDLE_LEFT, 0.0F, 0.6333333F, var7 ? var1 : var1 * var3.size(), var7 ? var2 * var3.size() : var2, 1920, 1080);
         var13.setIdentifier(this.getBoxId());
         var13.setEditable(false);
         return var13;
      } else {
         return null;
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.colorItemName.awq();
         this.graphicModeSettings.jg().awq();
         this.colorSixtyPercent.awq();
         this.colorFortyPercent.awq();
         this.colorTenPercent.awq();
         this.colorZeroPercent.awq();
         if (this.showItemName.isTrue() && this.graphicModeSettings.jg().isEnabled()) {
            this.graphicModeSettings.jg().setEnabled(false);
         }
      }

      super.onEvent(var1);
   }

   public aCN Ic() {
      return this.graphicModeSettings.jg();
   }

   public net.badlion.clientcommon.util.az bgC() {
      return this.hideDurabilityForUnbreakables;
   }

   public MutableBoolean bgD() {
      return this.showItemName;
   }

   public MutableBoolean bgE() {
      return this.showTotalInInv;
   }

   public atE.a bgF() {
      return this.armorMode;
   }

   public net.badlion.a.aui bgG() {
      return this.armorOrientation;
   }

   public auj bgH() {
      return this.durabilityTextPosition;
   }

   public MutableBoolean bgI() {
      return this.showMaxDurability;
   }

   public MutableBoolean bgJ() {
      return this.showPercentage;
   }

   public aCN bgK() {
      return this.colorZeroPercent;
   }

   public aCN bgL() {
      return this.colorTenPercent;
   }

   public aCN bgM() {
      return this.colorFortyPercent;
   }

   public aCN bgN() {
      return this.colorSixtyPercent;
   }

   public aCN bgO() {
      return this.colorItemName;
   }

   public dO getGraphicModeSettings() {
      return this.graphicModeSettings;
   }

   public net.badlion.clientcommon.util.az bgP() {
      return this.vanillaBackground;
   }

   public aCN bgQ() {
      return this.vanillaBgColor;
   }

   public boolean bgR() {
      return (this.durabilityTextPosition == auj.LEFT || this.durabilityTextPosition == auj.RIGHT) && this.armorMode != atE.a.BAR;
   }

   public static enum a {
      DURABILITY(LC.cW("Durability")),
      BAR(LC.cW("Bar")),
      BOTH(LC.cW("Both"));

      private final String niceName;

      private a(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }

   public static enum b {
      HAND("Main Hand"),
      FEET("Boots"),
      LEGGINGS("Leggings"),
      CHEST("Chestplate"),
      HELMET("Helmet"),
      OFFHAND("Offhand");

      private final String fancyName;

      private b(String var3) {
         this.fancyName = var3;
      }

      public String getFancyName() {
         return this.fancyName;
      }
   }
}
