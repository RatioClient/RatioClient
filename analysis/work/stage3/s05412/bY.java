package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.WJ;
import net.badlion.a.WK;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class bY extends bF {
   private static final int cdn = 15;
   private static final int cdo = 11;
   private static final int cdp = 20;
   private static final aCN bIq = new aCN(-1);
   private final transient WJ WC = net.badlion.a.db.jd.dY("pack.png");
   private final transient auh aUF = new auh(this);
   private final transient Map<String, MutableInt> cdq = new HashMap<>();
   private final transient MutableInt cdr = new MutableInt(-1);
   private final transient MutableInt cds = new MutableInt(-1);
   private final transient MutableInt cdt = new MutableInt(-1);
   private final transient net.badlion.clientcommon.util.aY<String> cdu;
   @aBP
   private MutableDouble nameTextSize = new MutableDouble(15.0);
   @aBP
   private final MutableBoolean showIcon = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showFileType = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showDescription = new MutableBoolean(false);
   @aBP
   private final MutableBoolean centerTitle = new MutableBoolean(true);
   @aBP
   private bY.b packDisplayOrder = bY.b.TOP_PACK;
   @aBP
   private bY.a titleColorDisplayOption = bY.a.WHITE_TEXT_ONLY;
   @aBP
   private final aCN titleFullReplaceColor = new aCN();
   @aBP
   private bY.a descriptionColorDisplayOption = bY.a.WHITE_TEXT_ONLY;
   @aBP
   private final aCN descriptionFullReplaceColor = new aCN();
   @aBP
   private final MutableBoolean useBadlionFont = new MutableBoolean(false);
   @aBP
   private final MutableBoolean textShadow = new MutableBoolean(true);
   @aBP
   private final MutableBoolean bold = new MutableBoolean(true);
   @aBP
   private final MutableBoolean italic = new MutableBoolean(true);
   @aBP
   private final MutableBoolean underline = new MutableBoolean(true);
   @aBP
   private final MutableBoolean strikethrough = new MutableBoolean(true);
   @aBP
   private final MutableBoolean obfuscated = new MutableBoolean(true);
   @aBP
   private boolean migratedSize = false;

   public bY() {
      super(LC.cW("Pack Display"), LC.cW("Display your currently equipped resource pack"), false);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917080-Pack-Display-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 28);
      this.names.addAll(Arrays.asList("Resource pack display", "Texture pack display"));
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.34166667F, 350.0F, 80.0F, 1920, 1080));
      this.cdu = new bZ(this);
   }

   @Override
   public void init() {
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (this.migratedSize || var1) {
         this.defaultBox.setSize(350.0F, this.defaultBox.getHeight());
      }

      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      YQ var6 = var3.fg(LC.b("Effects"));
      var4.a(
         new Zh(LC.b("Pack Icon"), this.showIcon),
         new Zh(LC.b("Pack File Suffix"), LC.b("Whether or not to show the file type {0} at the end of the pack name.", "(.zip)"), this.showFileType),
         new Zh(LC.b("Pack Description"), this.showDescription, new ca(this)),
         net.badlion.a.db.eX() ? null : new Zh(LC.b("Badlion Font"), this.useBadlionFont),
         new Zh(LC.b("Text Shadow"), this.textShadow),
         new Ze<>(LC.b("Pack Order"), this.packDisplayOrder, this.bfM(), new cc(this), new cd(this)),
         new Ze<>(LC.b("Title Replacement"), this.titleColorDisplayOption, bY.a.values(), new ce(this), new cf(this)),
         new Ze<>(LC.b("Description Replacement"), this.descriptionColorDisplayOption, bY.a.values(), new cg(this), new ch(this)),
         new Zl(LC.b("Pack Name Font Size"), this.nameTextSize, 10.0F, 20.0F, 1.0F),
         new Zl(LC.b("Border Width"), new cb(this), this.graphicModeSettings.jt(), 1.0F, 10.0F, 1.0F)
      );
      var5.a(
         new Zs(LC.b("Title Replacement"), this.titleFullReplaceColor),
         new Zs(LC.b("Description Replacement"), this.descriptionFullReplaceColor),
         new Zs(LC.b("Background"), this.graphicModeSettings.jg()).aoL(),
         new Zs(LC.b("Border"), this.graphicModeSettings.jh()).aoL()
      );
      if (this.showDescription.isFalse()) {
         var6.a(new Zh(LC.b("Move Title Down"), this.centerTitle));
      }

      var6.a(
         new Zh(LC.b("Bold Effect"), this.bold),
         new Zh(LC.b("Italic Effect"), this.italic),
         new Zh(LC.b("Underline Effect"), this.underline),
         new Zh(LC.b("Strikethrough Effect"), this.strikethrough),
         new Zh(LC.b("Obfuscated Effect"), this.obfuscated)
      );
      return var3.r(this);
   }

   @Override
   public void bdq() {
      super.bdq();
      this.box.setSize(250.0F, 57.0F);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.getGraphicModeSettings().jg().awq();
         if (this.titleFullReplaceColor.isEnabled()) {
            this.titleFullReplaceColor.awq();
         }

         if (this.descriptionFullReplaceColor.isEnabled()) {
            this.descriptionFullReplaceColor.awq();
         }
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         if (this.packDisplayOrder == bY.b.MIDDLE_PACK && net.badlion.a.db.minecraft.UZ().acC().size() % 2 == 0) {
            this.packDisplayOrder = bY.b.TOP_PACK;
         }

         WK var2 = this.bfK();
         int var3 = (this.showIcon.isTrue() ? this.ayf() : 0) + this.f(var2);
         boolean var4 = net.badlion.a.db.getInstance().fD().isOpen();
         if (var4) {
            var3 = this.ayg();
         }

         this.bn(var3, this.ayf());
         if (this.graphicModeSettings.jg().isEnabled()) {
            this.aUF.c(0.0F, 0.0F, var3, this.ayf(), this.graphicModeSettings.jg());
         }

         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (this.showIcon.booleanValue()) {
            if (var2 != null && !var4) {
               var2.aiv();
               this.bfJ();
            } else {
               String var5;
               if ((var5 = this.cdu.get()) != null) {
                  net.badlion.a.db.jl.lZ(var5);
                  this.bfJ();
               }
            }
         }

         String var6 = this.d(var2);
         if (var4) {
            var6 = "Default";
         }

         float var7 = 0.0F;
         float var8 = this.graphicModeSettings.jh().isEnabled() ? this.graphicModeSettings.jt() * 0.5F : 0.0F;
         if (this.showIcon.booleanValue()) {
            var7 += this.ayf();
            var7 -= var8;
         } else {
            var7 += var8;
         }

         var7 += 6.0F;
         var8 += 2.0F;
         var7 *= 0.5F;
         var8 *= 0.5F;
         var8 = this.ayf() / 4.0F - var8;
         var8 = (float)(var8 + (this.graphicModeSettings.jt() / 1.2F - 0.5));
         boolean var9 = this.bfN();
         if (this.showDescription.isFalse() && this.centerTitle.isTrue()) {
            var8 = this.ayf() / 2.0F - (var9 ? 11 : 8);
         }

         boolean var10 = this.textShadow.booleanValue();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         float var11 = this.nameTextSize.floatValue() / 10.0F;
         net.badlion.clientcommon.util.aF.glTranslatef(var7 * 2.0F, var8, 0.0F);
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScalef(var11, var11, 1.0F);
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, -(var11 * 10.0F - 10.0F) * 0.5F - (this.showDescription.isTrue() ? 2.0F * var11 : 0.0F), 0.0F);
         if (this.titleColorDisplayOption == bY.a.FULL_PACK_TEXT) {
            this.a(var6, 0.0F, var9, var10, true);
         } else {
            aCN var13 = this.titleFullReplaceColor.isEnabled() ? this.titleFullReplaceColor : bIq;
            String var12 = WY.getTextOnlyWithFormatting(this.kA(var6));
            this.a(this.cdr, 0.0F, 0.0F, var12, var9, var10, var13);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
         int var27 = (int)var8 / 2 + (var9 ? 8 : 5);
         net.badlion.clientcommon.util.aF.glScalef(0.65F, 0.65F, 1.0F);
         if (!var4) {
            if (this.showDescription.isTrue()) {
               int var14 = 0;

               for (String var16 : this.e(var2)) {
                  if (this.descriptionColorDisplayOption == bY.a.FULL_PACK_TEXT) {
                     this.a(var16, var27, var9, var10, false);
                  } else {
                     aCN var18 = this.descriptionFullReplaceColor.isEnabled() ? this.descriptionFullReplaceColor : bIq;
                     String var17 = WY.getTextOnlyWithFormatting(this.kA(var16));
                     this.a(var14 == 0 ? this.cds : this.cdt, 0.0F, var27, var17, var9, var10, var18);
                  }

                  if (++var14 >= 2) {
                     break;
                  }

                  var27 += 10;
               }
            }
         } else if (this.showDescription.isTrue()) {
            String var28 = this.bfL();
            this.a(this.cds, 0.0F, var27, var28, var9, var10, bIq);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.aDZ();
      }
   }

   private void bfJ() {
      double var1 = this.graphicModeSettings.jh().isEnabled() ? this.graphicModeSettings.jt() : 0.0;
      float var3 = (float)(this.ayf() - var1 - var1);
      net.badlion.clientcommon.util.aP.a(var1, var1, 0.0F, 0.0F, var3, var3, var3, var3);
   }

   private void a(String var1, float var2, boolean var3, boolean var4, boolean var5) {
      ArrayList var6 = new ArrayList();
      int var7 = 0;
      boolean var8 = true;
      char[] var9 = var1.toCharArray();
      int var10 = 0;

      for (char var14 : var9) {
         if (var14 == 167) {
            try {
               WY var15 = WY.fromFormattingCode(var1.charAt(var10 + 1));
               if (var15 != null) {
                  if (var15 != WY.WHITE && var15 != WY.RESET && var8) {
                     String var16 = var1.substring(var7, var10);
                     var6.add(Pair.of(var16, true));
                     var8 = false;
                     var7 = var10;
                  }

                  if (!var8 && (var15 == WY.WHITE || var15 == WY.RESET)) {
                     String var26 = var1.substring(var7, var10);
                     var6.add(Pair.of(var26, false));
                     var8 = true;
                     var7 = var10;
                  }
               }
            } catch (StringIndexOutOfBoundsException | ArrayIndexOutOfBoundsException var19) {
            }
         }

         if (++var10 == var1.length()) {
            String var24 = var1.substring(var7, var10);
            if (!var24.startsWith("§f") && !var24.startsWith("§r")) {
               var6.add(Pair.of(var24, false));
            } else {
               var6.add(Pair.of(var24, true));
            }
         }
      }

      aCN var20 = var5 ? this.titleFullReplaceColor : this.descriptionFullReplaceColor;
      int var21 = 0;

      for (Pair var23 : var6) {
         String var25 = (String)var23.getA();
         String var27 = var25 + "-" + var5;
         MutableInt var17 = this.cdq.get(var27);
         if (var17 == null) {
            this.cdq.put(var27, var17 = new MutableInt(-1));
         }

         if ((Boolean)var23.getB()) {
            var25 = WY.getTextWithoutFormattingCodes(var25);
            this.a(var17, var21, var2, var25, var3, var4, var20);
         } else {
            this.a(var17, var21, var2, var25, var3, var4, bIq);
         }

         if (var3) {
            float var18 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F, var25);
            var21 = (int)(var21 + var18);
         } else {
            var21 += net.badlion.a.db.minecraft.UO().cq(var25);
         }
      }
   }

   @Override
   public void reset() {
      this.nameTextSize = new MutableDouble(15.0);
      this.showIcon.setValue(true);
      this.showFileType.setValue(false);
      this.showDescription.setValue(false);
      this.centerTitle.setValue(true);
      this.packDisplayOrder = bY.b.TOP_PACK;
      this.titleColorDisplayOption = bY.a.WHITE_TEXT_ONLY;
      this.titleFullReplaceColor.setColor(-1);
      this.titleFullReplaceColor.d(aCN.a.STATIC);
      this.descriptionColorDisplayOption = bY.a.WHITE_TEXT_ONLY;
      this.descriptionFullReplaceColor.setColor(-1);
      this.descriptionFullReplaceColor.d(aCN.a.STATIC);
      this.nameTextSize.setValue(15.0);
      this.textShadow.setValue(true);
      this.useBadlionFont.setValue(false);
      this.defaultBox.setSize(350.0F, 80.0F);
      this.bold.setValue(true);
      this.italic.setValue(true);
      this.underline.setValue(true);
      this.strikethrough.setValue(true);
      this.obfuscated.setValue(true);
      if (!this.migratedSize) {
         this.migratedSize = true;
      }

      super.reset();
   }

   private WK bfK() {
      List var1 = net.badlion.a.db.minecraft.UZ().acC();
      if (!var1.isEmpty()) {
         if (var1.size() % 2 != 0 && this.packDisplayOrder == bY.b.MIDDLE_PACK) {
            return (WK)var1.get(var1.size() / 2);
         } else if (var1.size() == 1) {
            return (WK)var1.get(0);
         } else {
            return this.packDisplayOrder == bY.b.TOP_PACK ? (WK)var1.get(var1.size() - 1) : (WK)var1.get(0);
         }
      } else {
         return null;
      }
   }

   private String bfL() {
      return net.badlion.a.db.getInstance().fr().is1_14AndUp() ? LC.b("The default look and feel of Minecraft") : LC.b("The default look of Minecraft");
   }

   private String d(WK var1) {
      String var2 = var1 != null ? var1.aix().replaceAll(" +", " ") : LC.b("Default");
      if (this.showFileType.isFalse() && var2.endsWith(".zip") || var2.endsWith(".rar")) {
         var2 = var2.substring(0, var2.length() - 4);
      }

      return this.kA(var2);
   }

   private List<String> e(WK var1) {
      ArrayList var2 = new ArrayList();
      String[] var3 = var1 == null ? this.bfL().split("\n") : var1.aiz().split("\n");

      for (String var7 : var3) {
         if (this.descriptionFullReplaceColor.isEnabled() && this.descriptionColorDisplayOption == bY.a.FULL_PACK_TEXT) {
            var7 = WY.getTextWithoutFormattingCodes(var7);
         } else {
            var7 = this.kA(var7);
         }

         var2.add(var7);
      }

      return var2;
   }

   private String kA(String var1) {
      if (!var1.startsWith("§")) {
         var1 = "§f" + var1;
      }

      if (this.bold.isFalse() && var1.contains("§l")) {
         var1 = var1.replaceAll("§l", "");
      }

      if (this.italic.isFalse() && var1.contains("§o")) {
         var1 = var1.replaceAll("§o", "");
      }

      if (this.underline.isFalse() && var1.contains("§n")) {
         var1 = var1.replaceAll("§n", "");
      }

      if (this.strikethrough.isFalse() && var1.contains("§m")) {
         var1 = var1.replaceAll("§m", "");
      }

      if (this.obfuscated.isFalse() && var1.contains("§k")) {
         var1 = var1.replaceAll("§k", "");
      }

      return var1;
   }

   private int f(WK var1) {
      String var2 = this.d(var1);
      int var3;
      if (this.bfN()) {
         var3 = (int)net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, this.nameTextSize.floatValue(), var2) + 33;
      } else {
         var3 = (int)(this.nameTextSize.doubleValue() / 10.0 * net.badlion.a.db.minecraft.UO().cq(var2)) + 10;
      }

      var3 *= 2;
      if (this.showDescription.isTrue()) {
         List var4 = this.e(var1);
         int var5 = 0;

         for (String var7 : var4) {
            int var8;
            if (this.bfN()) {
               var8 = (int)((int)net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F, var7) * 1.5);
            } else {
               var8 = (int)(net.badlion.a.db.minecraft.UO().cq(var7) * 1.5);
            }

            if (var8 > var5) {
               var5 = var8;
            }
         }

         return Math.max(var3, var5);
      } else {
         return var3;
      }
   }

   public bY.b[] bfM() {
      return net.badlion.a.db.minecraft.UZ().acC().size() % 2 != 0 ? bY.b.values() : new bY.b[]{bY.b.TOP_PACK, bY.b.BOTTOM_PACK};
   }

   private boolean bfN() {
      return net.badlion.a.db.eX() ? this.graphicModeSettings.iG().isTrue() : this.useBadlionFont.isTrue();
   }

   public static enum a {
      FULL_PACK_TEXT(LC.cW("Full Text")),
      WHITE_TEXT_ONLY(LC.cW("White Text Only"));

      private final String display;

      private a(String var3) {
         this.display = var3;
      }

      public String getDisplay() {
         return LC.translate(this.display);
      }
   }

   public static enum b {
      TOP_PACK(LC.cW("First Pack")),
      MIDDLE_PACK(LC.cW("Middle Pack")),
      BOTTOM_PACK(LC.cW("Last Pack"));

      private final String display;

      private b(String var3) {
         this.display = var3;
      }

      public String getDisplay() {
         return LC.translate(this.display);
      }
   }
}
