package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class dO {
   private net.badlion.clientcommon.util.aj backgroundColor = new net.badlion.clientcommon.util.aj(Integer.MIN_VALUE);
   private net.badlion.clientcommon.util.aj backgroundBorderColor = new net.badlion.clientcommon.util.aj(-1);
   private net.badlion.clientcommon.util.aj textColor;
   private net.badlion.clientcommon.util.aj brackets;
   private net.badlion.clientcommon.util.ak showColon;
   private net.badlion.clientcommon.util.ak textShadow;
   private net.badlion.clientcommon.util.ak fancyFont;
   private net.badlion.clientcommon.util.ak vanillaFont;
   private net.badlion.clientcommon.util.ak rescale;
   private net.badlion.clientcommon.util.ak roundedCorners;
   private net.badlion.clientcommon.util.al<Float> textSize;
   private int borderWidth;

   public dO() {
      this.backgroundBorderColor.setEnabled(false);
      this.textColor = new net.badlion.clientcommon.util.aj(-1);
      this.brackets = new net.badlion.clientcommon.util.aj(-1, false);
      this.brackets.P(new aCN(-1, false));
      this.showColon = new net.badlion.clientcommon.util.ak(true);
      this.textShadow = new net.badlion.clientcommon.util.ak(true);
      this.fancyFont = new net.badlion.clientcommon.util.ak(false);
      this.vanillaFont = new net.badlion.clientcommon.util.ak(false);
      this.rescale = new net.badlion.clientcommon.util.ak(false);
      this.textSize = new net.badlion.clientcommon.util.al<>(1.0F);
      this.roundedCorners = new net.badlion.clientcommon.util.ak(false);
      this.borderWidth = 1;
   }

   public net.badlion.clientcommon.util.aj jg() {
      return this.backgroundColor;
   }

   public net.badlion.clientcommon.util.aj jh() {
      return this.backgroundBorderColor;
   }

   public net.badlion.clientcommon.util.aj ji() {
      return this.textColor;
   }

   public net.badlion.clientcommon.util.aj jj() {
      return this.brackets;
   }

   public net.badlion.clientcommon.util.ak jk() {
      return this.showColon;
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

   public net.badlion.clientcommon.util.ak jo() {
      return this.roundedCorners;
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

   public net.badlion.clientcommon.util.ak jr() {
      return this.rescale;
   }

   public net.badlion.clientcommon.util.al<Float> js() {
      return this.textSize;
   }

   public int jt() {
      return this.borderWidth;
   }

   public void V(int var1) {
      this.borderWidth = var1;
   }

   public dO ju() {
      dO var1 = new dO();
      var1.backgroundColor.P(this.backgroundColor);
      var1.backgroundBorderColor.P(this.backgroundBorderColor);
      var1.textColor.P(this.textColor);
      var1.brackets.P(this.brackets);
      var1.showColon.ao(this.showColon);
      var1.textShadow.ao(this.textShadow);
      var1.fancyFont.ao(this.fancyFont);
      var1.vanillaFont.ao(this.vanillaFont);
      var1.rescale.ao(this.rescale);
      var1.borderWidth = this.borderWidth;
      var1.roundedCorners.ao(this.roundedCorners);
      return var1;
   }

   public dO B(boolean var1) {
      this.backgroundBorderColor.setEnabled(var1);
      return this;
   }
}
