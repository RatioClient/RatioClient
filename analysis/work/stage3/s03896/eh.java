package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class eh {
   @Deprecated
   private net.badlion.clientcommon.util.al<Float> guiScaling = new net.badlion.clientcommon.util.al<>(100.0F);
   private net.badlion.clientcommon.util.ak textShadow = new net.badlion.clientcommon.util.ak(true);
   private net.badlion.clientcommon.util.ak fancyFont = new net.badlion.clientcommon.util.ak(false);
   private net.badlion.clientcommon.util.ak vanillaFont = new net.badlion.clientcommon.util.ak(false);
   private net.badlion.clientcommon.util.aj prefixColor = new net.badlion.clientcommon.util.aj(-22016);
   private net.badlion.clientcommon.util.aj bracketsColor = new net.badlion.clientcommon.util.aj(-5592406);
   private net.badlion.clientcommon.util.aj valueColor = new net.badlion.clientcommon.util.aj(-1);
   private net.badlion.clientcommon.util.aj underlineColor = new net.badlion.clientcommon.util.aj(-8882056);
   private net.badlion.clientcommon.util.aj italicColor = new net.badlion.clientcommon.util.aj(-8882056);
   private net.badlion.clientcommon.util.aj boldColor = new net.badlion.clientcommon.util.aj(-8882056);
   private net.badlion.clientcommon.util.al<gc> formattingMode = new net.badlion.clientcommon.util.al<>(gc.MODE_1);
   private net.badlion.clientcommon.util.ak showPrefix = new net.badlion.clientcommon.util.ak(true);
   private net.badlion.clientcommon.util.aj textBracketsColor = new net.badlion.clientcommon.util.aj(-1, false);

   public eh() {
      this.textBracketsColor.P(new aCN(-1, false));
   }

   public net.badlion.clientcommon.util.ak jl() {
      return this.textShadow;
   }

   public net.badlion.clientcommon.util.ak jm() {
      return this.fancyFont;
   }

   public net.badlion.clientcommon.util.ak jn() {
      return this.vanillaFont;
   }

   public MutableBoolean jp() {
      if (db.eX()) {
         dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         return var1.getLiteTextShadow();
      } else {
         return this.textShadow;
      }
   }

   public MutableBoolean iG() {
      if (db.eX()) {
         dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         return var1.getLiteFancyFont();
      } else {
         return this.fancyFont;
      }
   }

   public MutableBoolean jq() {
      if (db.eX()) {
         dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         return var1.getLiteVanillaFont();
      } else {
         return this.vanillaFont;
      }
   }

   public net.badlion.clientcommon.util.aj jJ() {
      return this.prefixColor;
   }

   public net.badlion.clientcommon.util.aj jj() {
      return this.bracketsColor;
   }

   public net.badlion.clientcommon.util.aj jK() {
      return this.valueColor;
   }

   public net.badlion.clientcommon.util.aj jL() {
      return this.underlineColor;
   }

   public net.badlion.clientcommon.util.aj jM() {
      return this.italicColor;
   }

   public net.badlion.clientcommon.util.aj jN() {
      return this.boldColor;
   }

   public net.badlion.clientcommon.util.al<gc> jO() {
      return this.formattingMode;
   }

   public net.badlion.clientcommon.util.ak jP() {
      return this.showPrefix;
   }

   public net.badlion.clientcommon.util.aj jQ() {
      return this.textBracketsColor;
   }

   public eh jR() {
      eh var1 = new eh();
      var1.guiScaling.a(this.guiScaling);
      var1.textShadow.ao(this.textShadow);
      var1.fancyFont.ao(this.fancyFont);
      var1.vanillaFont.ao(this.vanillaFont);
      var1.prefixColor.P(this.prefixColor);
      var1.bracketsColor.P(this.bracketsColor);
      var1.valueColor.P(this.valueColor);
      var1.underlineColor.P(this.underlineColor);
      var1.italicColor.P(this.italicColor);
      var1.boldColor.P(this.boldColor);
      var1.formattingMode.a(this.formattingMode);
      var1.showPrefix.ao(this.showPrefix);
      var1.textBracketsColor.P(this.textBracketsColor);
      return var1;
   }
}
