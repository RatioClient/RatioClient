package net.badlion.a;
import mc.*;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class aaR extends Ys {
   private static final Pattern aTS = Pattern.compile("glass_pane_top_?([a-z_]*)\\.png$");
   private static final Pattern aTT = Pattern.compile("glass_?([a-z_]*)\\.png$");
   private static final Pattern aTU = Pattern.compile("(?:mcpatcher|optifine)/ctm/(?:default/)?(?:[0-9_]*glass[_ ]?([a-z_]*)/)?([0-9]*)(\\.png)?$");
   private static final Pattern aTV = Pattern.compile("([a-z]*_?[a-z]*)(?:_stained_)?glass_pane_top?(\\.png)?$");
   private static final Pattern aTW = Pattern.compile("([a-z]*_?[a-z]*)(?:_stained_)?glass(\\.png)?$");
   private final transient net.badlion.clientcommon.util.cx<MutableBoolean> aTX = new aaS(this);
   private static transient boolean aTY;
   @aBP
   private MutableBoolean makeRegularGlassClear = new MutableBoolean(true);
   @aBP
   private MutableBoolean makeColoredGlassClear = new MutableBoolean(true);
   @aBP
   private MutableBoolean enableGlassBorders = new MutableBoolean(true);
   @aBP
   private MutableBoolean enableGlassBlockConnectedTextures = new MutableBoolean(true);
   @aBP
   private MutableBoolean enableGlassPaneConnectedTextures = new MutableBoolean(false);
   @aBP
   private MutableDouble glassBorderTransparency = new MutableDouble(0.75);
   @aBP
   private MutableDouble glassBorderThickness = new MutableDouble(1.0);
   @aBP
   private boolean migratedBetterframes = false;

   public aaR() {
      super(LC.cW("Clear Glass"), LC.cW("Easily modify glass without a texture pack"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cot);
   }

   @Override
   public void init() {
      super.init();
      if (!this.migratedBetterframes) {
         this.migratedBetterframes = true;
         net.badlion.clientcommon.util.az var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isClearGlass();
         if (var1.isTrue()) {
            this.makeRegularGlassClear = new MutableBoolean(true);
            this.makeColoredGlassClear = new MutableBoolean(false);
            this.enableGlassBorders = new MutableBoolean(false);
         }
      }

      boolean var3 = this.isEnabled();
      Us var2 = db.minecraft;
      if (aTY != var3 && var2.kA() != null) {
         this.reloadTextures();
         aTY = var3;
      }
   }

   @Override
   public void reset() {
      this.makeRegularGlassClear = new MutableBoolean(true);
      this.makeColoredGlassClear = new MutableBoolean(true);
      this.enableGlassBorders = new MutableBoolean(true);
      this.enableGlassBlockConnectedTextures = new MutableBoolean(true);
      this.enableGlassPaneConnectedTextures = new MutableBoolean(false);
      this.glassBorderTransparency = new MutableDouble(0.75);
      this.glassBorderThickness = new MutableDouble(1.0);
      super.reset();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      aTY = var1;
      this.reloadTextures();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(new Zh(LC.b("Clear Glass"), this.makeRegularGlassClear, this.aTX), new Zh(LC.b("Colored Clear Glass"), this.makeColoredGlassClear, this.aTX));
      if (this.makeRegularGlassClear.isTrue() || this.makeColoredGlassClear.isTrue()) {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Clear Glass Borders"), this.enableGlassBorders, this.aTX));
         if (this.enableGlassBorders.isTrue()) {
            if (db.getInstance().ft() || aKC.bEy()) {
               var3.a(YJ.GENERAL)
                  .a(
                     new Zh(LC.b("Connected Glass Block (Optifine)"), this.enableGlassBlockConnectedTextures, this.aTX),
                     new Zh(LC.b("Connected Glass Pane (Optifine)"), this.enableGlassPaneConnectedTextures, this.aTX)
                  );
            }

            if (!apS()) {
               var3.a(YJ.GENERAL).fh(LC.b("\"World Optimization\" in BLC Settings has to be disabled in order for Border Transparency to work!"));
            }

            var3.a(YJ.GENERAL)
               .a(
                  new Zl(LC.b("Glass Border Transparency"), this.glassBorderTransparency, 0.0F, 1.0F, 0.01F),
                  new Zl(LC.b("Glass Border Thickness"), this.glassBorderThickness, 1.0F, 8.0F, 1.0F)
               );
         }
      }

      String var4 = LC.b("Apply & Reload Changes");
      var3.a(YJ.GENERAL).b(var4, new AO(var4).f(new aaT(this)));
      return var3.r(this);
   }

   public static aaR apO() {
      dh var0 = db.getInstance().getWrapper();
      return var0 != null && var0.getActiveModProfile() != null && var0.getActiveModProfile().getClearGlass() != null
         ? var0.getActiveModProfile().getClearGlass()
         : null;
   }

   @aBP
   public static void processGlassTextureStatic(WJ var0, BufferedImage var1) {
      aaR var2 = apO();
      if (var2 != null) {
         var2.e(var0.ais(), var1);
      }
   }

   @aBP
   public static void processGlassTextureStatic(WJ var0, Uu var1) {
      aaR var2 = apO();
      if (var2 != null) {
         var2.e(var0.ais(), var1);
      }
   }

   public void e(String var1, Object var2) {
      if (this.isEnabled()) {
         if (!this.enableGlassBorders.isFalse()) {
            boolean var3 = false;
            aaR.b var4 = null;
            boolean var5 = false;
            boolean var6 = false;
            String var7 = "default";
            Matcher var8 = this.fl(var1);
            if (var8.find()) {
               String var9 = var8.group(1);
               var5 = true;
               if (!var9.isEmpty()) {
                  var7 = var9;
               }
            } else if ((var8 = this.fk(var1)).find()) {
               String var14 = var8.group(1);
               if (!var14.isEmpty()) {
                  var7 = var14;
                  if (this.makeColoredGlassClear.isFalse()) {
                     return;
                  }
               } else if (this.makeRegularGlassClear.isFalse()) {
                  return;
               }
            } else {
               if (!(var8 = aTU.matcher(var1)).find()) {
                  return;
               }

               String var15 = var8.group(1);
               int var10 = Integer.parseInt(var8.group(2));
               if (!db.getInstance().fr().is1_14AndUp() && (var10 >= 12 && var10 <= 15 || var10 >= 28 && var10 <= 31 || var10 >= 44 && var10 <= 47)) {
                  return;
               }

               var6 = var1.contains("default");
               var4 = aaR.b.getTextureFormat(var10, var6);
               var3 = true;
               if (var15 != null && !var15.isEmpty()) {
                  var7 = var15;
                  if (this.makeColoredGlassClear.isFalse()) {
                     return;
                  }
               } else if (this.makeRegularGlassClear.isFalse()) {
                  return;
               }
            }

            aaR.c var16 = aaR.c.fromName(var7);
            if (var16 != null) {
               if (var5) {
                  this.b(var2, var16.getColor(this.glassBorderTransparency.floatValue()));
               } else {
                  if (!var3) {
                     var4 = aaR.b.ZERO;
                  }

                  if (var4 == null) {
                     return;
                  }

                  this.a(var2, var16.getColor(this.glassBorderTransparency.floatValue()), var4.getSides());
               }
            }
         }
      }
   }

   public Matcher fk(String var1) {
      return db.getInstance().fr().is1_14AndUp() ? aTW.matcher(var1) : aTT.matcher(var1);
   }

   public Matcher fl(String var1) {
      return db.getInstance().fr().is1_14AndUp() ? aTV.matcher(var1) : aTS.matcher(var1);
   }

   private void a(Object var1, int var2, Set<aaR.a> var3) {
      BufferedImage var4 = null;
      Uu var5 = null;
      if (var1 instanceof BufferedImage) {
         var4 = (BufferedImage)var1;
      } else {
         var5 = (Uu)var1;
      }

      int var6;
      int var7;
      if (var4 != null) {
         var6 = var4.getWidth();
         var7 = var4.getHeight();
      } else {
         var6 = var5.getWidth();
         var7 = var5.getHeight();
      }

      int var8 = Math.max(1, var6 / 16);
      int var9 = Math.min(8, Math.max(1, this.glassBorderThickness.intValue()));
      var8 *= var9;
      boolean var10 = var3.contains(aaR.a.TOP);
      boolean var11 = var3.contains(aaR.a.BOTTOM);
      boolean var12 = var3.contains(aaR.a.LEFT);
      boolean var13 = var3.contains(aaR.a.RIGHT);
      Graphics2D var14 = null;
      if (var4 != null) {
         var14 = var4.createGraphics();
      }

      try {
         if (var14 != null) {
            var14.setColor(new Color(var2, true));
            var14.setComposite(AlphaComposite.Clear);
            var14.fillRect(0, 0, var6, var7);
            var14.setComposite(AlphaComposite.DstOver);
         } else {
            this.a(null, var5, 0, 0, var6, var7, 16777215);
         }

         if (var10) {
            this.a(var14, var5, var8, 0, var6 - var8 * 2, var8, var2);
         }

         if (var11) {
            this.a(var14, var5, var8, var7 - var8, var6 - var8 * 2, var8, var2);
         }

         if (var12) {
            this.a(var14, var5, 0, var8, var8, var7 - var8 * 2, var2);
         }

         if (var13) {
            this.a(var14, var5, var6 - var8, var8, var8, var7 - var8 * 2, var2);
         }

         if (var10 || var12 || var3.contains(aaR.a.TOP_LEFT)) {
            this.a(var14, var5, 0, 0, var8, var8, var2);
         }

         if (var10 || var13 || var3.contains(aaR.a.TOP_RIGHT)) {
            this.a(var14, var5, var6 - var8, 0, var8, var8, var2);
         }

         if (var11 || var12 || var3.contains(aaR.a.BOTTOM_LEFT)) {
            this.a(var14, var5, 0, var7 - var8, var8, var8, var2);
         }

         if (var11 || var13 || var3.contains(aaR.a.BOTTOM_RIGHT)) {
            this.a(var14, var5, var6 - var8, var7 - var8, var8, var8, var2);
         }
      } finally {
         if (var14 != null) {
            var14.dispose();
         }
      }
   }

   private void b(Object var1, int var2) {
      BufferedImage var3 = null;
      Uu var4 = null;
      if (var1 instanceof BufferedImage) {
         var3 = (BufferedImage)var1;
      } else {
         var4 = (Uu)var1;
      }

      int var5;
      int var6;
      if (var3 != null) {
         var5 = var3.getWidth();
         var6 = var3.getHeight();
      } else {
         var5 = var4.getWidth();
         var6 = var4.getHeight();
      }

      int var7 = Math.max(1, var5 / 8);
      Graphics2D var8 = null;
      if (var3 != null) {
         var8 = var3.createGraphics();
      }

      try {
         if (var8 != null) {
            var8.setColor(new Color(var2, true));
            var8.setComposite(AlphaComposite.Clear);
            var8.fillRect(0, 0, var5, var6);
            var8.setComposite(AlphaComposite.DstOver);
         } else {
            this.a(null, var4, 0, 0, var5, var6, 16777215);
         }

         this.a(var8, var4, var5 / 2 - 1, 0, var7, var6, var2);
      } finally {
         if (var8 != null) {
            var8.dispose();
         }
      }
   }

   public void a(Graphics2D var1, Uu var2, int var3, int var4, int var5, int var6, int var7) {
      if (var1 != null) {
         var1.fillRect(var3, var4, var5, var6);
      } else {
         var2.e(var3, var4, var5, var6, var7);
      }
   }

   @aBP
   public static boolean isGlassResource(WJ var0) {
      aaR var1 = apO();
      if (var1 == null) {
         return false;
      } else if (!var1.isEnabled()) {
         return false;
      } else {
         return var1.enableGlassBorders.isFalse() ? false : var0.ais().contains("glass");
      }
   }

   @aBP
   public static String[] filterFileNames(String[] var0) {
      aaR var1 = apO();
      if (var1 == null) {
         return var0;
      } else if (!var1.isEnabled()) {
         return var0;
      } else if (var1.enableGlassBorders.isFalse()) {
         return var0;
      } else {
         ArrayList var2 = new ArrayList<>(Arrays.asList(var0));
         boolean var3 = !var1.enableGlassBlockConnectedTextures.getValue();
         boolean var4 = !var1.enableGlassPaneConnectedTextures.getValue();
         Iterator var5 = var2.iterator();

         while (var5.hasNext()) {
            String var6 = (String)var5.next();
            boolean var7 = var6.contains("glass");
            if (var7) {
               if (!var6.contains("default")) {
                  var5.remove();
               } else if (var6.contains("pane")) {
                  if (var4) {
                     var5.remove();
                  }
               } else if (var3) {
                  var5.remove();
               }
            }
         }

         return var2.toArray(new String[0]);
      }
   }

   public MutableBoolean apP() {
      return this.enableGlassBorders;
   }

   public MutableBoolean apQ() {
      return this.makeRegularGlassClear;
   }

   public MutableBoolean apR() {
      return this.makeColoredGlassClear;
   }

   public static boolean apS() {
      db var0 = db.getInstance();
      if (var0 != null) {
         Yl var1 = var0.getActiveModProfile();
         if (var1 != null) {
            return var1.getBetterframesConfig().getWorldOptimization().isFalse();
         }
      }

      return false;
   }

   public static enum a {
      TOP,
      RIGHT,
      BOTTOM,
      LEFT,
      TOP_LEFT,
      TOP_RIGHT,
      BOTTOM_RIGHT,
      BOTTOM_LEFT;
   }

   public static enum b {
      ZERO(aaR.a.LEFT, aaR.a.TOP, aaR.a.RIGHT, aaR.a.BOTTOM),
      ONE(aaR.a.LEFT, aaR.a.TOP, aaR.a.BOTTOM),
      TWO(aaR.a.TOP, aaR.a.BOTTOM),
      THREE(aaR.a.TOP, aaR.a.RIGHT, aaR.a.BOTTOM),
      FOUR(aaR.a.LEFT, aaR.a.TOP, aaR.a.BOTTOM_RIGHT),
      FIVE(aaR.a.RIGHT, aaR.a.TOP, aaR.a.BOTTOM_LEFT),
      SIX(aaR.a.LEFT, aaR.a.TOP_RIGHT, aaR.a.BOTTOM_RIGHT),
      SEVEN(aaR.a.TOP, aaR.a.BOTTOM_LEFT, aaR.a.BOTTOM_RIGHT),
      EIGHT(aaR.a.TOP_LEFT, aaR.a.BOTTOM_LEFT, aaR.a.BOTTOM_RIGHT),
      NINE(aaR.a.TOP_LEFT, aaR.a.BOTTOM_LEFT, aaR.a.TOP_RIGHT),
      TEN(aaR.a.BOTTOM_RIGHT, aaR.a.TOP_RIGHT),
      ELEVEN(aaR.a.BOTTOM_RIGHT, aaR.a.BOTTOM_LEFT),
      TWELVE(aaR.a.LEFT, aaR.a.TOP, aaR.a.RIGHT),
      THIRTEEN(aaR.a.LEFT, aaR.a.TOP),
      FOURTEEN(aaR.a.TOP),
      FIFTEEN(aaR.a.TOP, aaR.a.RIGHT),
      SIXTEEN(aaR.a.LEFT, aaR.a.BOTTOM, aaR.a.TOP_RIGHT),
      SEVENTEEN(aaR.a.RIGHT, aaR.a.BOTTOM, aaR.a.TOP_LEFT),
      EIGHTEEN(aaR.a.TOP_LEFT, aaR.a.BOTTOM, aaR.a.TOP_RIGHT),
      NINETEEN(aaR.a.TOP_LEFT, aaR.a.BOTTOM_LEFT, aaR.a.RIGHT),
      TWENTY(aaR.a.TOP_RIGHT, aaR.a.BOTTOM_RIGHT, aaR.a.BOTTOM_LEFT),
      TWENTY_ONE(aaR.a.TOP_RIGHT, aaR.a.BOTTOM_RIGHT, aaR.a.TOP_LEFT),
      TWENTY_TWO(aaR.a.TOP_RIGHT, aaR.a.TOP_LEFT),
      TWENTY_THREE(aaR.a.BOTTOM_LEFT, aaR.a.TOP_LEFT),
      TWENTY_FOUR(aaR.a.LEFT, aaR.a.RIGHT),
      TWENTY_FIVE(aaR.a.LEFT),
      TWENTY_SIX(),
      TWENTY_SEVEN(aaR.a.RIGHT),
      TWENTY_EIGHT(aaR.a.LEFT, aaR.a.TOP_RIGHT),
      TWENTY_NINE(aaR.a.TOP, aaR.a.BOTTOM_RIGHT),
      THIRTY(aaR.a.LEFT, aaR.a.BOTTOM_RIGHT),
      THIRTY_ONE(aaR.a.TOP, aaR.a.BOTTOM_LEFT),
      THIRTY_TWO(aaR.a.BOTTOM_RIGHT),
      THIRTY_THREE(aaR.a.BOTTOM_LEFT),
      THIRTY_FOUR(aaR.a.BOTTOM_RIGHT, aaR.a.TOP_LEFT),
      THIRTY_FIVE(aaR.a.BOTTOM_LEFT, aaR.a.TOP_RIGHT),
      THIRTY_SIX(aaR.a.LEFT, aaR.a.RIGHT, aaR.a.BOTTOM),
      THIRTY_SEVEN(aaR.a.LEFT, aaR.a.BOTTOM),
      THIRTY_EIGHT(aaR.a.BOTTOM),
      THIRTY_NINE(aaR.a.RIGHT, aaR.a.BOTTOM),
      FORTY(aaR.a.TOP_LEFT, aaR.a.BOTTOM),
      FORTY_ONE(aaR.a.BOTTOM_LEFT, aaR.a.RIGHT),
      FORTY_TWO(aaR.a.TOP_RIGHT, aaR.a.BOTTOM),
      FORTY_THREE(aaR.a.TOP_LEFT, aaR.a.RIGHT),
      FORTY_FOUR(aaR.a.TOP_RIGHT),
      FORTY_FIVE(aaR.a.TOP_LEFT),
      FORTY_SIX(aaR.a.TOP_LEFT, aaR.a.TOP_RIGHT, aaR.a.BOTTOM_LEFT, aaR.a.BOTTOM_RIGHT);

      private Set<aaR.a> sides;

      private b(aaR.a... var3) {
         if (var3.length == 0) {
            this.sides = EnumSet.noneOf(aaR.a.class);
         } else {
            this.sides = EnumSet.of(var3[0], var3);
         }
      }

      public static aaR.b getTextureFormat(int var0, boolean var1) {
         if (var1 && !db.getInstance().fr().is1_14AndUp()) {
            if (var0 >= 16) {
               var0 -= 4;
            }

            if (var0 >= 28) {
               var0 -= 4;
            }

            if (var0 >= 40) {
               var0 -= 4;
            }
         }

         return var0 >= 0 && var0 < values().length ? values()[var0] : null;
      }

      public Set<aaR.a> getSides() {
         return this.sides;
      }
   }

   public static enum c {
      DEFAULT(254, 254, 254),
      TINTED(58, 12, 46),
      BLACK(25, 25, 25),
      BLUE(51, 76, 178),
      BROWN(102, 76, 51),
      CYAN(76, 127, 153),
      GRAY(76, 76, 76),
      GREEN(102, 127, 51),
      LIGHT_BLUE(102, 153, 216),
      LIME(127, 204, 25),
      MAGENTA(178, 76, 216),
      ORANGE(216, 127, 51),
      PINK(242, 127, 165),
      PURPLE(127, 63, 178),
      RED(153, 51, 51),
      SILVER(153, 153, 153),
      WHITE(255, 255, 255),
      YELLOW(229, 229, 51);

      private int r;
      private int g;
      private int b;

      private c(int var3, int var4, int var5) {
         this.r = var3;
         this.g = var4;
         this.b = var5;
      }

      public static aaR.c fromName(String var0) {
         for (aaR.c var4 : values()) {
            if (var4.name().equalsIgnoreCase(var0)) {
               return var4;
            }
         }

         if (var0.equalsIgnoreCase("light_gray")) {
            return SILVER;
         } else {
            return var0.equalsIgnoreCase("tinted_") ? TINTED : null;
         }
      }

      public int getColor(float var1) {
         if (var1 < 0.0F) {
            var1 = 0.0F;
         }

         if (var1 > 1.0) {
            var1 = 1.0F;
         }

         return db.getInstance().fr().is1_14AndUp()
            ? net.badlion.clientcommon.util.W.S((int)(var1 * 255.0F), this.b, this.g, this.r)
            : net.badlion.clientcommon.util.W.S((int)(var1 * 255.0F), this.r, this.g, this.b);
      }
   }

   public static enum d {
      GLASS,
      GLASS_PANE;
   }
}
