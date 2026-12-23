package net.badlion.a;
import mc.*;

import java.util.function.Function;

public enum aml {
   CHEST(true, new aCN(-16711936), var0 -> var0.secretRoutesDisableSecret.isFalse(), LC.cW("Open")),
   SKULL(true, new aCN(-16711936), var0 -> var0.secretRoutesDisableSecret.isFalse(), LC.cW("Click")),
   LEVER(true, new aCN(-256), var0 -> var0.secretRoutesDisableLever.isFalse(), LC.cW("Flick")),
   MUSHROOM(true, new aCN(-256), var0 -> var0.secretRoutesDisableMisc.isFalse(), LC.cW("Click")),
   ITEM_DROP(true, new aCN(-16711936), var0 -> var0.secretRoutesDisableSecret.isFalse(), LC.cW("Item Drop")),
   BAT(false, new aCN(-16711936), var0 -> var0.secretRoutesDisableSecret.isFalse(), LC.cW("Bat")),
   TNT(false, new aCN(-65536), var0 -> var0.secretRoutesDisableSuperboom.isFalse(), LC.cW("Tnt")),
   ETHERWARP(false, new aCN(-16776961), var0 -> var0.secretRoutesDisableEtherwarp.isFalse(), LC.cW("Etherwarp")),
   BREAK_BLOCK(false, new aCN(-65281), var0 -> var0.secretRoutesDisableBlock.isFalse(), LC.cW("Break")),
   PEARL(false, new aCN(-16755456), var0 -> var0.secretRoutesDisablePearls.isFalse(), LC.cW("Pearl"));

   private final boolean seperatesSections;
   private final aCN color;
   private final aCN colorAlpha;
   private final Function<ais, Boolean> shouldRenderSetting;
   private final String text;

   private aml(boolean var3, aCN var4, Function<ais, Boolean> var5, String var6) {
      this.seperatesSections = var3;
      this.color = var4;
      this.colorAlpha = var4.brk().dL(0.39215687F);
      this.shouldRenderSetting = var5;
      this.text = var6;
   }

   public boolean isSectionSeporator() {
      return this.seperatesSections;
   }

   public aCN getColor() {
      return this.color;
   }

   public aCN getColorAlpha() {
      return this.colorAlpha;
   }

   public boolean shouldRender() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return this.shouldRenderSetting.apply(var1);
   }

   public String getText() {
      return LC.translate(this.text);
   }
}
