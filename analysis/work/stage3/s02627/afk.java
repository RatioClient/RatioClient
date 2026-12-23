package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;

public class afk {
   private final asu enchant;
   private final String customEnchantName;
   private final aCN defaultColor;
   private final aCN maxColor;
   private final aCN hyperMaxColor;
   private final int maxLevel;
   private final int bba;
   private final boolean bbb;
   private final Pattern pattern;

   public afk(asu var1, String var2, aCN var3, aCN var4, aCN var5, int var6, int var7, boolean var8) {
      this.enchant = var1;
      this.customEnchantName = var2;
      this.defaultColor = var3;
      this.maxColor = var4;
      this.hyperMaxColor = var5;
      this.maxLevel = var6;
      this.bba = var7;
      this.bbb = var8;
      if (this.enchant != asu.CUSTOM) {
         this.pattern = this.enchant.getPattern();
      } else {
         this.pattern = Pattern.compile("(?:, |^)(?<enchantName>" + this.customEnchantName + ") ([0-9IVXLCDM]+(?:,|))");
      }
   }

   public asu awZ() {
      return this.enchant;
   }

   public boolean eT(int var1) {
      return var1 >= this.bba && this.bbb;
   }

   public Pattern getPattern() {
      return this.pattern;
   }

   public aCN eU(int var1) {
      if (var1 >= this.bba) {
         return this.hyperMaxColor;
      } else {
         return var1 >= this.maxLevel ? this.maxColor : this.defaultColor;
      }
   }

   public String getDisplayName() {
      return this.enchant == asu.CUSTOM ? this.customEnchantName : this.enchant.getDisplayName();
   }
}
