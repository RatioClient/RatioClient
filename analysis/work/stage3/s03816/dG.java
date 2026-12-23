package net.badlion.a;
import mc.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBN
public class dG {
   private MutableBoolean compactMode = new MutableBoolean(true);
   private MutableBoolean fancyFont = new MutableBoolean(false);
   private MutableBoolean filterDm = new MutableBoolean(false);
   private MutableBoolean dontCloseChat = new MutableBoolean(false);
   private MutableBoolean moveChatRightAboveHearts = new MutableBoolean(false);
   private MutableBoolean textBackgroundShadow = new MutableBoolean(true);
   private MutableBoolean vanillaBackground = new MutableBoolean(false);
   private MutableBoolean timeStamp24h = new MutableBoolean(true);
   private dG.a timeStampType = dG.a.NONE;
   private aCM timeStampColor = aCM.WHITE;
   private dS notificationPosition = dS.BOTTOM_RIGHT;
   private MutableDouble opacityInputField = new MutableDouble(0.3);
   private MutableDouble opacityBackground = new MutableDouble(0.3);
   private MutableDouble opacityIngame = new MutableDouble(0.7);
   public MutableDouble chatWidth = new MutableDouble(0.5);
   public MutableDouble chatHeightUnfocused = new MutableDouble(0.5);
   public MutableDouble chatHeightFocused = new MutableDouble(0.5);
   public MutableDouble chatFontSize = new MutableDouble(15.0);
   private transient SimpleDateFormat timestampFormat;

   public MutableBoolean ix() {
      return this.compactMode;
   }

   public MutableBoolean iy() {
      return this.vanillaBackground;
   }

   public MutableDouble iz() {
      return this.opacityInputField;
   }

   public MutableDouble iA() {
      return this.opacityIngame;
   }

   public MutableDouble iB() {
      return this.opacityBackground;
   }

   public void a(dG.a var1) {
      this.timeStampType = var1;
      this.timestampFormat = new SimpleDateFormat(this.timeStamp24h.booleanValue() ? this.timeStampType.format24 : this.timeStampType.format12);
   }

   public void a(aCM var1) {
      this.timeStampColor = var1;
   }

   public MutableBoolean iC() {
      return this.textBackgroundShadow;
   }

   public MutableBoolean iD() {
      return this.timeStamp24h;
   }

   public dG.a iE() {
      return this.timeStampType;
   }

   public aCM iF() {
      return this.timeStampColor;
   }

   public MutableBoolean iG() {
      return this.fancyFont;
   }

   public MutableBoolean iH() {
      return this.filterDm;
   }

   public MutableDouble iI() {
      return this.chatWidth;
   }

   public MutableDouble iJ() {
      return this.chatHeightFocused;
   }

   public MutableDouble iK() {
      return this.chatHeightUnfocused;
   }

   public MutableDouble iL() {
      return this.chatFontSize;
   }

   public MutableBoolean iM() {
      return this.moveChatRightAboveHearts;
   }

   public MutableBoolean iN() {
      return this.dontCloseChat;
   }

   public void a(MutableBoolean var1) {
      this.dontCloseChat = var1;
   }

   public String a(Date var1) {
      if (var1 == null) {
         return null;
      } else {
         if (this.timestampFormat == null) {
            this.timestampFormat = new SimpleDateFormat(this.timeStamp24h.booleanValue() ? this.timeStampType.format24 : this.timeStampType.format12);
         }

         return this.timeStampType != dG.a.NONE ? this.timeStampColor.getColor() + this.timestampFormat.format(var1) : null;
      }
   }

   public dS hF() {
      return this.notificationPosition;
   }

   public void a(dS var1) {
      this.notificationPosition = var1;
   }

   public static enum a {
      NONE("", ""),
      YEAR_MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d yyyy h:mm:ss a] ", "[MMM d yyyy HH:mm:ss] "),
      YEAR_MONTH_DAY_HOUR_MINUTE("[MMM d yyyy h:mm a] ", "[MMM d yyyy HH:mm] "),
      MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d h:mm:ss a] ", "[MMM d HH:mm:ss] "),
      MONTH_DAY_HOUR_MINUTE("[MMM d h:mm a] ", "[MMM d HH:mm] "),
      DAY_HOUR_MINUTE_SECOND("[E h:mm:ss a] ", "[E HH:mm:ss] "),
      DAY_HOUR_MINUTE("[E h:mm a] ", "[E HH:mm] "),
      HOUR_MINUTE_SECOND("[h:mm:ss a] ", "[HH:mm:ss] "),
      HOUR_MINUTE("[h:mm a] ", "[HH:mm] ");

      private final String format12;
      private final String format24;

      private a(String var3, String var4) {
         this.format12 = var3;
         this.format24 = var4;
      }

      public String getPreview(boolean var1) {
         if (this != NONE) {
            Date var2 = new Date();
            return new SimpleDateFormat(var1 ? this.format24 : this.format12).format(var2);
         } else {
            return LC.b("None");
         }
      }

      public String getFormat12() {
         return this.format12;
      }

      public String getFormat24() {
         return this.format24;
      }
   }
}
