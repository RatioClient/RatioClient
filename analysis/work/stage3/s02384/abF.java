package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class abF extends Ys {
   private static final Xl.c aUW = new abG();
   private static final aCN DEFAULT_COLOR = new aCN(Integer.MIN_VALUE);
   @aBP
   private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   @aBX(
      bpW = "3.7"
   )
   @aBP
   private aCN borderColor = new aCN(Integer.MIN_VALUE, false);
   @aBX(
      bpW = "3.7"
   )
   @aBP
   private MutableDouble borderWidth = new MutableDouble(1.0);
   @aBP
   private aCN rowColor = new aCN(553648127);
   @aBP
   private MutableBoolean moveSelfToTop = new MutableBoolean(false);
   @aBP
   private abF.a scale = abF.a.AUTO;
   @aBP
   private MutableBoolean badlionFont = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.12"
   )
   private MutableBoolean vanillaFont = new MutableBoolean(false);
   @aBP
   private MutableBoolean disableHeader = new MutableBoolean(false);
   @aBP
   private MutableBoolean disableFooter = new MutableBoolean(false);
   @aBP
   private MutableBoolean disablePlayerHeads = new MutableBoolean(false);
   @aBP
   private MutableBoolean showPingNumbers = new MutableBoolean(true);
   @aBP
   private MutableBoolean hidePing = new MutableBoolean(false);
   @aBP
   private MutableBoolean dynamicPingColor = new MutableBoolean(true);
   @aBP
   private MutableBoolean showBlcIcons = new MutableBoolean(true);
   @aBP
   private abF.b blcIconPosition = abF.b.BEFORE_PING;
   @aBP
   private MutableBoolean namesTextShadow = new MutableBoolean(true);
   @aBP
   private MutableBoolean pingTextShadow = new MutableBoolean(true);
   @aBP
   private MutableBoolean headerFooterTextShadow = new MutableBoolean(true);
   @aBP
   private MutableBoolean removeGuildTags = new MutableBoolean(false);
   @aBP
   private MutableBoolean removeNPCs = new MutableBoolean(false);
   @aBP
   private aCN nameHighlightColor = new aCN(1895790198, false);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   private MutableBoolean roundedCorners = new MutableBoolean(false);

   public abF() {
      super(LC.cW("Tab"), LC.cW("Customize your player (tab) list"), true);
      this.iconDimension = new net.badlion.clientcommon.util.aU(286, 110);
      this.names.add("Player List");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
   }

   @Override
   public void reset() {
      this.backgroundColor.setColor(Integer.MIN_VALUE);
      this.backgroundColor.d(aCN.a.STATIC);
      this.backgroundColor.setEnabled(true);
      this.borderColor.setColor(Integer.MIN_VALUE);
      this.borderColor.d(aCN.a.STATIC);
      this.borderColor.setEnabled(false);
      this.borderWidth.setValue(1.0);
      this.rowColor.setColor(553648127);
      this.rowColor.setEnabled(true);
      this.rowColor.d(aCN.a.STATIC);
      this.moveSelfToTop.setValue(false);
      this.scale = abF.a.AUTO;
      this.badlionFont.setValue(false);
      this.vanillaFont.setValue(false);
      this.disableHeader.setValue(false);
      this.disableFooter.setValue(false);
      this.disablePlayerHeads.setValue(false);
      this.showPingNumbers.setValue(true);
      this.hidePing.setValue(false);
      this.dynamicPingColor.setValue(true);
      this.showBlcIcons.setValue(true);
      this.blcIconPosition = abF.b.BEFORE_PING;
      this.namesTextShadow.setValue(true);
      this.pingTextShadow.setValue(true);
      this.headerFooterTextShadow.setValue(true);
      this.nameHighlightColor.setColor(1895790198);
      this.nameHighlightColor.setEnabled(false);
      this.nameHighlightColor.d(aCN.a.STATIC);
      this.removeGuildTags.setValue(false);
      this.removeNPCs.setValue(false);
      this.roundedCorners.setValue(false);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && var1 instanceof fC) {
         this.backgroundColor.awq();
         this.borderColor.awq();
         this.nameHighlightColor.awq();
         this.rowColor.awq();
      }

      super.onEvent(var1);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      if (db.getInstance().fr() != aBS.v1_7) {
         var3.a(YJ.GENERAL)
            .a(
               new Zh(LC.b("Disable Header"), this.disableHeader),
               new Zh(LC.b("Disable Footer"), this.disableFooter),
               new Zh(LC.b("Disable Player Heads"), this.disablePlayerHeads),
               new Zh(LC.b("Header & Footer Text Shadow"), this.headerFooterTextShadow)
            );
      }

      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Show Ping Numbers"), this.showPingNumbers),
            new Zh(LC.b("Hide Ping"), this.hidePing),
            new Zh(LC.b("Dynamic Ping Color"), this.dynamicPingColor),
            new Zh(LC.b("Name Text Shadow"), this.namesTextShadow),
            new Zh(LC.b("Ping Text Shadow"), this.pingTextShadow),
            new Zh(LC.b("Badlion Font"), this.badlionFont),
            new Zh(LC.b("Vanilla Font"), this.vanillaFont),
            new Zh(LC.b("Move Self To Top"), this.moveSelfToTop),
            new Zl(LC.b("Border Width"), this.borderWidth, 1.0F, 10.0F, 1.0F),
            new Zh(LC.b("Show BLC Icons"), this.showBlcIcons),
            new Ze<>(LC.b("BLC Icon Position"), this.blcIconPosition, abF.b.values(), new abH(this), new abI(this)),
            new Ze<>(LC.b("Scale"), this.scale, abF.a.values(), new abJ(this), new abK(this)),
            new Zh(LC.b("Rounded Corners"), this.roundedCorners)
         );
      var3.a(YJ.COLOR)
         .a(
            new Zs(LC.b("Background"), this.backgroundColor).aoK(),
            new Zs(LC.b("Border"), this.borderColor).aoK(),
            new Zs(LC.b("Rows"), this.rowColor).aoK(),
            new Zs(LC.b("Highlight Own Name"), this.nameHighlightColor).aoK()
         );
      if (db.getInstance().fr() != aBS.v1_7) {
         var3.fg(LC.b("Hypixel")).a(new Zh(LC.b("Remove Guild Tags (Hypixel)"), this.removeGuildTags), new Zh(LC.b("Remove NPCs (Hypixel)"), this.removeNPCs));
      }

      return var3.r(this);
   }

   public String fr(String var1) {
      aKv.b var2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEb();
      if (this.arW() && var2 != null && var2.getServer().contains("lobby")) {
         String var3 = WY.stripColorCodesIncludingInvalid(var1);
         int var4 = var3.lastIndexOf(" ") + 1;
         if (var4 != 0) {
            String var5 = var3.substring(var4);
            if (var5.length() >= 3 && var5.charAt(0) == '[' && var5.charAt(var5.length() - 1) == ']') {
               var1 = var1.substring(0, var1.lastIndexOf(" "));
            }
         }
      }

      return var1;
   }

   public int J(List<String> var1) {
      int var2 = 0;
      boolean var3 = false;

      for (String var5 : var1) {
         if (var2 != 0) {
            String var6 = var5.replace(" ", "");
            if (var6.length() >= 3 && var6.charAt(0) == '[' && var6.charAt(var6.length() - 1) == ']') {
               var3 = true;
               break;
            }
         }

         var2++;
      }

      return var3 ? var2 : -1;
   }

   public boolean g(UUID var1, String var2) {
      if (!db.getInstance().fr().is1_19_3AndUp() && !asw.isOnSkyblock() && var1.version() == 2) {
         return false;
      } else {
         aKv.b var3 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEb();
         return var3 == null || !var2.contains("§8") || !var2.contains("[NPC]");
      }
   }

   public boolean b(UUID var1, Xl var2) {
      if (!db.getInstance().fr().is1_19_3AndUp() && !asw.isOnSkyblock() && var1.version() == 2) {
         return false;
      } else {
         aKv.b var3 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEb();
         return var3 == null || var2.a(aUW, true);
      }
   }

   public boolean r(int var1, int var2, int var3, int var4) {
      if (this.asa() && (this.arL() || this.arM())) {
         float var5 = this.arL() ? 4.0F : 0.0F;
         float var6 = this.arM() ? 4.0F : 0.0F;
         gI.b(var1, var2, var3, var4, var5, var6, var5, var6, this.backgroundColor);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         return false;
      } else {
         return true;
      }
   }

   public int arB() {
      return this.isEnabled() ? this.backgroundColor.brc() : Integer.MIN_VALUE;
   }

   public aCN arC() {
      return this.isEnabled() ? this.backgroundColor : DEFAULT_COLOR;
   }

   public aCN arD() {
      return this.borderColor;
   }

   public MutableDouble arE() {
      return this.borderWidth;
   }

   public int arF() {
      return this.isEnabled() ? this.rowColor.brc() : 553648127;
   }

   public boolean arG() {
      return this.isEnabled() && !this.rowColor.isEnabled();
   }

   public boolean arH() {
      return this.isEnabled() && this.moveSelfToTop.isTrue();
   }

   public abF.a arI() {
      return this.isEnabled() ? this.scale : abF.a.AUTO;
   }

   public boolean arJ() {
      return this.isEnabled() && this.badlionFont.isTrue();
   }

   public boolean arK() {
      return this.isEnabled() && this.vanillaFont.isTrue();
   }

   public boolean arL() {
      return this.isEnabled() && this.disableHeader.isTrue();
   }

   public boolean arM() {
      return this.isEnabled() && this.disableFooter.isTrue();
   }

   public boolean arN() {
      return this.isEnabled() && this.disablePlayerHeads.isTrue();
   }

   public boolean arO() {
      return this.isEnabled() && this.showPingNumbers.isTrue();
   }

   public boolean arP() {
      return this.isEnabled() && this.hidePing.isTrue();
   }

   public boolean arQ() {
      return this.isEnabled() && this.dynamicPingColor.isTrue();
   }

   public boolean arR() {
      return this.isEnabled() && this.showBlcIcons.isTrue();
   }

   public abF.b arS() {
      return this.blcIconPosition;
   }

   public boolean arT() {
      return !this.isEnabled() || this.namesTextShadow.isTrue();
   }

   public boolean arU() {
      return !this.isEnabled() || this.pingTextShadow.isTrue();
   }

   public boolean arV() {
      return !this.isEnabled() || this.headerFooterTextShadow.isTrue();
   }

   public boolean arW() {
      return this.isEnabled() && this.removeGuildTags.isTrue();
   }

   public boolean arX() {
      return this.isEnabled() && this.removeNPCs.isTrue();
   }

   public boolean arY() {
      return this.isEnabled() && this.nameHighlightColor.isEnabled();
   }

   public int arZ() {
      return this.nameHighlightColor.brc();
   }

   public boolean asa() {
      return this.isEnabled() && this.roundedCorners.getValue();
   }

   public static enum a {
      SMALL("Small", 1),
      NORMAL("Normal", 2),
      LARGE("Large", 3),
      EXTRA_LARGE("Extra Large", 4),
      AUTO("Auto (Vanilla)", 0);

      private final String niceName;
      private final int scaleSetting;

      private a(String var3, int var4) {
         this.niceName = var3;
         this.scaleSetting = var4;
      }

      public int getScaleFactor() {
         int var1 = this.scaleSetting;
         if (var1 == 0) {
            var1 = 1000;
         }

         double var2 = db.minecraft.UH();
         double var4 = db.minecraft.UI();
         int var6 = 1;

         while (var6 < var1 && var2 / (var6 + 1) >= 320.0 && var4 / (var6 + 1) >= 240.0) {
            var6++;
         }

         if (db.minecraft.isUnicode() && var6 % 2 != 0 && var6 != 1) {
            var6--;
         }

         return var6;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }

   public static enum b {
      BEFORE_HEAD("Head"),
      BEFORE_HEAD_COMPACT("Head (Compact)"),
      BEFORE_PING("Ping");

      private final String niceName;

      private b(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }
}
